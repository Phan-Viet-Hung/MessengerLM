# Lỗi không có thông báo — phân tích và cách khắc phục

Áp dụng cho APK `messengerlmv100modmenu.apk` (MessengerLM, package `com.messenger.lovemeizu`).

## Bản build đã sửa sẵn (khuyến nghị)

Đã build sẵn bản **không đổi tên package** (`com.facebook.orca`, giữ nguyên mod, ký lại):

- Tải: <https://github.com/Phan-Viet-Hung/MessengerLM/releases/tag/v1.0.0-noclone>
- Chi tiết + cách cài: [`NONCLONE_BUILD.md`](NONCLONE_BUILD.md)
- Bắt buộc **gỡ Messenger gốc** trước khi cài (cùng package, khác chữ ký).

## Kết luận ngắn

Đây **không phải lỗi quyền, autostart hay pin**. APK này là một **bản clone đã đổi tên package**.
Chính HushMessenger (nền của bản mod) ghi rõ trong tài liệu và mô tả patch:

> "Clone install under another package name installs a second Messenger beside the first
> (`com.facebook.orca.hush` by default). **Push notifications may not reach the copy.**"
>
> — `README.md` và `patches-list.json` của HushMessenger v0.31.0

Meta cấp push (FBNS/FCM) theo **package name + chữ ký**. Bản mod đã đổi package sang
`com.messenger.lovemeizu` và ký lại bằng khóa riêng, nên phía server Meta không coi đây là
Messenger và không đẩy thông báo tới. Không có quyền Android nào bù được phần này.

## Bằng chứng đã kiểm tra trong APK

| Hạng mục | Kết quả |
|---|---|
| Package trong manifest | `com.messenger.lovemeizu` (khác gốc `com.facebook.orca`) |
| SettingsProvider authority | `com.messenger.lovemeizu.hush.settings` (đã đổi theo package) |
| Push category trong manifest | Đã đổi sang package clone |
| Vá chữ ký FBNS | **Có** — `MessengerSignature.fbnsSigners` có trong `classes.dex` (không phải thiếu patch) |
| Patch chặn kênh "Chats" | **Có** — chuỗi "reconcile Chats channel importance" trong dex |
| MicroG/GmsCore support | **Không bật** — manifest không có `app.revanced.android.c2dm.permission.RECEIVE` |
| Messenger gốc trên máy | Có, `com.facebook.orca` 588.1.0.66.98 (cùng base với bản mod) |

Vì bản gốc vẫn còn cài và có thể vẫn đang đăng nhập, push của tài khoản còn bị dồn về app gốc,
khiến bản clone càng khó nhận thông báo.

## Vì sao bật đủ quyền vẫn không được

- `POST_NOTIFICATIONS`, autostart, pin không giới hạn chỉ cho phép **app hiển thị** thông báo.
- Chúng không làm Meta **gửi** thông báo tới một package lạ.
- FBNS có kiểm tra chữ ký (đã được Hush vá), nhưng đăng ký push vẫn gắn với package/app identity
  mà Meta biết. Clone không nằm trong danh sách đó.

## Cách khắc phục (xếp theo mức độ thực tế)

### Cách 1 — Dùng Messenger gốc cho thông báo (không mất dữ liệu, làm được ngay)

Messenger gốc `com.facebook.orca` đã có trên máy. Cách này đúng với thiết kế của Hush:
bản clone để dùng tính năng mod, app gốc để nhận push.

1. Đăng nhập cùng tài khoản trên Messenger gốc.
2. Bật thông báo cho Messenger gốc.
3. Trong MessengerLM Studio, **tắt thông báo trùng** nếu không muốn 2 app cùng báo
   (Android settings > Apps > MessengerLM > Notifications > tắt "All notifications").

> Nếu bạn chỉ muốn dùng tài khoản trên bản mod: đăng xuất Messenger gốc rồi thử lại.
> Một số máy clone nhận được push khi app gốc không còn giữ đăng ký, nhưng Hush không bảo đảm.

### Cách 2 — Bản mod KHÔNG đổi tên package (cách sửa đúng gốc)

Build lại từ APK Messenger gốc 588.1.0.66.98, **không chọn** patch
"Clone install under another package name", rồi ký bằng khóa riêng.

- Khi đó package vẫn là `com.facebook.orca`, có vá chữ ký FBNS → thông báo hoạt động như
  HushMessenger bình thường.
- Điều kiện: **phải gỡ Messenger gốc** (trùng package, khác chữ ký) trước khi cài.
- Không thể cài song song với Messenger gốc.

### Cách 3 — Kiểm tra các nút trong Studio có thể đang chặn

Một số tính năng Hush **cố ý** bỏ thông báo:

- **Quiet mode** (Notifications) — đang bật thì im lặng theo lịch.
- **Hide messages with your words** — tin chứa từ khóa sẽ **không tạo thông báo nào**.
- **Notify for restricted chats** — chat bị restrict sẽ im lặng nếu tắt.
- Chat bị **mute** trong Messenger.
- Kênh **"Chats"** trong Android settings bị tắt hoặc để mức thấp.
- Điện thoại đang ở chế độ **Không làm phiền (DND)**.

### Checklist Android (nếu vẫn muốn thử bản clone)

1. Settings > Apps > MessengerLM > Notifications: bật hết, kênh "Chats" bật, pop-up bật.
2. Pin: Không hạn chế (đã làm).
3. Autostart: bật (đã làm).
4. Khóa app trong Recents (MIUI/HyperOS hay kill app nền).
5. Tắt tối ưu pin của MIUI cho app.
6. Kiểm tra DND và chế độ im lặng.

## Script kiểm tra / sửa nhanh

Chạy trên máy tính có ADB, hoặc dùng Wireless debugging trên điện thoại:

```bash
# Kiểm tra toàn bộ trạng thái thông báo
bash FIXES/NOTIFICATIONS/check_thong_bao.sh

# Cấp quyền + whitelist pin + mở màn hình cài đặt thông báo
bash FIXES/NOTIFICATIONS/fix_thong_bao.sh
```

Script chỉ đọc/ghi các thiết lập thông báo của package `com.messenger.lovemeizu`,
không sửa APK và không đụng dữ liệu chat.

## Kết luận

- Muốn **chắc chắn có thông báo**: dùng Messenger gốc, hoặc cài bản mod **không đổi tên package**.
- Bản clone hiện tại **không thể** được vá bằng code để nhận push từ Meta.
- Đừng cài các "notification fix" lạ: chúng không thay đổi được phía server Meta.
