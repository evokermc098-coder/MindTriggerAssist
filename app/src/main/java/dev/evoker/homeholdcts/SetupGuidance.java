// SPDX-License-Identifier: GPL-3.0-only
package dev.evoker.homeholdcts;

/** Display copy only. Source keys and all runtime/setup conditions stay unchanged. */
final class SetupGuidance {
    private SetupGuidance() {}
    static String text(String language, String source) {
        boolean vi = LanguageManager.CODE_VI_VN.equals(language);
        if ("Details and computer setup".equals(source)) {
            if (vi) return "Chi tiết & cách dùng máy tính";
            if (LanguageManager.CODE_ID_ID.equals(language)) return "Detail & penyiapan melalui komputer";
            if (LanguageManager.CODE_TH_TH.equals(language)) return "รายละเอียดและตั้งค่าผ่านคอมพิวเตอร์";
            return "Details & computer setup";
        }
        if (!vi && !LanguageManager.CODE_EN_US.equals(language)) return null;
        switch (source) {
            case "Shizuku setup": return vi ? "Cấp quyền ban đầu" : "Give initial access";
            case "ColorOS gesture": return vi ? "Bật thao tác nhấn giữ" : "Enable the hold gesture";
            case "Background access": return vi ? "Cho app chạy dưới nền" : "Allow background activity";
            case "Google & Gemini": return vi ? "Chuẩn bị Google / Gemini" : "Prepare Google / Gemini";
            case "Ready to run": return vi ? "Bắt đầu sử dụng" : "Start using MindTrigger";
            case "Run the privileged bootstrap first. Shizuku is only needed for setup, not normal runtime.":
                return vi ? "Mở Shizuku → bấm Bắt đầu. Quay lại đây và bấm Cấp quyền." : "Open Shizuku and tap Start. Return here and tap Grant access.";
            case "Enable and verify the ColorOS long-press entry point used by MindTrigger Assist.":
                return vi ? "Bật nhấn giữ thanh điều hướng để đánh thức Breeno, rồi quay lại xác nhận." : "Enable holding the gesture bar to wake Breeno, then return and confirm.";
            case "Configure overlay and retention settings used by the stable V5 watcher.":
                return vi ? "Cho phép hiển thị trên app khác và khóa MindTrigger trong danh sách gần đây." : "Allow display over other apps and lock MindTrigger in Recents.";
            case "Verify Google and Gemini are actually unrestricted in Android battery settings.":
                return vi ? "Cho Google / Gemini chạy nền không giới hạn và bật tự động khởi chạy." : "Allow unrestricted background activity and auto-launch for Google / Gemini.";
            case "Review the final state, start MindTrigger Assist, then approve Android device-log access.":
                return vi ? "Bấm Chạy. Nếu Android hỏi quyền đọc nhật ký, chọn Cho phép." : "Tap Run. If Android asks for log access, choose Allow.";
            case "Complete one stage at a time. MindTrigger remembers this page when Android or ColorOS Settings recreates the app.":
                return vi ? "Làm từng bước. App sẽ nhớ bước đang làm khi bạn quay lại." : "One step at a time. Your place is saved when you return.";
            case "SETUP · PAGE ": return vi ? "BƯỚC " : "STEP ";
            case "Privileged setup": return vi ? "Cấp quyền cho MindTrigger" : "Grant MindTrigger access";
            case "Grant READ_LOGS once. Shizuku can do this without root.": return vi ? "Dùng Shizuku để cấp quyền đọc nhật ký. Không cần root." : "Use Shizuku to grant log-reading access. No root needed.";
            case "Run setup with Shizuku": return vi ? "Cấp quyền bằng Shizuku" : "Grant access with Shizuku";
            case "Copy ADB one-shot": return vi ? "Dùng máy tính: sao chép lệnh" : "Use a computer: copy command";
            case "Shizuku is not running. Start Shizuku, then try again.": return vi ? "Shizuku chưa chạy. Hãy mở Shizuku, bấm Bắt đầu rồi quay lại." : "Shizuku is not running. Open it, tap Start, then return.";
            case "READ_LOGS permission": return vi ? "Quyền đọc nhật ký" : "Log-reading permission";
            case "Device log access session": return vi ? "Kết nối nhận thao tác" : "Gesture detection connection";
            case "READ_LOGS has not been granted":
            case "READ_LOGS not granted": return vi ? "Chưa cấp quyền. Bấm Cấp quyền bằng Shizuku." : "Access not granted. Tap Grant access with Shizuku.";
            case "Privileged setup required": return vi ? "Cần cấp quyền trước khi tiếp tục" : "Grant access before continuing";
            case "ColorOS gesture entry point": return vi ? "Thao tác nhấn giữ" : "Hold gesture";
            case "Required · Home/gesture activation depends on this ColorOS setting.": return vi ? "Cần bật để MindTrigger nhận thao tác nhấn giữ." : "Enable this so MindTrigger can detect the hold gesture.";
            case "Enable “Touch and hold gesture guide bar to wake Breeno”. ColorOS blocks MindTrigger Assist from opening the real System navigation page directly, so this step must be completed manually.":
                return vi ? "Cài đặt → Màn hình chính & màn hình khóa → Điều hướng hệ thống. Bật “Nhấn giữ thanh hướng dẫn cử chỉ để đánh thức Breeno”. Tên mục có thể khác theo bản ColorOS." : "Settings → Home screen & Lock screen → System navigation. Enable “Touch and hold gesture guide bar to wake Breeno”. Names can vary by ColorOS version.";
            case "If a slight zoom animation already appears when you long-press the gesture guide bar, the entry point is probably active. You can skip recovery and confirm this step.":
                return vi ? "Nếu đã bật công tắc này, bấm xác nhận bên dưới. Chỉ mở phần khôi phục khi không tìm thấy công tắc." : "If the switch is already on, confirm below. Use recovery only if you cannot find it.";
            case "Confirm gesture is enabled": return vi ? "Tôi đã bật nhấn giữ" : "I enabled the hold gesture";
            case "Background reliability": return vi ? "Cho MindTrigger chạy nền" : "Allow MindTrigger in the background";
            case "Keep MindTrigger running when ColorOS clears apps.": return vi ? "Làm các mục bên dưới để giảm nguy cơ app bị đóng." : "Complete these settings to reduce background shutdowns.";
            case "Display over other apps": return vi ? "Hiển thị trên ứng dụng khác" : "Display over other apps";
            case "Required for the transparent Log Session Bridge and the non-interactive watcher overlay.": return vi ? "Mở cài đặt và bật quyền cho MindTrigger." : "Open settings and allow this for MindTrigger.";
            case "Recommended so ColorOS is less likely to restrict the isolated watcher in background.": return vi ? "Nên cho MindTrigger chạy nền không giới hạn." : "Recommended: allow unrestricted background activity for MindTrigger.";
            case "Required. Lock MindTrigger Assist in ColorOS Recent Tasks Manager so Clear All does not stop the watcher.": return vi ? "Mở danh sách app gần đây → menu của MindTrigger → Khóa. Sau đó quay lại xác nhận." : "Open Recents → MindTrigger's menu → Lock. Return and confirm.";
            case "Confirm MindTrigger Assist is locked": return vi ? "Tôi đã khóa MindTrigger" : "I locked MindTrigger in Recents";
            case "Google integration": return vi ? "Chuẩn bị Google / Gemini" : "Prepare Google / Gemini";
            case "Keep the Google app and Gemini available when ColorOS reclaims background processes.": return vi ? "Chỉ thiết lập cho ứng dụng đang có trên máy." : "Only set up apps installed on your phone.";
            case "Allow Google and Gemini to launch automatically in ColorOS. This OEM state cannot be queried reliably, so confirmation remains manual.": return vi ? "Trong cài đặt ColorOS, bật Tự động khởi chạy cho Google và Gemini đã cài. Sau đó quay lại xác nhận." : "In ColorOS settings, enable auto-launch for your installed Google / Gemini apps. Then return and confirm.";
            case "Confirm Auto launch is enabled": return vi ? "Tôi đã bật tự động khởi chạy" : "I enabled auto-launch";
            case "Run MindTrigger Assist": return vi ? "Chạy MindTrigger" : "Run MindTrigger";
            case "Manage setup and fix warnings here. The first-run guide will not return.": return vi ? "Mục nào còn cảnh báo thì mở và làm theo. Mục đã xong không cần làm lại." : "Fix any remaining warnings here. Completed settings do not need repeating.";
            case "FGS": return vi ? "CHẠY NỀN" : "BACKGROUND";
            case "Manual ColorOS path": return vi ? "Các bước trong Cài đặt" : "Steps in Settings";
            case "Use these screenshots as the source of truth for this ColorOS build.": return vi ? "Làm theo ảnh nếu bạn chưa tìm thấy công tắc." : "Follow these pictures if you cannot find the switch.";
            case "Runtime & diagnostics": return vi ? "Cài đặt hoạt động" : "Activity settings";
            case "Runtime": return vi ? "Tùy chỉnh hoạt động" : "Customize behavior";
            case "Watcher": return vi ? "Hoạt động của ứng dụng" : "App activity";
            case "MindTrigger Assist watcher": return vi ? "MindTrigger đang chạy" : "MindTrigger is running";
            case "Watcher active": return vi ? "Ứng dụng đang hoạt động" : "App is active";
            case "Privileged logcat active · watcher online": return vi ? "Đang chờ thao tác nhấn giữ" : "Ready to detect hold gestures";
            case "Not started · Run will request privileged logcat access": return vi ? "Chưa chạy · Bấm Chạy để bắt đầu" : "Not running · Tap Run to begin";
            case "Foreground ready · requesting a new logcat access session": return vi ? "Đang kết nối lại… Nếu Android hỏi, hãy chọn Cho phép" : "Reconnecting… Choose Allow if Android asks";
            case "READ_LOGS package permission granted": return vi ? "Đã cấp quyền đọc nhật ký" : "Log-reading access granted";
            case "Step 1: READ_LOGS has not been granted.": return vi ? "Hãy cấp quyền ở bước đầu tiên." : "Grant access in the first step.";
            case "Setup ran, but READ_LOGS is still not granted.": return vi ? "Chưa cấp được quyền đọc nhật ký. Hãy thử lại bước cấp quyền." : "Log-reading access was not granted. Try the access step again.";
            case "Approve Android's device-log access confirmation to start the privileged logcat reader.": return vi ? "Nếu Android hỏi quyền đọc nhật ký, hãy chọn Cho phép." : "Choose Allow if Android asks to read device logs.";
            case "Open MindTrigger Assist to restore privileged logcat access": return vi ? "Mở MindTrigger để kết nối lại" : "Open MindTrigger to reconnect";
            case "Open MindTrigger Assist in the foreground to restore device log access.": return vi ? "Mở MindTrigger lên để kết nối lại." : "Open MindTrigger to reconnect.";
            case "Start the watcher first. The privileged logcat session is created when the watcher starts.": return vi ? "Bấm Chạy trước, rồi chọn Cho phép nếu Android hỏi." : "Tap Run first, then choose Allow if Android asks.";
            case "Starts the foreground-service watcher after all required checks pass.": return vi ? "Bắt đầu sau khi hoàn tất các bước cần thiết." : "Start once the required setup is complete.";
            case "All required setup is complete. Run will request a privileged logcat access session.": return vi ? "Đã thiết lập xong. Bấm Chạy để bắt đầu." : "Setup complete. Tap Run to begin.";
            case "Complete the required ColorOS and Google settings before starting the watcher.": return vi ? "Hoàn tất các mục còn thiếu rồi bấm Chạy." : "Finish the remaining settings, then tap Run.";
            case "Watcher retention and automatic recovery prerequisites complete": return vi ? "Đã thiết lập các mục chạy nền cần thiết" : "Required background settings are ready";
            case "Keep the isolated watcher available. ColorOS Recent-task lock reduces process reclamation; Display over other apps enables the automatic Log Session Bridge path.": return vi ? "Giúp app tiếp tục nhận thao tác khi chạy dưới nền." : "Help the app keep detecting gestures in the background.";
            case "Keeps the isolated foreground-service watcher available for trigger detection and log-session recovery.": return vi ? "Giúp app nhận thao tác và kết nối lại khi cần." : "Help the app detect gestures and reconnect when needed.";
            case "Android may require device-log access confirmation before a new privileged logcat session can start.": return vi ? "Android có thể hỏi lại quyền đọc nhật ký khi app kết nối lại." : "Android may ask for log access again when the app reconnects.";
            case "Privileged logcat access is session-scoped. A new session may require Android's device-log access confirmation.": return vi ? "Android có thể hỏi lại quyền đọc nhật ký. Khi được hỏi, hãy chọn Cho phép." : "Android may ask for log access again. Choose Allow when prompted.";
            case "Re-run privileged setup to restore READ_LOGS and reapply the configured AppOps/background-execution settings.": return vi ? "Cấp quyền lại và khôi phục các thiết lập chạy nền của công cụ." : "Grant access again and reapply the app's background settings.";
            case "Grant the READ_LOGS package permission and apply the required device-side settings. Shizuku can perform this one-time setup without root.": return vi ? "Dùng Shizuku để cấp quyền đọc nhật ký và thiết lập các quyền cần thiết." : "Use Shizuku to grant log-reading access and required settings.";
            case "Only confirm after the highlighted ColorOS switch is enabled. A slight zoom animation when long-pressing the gesture guide bar is a useful sign that the entry point is active. MindTrigger Assist cannot reliably query this OEM setting.": return vi ? "Chỉ xác nhận khi đã bật công tắc nhấn giữ trong ColorOS. App không tự kiểm tra được mục này." : "Confirm only after enabling the hold switch in ColorOS. The app cannot check it automatically.";
            case "Only confirm after you have actually locked MindTrigger Assist in ColorOS Recent Tasks Manager. MindTrigger Assist cannot query this OEM state. A false confirmation can make Clear All stop the watcher.": return vi ? "Chỉ xác nhận khi đã khóa MindTrigger trong danh sách gần đây. Nếu chưa khóa, Xóa tất cả có thể đóng app." : "Confirm only after locking MindTrigger in Recents. Otherwise, Clear all may stop it.";
            case "Only confirm after Auto launch is enabled for the installed Google/Gemini packages. MindTrigger Assist cannot query this ColorOS OEM state. A false confirmation can make CTS or Gemini fail after the apps are killed.": return vi ? "Chỉ xác nhận khi đã bật Tự động khởi chạy cho Google/Gemini đã cài. App không tự kiểm tra được mục này." : "Confirm only after enabling auto-launch for your installed Google/Gemini apps. The app cannot check it automatically.";
            case "Experimental controls are isolated here. They reuse the existing watcher and activation pipeline; background-retention behavior is unchanged.": return vi ? "Các tùy chọn thử nghiệm. Không thay đổi cách app chạy nền." : "Experimental options. Background operation stays unchanged.";
            case "Swap CTS and Assistant": return vi ? "Đổi chức năng nhấn giữ" : "Swap hold actions";
            case "Swap CTS ↔ Google Assistant": return vi ? "Đổi chỗ tìm kiếm và trợ lý" : "Swap search and assistant";
            case "Swap the Home/gesture and Power long-press actions: Home/gesture opens Assistant, while Power long press opens Circle to Search. Voice wake is not swapped.": return vi ? "Đổi chỗ hai thao tác: nhấn giữ thanh điều hướng mở trợ lý, nhấn giữ nguồn mở tìm kiếm. Không đổi thao tác giọng nói." : "Swap the two actions: hold the gesture bar for Assistant, hold Power for search. Voice wake stays unchanged.";
            case "The isolated watcher uses one activation pipeline and routes by trigger: Home/gesture → Circle to Search; Power → Assistant voice session. Experimental voice wake and action swapping live in the Beta tab.": return vi ? "Mặc định: giữ Home/thanh điều hướng để tìm kiếm, giữ nguồn để gọi trợ lý. Có thể đổi trong Beta." : "Default: hold Home/the gesture bar for search, hold Power for Assistant. You can swap them in Beta.";
            case "The isolated watcher uses one activation pipeline and routes by trigger: Home/gesture → Circle to Search; Power → Assistant voice session.": return vi ? "Nhấn giữ Home/thanh điều hướng để tìm kiếm; nhấn giữ nguồn để gọi trợ lý." : "Hold Home/the gesture bar for search; hold Power for Assistant.";
            case "Both stable routes use the same delay and haptic settings, then call the Android VoiceInteractionManager binder interface. Power requests the active Assistant voice session; Home/gesture sends the CTS-specific invocation bundle.": return vi ? "Hai thao tác dùng chung cài đặt độ trễ và rung." : "Both actions use the same delay and vibration settings.";
            case "Home/gesture long press → ColorOS SpeechAssist start failure → :watcher classifier → Circle to Search": return vi ? "Nhấn giữ Home/thanh điều hướng → mở tìm kiếm" : "Hold Home/the gesture bar → open search";
            case "CTS source": return vi ? "Nguồn thao tác tìm kiếm" : "Search action source";
            case "Experimental activation routing": return vi ? "Thao tác nhấn giữ" : "Hold actions";
            case "Log Session Bridge": return vi ? "Kết nối lại" : "Reconnect";
            case "Architecture": return vi ? "Cách ứng dụng hoạt động" : "How the app works";
            case "Platform notes": return vi ? "Lưu ý cho thiết bị" : "Device notes";
            case "READ_LOGS is not granted. Complete privileged setup first.": return vi ? "Chưa cấp quyền đọc nhật ký. Hãy làm bước cấp quyền trước." : "Log-reading access is missing. Complete the access step first.";
            case "READ_LOGS retained · logcat access must reconnect": return vi ? "Đã cấp quyền · Cần kết nối lại" : "Access granted · Reconnect needed";
            case "READ_LOGS retained · logcat access starts on Run": return vi ? "Đã cấp quyền · Bấm Chạy để bắt đầu" : "Access granted · Tap Run to begin";
            case "READ_LOGS retained · privileged logcat access active": return vi ? "Đã cấp quyền · Kết nối đang hoạt động" : "Access granted · Connection active";
            case "Recent-task lock and Auto launch are OEM-managed ColorOS settings. Their state is not exposed reliably to third-party applications and therefore requires explicit user confirmation during setup.": return vi ? "Bạn cần tự bật khóa trong danh sách gần đây và tự động khởi chạy. App không kiểm tra được hai mục này." : "Enable Recents lock and auto-launch yourself. The app cannot check these settings.";
            case "Reset only the OEM settings confirmations stored by MindTrigger Assist.": return vi ? "Chỉ xóa các dấu xác nhận trong app. Không đổi cài đặt ColorOS." : "Clear confirmations in the app only. ColorOS settings stay unchanged.";
            case "Set Google as the default Android assistant. MindTrigger Assist applies both assistant and voice_interaction_service secure settings during privileged setup.": return vi ? "Chọn Google làm trợ lý mặc định trên máy." : "Choose Google as your phone's default assistant.";
            case "Shizuku or a one-time PC shell is required only for privileged setup. Normal CTS activation runs independently afterward.": return vi ? "Chỉ cần Shizuku hoặc máy tính lúc thiết lập. Sau đó app chạy độc lập." : "Shizuku or a computer is needed only for setup. The app runs independently afterward.";
            case "Running privileged setup…": return vi ? "Đang cấp quyền và thiết lập…" : "Granting access and setting up…";
            case "✓ Privileged setup completed.": return vi ? "✓ Đã cấp quyền và thiết lập xong" : "✓ Access and setup complete";
            case "Privileged setup failed. Review the command log in Advanced.": return vi ? "Chưa thiết lập được. Xem chi tiết lỗi ở Nâng cao." : "Setup did not complete. See error details in Advanced.";
            default: return null;
        }
    }
}
