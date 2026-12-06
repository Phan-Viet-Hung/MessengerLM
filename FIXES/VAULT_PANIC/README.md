# Chat vault + Panic hide (MessengerLM 1.0.0)

Hai tính năng được thêm trực tiếp vào bản `MessengerLM-1.0.0-noclone-arm64-v8a.apk`
(`com.facebook.orca`, versionCode `347617610`), không đổi tên package, không thêm
quyền, không thêm Activity vào manifest.

| Mục | Giá trị |
|---|---|
| APK | `MessengerLM-1.0.0-vault-panic-arm64-v8a.apk` |
| Kích thước | 106.810.945 byte |
| SHA-256 | `33ae618d65d01b860d538f9d4efff4a5db4b52fb45bb95d536984460a9874cfc` |
| Chữ ký | v3, `CN=MessengerLM Non-Clone` (cùng khóa với bản trước, cài chồng được) |
| Yêu cầu | Android 9 (API 28) trở lên, arm64-v8a |

Thay đổi so với bản trước: thêm `classes18.dex` (17 class `ChatVault`), sửa 5 điểm
hook trong `classes.dex`, `classes9.dex`, `classes10.dex`, `classes14.dex`.
`classes15.dex` (các class HushMessenger gốc) **không bị sửa**.

---

## 1. Kho chat (Chat vault)

### Cách dùng

1. Nhấn giữ một chat trong danh sách chat.
2. Chọn **Move to vault**. Chat biến mất khỏi danh sách ngay.
3. Muốn mở kho: nhấn giữ một chat bất kỳ → **Chat vault...**.
4. Bấm **Unlock with PIN or fingerprint**, xác thực bằng vân tay / PIN / mật khẩu /
   hình vẽ của điện thoại.
5. Trong 2 phút sau khi mở khóa, các chat trong kho hiện lại trong danh sách và
   tìm kiếm. Bấm **Lock now** để khóa ngay, hoặc chọn **Remove** để bỏ chat khỏi kho.

### Khi kho đang khóa

- Chat trong kho bị ẩn khỏi **danh sách chat** và **kết quả tìm kiếm**.
- **Không có thông báo** cho các chat đó, kể cả khi kho đang mở khóa (thông báo bị
  bỏ hẳn, không phải chỉ che nội dung). Tin nhắn vẫn vào chat bình thường; mở chat
  để đọc.
- Kho tự khóa khi Messenger xuống nền, khi tắt màn hình, hoặc sau 2 phút.
- Cửa sổ kho và màn hình panic đều bật `FLAG_SECURE`: không chụp màn hình, không
  hiện trong app switcher.

### Lưu trữ

- Danh sách chat trong kho nằm ở `files/hush_chat_vault.bin` (thư mục dữ liệu riêng
  của app), mã hóa **AES-256-GCM**.
- Khóa mã hóa nằm trong **AndroidKeyStore**, alias `hushmessenger_chat_vault`, không
  bao giờ ghi ra file và không đồng bộ lên mạng.
- Mỗi dòng là `thread_key<TAB>tên_chat`. Tên chỉ để hiển thị trong cửa sổ kho.
- Gỡ app là mất khóa và mất danh sách kho (giống mọi dữ liệu cục bộ khác).

---

## 2. Panic hide (lật máy ẩn ngay)

### Bật / tắt

- Nhấn giữ một chat → **Panic hide: on** (bấm lại để tắt), hoặc
- Mở **Chat vault...** → nút **Panic hide: on/off**.

Mặc định **tắt** để tránh kích hoạt nhầm khi đặt máy úp xuống bàn.

### Khi bật

Khi Messenger đang mở và điện thoại được lật **úp xuống** (gia tốc kế trục Z
< −9,2 trong khoảng 350 ms):

1. Kho chat bị khóa ngay.
2. Toàn bộ thông báo của Messenger bị xóa khỏi thanh thông báo.
3. Một màn hình đen, bảo vệ chụp màn hình, phủ lên nội dung với dòng chữ
   “Nothing here”.
4. Màn hình đó tự tắt sau 30 giây hoặc khi chạm vào.

Sau đó lật máy lại, mở Messenger; các chat trong kho vẫn đang ẩn.

---

## 3. Kỹ thuật

### Class mới

`app.hushmessenger.extension.ChatVault` trong `classes18.dex`:

- quản lý kho (đọc/ghi file mã hóa, cache trong bộ nhớ),
- lọc danh sách chat và kết quả tìm kiếm,
- chặn thông báo cho chat trong kho khi đang khóa,
- thêm 3 dòng vào menu nhấn giữ chat,
- mở khóa bằng `android.hardware.biometrics.BiometricPrompt`
  (`BIOMETRIC_WEAK | DEVICE_CREDENTIAL`, có fallback cho API 28/29),
- theo dõi Activity đang mở bằng `Application.ActivityLifecycleCallbacks`,
- nghe cảm biến gia tốc và `ACTION_SCREEN_OFF`,
- dựng UI bằng Dialog (không cần Activity/manifest mới).

### Các điểm hook

| DEX | Class / method | Việc thêm vào |
|---|---|---|
| `classes.dex` | `MessengerApplication.onCreate` | `ChatVault.init(Application)` |
| `classes.dex` | `X/PEs.<init>` | lọc `SearchSections.items` |
| `classes9.dex` | `ThreadListItemSupplierImplementation` | lọc sau `ChatHiding.inboxRows` |
| `classes10.dex` | `MessagesNotificationManager.A0D` | bỏ thông báo chat trong kho khi khóa |
| `classes14.dex` | `X/KDa.CCe()` và `X/KDa.Eow(I)` | thêm dòng menu + xử lý tap |

Các hook dùng lại `ChatHiding.Route` có sẵn của HushMessenger để lấy
`ThreadKey`, tên chat, icon và hàm refresh danh sách chat, nên không phải đoán
field của Messenger.

### Vì sao dùng Dialog thay vì Activity

Thêm `<activity>` vào `AndroidManifest.xml` của APK đã build sẵn phải sửa AXML
nhị phân và có nguy cơ làm hỏng resource. Dialog dựng bằng code không cần
manifest, vẫn bật được `FLAG_SECURE`, vẫn phủ toàn màn hình và không bị giới hạn
“background activity start” của Android 10+.

---

## 4. Giới hạn đã biết

- **Chưa chạy thử trên máy thật.** Môi trường build không có adb/root và không
  cài chồng được lên bản Messenger chính thức (khác chữ ký). Đã kiểm tra tĩnh:
  DEX hợp lệ (SHA-1/Adler-32/string_ids sắp xếp/đủ class), APK zip hợp lệ,
  `apksigner verify` đạt, chữ ký trùng bản trước.
- Thông báo của chat trong kho bị **bỏ** ở mọi trạng thái khóa/mở, không phải che
  nội dung. Nếu muốn vẫn nhận thông báo “có tin mới” thì cần thêm một bước thay
  nội dung; hiện chưa làm.
- Tên chat được lưu tại thời điểm thêm vào kho; đổi tên/ảnh sau đó không tự cập nhật.
- Menu và cửa sổ kho dùng tiếng Anh; chưa thêm chuỗi dịch vào `SettingsText`.
- Các hook phụ thuộc cấu trúc của đúng bản Messenger 1.0.0 (versionCode
  `347617610`). Build khác phải chỉnh lại script patch.
- `classes9.dex` chỉ còn 15 method-id trống sau khi thêm hook; đừng thêm nhiều
  tham chiếu mới vào DEX này mà không kiểm tra lại giới hạn 65536.
- Tự khóa khi xoay màn hình (Activity pause/resume) — đây là hành vi an toàn có
  chủ ý, không phải lỗi.

---

## 5. Build lại

Xem `patches/build.sh` và `patches/apply_patches.py`. Tóm tắt:

```bash
# 1. Biên dịch class mới
javac -source 8 -target 8 -d stubsout src-stub/.../ChatHiding.java
javac -source 8 -target 8 -classpath stubsout:$ANDROID_JAR -d classesout src/.../ChatVault.java
java -cp $D8_JAR com.android.tools.r8.D8 --min-api 28 --lib $ANDROID_JAR --output dex18 classesout/**/*.class
mv dex18/classes.dex dex18/classes18.dex

# 2. Disassemble 4 DEX gốc, chạy apply_patches.py, assemble lại bằng DexTool (api 23)

# 3. Thay classes*.dex trong APK gốc, zipalign, apksigner (v3)
```

Kiểm tra tĩnh:

```bash
python3 patches/check_dex.py orig_dex out_dex
apksigner verify --verbose --print-certs MessengerLM-1.0.0-vault-arm64-v8a.apk
```

---

## 6. Tệp trong thư mục này

```
src/app/hushmessenger/extension/ChatVault.java     mã nguồn chính
src-stub/app/hushmessenger/extension/ChatHiding.java  stub chỉ để javac
patches/apply_patches.py                            chèn hook vào smali
patches/build.sh                                    quy trình build đầy đủ
patches/check_dex.py                                kiểm tra DEX sau khi build
```
