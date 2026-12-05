# Báo cáo dịch ngược — MessengerLM / HushMessenger Mod Menu

## 1. Tóm tắt

| Mục | Giá trị |
|---|---|
| Tên APK | `messengerlmv100modmenu.apk` |
| Ứng dụng gốc | Facebook Messenger (bản Messenger Lite/Android, build code `347617610` — tương ứng Messenger `588.1.0.66.98`) |
| Package sau khi sửa | `com.messenger.lovemeizu` |
| Label | `MessengerLM` |
| versionName hiển thị | `1.0.0` |
| versionCode | `347617610` |
| minSdk / targetSdk | 28 / 37 |
| Kiến trúc native | `arm64-v8a` (14 file `.so`) |
| Số DEX | 17 (`classes.dex` … `classes17.dex`) |
| Mod menu | HushMessenger `v0.31.0` + phần giao diện “MessengerLM Studio” của LoveMeizu |
| Tác giả bản mod | LoveMeizu (`@meizulovers`) |
| Giấy phép mod menu | GPL-3.0 (HushMessenger), Apache-2.0 cho phần Liquid Glass |

APK này **không phải** một app viết lại từ đầu. Nó là Messenger gốc đã được vá bytecode bằng bộ patch **HushMessenger v0.31.0**, sau đó được đổi package, đổi tên thành **MessengerLM**, thêm giao diện **Studio** và ký lại.

Thông tin này khớp với file `META-INF/MessengerLM/NOTICE.txt` nằm trong chính APK:

> MessengerLM Studio v1.0.0 by LoveMeizu · @meizulovers  
> This is a modified build of HushMessenger v0.31.0 (5e096782…).

---

## 2. Cấu trúc thư mục kết quả

```
MessengerLM_Reverse/
├── APP_DECOMPILED/                 # Toàn bộ Java source giải mã từ 17 DEX
├── APK_RESOURCES/                  # AndroidManifest, res/, assets/, lib/ đã decode
└── MODMENU_HushMessenger/          # PHẦN MOD MENU TÁCH RIÊNG
    ├── MODMENU_decompiled_from_APK.zip    # 1 file zip: code mod menu lấy từ APK
    ├── HushMessenger_v0.31.0_upstream_source.zip  # 1 file zip: source gốc sạch
    ├── decompiled_apk/app/hushmessenger/  # 188 class Java giải mã từ APK
    ├── upstream_v0.31.0/                  # Source gốc HushMessenger v0.31.0
    ├── resources/                         # res + strings + icon liên quan mod
    ├── licenses/                          # NOTICE / GPL / Apache lấy từ APK
    ├── AndroidManifest_modmenu_snippet.xml
    ├── MODMENU_controls.csv               # 117 công tắc (key, tên, mô tả, nhóm)
    ├── MODMENU_feature_catalog.md         # Danh mục theo nhóm
    └── HOOK_POINTS_FROM_APK.txt           # Các class Messenger bị vá (hook)
```

> **“Để mod menu 1 file riêng”**: phần mod menu nằm trong **một file zip riêng** là `MODMENU_decompiled_from_APK.zip` (code đúng như trong APK) và `HushMessenger_v0.31.0_upstream_source.zip` (source gốc để đọc/build). Không thể gộp 188 class thành một file `.java` duy nhất vì chúng phụ thuộc lẫn nhau và phụ thuộc code Messenger; zip là cách đóng gói “một file” hợp lý.

---

## 3. Mod menu nằm ở đâu trong APK?

Toàn bộ code mod menu có package:

```
app.hushmessenger.extension
```

- **188 file class** (tính cả class lồng nhau) trong `classes15.dex` và `classes17.dex`.
- `classes16.dex` chỉ có 1 class `X.C1zg` (phần đệm/obfuscate, không phải UI mod menu).
- Các class `X.*` khác **không phải** mod menu: đó là code Messenger gốc đã bị vá, bên trong có lời gọi đến `app.hushmessenger.extension.*`.

Các thành phần chính:

| Nhóm | Class tiêu biểu | Vai trò |
|---|---|---|
| Khởi động | `SettingsProvider`, `HostScreens` | ContentProvider chạy sớm lúc app start; nạp cấu hình, đăng ký shortcut/hook |
| Cấu hình | `Settings`, `BundleKey`, `BuildConfig`, `OwnVersion` | Đọc/ghi `SharedPreferences` tên `hushmessenger`; kiểm tra feature có trong manifest |
| Giao diện | `SettingsActivity`, `SettingsUi`, `SettingsText*`, `SettingsIcons`, `SettingsLogo` | “MessengerLM Studio”: màn hình cài đặt, tìm kiếm, tab, theme |
| Giao diện Studio | `StudioTabs`, `StudioAppearance`, `StudioControls`, `StudioGlass`, `DockLens`, `LiquidGlassTabsView`, `TabSwipe` | Hiệu ứng kính lỏng/thanh tab riêng của LoveMeizu (không có trong upstream) |
| Theme | `MaterialYouTheme`, `TonePalette`, `ThemeColors`, `ThemeDocument` | Material You, bảng màu, dark/light |
| Tính năng | `AutoReply`, `ChatHiding`, `CallRecording`, `CallCaptions`, `MessageLog`, `HiddenWords`, `QuietMode`, `SpecialContacts`, … | Logic từng tính năng |
| An toàn | `CrashGuard`, `LastCrash`, `ProblemReport` | Safe mode, báo lỗi, tránh crash lặp |
| Tiện ích | `CameraProvider`, `CameraActivity`, `GalleryActivity`, `LocalSearchActivity`, `RestartActivity`, `TextStyleActivity` | Activity/Provider riêng do mod thêm vào manifest |

---

## 4. Cách mod menu hoạt động

### 4.1. Điểm khởi động

Manifest được thêm:

```xml
<provider
    android:name="app.hushmessenger.extension.SettingsProvider"
    android:authorities="com.messenger.lovemeizu.hush.settings"
    android:exported="false" />
```

`SettingsProvider.onCreate()` chạy trước `Application.onCreate()` của Messenger. Nó gọi:

```java
Settings.initialize(getContext());
HostScreens.start(getContext());
SettingsActivity.syncDrawerIcon(getContext());
```

Sau đó code Messenger đã vá sẽ gọi `HostScreens.applicationCreated(application)` và các hook khác.

### 4.2. Bật/tắt tính năng

Mỗi công tắc là một khóa trong `SharedPreferences("hushmessenger")`. Hàm trung tâm:

```java
public static boolean enabled(String key)
```

Nó trả về `true` chỉ khi:
1. key nằm trong danh sách feature đã cài (đọc từ meta-data `hush.feature.*` trong manifest),
2. người dùng đã bật trong Studio,
3. mod không bị `paused`,
4. `CrashGuard` không bật safe mode.

Vì vậy mọi tính năng đều **mặc định tắt**; APK chạy giống Messenger gốc cho đến khi người dùng bật.

### 4.3. Hook vào Messenger

Mod menu không dùng Xposed. Nó được **vá trực tiếp bytecode** bằng Morphe/ReVanced-style patches:

- Bộ patch gốc nằm ở `upstream_v0.31.0/patches/src/main/kotlin/` (118 file Kotlin).
- Patch chèn lời gọi `Settings.*`, `MaterialYouTheme.*`, `HostScreens.*` vào các class Messenger.
- Trong APK đã giải mã, các class `X.*` có `import app.hushmessenger.extension...` chính là **các điểm hook**. Danh sách đầy đủ nằm trong `HOOK_POINTS_FROM_APK.txt`.

Ví dụ:

```java
// Trong một class Messenger đã bị vá
if (Settings.enabled("typing")) {
    // chặn gửi trạng thái "đang nhập"
}
```

hoặc:

```java
// Chặn mở link trong app, mở trình duyệt ngoài
Settings.openExternalBrowser(...)
```

### 4.4. Manifest

Mod thêm **119 meta-data** dạng:

```xml
<meta-data android:name="hush.feature.typing" android:value="true" />
```

Đây là danh sách feature được biên dịch vào APK. Nếu một feature không có meta-data, công tắc tương ứng sẽ không hoạt động dù UI vẫn hiện.

Ngoài ra còn thêm:
- `SettingsActivity` (Studio)
- `RestartActivity`
- `CameraActivity` + `CameraProvider`
- `GalleryActivity`
- `InstantPickActivity`
- `LocalSearchActivity` (process `:hushsearch`)
- `TextStyleActivity` + alias `BoldText`, `ItalicText`
- string resources `hush_settings_label`, `hush_restart_label`, `hush_text_bold`, `hush_text_italic`
- anim `hush_chat_*`, drawable `hush_settings_icon`

---

## 5. Danh mục tính năng

APK có **117 công tắc** trong giao diện, chia **13 nhóm**:

| Nhóm | Số công tắc |
|---|---:|
| Trong cuộc trò chuyện (`conversations`) | 15 |
| Hộp thư / danh sách chat (`inbox`) | 14 |
| Ảnh / video / media (`photos_videos`) | 14 |
| Quyền riêng tư (`privacy`) | 14 |
| Thanh tab dưới (`tab_bar`) | 12 |
| Giao diện / theme (`theme`) | 10 |
| Menu chat (`chat_menu`) | 8 |
| Điều hướng (`navigation`) | 7 |
| Theo dõi (`tracking`) | 7 |
| Cuộc gọi (`calls`) | 5 |
| Sticker / emoji (`stickers`) | 4 |
| Thông báo (`notifications`) | 4 |
| Liên kết / bong bóng (`links_bubbles`) | 3 |

Cộng thêm 2 feature không phải công tắc: `logo_long_press`, `menu_row` (cách mở Studio), tổng cộng **119 feature** trong manifest.

Danh sách đầy đủ: xem `MODMENU_controls.csv` hoặc `MODMENU_feature_catalog.md`.

Một số tính năng đáng chú ý:

- Ẩn quảng cáo/promotion, Meta AI, story, suggested people.
- Ẩn “đã xem”, ẩn “đang nhập”, xem story ẩn danh.
- Giữ tin nhắn đã thu hồi (`keep_unsent`), nhật ký tin nhắn (`message_log`).
- Tải ảnh/video gốc, lưu voice, lưu story, chặn screenshot.
- Ghi âm cuộc gọi, phụ đề trực tiếp, tự động trả lời.
- Giao diện: Material You, font riêng, blur menu, thanh tab nổi, icon tab tự chọn.
- Gọi điện: xác nhận trước khi gọi, ẩn nút gọi, chế độ im lặng.

---

## 6. Quan hệ với source gốc HushMessenger

Trong APK có file NOTICE xác nhận:

```
HushMessenger v0.31.0
commit 5e0967822257c71e608cb333a53afe47109dab30
```

`upstream_v0.31.0/` chính là source tương ứng (clone từ GitHub `SysAdminDoc/HushMessenger`, tag `v0.31.0`). Cấu trúc:

```
upstream_v0.31.0/
├── extensions/messenger/       # Code Java của mod menu (UI + runtime)
├── patches/src/main/kotlin/    # Định nghĩa bytecode patch cho Messenger
├── assets/ concepts/ scripts/
├── build.gradle.kts
└── README.md
```

Bản APK này **khác upstream** ở:
- đổi tên/thương hiệu thành MessengerLM,
- thêm giao diện Studio và Liquid Glass (các class `Studio*`, `Dock*`, `LiquidGlassCore`, `LiquidGlassTabsView`, `ScrollLabelPolicy`),
- đổi package `com.messenger.lovemeizu`,
- thêm bản dịch/chuỗi tiếng Việt và các thay đổi nhỏ trong manifest.

So sánh tên class top-level: APK có **161 class**, upstream có **141 class**. 20 class chỉ có trong APK gồm:
- 11 class giao diện riêng của LoveMeizu: `DockLens`, `DockUnderlay`, `LiquidGlassCore`, `LiquidGlassTabsView`, `ScrollLabelPolicy`, `StudioAppearance`, `StudioControls`, `StudioGlass`, `StudioSummaries`, `StudioTabIcons`, `StudioTabs`;
- 8 class sinh tự động khi build: `BuildConfig`, `BundleKey`, `LicenseNotice`, `SettingsTextEs`, `SettingsTextTh`, `SettingsTextTr`, `SettingsTextVi`, `SettingsTextZhTw`;
- `SettingsLauncher` (Activity mở Studio từ launcher).

Muốn **đọc code dễ nhất**: dùng `upstream_v0.31.0`.
Muốn **đối chiếu đúng bản APK**: dùng `decompiled_apk/`.
Muốn **build lại mod menu**: dùng project upstream + Morphe Manager.

---

## 7. Ghi chú kỹ thuật khi đọc source

- Source Java trong `APP_DECOMPILED/` do **jadx** sinh ra, không phải source gốc. Tên biến, generic, `switch`, try/catch có thể sai/khác bản gốc.
- Code Messenger bị obfuscate thành `X.*`; đừng nhầm các class này với mod menu.
- `classes15.dex` chứa phần lớn runtime + hook; `classes17.dex` chứa UI Studio; `classes16.dex` gần như rỗng.
- APK đã được **ký lại** (`META-INF/STUDIO_P.RSA`), nên không thể cài đè lên bản Messenger gốc nếu khác chữ ký; phải gỡ bản cũ trước.
- Đây là bản mod của bên thứ ba, không phải app chính thức của Meta. Không dùng tài khoản quan trọng nếu không tin tưởng.

---

## 8. Giấy phép

Mod menu HushMessenger là phần mềm **GPL-3.0**. APK kèm các file:
- `licenses/HushMessenger-GPL-3.0.txt`
- `licenses/HushMessenger-NOTICE.txt`
- `licenses/AndroidLiquidGlass-Apache-2.0.txt`
- `licenses/NOTICE.txt`

Khi chia sẻ lại code/bản build, phải giữ các notice này theo GPL-3.0 và Apache-2.0.

---

*Báo cáo được tạo bằng cách giải mã trực tiếp APK được cung cấp; không chỉnh sửa file APK gốc.*
