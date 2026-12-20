// SPDX-License-Identifier: GPL-3.0-only
// MindTrigger Assist modifications Copyright (C) 2026 EvokerUniverse

package dev.evoker.homeholdcts;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.pm.VersionedPackage;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;

import org.lsposed.hiddenapibypass.HiddenApiBypass;

import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import rikka.shizuku.Shizuku;
import rikka.shizuku.ShizukuBinderWrapper;
import rikka.shizuku.SystemServiceHelper;

/**
 * Uninstalls packages for a target user via Shizuku-wrapped PackageInstaller binder API.
 *
 * On Android 17+, {@code pm uninstall --user 0 <system_pkg>} is rejected by
 * {@code PackageManagerShellCommand.runUninstall} with
 * {@code Failure [only root can delete system app for a particular user]} under shell UID 2000.
 * Calling {@code IPackageInstaller.uninstall} directly through {@link ShizukuBinderWrapper}
 * (the same binder path used by Canta) succeeds under UID 2000 on Android 15, 16, and 17.
 */
final class ShizukuPackageUninstaller {

    /** PackageManager.DELETE_KEEP_DATA */
    static final int DELETE_KEEP_DATA = 0x00000001;
    /** PackageManager.DELETE_SYSTEM_APP */
    static final int DELETE_SYSTEM_APP = 0x00000004;

    private static final long TIMEOUT_SECONDS = 20L;

    static final class Result {
        final boolean success;
        final String method;
        final String detail;

        Result(boolean success, String method, String detail) {
            this.success = success;
            this.method = method;
            this.detail = detail == null ? "" : detail;
        }
    }

    static Result uninstallForUser(Context context, String packageName, int userId) {
        if (!Shizuku.pingBinder()
                || Shizuku.checkSelfPermission() != PackageManager.PERMISSION_GRANTED) {
            return new Result(false, "binder", "Shizuku chưa chạy hoặc chưa cấp quyền.");
        }

        String callerPackage = callerPackageForShizukuUid();
        Result first = invokePackageInstallerUninstall(
                context, packageName, userId, callerPackage, DELETE_SYSTEM_APP);
        if (first.success) {
            return first;
        }

        // Retry without DELETE_SYSTEM_APP in case a device treats the package as non-system
        // or rejects that flag for this caller.
        Result second = invokePackageInstallerUninstall(
                context, packageName, userId, callerPackage, 0);
        if (second.success) {
            return second;
        }

        return new Result(
                false,
                "binder",
                first.detail + "\n" + second.detail);
    }

    private static String callerPackageForShizukuUid() {
        try {
            if (Shizuku.getUid() == 0) {
                return "android";
            }
        } catch (Throwable ignored) {}
        return "com.android.shell";
    }

    private static Result invokePackageInstallerUninstall(
            Context context,
            String packageName,
            int userId,
            String callerPackage,
            int flags) {
        Context appContext = context.getApplicationContext();
        String action = appContext.getPackageName() + ".ACTION_UNINSTALL_STATUS."
                + UUID.randomUUID();

        CountDownLatch latch = new CountDownLatch(1);
        AtomicInteger status = new AtomicInteger(Integer.MIN_VALUE);
        AtomicReference<String> statusMessage = new AtomicReference<>("");

        BroadcastReceiver receiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context ctx, Intent intent) {
                status.set(intent.getIntExtra(
                        PackageInstaller.EXTRA_STATUS, PackageInstaller.STATUS_FAILURE));
                String msg = intent.getStringExtra(PackageInstaller.EXTRA_STATUS_MESSAGE);
                statusMessage.set(msg == null ? "" : msg);
                latch.countDown();
            }
        };

        boolean registered = false;
        try {
            IntentFilter filter = new IntentFilter(action);
            if (Build.VERSION.SDK_INT >= 33) {
                appContext.registerReceiver(receiver, filter, Context.RECEIVER_NOT_EXPORTED);
            } else {
                appContext.registerReceiver(receiver, filter);
            }
            registered = true;

            Intent callbackIntent = new Intent(action)
                    .setPackage(appContext.getPackageName());
            int piFlags = PendingIntent.FLAG_UPDATE_CURRENT;
            if (Build.VERSION.SDK_INT >= 31) {
                piFlags |= PendingIntent.FLAG_MUTABLE;
            }
            PendingIntent pendingIntent = PendingIntent.getBroadcast(
                    appContext, action.hashCode(), callbackIntent, piFlags);
            IntentSender statusSender = pendingIntent.getIntentSender();

            Object iPackageInstaller = getShizukuPackageInstaller();
            VersionedPackage versionedPackage = new VersionedPackage(
                    packageName, PackageManager.VERSION_CODE_HIGHEST);

            HiddenApiBypass.invoke(
                    iPackageInstaller.getClass(),
                    iPackageInstaller,
                    "uninstall",
                    versionedPackage,
                    callerPackage,
                    flags,
                    statusSender,
                    userId);

            boolean completed = latch.await(TIMEOUT_SECONDS, TimeUnit.SECONDS);
            if (!completed) {
                return new Result(
                        false,
                        "binder(flags=" + flags + ")",
                        "Timed out waiting for PackageInstaller uninstall status ("
                                + packageName + ", flags=" + flags + ")");
            }

            int code = status.get();
            String msg = statusMessage.get();
            if (code == PackageInstaller.STATUS_SUCCESS) {
                return new Result(
                        true,
                        "binder(flags=" + flags + ")",
                        "Success" + (msg.isEmpty() ? "" : " (" + msg + ")"));
            }
            return new Result(
                    false,
                    "binder(flags=" + flags + ")",
                    "PackageInstaller status=" + code
                            + " flags=" + flags
                            + (msg.isEmpty() ? "" : " msg=" + msg));
        } catch (Throwable t) {
            Throwable root = t.getCause() != null ? t.getCause() : t;
            return new Result(
                    false,
                    "binder(flags=" + flags + ")",
                    root.getClass().getSimpleName() + ": " + root.getMessage());
        } finally {
            if (registered) {
                try {
                    appContext.unregisterReceiver(receiver);
                } catch (Throwable ignored) {}
            }
        }
    }

    private static Object getShizukuPackageInstaller() throws Exception {
        IBinder pmRaw = SystemServiceHelper.getSystemService("package");
        if (pmRaw == null) {
            throw new IllegalStateException("PackageManager binder unavailable");
        }
        IBinder pmWrapped = new ShizukuBinderWrapper(pmRaw);
        Class<?> pmStub = Class.forName("android.content.pm.IPackageManager$Stub");
        Object iPm = HiddenApiBypass.invoke(pmStub, null, "asInterface", pmWrapped);
        if (iPm == null) {
            throw new IllegalStateException("IPackageManager proxy unavailable");
        }

        Object rawInstaller = HiddenApiBypass.invoke(iPm.getClass(), iPm, "getPackageInstaller");
        if (!(rawInstaller instanceof IInterface)) {
            throw new IllegalStateException("IPackageInstaller unavailable");
        }
        IBinder installerWrapped = new ShizukuBinderWrapper(((IInterface) rawInstaller).asBinder());
        Class<?> installerStub = Class.forName("android.content.pm.IPackageInstaller$Stub");
        Object iInstaller = HiddenApiBypass.invoke(
                installerStub, null, "asInterface", installerWrapped);
        if (iInstaller == null) {
            throw new IllegalStateException("IPackageInstaller proxy unavailable");
        }
        return iInstaller;
    }

    private ShizukuPackageUninstaller() {}
}
