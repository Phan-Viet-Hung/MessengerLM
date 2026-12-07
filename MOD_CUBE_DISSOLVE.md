# MessengerLM 1.0.0 — Cube dissolve (trên nền `v1.0.0-vault`)

Bản này dựng lại từ đúng release **`v1.0.0-vault` (Chat vault + Panic hide)**, không lấy các thay
đổi của `v1.0.1` → `v1.0.4`. Chỉ thêm hiệu ứng **Cube dissolve**.

## Cài đặt

`MessengerLM-1.0.0-vault-cube-arm64-v8a.apk`

- `package=com.facebook.orca`, `versionCode=347617610`, `versionName=1.0.0`
- Cùng chữ ký với bản vault đang cài → cài đè được, giữ nguyên đăng nhập và thông báo.
- SHA-256: `1df3cecd207fbf04c2c10121ee4cf8486c28ef5ab2c546ea7e1296a6340c417e`

## Bật / chỉnh hiệu ứng

`MessengerLM Studio` → tab **Tính năng** → **Nhóm tính năng** → thẻ mới **Cube dissolve**.

Bên trong có:

| Mục | Mặc định | Ý nghĩa |
|---|---|---|
| Bật Cube dissolve | Bật | Tắt là quay lại chuyển cảnh mặc định |
| Khi mở chat | Bật | Danh sách chat vỡ khối để lộ đoạn chat |
| Khi thoát chat | Bật | Đoạn chat vỡ khối để lộ danh sách chat |
| Thời gian | 380 ms | 150–700 ms |
| Kích thước khối | 26 dp | 12–48 dp |
| Độ tản | 55% | 0–100% |
| Xem thử hiệu ứng | — | Chạy thử ngay trên màn hình Studio |
| Khôi phục mặc định | — | Đưa các giá trị về mặc định |

Mọi thay đổi có hiệu lực ngay, không cần khởi động lại Messenger.

## Cách hoạt động

- Chụp màn hình cũ (danh sách chat hoặc đoạn chat) ngay khi chuyển màn hình.
- Băm ảnh thành lưới khoảng 500 khối vuông.
- Mỗi khối bay ra theo hướng riêng, nhỏ dần và mờ dần, để lộ màn hình mới đã vẽ sẵn bên dưới.
- Ảnh chụp được giải phóng khi hiệu ứng kết thúc.

Không sửa Activity của Messenger; chỉ thêm 2 hook trong `SettingsActivity` của Studio (thẻ tính
năng + nút Back) và đăng ký lifecycle callback từ `ChatVault.init`.

Bản dựng dùng đúng `ChatVault` của `v1.0.0-vault` (commit `553d8721`), chỉ thêm dòng
`CubeDissolve.install(application);`; không kèm error log hay các thay đổi của release sau.

## Giới hạn cần biết

- Đây là hiệu ứng **ảnh chụp**, không phải morph 3D thật: nền danh sách đứng yên, khối là các lát
  ảnh 2D.
- Máy chậm có thể thấy **nháy trắng** nếu đoạn chat lâu vẽ xong sau khi khối đã tan. Giảm thời gian
  hoặc tắt một chiều nếu bị.
- Hiệu ứng chỉ chạy khi đi **MainActivity ↔ màn hình chat**. Mở chat từ thông báo hoặc từ màn hình
  khác thì không có hiệu ứng.
- Ảnh chụp lấy trên main thread lúc `onPause`: thêm vài ms mỗi lần chuyển và ~3 MB bộ nhớ tạm.
- Nếu hiệu ứng lỗi 3 lần, nó tự tắt (`cube_enabled=false`) và ghi log `MessengerLM`.

## Đã kiểm tra

- `javac` + `d8 --min-api 28`
- `DexTool asm` classes17, `check_dex` OK (`classes=136 methods=1819 fields=686`)
- `apksigner verify` → `Verifies`, v3, `CN=MessengerLM Non-Clone`
- `aapt2` → `com.facebook.orca`, `versionCode=347617610`
- `unzip -t` OK
- APK gốc `v1.0.0-vault` không bị sửa (SHA-256 `33ae618d…4cfc`)
- Chưa test trên máy (xung đột chữ ký với `com.facebook.orca` chính thức)

## Tệp nguồn

- `FIXES/CUBE_DISSOLVE/src/app/hushmessenger/extension/CubeDissolve.java`
- `FIXES/CUBE_DISSOLVE/src/app/hushmessenger/extension/CubeDissolveStudio.java`
- `FIXES/CUBE_DISSOLVE/patches/apply_patches.py`
- `FIXES/CUBE_DISSOLVE/patches/build.sh`
- `FIXES/CUBE_DISSOLVE/README.md`
