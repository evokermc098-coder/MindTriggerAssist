# MindTrigger Assist `16.0.3.1_Stable_hotfix`

[English](README.md) · [Tiếng Việt](README.vi.md)

Use ColorOS long-press gestures or "Xiaobu Xiaobu" voice wake to open Circle to Search or Gemini / Google Assistant.
Designed for OPPO / OnePlus devices running ColorOS 16 & ColorOS 17 China.

## Requirements

- MindTrigger Assist `16.0.3.1_Stable_hotfix` (if upgrading from `v16.3.0` or earlier, **uninstall the previous app first** because the release signing key changed);
- Shizuku installed and running;
- Google or Gemini installed for Assistant;
- Wireless debugging or a computer to start Shizuku.

Root is not required. Shizuku is needed only during setup; MindTrigger runs independently afterwards.

## Setup

1. Turn on **Disable permission monitoring** in Developer options (required on ColorOS before running setup).
2. Start **Shizuku** through Wireless debugging or a computer.
3. Open **MindTrigger Assist**, accept the terms, choose whether to set up **Voice Wake ("Xiaobu Xiaobu")**, and select **Run setup with Shizuku** (automatically grants `READ_LOGS`, Display over other apps, Notifications, default Assistant, and battery/background exemptions).
4. Complete the required ColorOS settings on the next page:
   - enable **Touch and hold gesture guide bar to wake Breeno**;
   - lock MindTrigger Assist in **Recent tasks**;
   - enable **Auto launch** for Google/Gemini.
5. Select **Run MindTrigger Assist** (removes Breeno for user 0 so triggers pass through) and allow Android's device-log access request.
6. Test:
   - Home/gesture long press → Circle to Search;
   - Power long press → Gemini / Google Assistant (0ms delay);
   - "Xiaobu Xiaobu" voice wake → Gemini / Google Assistant (0ms delay, ColorOS 15/16/17).

MindTrigger's notification should remain visible while the runtime is running.

## Setup without Shizuku

Select **Copy ADB one-shot** on the first setup page. Connect your phone to a computer,
run the command copied by the app, then return to MindTrigger and complete the ColorOS steps.
Neither ADB nor Shizuku needs to stay connected afterwards.

## Required ColorOS settings

The app cannot reliably read these OEM settings. Enable them manually and confirm them in the wizard.

| Setting | Purpose |
| --- | --- |
| Disable permission monitoring | Required before Shizuku/ADB setup and runtime on ColorOS. The warning hides automatically once disabled. |
| Breeno gesture | Supplies the long-press signal used by MindTrigger. |
| Lock in Recent tasks | Reduces the risk of being stopped by **Clear all**. |
| Google/Gemini Auto launch | Helps Assistant start after being stopped in the background. |

## If Home / Power stops responding

1. Open MindTrigger Assist once.
2. Allow Android's device-log prompt if it appears.
3. Check the *log session* status in **Setup**, not just `READ_LOGS`.
4. Tap the **Quick Settings log recovery** tile (enabled by default; add it from the phone's Quick Settings editor) to request recovery.

Having `READ_LOGS` permission does not prove that the log session is alive.
A foreground notification alone does not prove that the reader is working either.

## Before running setup

The first Shizuku setup and the final setup gate verify and uninstall both
`com.coloros.colordirectservice` (Breeno Touch) and `com.heytap.speechassist` (Breeno)
for user 0 so MindTrigger can intercept triggers cleanly. Removal uses
`IPackageInstaller.uninstall` directly via `ShizukuBinderWrapper` (UID 2000 compatible on
Android 15, 16, and 17), with `pm uninstall --user 0` kept as a fallback.
This does not delete their original APKs from the system partition, and Breeno can be restored temporarily at any time to re-configure voice wake.

MindTrigger does not use Device Admin, an Accessibility service, child-process logcat,
runtime Shizuku, or a permanent WakeLock.

## Beta

The **Beta** tab provides **Voice Wake** (enabled by default, with a one-tap re-setup flow),
the **Quick Settings log recovery tile** (enabled by default), separate CTS/Assistant activation
sounds capped at 3 seconds, and **CTS ↔ Google Assistant** action swapping.

## Build from source

```sh
./gradlew assembleRelease
```

- Package: `dev.evoker.homeholdcts`
- minSdk: 32
- targetSdk / compileSdk: 36
- Java: 17
- Release APK signing: APK Signature Scheme v3

A release build requires a real keystore through `keystore.properties`.
See [SIGNING.md](SIGNING.md).

## License and source

MindTrigger Assist is distributed under **GPL-3.0-only**. See [LICENSE](LICENSE),
[NOTICE.md](NOTICE.md), [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md), and
[SOURCE_PROVENANCE.md](SOURCE_PROVENANCE.md).

Repository: <https://github.com/evokermc098-coder/MindTriggerAssist>

## Credits

- Development and maintenance: **@EvokerUniverse**.
- Coding assistance: **ChatGPT / Codex**.
- CTS reference code: **[MiCTS / parallelcc](https://github.com/parallelcc/MiCTS)**, GPL-3.0; the CTS invocation path is treated as upstream-derived.
- UI and icons: **Google Material Components / Material Icons**, Apache-2.0.
- Setup library: **Shizuku API / RikkaW**, MIT.
- Hidden Android API access: **AndroidHiddenApiBypass / LSPosed**, Apache-2.0.
- Audio: **Claude Code**, at the author's direction; see [AUDIO_PROVENANCE.md](AUDIO_PROVENANCE.md).

Attribution does not imply endorsement. APK distribution requires corresponding source and preservation of copyright notices. See [LICENSE_AUDIT.md](LICENSE_AUDIT.md) and [TERMS_AND_PRIVACY.md](TERMS_AND_PRIVACY.md).
