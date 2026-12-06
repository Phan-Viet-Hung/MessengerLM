# Bản build KHÔNG đổi tên package — thông báo hoạt động

Đây là bản MessengerLM mod giữ nguyên package gốc **`com.facebook.orca`**, thay vì
package clone `com.messenger.lovemeizu`. Nhờ vậy Meta vẫn coi app là Messenger và đẩy
thông báo (FBNS/FCM) tới, đúng cách HushMessenger vẫn hoạt động.

## Tải bản build

Tệp APK nằm trong **GitHub Releases** của repo này (không nằm trong git history):

- Release: <https://github.com/Phan-Viet-Hung/MessengerLM/releases/tag/v1.0.0-noclone>
- Tệp: `MessengerLM-1.0.0-noclone-arm64-v8a.apk`
- Kích thước: 106.933.766 bytes (102 MiB)
- SHA-256: `95fd2aab873184c2a667d0b2c720b16ff222ac792e3e6e73d82f2b99f72e4d6e`

## Vì sao bản này có thông báo

| Yếu tố | Bản clone cũ | Bản này |
|---|---|---|
| Package | `com.messenger.lovemeizu` | `com.facebook.orca` (gốc) |
| Push category | `com.messenger.lovemeizu` | `com.facebook.orca` (gốc) |
| Provider authorities | `.lovemeizu.` | `.facebook.orca.` (gốc) |
| Permissions khai báo | `.lovemeizu.` | `.facebook.orca.` (gốc) |
| Vá chữ ký FBNS | Có | Có (giữ nguyên) |
| Meta có gửi push? | **Không** (package lạ) | **Có** (đúng app identity) |

Phần vá chữ ký FBNS (`MessengerSignature.fbnsSigners`) trong APK trả về chứng chỉ
**Facebook Corporation** cho chính package đang chạy, nên việc ký lại bằng khóa riêng
không chặn FBNS. Đây chính là cơ chế HushMessenger dùng cho bản mod không clone.

## Đã thay đổi những gì

Chỉ đảo ngược đúng phần đổi tên của bản clone, không sửa code tính năng:

- `AndroidManifest.xml`: **43 chuỗi** chứa `com.messenger.lovemeizu` → `com.facebook.orca`
  (package, authorities, permissions, taskAffinity, push category, queries, meta-data).
- DEX: **7 chuỗi** trong 5 tệp dex:
  - `classes.dex`: 2 authority provider
  - `classes2.dex`: 1 authority provider
  - `classes10.dex`: 1 (broadcast nội bộ)
  - `classes14.dex`: 1 (intent click)
  - `classes15.dex` (`CloneCompat`): attachment authority + push-dedup authority
- Không đổi tên class nào (Hush giữ nguyên tên class DEX), nên không có rủi ro hỏng
  class definition.
- Không đụng `resources.arsc`, `assets`, native libs (không chứa tên clone).
- Ký lại bằng khóa mới **MessengerLM Non-Clone** (SHA-256
  `48:DD:FB:0D:8E:99:BA:F7:A7:13:86:24:35:A6:96:49:C2:3B:57:B7:11:1F:75:01:31:98:B1:50:4E:54:68:E1`).

## Cài đặt

### Điều kiện bắt buộc

1. **Gỡ Messenger gốc** (`com.facebook.orca`) — vì bản này dùng đúng package đó nhưng
   khác chữ ký, Android không cho cài chồng.
   - Gỡ trong Settings > Apps > Messenger > Uninstall.
   - Nếu máy báo còn bản ở **Secure Folder / work profile / user khác**, phải gỡ cả ở đó
     (Hush có nhắc lỗi `signatures do not match` do trường hợp này).
2. Nếu từng gỡ Messenger mà chọn **giữ dữ liệu**, có thể gặp
   `INSTALL_FAILED_VERSION_DOWNGRADE` / lỗi chữ ký. Khi đó gỡ hẳn (xóa dữ liệu) rồi cài lại.
3. Tắt tạm **Play Protect** khi cài (Settings > Google > Play Protect > Scan apps), vì APK
   ký lại không phải bản từ Play.

### Các bước

1. Tải `MessengerLM-1.0.0-noclone-arm64-v8a.apk` từ Releases.
2. Cài đặt (cho phép "Install unknown apps" cho trình duyệt/file manager).
3. Mở app, đăng nhập tài khoản.
4. Cấp quyền thông báo, tắt tối ưu pin cho `com.facebook.orca`.
5. Gửi thử tin nhắn từ máy khác để kiểm tra push.

### Sau khi cài

- App sẽ **thay thế** Messenger gốc; dữ liệu chat cũ trên máy (nếu chưa backup) sẽ mất,
  nhưng tin nhắn vẫn nằm trên server khi đăng nhập lại.
- Vì `versionCode` của bản mod (347617610) **cao hơn** bản Play (347617585), sau này
  muốn cập nhật từ Play phải gỡ bản mod trước.
- Cập nhật bản mod về sau: cài chồng được nếu dùng **cùng khóa ký**. Khóa được lưu trong
  repo tại `FIXES/NOTIFICATIONS/SIGNING/` (repo private).

## Kiểm tra nhanh sau khi cài

```bash
adb shell dumpsys package com.facebook.orca | grep -E 'versionName|versionCode'
adb shell cmd appops get com.facebook.orca POST_NOTIFICATION
adb shell dumpsys deviceidle whitelist | grep com.facebook.orca
```

Hoặc dùng `check_thong_bao.sh com.facebook.orca` trong thư mục này.

Nếu vẫn không có thông báo dù đã là bản không clone:

- Kiểm tra **Quiet mode**, **Hide messages with your words**, chat mute, restricted chats.
- Kiểm tra kênh **"Chats"** trong Android settings của app.
- Đảm bảo không còn app nào khác đang giữ đăng ký push cho cùng tài khoản (đăng xuất
  Messenger trên máy/thiết bị khác nếu cần).
- Một số ROM (MIUI/HyperOS) vẫn kill app nền: bật Autostart + khóa app trong Recents.

## Cách build lại (minh bạch)

Script: `FIXES/NOTIFICATIONS/SIGNING/build_noclone.py` (kèm trong repo).

```bash
# 1. Từ APK mod gốc (bản clone), đảo tên package trong manifest + dex
SRC_APK=messengerlmv100modmenu.apk \
DST_APK=messengerlm-noclone-unsigned.apk \
python3 build_noclone.py

# 2. Căn chỉnh + ký
zipalign -p -f 4 messengerlm-noclone-unsigned.apk messengerlm-noclone-aligned.apk
apksigner sign --ks messengerlm-noclone.jks --ks-pass pass:messengerlm \
  --key-pass pass:messengerlm --ks-key-alias messengerlm \
  --v1-signing-enabled false --v2-signing-enabled true --v3-signing-enabled true \
  --out messengerlm-noclone.apk messengerlm-noclone-aligned.apk
```

## Giới hạn / rủi ro

- Đây vẫn là **app ký lại**, không phải bản chính thức: có thể bị Play Protect cảnh báo,
  và các tính năng cần chứng thực chữ ký Meta (nếu có) phụ thuộc vào patch của Hush.
- Không thể cài song song với Messenger gốc.
- Không thể cài cùng lúc bản clone `com.messenger.lovemeizu` và bản này nếu muốn tránh
  nhầm lẫn — về kỹ thuật thì được, nhưng chỉ một app nên giữ đăng ký push.
