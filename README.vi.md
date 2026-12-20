# MindTrigger Assist `16.0.3.1_Stable_hotfix`

[English](README.md) · [Tiếng Việt](README.vi.md)

Biến thao tác nhấn giữ hoặc câu lệnh **"Xiaobu Xiaobu"** trên ColorOS thành Circle to Search hoặc gọi trợ lý Gemini / Google Assistant. Hỗ trợ ColorOS 16 & ColorOS 17 China.

## Cần chuẩn bị

- MindTrigger Assist `16.0.3.1_Stable_hotfix` (nếu đang cài `v16.3.0` hoặc cũ hơn, **cần gỡ bản cũ trước khi cài** vì đã đổi chữ ký phát hành);
- ứng dụng Shizuku đã cài và đang chạy;
- Google hoặc Gemini đã cài để gọi Assistant;
- đã bật **Tắt giám sát quyền** trong Tùy chọn nhà phát triển.

Không cần root. Shizuku chỉ cần ở lúc thiết lập; sau đó MindTrigger chạy độc lập.

## Cài đặt

1. Bật **Tắt giám sát quyền** trong Tùy chọn nhà phát triển và khởi động **Shizuku**.
2. Mở **MindTrigger Assist**, đồng ý điều khoản, chọn có thiết lập **Đánh thức bằng giọng nói** hay không rồi bấm **Cấp quyền bằng Shizuku** (tự động cấp `READ_LOGS`, Hiển thị trên ứng dụng khác, Thông báo, trợ lý mặc định và tối ưu chạy nền).
3. Hoàn tất 3 mục ColorOS bắt buộc trên trang tiếp theo:
   - bật **Nhấn giữ thanh hướng dẫn cử chỉ để đánh thức Breeno**;
   - khóa MindTrigger Assist trong **Gần đây (Recent tasks)**;
   - bật **Tự động khởi chạy** cho Google/Gemini.
4. Bấm **Gỡ Breeno và bắt đầu** (tự gỡ cả `com.heytap.speechassist` và `com.coloros.colordirectservice` qua Shizuku Binder API cho Android 15/16/17, không cần root; giữ `pm uninstall --user 0` làm fallback), rồi chọn **Cho phép** khi Android hỏi quyền đọc nhật ký.
5. Kiểm tra:
   - nhấn giữ thanh điều hướng → Circle to Search;
   - nhấn giữ nút nguồn → Gemini / Google Assistant (0ms);
   - nói **"Xiaobu Xiaobu"** → Gemini / Google Assistant (0ms, hỗ trợ ColorOS 15/16/17).

## Nếu bạn không dùng Shizuku

Trong bước 1, bấm **Sao chép lệnh ADB**, kết nối máy tính chạy 1 lần rồi quay lại MindTrigger hoàn tất bước ColorOS.

## Những mục ColorOS bắt buộc

| Mục | Vì sao cần |
| --- | --- |
| Tắt giám sát quyền | Bắt buộc trước khi setup/chạy trên ColorOS. Cảnh báo sẽ tự ẩn ngay khi đã tắt. |
| Nhấn giữ đánh thức Breeno | Tạo tín hiệu nhấn giữ để MindTrigger nhận thao tác. |
| Khóa trong Gần đây | Tránh bị ColorOS đóng khi bấm **Xóa tất cả**. |
| Tự động khởi chạy Google/Gemini | Giúp Gemini/Google mở nhanh sau khi bị dọn nền. |

## Khi đang chạy mà không phản hồi

1. Mở MindTrigger Assist một lần hoặc bấm ô **Nút kết nối nhanh** trên thanh Cài đặt nhanh (đã bật sẵn mặc định).
2. Chọn **Cho phép** nếu Android hiện hộp thoại quyền đọc nhật ký.

## Beta

Tab **Beta** gồm: **Đánh thức bằng giọng nói** (bật mặc định, có nút thiết lập lại bất cứ lúc nào), **Nút kết nối nhanh trên Cài đặt nhanh** (bật mặc định), âm báo riêng tối đa 3 giây và đổi phím gọi Gemini ↔ Circle to Search.

## Dành cho người build source

```sh
./gradlew assembleRelease
```

- package: `dev.evoker.homeholdcts`
- minSdk: 32
- targetSdk / compileSdk: 36
- Java: 17
- APK release: ký bằng APK Signature Scheme v3

Release cần keystore thật qua `keystore.properties`. Xem [SIGNING.md](SIGNING.md).

## License và nguồn

MindTrigger Assist phát hành theo **GPL-3.0-only**. Xem [LICENSE](LICENSE),
[NOTICE.md](NOTICE.md), [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) và
[SOURCE_PROVENANCE.md](SOURCE_PROVENANCE.md).

Repository: <https://github.com/evokermc098-coder/MindTriggerAssist>

## Ghi công

- Phát triển và bảo trì: **@EvokerUniverse**.
- Hỗ trợ viết code: **ChatGPT / Codex**.
- Mã tham khảo CTS: **[MiCTS / parallelcc](https://github.com/parallelcc/MiCTS)**, GPL-3.0; phần gọi CTS được ghi nhận là có nguồn gốc từ dự án này.
- Giao diện và biểu tượng: **Google Material Components / Material Icons**, Apache-2.0.
- Thư viện setup: **Shizuku API / RikkaW**, MIT.
- Truy cập API Android ẩn: **AndroidHiddenApiBypass / LSPosed**, Apache-2.0.
- Âm thanh: **Claude Code**, theo yêu cầu tác giả; xem [AUDIO_PROVENANCE.md](AUDIO_PROVENANCE.md).

Ghi công không có nghĩa các dự án này bảo trợ MindTrigger. Khi phát hành APK, cần cung cấp mã nguồn tương ứng và giữ thông báo bản quyền. Xem [LICENSE_AUDIT.md](LICENSE_AUDIT.md) và [TERMS_AND_PRIVACY.md](TERMS_AND_PRIVACY.md).
