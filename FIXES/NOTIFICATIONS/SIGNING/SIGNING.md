# Khóa ký bản không clone

Bản `MessengerLM-1.0.0-noclone-arm64-v8a.apk` được ký bằng khóa này:

| Mục | Giá trị |
|---|---|
| Keystore | `messengerlm-noclone.jks` (PKCS12) |
| Alias | `messengerlm` |
| Store password | `messengerlm` |
| Key password | `messengerlm` |
| Chứng chỉ SHA-256 | `48:DD:FB:0D:8E:99:BA:F7:A7:13:86:24:35:A6:96:49:C2:3B:57:B7:11:1F:75:01:31:98:B1:50:4E:54:68:E1` |
| Chứng chỉ SHA-1 | `2E:EE:16:AD:FC:52:AB:85:FD:C0:FE:0F:88:C6:E1:5D:30:6D:7E:77` |

Repo này là **private**, nên khóa được lưu kèm để các bản cập nhật sau cài chồng được
(Android yêu cầu cùng chữ ký khi update). Đây là khóa dùng một lần cho bản mod, không
dùng cho việc gì khác.

> Nếu làm mất khóa: người dùng phải gỡ app rồi cài lại (mất dữ liệu cục bộ), không thể
> update chồng.

## Ký lại

```bash
zipalign -p -f 4 messengerlm-noclone-unsigned.apk messengerlm-noclone-aligned.apk
apksigner sign \
  --ks messengerlm-noclone.jks --ks-pass pass:messengerlm \
  --key-pass pass:messengerlm --ks-key-alias messengerlm \
  --v1-signing-enabled false --v2-signing-enabled true --v3-signing-enabled true \
  --out messengerlm-noclone.apk messengerlm-noclone-aligned.apk
apksigner verify --verbose --print-certs messengerlm-noclone.apk
```

Android 9+ (minSdk 28) dùng chữ ký v3; APK không có v1/v2 là bình thường và vẫn cài được.

## Build APK từ bản clone

`build_noclone.py` đảo tên package trong `AndroidManifest.xml` và toàn bộ DEX:

```bash
SRC_APK=messengerlmv100modmenu.apk \
DST_APK=messengerlm-noclone-unsigned.apk \
python3 build_noclone.py
```

Script chỉ thay chuỗi `com.messenger.lovemeizu` → `com.facebook.orca` và không sửa code
tính năng.

**Quan trọng — thứ tự `string_ids`:** DEX bắt buộc bảng `string_ids` sắp xếp tăng dần.
Thay chuỗi dài bằng chuỗi ngắn ngay tại chỗ sẽ làm sai thứ tự và có thể khiến ART từ chối
cả file. Vì vậy mọi dex có chuỗi `lovemeizu` phải được **build lại** bằng baksmali/smali
(`rebuild_dex.sh` + `DexTool.java`), rồi truyền thư mục `newdex/` qua `NEWDEX_DIR`:

```bash
javac -cp /path/to/apktool.jar DexTool.java
SRC_ALL_DEX=/path/to/extracted/classes bash rebuild_dex.sh
SRC_APK=messengerlmv100modmenu.apk DST_APK=out-unsigned.apk \
  NEWDEX_DIR="$PWD/newdex" python3 build_noclone.py
python3 verify_dex.py "$SRC_ALL_DEX" newdex   # checksum + sorted + class parity
```

`verify_dex.py` là chốt chặn: mọi dex phải qua kiểm tra checksum, `string_ids` đã sắp xếp,
không còn chuỗi `lovemeizu` nào, và số class/method khớp bản gốc.
