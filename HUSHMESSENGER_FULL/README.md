# HushMessenger — Bộ code đầy đủ

Thư mục này gom **toàn bộ code HushMessenger** liên quan đến APK `messengerlmv100modmenu.apk`
(MessengerLM, package `com.messenger.lovemeizu`).

## Cấu trúc

```
HUSHMESSENGER_FULL/
├── decompiled_apk/                  # Code dịch ngược TRỰC TIẾP từ APK mod
│   └── app/hushmessenger/extension/ # 188 file Java (171 Hush + 17 Studio/Settings)
├── base_class_hook/                 # Lớp stock bị thay/hook
│   └── X/C1zg.java                  # Từ classes16.dex — hook FloatingTabBarView
└── upstream_source_v0.31.0/         # Source gốc HushMessenger v0.31.0 (721 file)
    ├── patches/src/main/kotlin/     # Toàn bộ Morphe patch (Kotlin)
    ├── extensions/messenger/        # Extension runtime (Java)
    ├── assets/, concepts/, scripts/, gradle/
    └── LICENSE, NOTICE, README.md, CHANGELOG.md
```

## Nguồn gốc

| Phần | Nguồn |
|---|---|
| `decompiled_apk/` | jadx giải `classes15.dex` + `classes17.dex` của APK mod |
| `base_class_hook/` | jadx giải `classes16.dex` |
| `upstream_source_v0.31.0/` | https://github.com/SysAdminDoc/HushMessenger, tag `v0.31.0` |

APK ghi rõ trong `META-INF/MessengerLM/NOTICE.txt` rằng đây là bản build sửa đổi của
**HushMessenger v0.31.0** (commit `5e0967822257c71e608cb333a53afe47109dab30`).

## Phân biệt phần nào là mod thêm của MessengerLM

So với upstream v0.31.0, các file **chỉ có trong APK** (không có trong source gốc) là:

**UI "Studio" / Liquid Glass:**
`DockLens.java`, `DockUnderlay.java`, `LiquidGlassCore.java`, `LiquidGlassTabsView.java`,
`ScrollLabelPolicy.java`, `StudioAppearance.java`, `StudioControls.java`, `StudioGlass.java`,
`StudioSummaries.java`, `StudioTabIcons.java`, `StudioTabs.java`, `TabSwipe.java`

**Hạ tầng / i18n:**
`SettingsLauncher.java`, `BuildConfig.java`, `BundleKey.java`, `LicenseNotice.java`,
`SettingsTextVi.java`, `SettingsTextZhTw.java`, `SettingsTextEs.java`, `SettingsTextTh.java`,
`SettingsTextTr.java`

**Lớp stock bị thay:**
`base_class_hook/X/C1zg.java`

Tất cả file còn lại trong `decompiled_apk/` là code HushMessenger v0.31.0 (đã rebrand
log tag thành `MessengerLM`).

## Lưu ý

- Đây là **output dịch ngược** (jadx), không phải source biên dịch lại được ngay.
  Nhiều chỗ còn `UnsupportedOperationException("Method not decompiled")`, synthetic lambda,
  và tên obfuscate `X.*`.
- `upstream_source_v0.31.0/` mới là source thật, build được (Gradle + JDK 21).
- Giấy phép: HushMessenger GPL-3.0, Liquid Glass Apache-2.0. Không cấp lại giấy phép mới.
- App gốc Messenger là bản quyền của Meta; repo này chỉ phục vụ mục đích nghiên cứu/dịch ngược.
