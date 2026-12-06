# MessengerLM — Thống kê đầy đủ menu mod, tính năng hay, hướng cải thiện & gợi ý thêm

> Tài liệu này được tạo từ chính APK `messengerlmv100modmenu.apk` (không sửa file gốc).
> Nguồn dữ liệu: `classes15.dex` (HushMessenger core), `classes17.dex` (MessengerLM Studio),
> `classes16.dex` (hook thanh tab), `MODMENU_controls.csv`, `MODMENU_patch_catalog_v0.31.0.csv`
> và bản decompile trong `MODMENU_HushMessenger/decompiled_apk/`.

---

## 1. Tổng quan kiến trúc menu mod

Bản mod gồm **3 lớp** chồng lên Messenger gốc `588.1.0.66.98`:

| Lớp | DEX | Vai trò |
|---|---|---|
| **HushMessenger v0.31.0** | `classes15.dex` (171 class) | Toàn bộ logic patch + màn hình cài đặt + 129 patch |
| **MessengerLM Studio** | `classes17.dex` (17 class) | Giao diện riêng của LoveMeizu: Liquid Glass, icon tab, header, theme, tiếng Việt |
| **Tab-bar hook** | `classes16.dex` (`X/C1zg`) | Chèn thanh tab tuỳ biến vào Messenger |

**Con số chính xác:**

- **129 patch** trong catalog của HushMessenger v0.31.0.
- **117 patch có công tắc** (switch) trong menu cài đặt.
- **12 patch chỉ áp lúc patch APK** (không có công tắc): 6 bật mặc định, 6 phải chọn ở Expert mode.
- **6 Quick setup** (bộ cài nhanh): Quiet, Privacy, iPhone, Defaults, và 2 nhóm phụ.
- **5 ngôn ngữ** giao diện cài đặt: Anh, Tây Ban Nha, Thái, Thổ Nhĩ Kỳ, Việt, Trung phồn thể (zh-TW).

Đường vào menu mod (ít nhất một cách phải bật):
- Nhấn giữ icon Messenger ngoài màn hình chính → **Patch controls**
- Nhấn giữ logo Messenger ở đầu tab Chats
- Mục **HushMessenger** trong tab Menu của Messenger
- Icon **HushMessenger settings** trong app drawer

---

## 2. Toàn bộ 117 công tắc, theo nhóm

### 2.1. Hộp thư / danh sách chat — 14

| Key | Tên trong menu | Tác dụng |
|---|---|---|
| `people` | Hide People You May Know | Ẩn gợi ý "Người bạn có thể biết" ở chat, tìm kiếm, story, tab People |
| `friend_requests` | Hide friend request cards | Ẩn thẻ lời mời kết bạn (không tự đồng ý/từ chối) |
| `community_inbox` | Hide joined community chats | Ẩn chat cộng đồng đã tham gia khỏi danh sách chính |
| `growth` | Hide growth prompts | Ẩn lời nhắc mời thêm người, tip "Make my notes public", thẻ share story |
| `inbox_promotions` | Hide inbox promotions | Ẩn quảng cáo/khuyến mãi trong hộp thư |
| `stories` | Hide stories and notes | Ẩn toàn bộ story và note |
| `story_create_tile` | Hide Create story | Ẩn ô "Tạo tin" (kèm story/note của bạn) |
| `instants_button` | Hide the Instants button | Ẩn nút Instants |
| `subtabs` | Hide inbox tabs | Ẩn các tab phụ trong hộp thư |
| `inbox_typing` | Typing in your chat list | Hiện "đang nhập" ngay trong danh sách chat |
| `inbox_search_bar` | Keep the search bar | Luôn giữ thanh tìm kiếm |
| `search_suggested` | Hide Suggested in search | Ẩn mục "Gợi ý" trong tìm kiếm |
| `search_reels` | Hide recent reels in search | Ẩn reel gần đây trong tìm kiếm |
| `longer_notes` | Write longer notes | Cho viết note dài hơn giới hạn gốc |

### 2.2. Menu chat (nhấn giữ) — 8

| Key | Tên trong menu | Tác dụng |
|---|---|---|
| `chat_preview` | Preview chats on long press | Xem trước nội dung chat khi nhấn giữ |
| `chat_preview_size` | Bigger chat preview | Khung xem trước lớn hơn, cuộn được tin cũ |
| `mark_read_action` | Hide Mark as read | Ẩn "Đánh dấu đã đọc" để tránh bấm nhầm |
| `pinned_chats` | Pin more chats | Ghim nhiều chat hơn mức mặc định |
| `hidden_chats` | Hide chosen chats | Ẩn những chat bạn chọn khỏi danh sách |
| `special_contacts` | Special contacts | Đánh dấu danh bạ đặc biệt |
| `chat_menu_items` | Hide chat menu items | Ẩn bớt mục trong menu chat |
| `profile_menu_items` | Hide profile menu items | Ẩn bớt mục trong menu hồ sơ |

### 2.3. Điều hướng — 7

| Key | Tên trong menu | Tác dụng |
|---|---|---|
| `facebook` | Hide Facebook shortcuts | Ẩn nút/shortcut Facebook, mục "Also from Meta" |
| `meta_ai` | Hide Meta AI | Ẩn nút nổi, toolbar, tab, menu, gợi ý AI |
| `ai_chat_block` | Block Meta AI chats | Chặn mở chat với Meta AI/bot AI |
| `moments` | Hide Chat Moments | Ẩn Chat Moments |
| `reels_badge` | Hide Reels badge | Ẩn huy hiệu Reels |
| `chat_animation` | Slide chats in and out | Hiệu ứng trượt khi mở/đóng chat |
| `story_hold` | Hold stories at the end | Giữ story ở cuối thay vì tự chuyển |

### 2.4. Thanh tab dưới — 12

| Key | Tên trong menu | Tác dụng |
|---|---|---|
| `tab_people` | Hide People tab | Ẩn tab People |
| `tab_people_show` | Show People tab | Hiện lại tab People |
| `tab_settings_show` | Show settings tab | Hiện tab Cài đặt |
| `tab_instants_show` | Show Instants tab | Hiện tab Instants |
| `tab_badges` | Hide tab badges | Ẩn chấm/huy hiệu trên tab |
| `hide_tab_labels` | Hide tab labels | Ẩn chữ dưới icon tab |
| `tab_icons` | Your own tab icons | Tự chọn icon tab từ ảnh |
| `tab_notifications` | Hide Notifications tab | Ẩn tab Thông báo |
| `tab_stories` | Hide Stories tab | Ẩn tab Stories |
| `tab_bar_scroll_away` | Hide the tab bar while scrolling | Ẩn thanh tab khi cuộn |
| `floating_tab_bar` | Floating tab bar | Thanh tab nổi kiểu Messenger thử nghiệm |
| `tab_swipe` | Swipe between tabs | Vuốt ngang để đổi tab |

### 2.5. Sticker / emoji — 4

| Key | Tên trong menu | Tác dụng |
|---|---|---|
| `ai_stickers` | Hide AI sticker tools | Ẩn Generate/AI sticker, tab AI, gợi ý AI |
| `avatar_stickers` | Hide avatar stickers | Ẩn sticker avatar |
| `emoji_drawer` | Restore old emoji drawer | Khôi phục bảng emoji kiểu cũ |
| `emoji_search` | Keep emoji search on emoji | Giữ bảng emoji nguyên trang khi gõ |

### 2.6. Trong cuộc trò chuyện — 15

| Key | Tên trong menu | Tác dụng |
|---|---|---|
| `chat_promotions` | Hide chat promotions | Ẩn quảng cáo trong chat |
| `ad_context_banner` | Hide ad banners in business chats | Ẩn banner quảng cáo trong chat doanh nghiệp |
| `suggested_replies` | Hide business reply suggestions | Ẩn gợi ý trả lời của doanh nghiệp |
| `business_suggestions` | Hide business typing suggestions | Ẩn gợi ý khi doanh nghiệp đang nhập |
| `event_prompts` | Hide event prompts | Ẩn lời nhắc sự kiện |
| `typing` | Hide typing indicator | Ẩn "đang nhập" của bạn |
| `disappearing_swipe` | Ignore swipe up for disappearing messages | Bỏ qua thao tác vuốt bật tin nhắn tạm thời |
| `message_actions` | Customize message actions | Tự sắp xếp/ẩn thao tác khi nhấn giữ tin |
| `auto_reply` | Auto reply | Tự trả lời theo từ khóa/nội dung |
| `text_style` | Bold and italic text | Thêm Đậm/Nghiêng vào menu chọn chữ |
| `local_chat_search` | Search saved messages | Tìm trong kho tin nhắn đã lưu cục bộ |
| `chat_jump` | Jump to first message or a date | Nhảy tới tin đầu tiên hoặc theo ngày |
| `pinned_bar` | Show pinned messages | Hiện tin đã ghim trên thanh đầu chat |
| `landscape` | Allow landscape | Cho Messenger xoay ngang |
| `chat_bar_plus` | Chat bar buttons in the + menu | Gộp camera/thư viện/mic vào menu + |

### 2.7. Thông báo — 4

| Key | Tên trong menu | Tác dụng |
|---|---|---|
| `quiet_mode` | Quiet mode | Chế độ im lặng (có cấu hình giờ/người gửi) |
| `restricted_notify` | Notify for restricted chats | Vẫn báo cho chat bị hạn chế |
| `open_chat_sound` | Sound in the open chat | Phát âm thanh khi đang mở chat |
| `car_messages` | Android Auto messages | Đọc/gửi tin qua Android Auto |

### 2.8. Cuộc gọi — 5

| Key | Tên trong menu | Tác dụng |
|---|---|---|
| `quiet_calls` | Quiet incoming calls | Im lặng cuộc gọi đến |
| `call_recording` | Record calls | Ghi âm cuộc gọi, lưu file trên máy |
| `call_captions` | Live captions on calls | Phụ đề trực tiếp khi gọi |
| `hide_call_buttons` | Hide call buttons | Ẩn nút gọi |
| `call_confirm` | Ask before a call | Hỏi xác nhận trước khi gọi |

### 2.9. Ảnh / video / media — 14

| Key | Tên trong menu | Tác dụng |
|---|---|---|
| `original_photo` | Send photos at original quality | Gửi ảnh chất lượng gốc, không nén |
| `original_video` | Send videos without re-encoding | Gửi video không mã hoá lại |
| `xhe_audio` | Fix videos that won't send | Sửa video lỗi "Unable to send" (xHE-AAC/Samsung) |
| `media_caption` | Put your words above the photo | Đặt chữ phía trên ảnh |
| `recent_media` | Hide the recent photo card | Ẩn thẻ ảnh gần đây |
| `save_voice` | Save voice messages you play | Lưu tin thoại bạn phát |
| `save_voice_menu` | Save button for voice messages | Thêm nút Lưu cho tin thoại |
| `share_story` | Hide Your story when sharing | Ẩn "Tin của bạn" khi chia sẻ |
| `system_camera` | Use the phone's camera app | Dùng app camera hệ thống |
| `external_gallery` | Open your gallery app | Mở app thư viện ngoài |
| `gallery_to_chat` | Put gallery picks in the chat | Ảnh chọn từ thư viện vào thẳng chat |
| `paste_photo` | Paste a photo into the chat | Dán ảnh vào chat |
| `instant_gallery` | Send Instants from your gallery | Gửi Instants từ thư viện |
| `view_once_anywhere` | Offer View once in every chat | Đề nghị "Xem một lần" ở mọi chat |

### 2.10. Liên kết / bong bóng chat — 3

| Key | Tên trong menu | Tác dụng |
|---|---|---|
| `external_browser` | Open web links externally | Mở link HTTP/HTTPS bằng trình duyệt mặc định |
| `link_player` | Play video links in the chat | Phát video link ngay trong chat |
| `bubbles` | Allow chat bubbles | Chọn Stock / Chat heads / Android bubbles |

### 2.11. Chặn theo dõi — 7

| Key | Tên trong menu | Tác dụng |
|---|---|---|
| `analytics_uploads` | Stop analytics uploads | Chặn tải số liệu sử dụng |
| `attribution_uploads` | Stop ad attribution uploads | Chặn tải attribution quảng cáo |
| `ad_events` | Stop inbox and ad link logging | Chặn log sự kiện hộp thư/link quảng cáo |
| `dwell_tracking` | Stop attention time logging | Chặn log thời gian chú ý |
| `mqtt_telemetry` | Stop live connection logging | Chặn log kết nối MQTT |
| `nearby_scans` | Stop nearby scans | Chặn quét thiết bị lân cận |
| `phone_id_sync` | Stop app list and device ID sharing | Chặn chia sẻ danh sách app/ID thiết bị |

### 2.12. Quyền riêng tư — 14

| Key | Tên trong menu | Tác dụng |
|---|---|---|
| `message_log` | Keep a message log | Lưu nhật ký tin nhắn (mã hoá AES-GCM) |
| `allow_screenshot` | Allow screenshots | Cho chụp ảnh/video được bảo vệ, bỏ thông báo chụp |
| `secure_chat` | Block screenshots in chats | Chặn chụp/ghi màn hình chat đang mở |
| `appear_offline` | Appear offline | Tỏ ra offline nhưng vẫn thấy người khác |
| `hide_read_receipts` | Hide read receipts | Ẩn đã xem |
| `mark_read_button` | Mark as read button | Thêm nút "Đánh dấu đã đọc" |
| `read_chats_locally` | Mark chats read on this phone | Đánh dấu đã đọc chỉ trên máy này |
| `keep_unsent` | Keep unsent messages | Giữ tin đã bị thu hồi |
| `hidden_words` | Hide messages with your words | Ẩn tin chứa từ khoá bạn đặt |
| `anonymous_stories` | View stories anonymously | Xem story không hiện trong danh sách người xem |
| `save_stories` | Save any story | Lưu story bất kỳ |
| `blocked_list_pictures` | Hide pictures on the Blocked list | Ẩn ảnh trong danh sách chặn |
| `passkey_login` | Skip passkey sign-in | Bỏ qua bước passkey khi đăng nhập |
| `recovery_code_row` | Show the 40-character code option | Hiện tuỳ chọn mã khôi phục 40 ký tự |

### 2.13. Giao diện / theme — 10

| Key | Tên trong menu | Tác dụng |
|---|---|---|
| `material_you` | Material You theme | Lấy màu theo hình nền (Android 12+) |
| `avatar_shape` | Square profile pictures | Ảnh đại diện vuông |
| `thin_story_rings` | Thin story rings | Vòng story mỏng hơn |
| `home_header` | Your own home header | Ảnh/chữ header trang chủ riêng |
| `custom_font` | Use your own font | Dùng file font riêng |
| `use_system_emoji` | Use system emoji | Dùng emoji hệ thống thay emoji Messenger |
| `menu_blur` | Blur behind menus | Làm mờ nền sau menu (Android 12+) |
| `invisible_buttons` | Invisible buttons | Nút trong suốt |
| `ios_bars` | Translucent chat bars | Thanh chat trong mờ kiểu iOS |
| `refresh_rate` | Screen refresh rate | Ép tần số quét màn hình |

### 2.14. 12 patch không có công tắc (áp lúc patch)

| Patch | Nhóm | Mặc định | Ghi chú |
|---|---|---|---|
| Install beside Meta apps | Fixes | Bật | Cài cạnh Facebook stock/patched |
| Restore screens on re-signed builds | Fixes | Bật | Tránh màn hình trắng khi APK bị ký lại |
| Keep chat pop-ups | Fixes | Bật | Messenger không tự tắt pop-up |
| Fix videos in chat heads | Fixes | Bật | Sửa video bị hộp đen trong chat head |
| Keep a renamed copy working | Fixes | Bật | Cứu bản clone bị kẹt màn hình loading |
| Open settings from menu | Navigation | Bật | Thêm mục mở cài đặt trong Menu |
| Clone install under another package name | Fixes | Tắt | Cài bản thứ 2 (mặc định `com.facebook.orca.hush`) — **push có thể không tới** |
| Spoof package version | Updates | Tắt | Đặt versionCode rất cao để Play Store ngừng gợi ý cập nhật |
| Custom new-message sound | Sounds | Tắt | Chọn file âm báo tin mới |
| Custom chat sounds | Sounds | Tắt | Chọn âm gửi tin / tin đến khi đang mở chat |
| Custom launcher icon | Theme | Tắt | Icon trắng trên nền đen hoặc ngược lại |
| GmsCore support | Fixes | Tắt | Dùng microG-RE thay Google Play services |

---

## 3. Những tính năng thú vị nhất (và vì sao)

### 3.1. Nhật ký tin nhắn chống thu hồi — `message_log`
- Lưu tin nhắn vào file **mã hoá AES-256-GCM bằng key trong AndroidKeyStore** (`MessageLog.java` dùng `KeyGenParameterSpec`, `Cipher AES/GCM/NoPadding`), không lưu plaintext.
- Có tìm kiếm cục bộ, xem lại tin đã unsend, xuất file.
- Đây là tính năng "killer" vì Messenger không thể xoá tin khỏi máy bạn sau khi đã lưu.

### 3.2. Appear offline + ẩn đã xem nhưng vẫn đọc bình thường — `appear_offline`, `hide_read_receipts`
- Vẫn thấy trạng thái hoạt động của người khác, chỉ ngừng báo trạng thái của bạn.
- Kết hợp `read_chats_locally` để đánh dấu đã đọc mà không gửi "Seen".

### 3.3. Xem story ẩn danh + tải story — `anonymous_stories`, `save_stories`
- Không xuất hiện trong danh sách người xem; tải được story bất kỳ.

### 3.4. Gửi ảnh/video chất lượng gốc — `original_photo`, `original_video`
- Bỏ nén và re-encode; đặc biệt hữu ích khi gửi ảnh chụp hay video quay máy.

### 3.5. Ghi âm cuộc gọi + phụ đề trực tiếp — `call_recording`, `call_captions`
- Ghi âm ngay trong Messenger, lưu file trên máy; phụ đề chạy realtime.

### 3.6. Auto reply theo quy tắc — `auto_reply`
- Tối đa 20 rule, mỗi rule có từ khoá và nội dung; trả lời qua notification reply nên **hoạt động cả chat mã hoá đầu cuối**.
- Giới hạn: 1 lần / 5 phút / chat, tối đa 1000 ký tự.

### 3.7. Thanh tab thay thế + Liquid Glass — Studio
- Thay icon tab bằng ảnh từ thư viện (có crop), ẩn nhãn, thanh tab nổi.
- **Liquid Glass** dùng AGSL shader thật (`LiquidGlassCore.SHADER_CODE`, `DockLens`), có khúc xạ, dispersion, blur, opacity, độ dày, khoảng cách — không phải ảnh giả.

### 3.8. Chặn theo dõi theo từng kênh — 7 công tắc
- Tách riêng analytics, attribution, ad events, dwell time, MQTT telemetry, nearby scan, phone-ID sync. Hiếm mod nào làm chi tiết đến vậy.

### 3.9. Cơ chế an toàn — `CrashGuard`, `safe mode`, `Pause all`
- Messenger crash 3 lần gần khởi động → tự bật safe mode, tắt toàn bộ mod để vào được app.
- `Pause all changes` tắt mọi thay đổi mà không quên lựa chọn.

### 3.10. Backup/restore lựa chọn — `ChoicesBackup`
- Xuất/nhập toàn bộ thiết lập ra file, chuyển máy dễ dàng.

### 3.11. Bộ cài nhanh — `QuickSetups`
- **Quiet** (im lặng), **Privacy** (riêng tư), **iPhone** (giao diện iOS), **Defaults** (về mặc định).

### 3.12. Theme editor — `ThemeColors`
- 7 màu nhấn + 3 kiểu tông màu, nhập mã hex tuỳ ý, xuất/nhập theme JSON.

---

## 4. Có thể cải thiện (có bằng chứng trong code)

### 4.1. Nghiêm trọng — nên sửa trước

1. **Các URL cập nhật / báo lỗi / ủng hộ vẫn trỏ về upstream, không phải fork này.**
   - `UpdateCheck.java:31` → `api.github.com/repos/SysAdminDoc/HushMessenger/releases/latest`
   - `ProblemReport.NEW_ISSUE` → `github.com/SysAdminDoc/HushMessenger/issues/new`
   - `SettingsActivity.SUPPORT_PAGE` → `ko-fi.com/X8K126YVER`
   - Hệ quả: "Check for updates" báo sai phiên bản; "Report a problem" gửi issue lên repo người khác; nút ủng hộ gửi tiền cho tác giả gốc.
   - **Sửa:** đổi sang repo/issue/Ko-fi của bạn, hoặc ẩn 3 mục này trong bản fork.

2. **Bản clone đổi package làm mất push notification (FBNS).**
   - Đây chính là lỗi bạn gặp. Bản `noclone` đã xử lý, nhưng upstream vẫn có giới hạn này.
   - **Sửa:** giữ `com.facebook.orca` (như bản đã build), hoặc bổ sung đăng ký FBNS cho package clone.

3. **`ProblemReport` có `OFFICIAL_KEY` gắn với upstream.**
   - Báo cáo từ bản fork có thể bị từ chối/không khớp.
   - **Sửa:** đổi key hoặc tắt gửi tự động.

### 4.2. Trải nghiệm & tính nhất quán

4. **Cặp công tắc gây rối:** `tab_people` / `tab_people_show`, `stories` / `tab_stories`, `typing` / `inbox_typing`.
   - Người dùng dễ bật mâu thuẫn. **Sửa:** gộp thành một lựa chọn 3 trạng thái (Ẩn / Hiện / Mặc định) hoặc tự động loại trừ.

5. **Bản dịch tiếng Việt chưa phủ hết.**
   - Chỉ một phần chuỗi trong `SettingsTextVi`; phần lớn tiêu đề/mô tả 117 công tắc vẫn tiếng Anh.
   - **Sửa:** dịch toàn bộ `CONTROLS` + mô tả, thêm cơ chế fallback rõ ràng.

6. **Tìm kiếm cài đặt chỉ khớp chuỗi hiển thị.**
   - Không khớp từ đồng nghĩa ("seen" ↔ "read receipt", "ẩn" ↔ "hide").
   - **Sửa:** thêm alias/keyword, tìm không dấu tiếng Việt, fuzzy match.

7. **Không có tuỳ chọn theo từng chat.**
   - `hide_read_receipts`, `appear_offline`, `auto_reply`, `quiet_mode` chỉ bật/tắt toàn cục.
   - **Sửa:** thêm "per-chat override" (ví dụ ẩn đã xem với một người, tự trả lời chỉ một nhóm).

8. **`Hidden chats` không được bảo vệ.**
   - Ẩn khỏi danh sách nhưng ai mở máy vẫn xem được nếu biết đường.
   - **Sửa:** khoá bằng PIN/vân tay, hoặc chế độ "panic hide" (lật máy/âm lượng để ẩn ngay).

### 4.3. Hiệu năng & ổn định

9. **Liquid Glass yêu cầu Android 12+ (AGSL) và có thể tốn pin.**
   - Shader chạy mỗi frame; máy yếu sẽ nóng/giật.
   - **Sửa:** tự hạ chất lượng khi < 60fps, thêm "Giảm trong suốt", tắt blur khi tiết kiệm pin, fallback cho Android < 12.

10. **`auto_reply` khá cứng.**
    - Tối đa 20 rule, cooldown 5 phút/chat, không có khung giờ, không loại trừ người/bot.
    - **Sửa:** thêm lịch (giờ làm việc), danh sách trắng/đen, nhiều mẫu trả lời, biến `{name}`.

11. **`message_log` không có chính sách lưu trữ.**
    - File tăng mãi, chưa thấy giới hạn dung lượng/retention trong UI.
    - **Sửa:** đặt giới hạn (ví dụ 100 MB), tự xoá theo tuổi, nút "xoá toàn bộ" rõ ràng.

12. **Theme editor còn hẹp.**
    - 7 màu + 3 style cố định; chưa lấy màu từ hình nền ngoài Material You; chưa chỉnh từng thành phần.
    - **Sửa:** color picker tự do, preset cộng đồng, chia sẻ theme qua file/QR.

13. **Safe mode chỉ tắt toàn bộ, không tắt từng patch.**
    - Khi crash do 1 patch, người dùng phải mò.
    - **Sửa:** trong safe mode hiện danh sách patch đang bật, cho tắt riêng từng cái.

14. **Backup lựa chọn có thể chưa mã hoá.**
    - `ChoicesBackup` xuất JSON; nếu chứa từ khoá auto-reply/hidden words thì nên mã hoá.
    - **Sửa:** tuỳ chọn đặt mật khẩu cho file backup.

### 4.4. Khả năng tiếp cận (accessibility)

15. **`invisible_buttons` và `hide_tab_labels` làm giảm khả năng đọc.**
    - Nên thêm cảnh báo, và ưu tiên content description cho screen reader.
16. **Font tuỳ chỉnh có thể phá layout.**
    - Cần giới hạn scale, preview trước khi áp dụng, nút "khôi phục font hệ thống".
17. **`custom_font` / `use_system_emoji` có thể gây lỗi hiển thị emoji ZWJ.**
    - Nên kiểm tra và cảnh báo.

### 4.5. Kỹ thuật / build

18. **Phụ thuộc chặt vào đúng build Messenger `588.1.0.66.98`.**
    - Mỗi lần Messenger cập nhật phải port lại 129 patch.
    - **Sửa:** tách patch theo anchor ổn định hơn, thêm test tự động so khớp signature.
19. **APK 106 MB, 17 DEX.**
    - Có thể bỏ DEX/class không dùng, shrink resource, tách ABI.
20. **Ký lại làm mất khả năng restore chat qua Google Drive.**
    - Đã ghi trong README upstream; nên hiện cảnh báo ngay trong màn hình đăng nhập.

---

## 5. Có thể thêm tính năng mới

### 5.1. Riêng tư & an toàn

| Ý tưởng | Mô tả | Độ khó |
|---|---|---|
| **Per-chat privacy profile** | Mỗi chat có bộ riêng: ẩn đã xem, ẩn đang nhập, tự trả lời, im lặng | Trung bình |
| **Chat vault (PIN/vân tay)** | Ẩn chat + khoá bằng sinh trắc học, chống mở từ app switcher | Trung bình |
| **Panic hide** | Lật máy / nhấn tổ hợp phím → ẩn ngay chat nhạy cảm | Trung bình |
| **Screenshot alert** | Cảnh báo khi phát hiện chụp màn hình (Android 14+ API) | Khó |
| **Ẩn online theo lịch** | Tự bật appear offline trong giờ nhất định | Dễ |
| **Xoá dấu vết cục bộ** | Xoá cache/thumbnail/log theo lịch | Dễ |

### 5.2. Tiện ích chat

| Ý tưởng | Mô tả | Độ khó |
|---|---|---|
| **Gửi tin theo lịch** | Hẹn giờ gửi tin nhắn | Trung bình |
| **Snippet / mẫu trả lời** | Lưu câu trả lời nhanh, chèn bằng `/` | Dễ |
| **Dịch tin nhắn inline** | Dịch ngay trong bong bóng chat | Trung bình |
| **Xuất chat ra PDF/JSON/HTML** | Kèm media, có thể mã hoá | Trung bình |
| **Chat folders / tags** | Gắn nhãn, lọc theo nhãn, quy tắc tự gắn | Trung bình |
| **Ghim tin nhắn cục bộ** | Ghim tin mà không cần tính năng server | Trung bình |
| **Tìm kiếm nâng cao** | Lọc theo người gửi, ngày, loại file, từ khoá | Trung bình |
| **Chống thu hồi + đánh dấu "đã sửa"** | Hiện bản gốc và bản sửa cạnh nhau | Dễ |

### 5.3. Media & thông báo

| Ý tưởng | Mô tả | Độ khó |
|---|---|---|
| **Âm báo riêng theo người liên hệ** | Mỗi chat một âm thanh | Dễ |
| **Quy tắc tải media** | Chỉ tự tải ảnh/video khi Wi-Fi, giới hạn dung lượng | Dễ |
| **Dọn dung lượng media** | Thống kê cache theo chat, xoá chọn lọc | Dễ |
| **Widget chat ghim** | Widget màn hình chính cho chat yêu thích | Trung bình |
| **Chế độ tiết kiệm pin cho Glass** | Tự giảm hiệu ứng khi pin yếu | Dễ |
| **Kiểm tra sức khoẻ thông báo** | Chẩn đoán quyền/kênh thông báo như script ADB đã làm | Dễ |

### 5.4. Giao diện

| Ý tưởng | Mô tả | Độ khó |
|---|---|---|
| **Theme marketplace** | Preset màu/font/icon, xuất nhập file | Trung bình |
| **Màu nhấn từ hình nền** | Lấy màu chủ đạo ngoài Material You | Dễ |
| **Icon pack cho tab** | Bộ icon có sẵn thay vì chỉ chọn ảnh | Dễ |
| **Chế độ tablet/foldable** | Bố cục 2 cột, kéo thả | Khó |
| **Hiệu ứng chuyển tab** | Chọn kiểu trượt/mờ/fade | Dễ |

### 5.5. Tính năng "ăn tiền" nếu muốn nổi bật

1. **Chat vault + panic hide** — kết hợp ẩn chat, khoá sinh trắc học, ẩn khỏi app switcher.
2. **Per-chat privacy** — thứ Messenger gốc không có và các mod khác ít làm.
3. **Xuất chat mã hoá** — backup cục bộ an toàn, không phụ thuộc Google Drive.
4. **Gửi tin theo lịch + snippet** — biến Messenger thành công cụ làm việc.
5. **Theme marketplace nội bộ** — tăng tính cộng đồng, dễ chia sẻ.

---

## 6. Bảng ưu tiên hành động

| Ưu tiên | Việc | Lý do |
|---|---|---|
| P0 | Đổi URL Update/Report/Support sang fork | Tránh gửi nhầm issue/tiền, tránh báo sai bản |
| P0 | Giữ package `com.facebook.orca` (bản noclone) | Push notification hoạt động |
| P1 | Dịch đầy đủ 117 công tắc sang tiếng Việt | Trải nghiệm người Việt |
| P1 | Gộp các cặp công tắc mâu thuẫn | Giảm bật nhầm |
| P1 | Thêm per-chat override | Tính năng khác biệt |
| P2 | Chat vault + panic hide | Bảo mật thực sự |
| P2 | Tối ưu Liquid Glass theo pin/FPS | Ổn định máy yếu |
| P2 | Giới hạn & dọn message log | Tránh phình dung lượng |
| P3 | Gửi tin theo lịch, snippet, dịch inline | Tiện ích mở rộng |
| P3 | Theme marketplace / icon pack | Cộng đồng hoá |

---

## 7. Nơi triển khai trong source (để sửa)

| Tính năng | File / class |
|---|---|
| Toàn bộ công tắc & mô tả | `SettingsActivity.CONTROLS` (117 mảng) |
| Lưu/tải lựa chọn | `Settings.java`, `ChoiceCodec.java` |
| Auto reply | `AutoReply.java`, `AutoReplySheet.java` |
| Nhật ký tin nhắn | `MessageLog.java` (AES-GCM), `MessageLogExport.java` |
| Ẩn chat | `ChatHiding.java`, `Settings.HIDDEN_CHATS` |
| Từ khoá ẩn tin | `HiddenWords.java` |
| Ghi âm cuộc gọi | `CallRecording.java` |
| Liquid Glass | `LiquidGlassCore.java`, `DockLens.java`, `StudioAppearance.java` |
| Icon tab | `TabIcons.java`, `StudioTabIcons.java` |
| Header riêng | `HomeHeader.java` |
| Font riêng | `OwnFont.java`, `FontFile.java` |
| Theme | `ThemeColors.java`, `ThemeDocument.java`, `MaterialYouTheme.java` |
| Quick setup | `QuickSetups.java` |
| Safe mode | `CrashGuard.java` |
| Backup lựa chọn | `ChoicesBackup.java` |
| Cập nhật | `UpdateCheck.java` (URL upstream) |
| Báo lỗi | `ProblemReport.java` (URL upstream) |

---

*Tài liệu chỉ đọc APK đã cung cấp; không chỉnh sửa file zip gốc.*
