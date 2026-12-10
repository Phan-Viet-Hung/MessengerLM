# MessengerLM 1.0.0 — Cube dissolve (trên nền `v1.0.0-vault`)

Bản này dựng lại từ đúng release **`v1.0.0-vault` (Chat vault + Panic hide)**, không lấy các thay
đổi của `v1.0.1` → `v1.0.4`. Chỉ thêm hiệu ứng **Cube dissolve**.

## Cài đặt

`MessengerLM-1.0.0-vault-cube-r21-arm64-v8a.apk`

- `package=com.facebook.orca`, `versionCode=347617610`, `versionName=1.0.0`
- Cùng chữ ký với bản vault đang cài → cài đè được, giữ nguyên đăng nhập và thông báo.
- SHA-256: `5212cf5f5a85ffdb8b2df724c4b2f737f6c6d9db29037cac364e98330f5d335b`

## Bản r21 — nhận diện thu hồi chắc tay hơn (dựa trên r20)

Áp bản `CubeDissolve (1).java` của người dùng lên nền r20 (vẫn giữ mã mở/thoát chat của r18).
Nhãn chẩn đoán: `build=r21 recall`.

- **Từ khoá thu hồi khớp theo từ nguyên vẹn**, bỏ dấu tiếng Việt (`matchForm`): cần một động từ
  (`thu hoi`, `da go`, `unsent`, `recalled`, `removed`) + một danh từ (`tin nhan`, `message`), nên
  tin nhắn bình thường chứa "đã gói" hay "recall" không còn bị nhận nhầm.
- **Chỉ tin dòng đang nằm trọn trong list** (`visible`), và **không animate khi list đang động**:
  có cử chỉ kéo trong 700 ms, row dịch >3 px giữa hai lần lấy mẫu, hoặc list đổi kích thước
  (bàn phím) đều bị coi là đang cuộn/đang đổi layout (`still`).
- **Phân biệt dòng chỉ báo**: "Seen", "Delivered", "typing", "đã xem"… không bị vỡ; row không chữ
  chỉ được coi là tin nhắn khi đủ lớn (ảnh/sticker/GIF).
- **Thu hồi do người kia thực hiện cũng chạy**: nếu row cũ biến mất và tombstone xuất hiện đúng chỗ
  (`sameSlot`), chạy đủ hai pha dù không có cú chạm nào; "xoá cho tôi" vẫn cần chạm trong 10 s.
- **Giới hạn ảnh row**: tối đa 12 MB và cạnh dài 512 px (`RECALL_BITMAP_BUDGET`), tombstone luôn
  được chụp; hiệu ứng được `post()` ra sau frame vẽ thay vì chèn view ngay trong `onPreDraw`.
- Chẩn đoán thêm `pics=…KB` và `still=true/false` trong dòng `recall:`.

## Bản r20 — hiệu ứng thu hồi tin nhắn (dựng lại từ r18)

Bản này **quay về đúng mã r18** cho phần mở/thoát chat (bỏ phần nav-aware của r19) và thêm hiệu ứng
thu hồi tin nhắn. Nhãn chẩn đoán: `build=r20 recall`.

- **Thu hồi cho mọi người**: bong bóng cũ vỡ thành khối, tan ra rồi các khối ghép lại thành dòng
  "đã thu hồi" (`recall change` / `recall replace`).
- **Thu hồi cho tôi / xoá cho tôi**: bong bóng vỡ và bay đi như Telegram (`recall delete`).
- Vì APK đã obfuscate API adapter của `RecyclerView` (`getAdapter`, `registerAdapterDataObserver`
  và cả lớp observer đều bị đổi tên), hiệu ứng **không** đăng ký adapter observer. Thay vào đó một
  `OnPreDrawListener` lấy mẫu các dòng đang hiển thị mỗi 120 ms, so với lần trước để phát hiện dòng
  đổi thành tombstone hoặc biến mất khi list không cuộn ngay sau một cú chạm.
- Toggle **Thu hồi / Recall** (`cube_recover`, mặc định **bật**) đọc trực tiếp, không cần khởi động
  lại; nhãn và mô tả trong Studio đã đổi sang nghĩa thu hồi tin nhắn.
- Giới hạn: chỉ dòng đang nằm trên màn hình mới được animate; dòng có ảnh/video (hardware bitmap)
  chỉ còn pha ghép lại; xoá cho tôi khi đang cuộn có thể không chạy.

## Bản r18 — thoát đồng bộ, giữ tín hiệu tap trên list, nhận diện vuốt cạnh

Áp bản vá `CubeDissolve_r4_fix.zip` (nhãn chẩn đoán `r4 sync-exit nav-preserve`).

- **Thoát chat chạy đồng bộ trong `onChatPaused`**, không `post()` sang frame kế tiếp: trước đây
  Messenger kịp chạy Fragment transaction / activity phụ và phủ lên overlay nên có lúc không thấy
  hiệu ứng thoát.
- **Không xoá tín hiệu tap trên list khi chat pause**: nếu `lastListCaptureAt` còn mới (<1,5 s),
  pause không xoá `pendingEnter` / `lastListCaptureAt`. Messenger pause fragment chat cache trong
  chính transaction mở chat tiếp theo; xoá ở đó làm lần vào lại chat bị bỏ. Bổ sung điều kiện
  `lastListCaptureAt > enterPlayedAt` để tap của lần mở chat trước không replay lại thành enter sau
  khi back nhanh.
- **Hết hạn tín hiệu cũ**: `onChatResumed` xoá `lastListCaptureAt` / `pendingEnter` nếu cũ hơn 1,5 s.
- **Vuốt cạnh (edge-back)**: `TouchRecorder` nhận diện cử chỉ ngang bắt đầu trong dải sát cạnh và
  chạy hiệu ứng thoát ngay tại `ACTION_UP`, trước khi chuyển event cho Messenger. Nếu Android nuốt
  cử chỉ (không giao event cho app) thì đường `onChatPaused` đồng bộ vẫn là dự phòng.
- **Ảnh chụp lấy lúc `ACTION_DOWN`**, không chụp lại lúc `ACTION_UP` cho cử chỉ back (màn hình đã
  bắt đầu đổi); riêng thao tác cuộn thì vẫn chụp lại để hiệu ứng thoát đúng vị trí cuộn.
- Sửa lỗi biên dịch trong file vá: khối exit đồng bộ còn tham chiếu biến `snapshot` đã bị xoá
  (đổi thành `bitmap`).
- Giữ margin `duration + 120 ms` ở `play()` như r17.

## Bản r17 — mở lại chat lần 2, giữ hiệu ứng thoát khi thread đóng

Áp bản vá `CubeDissolve_fix (1).zip` (vòng 3). Chẩn đoán có thêm dòng `build=r3 exit-guard`
để biết đã nạp đúng bản.

- **Mở lại cùng chat lần 2 không có hiệu ứng**: fragment chat còn trong cache được Messenger
  resume lại khi list hiện về (`chat enter skipped (no list tap)`) nhưng code cũ vẫn bật
  `chatOpen = true`. Tap vào row sau đó bị phân loại là tap **trong chat** → không ghi
  `lastListCaptureAt`, xoá `pendingEnter` → enter bị bỏ. Giờ có `activityResumedAt` /
  `activityResumedName`: resume fragment tới trong 350 ms sau khi chính activity host resume mà
  trước đó chat đang đóng thì **không** bật `chatOpen`.
- **Hiệu ứng thoát bị đá khỏi màn hình**: Messenger resume vài activity phụ
  (`SecureSameTaskIntentHandlerActivity`) ngay sau khi thread pop; mỗi activity đó replay snapshot
  và thay hiệu ứng thoát bằng một burst khác. Thêm cửa sổ `chatExitUntil = duration + 40 ms`:
  trong lúc hiệu ứng thoát còn chạy, `replay()` và `snapshot()` bị bỏ qua, nên hiệu ứng vào nút
  back hiện đủ.
- **`chatOpen` bị hạ sai**: `discardTap()` chạy ở mọi activity pause (kể cả activity trong suốt mở
  đè lên chat) và xoá `chatOpen`; giờ `chatOpen` chỉ do callback fragment chat quản lý.
- **`chatVisibleAt` chỉ set khi chat thật sự hiện ra**, không set cho resume giả, nên exit không
  còn bị chặn nhầm bởi "chat just opened".
- `recentTapSnapshot` chỉ nhận snapshot chụp **ngoài list** (`!tapOrigin`) → tap trong chat rồi
  fragment resume lại không còn phát enter sai.
- Giữ margin `duration + 120 ms` ở `play()` cho trường hợp pause rơi đúng lúc enter vừa xong
  (log r15: pause ở 606 ms, bằng đúng `duration`).

## Bản r16 — chặn exit giả khi vừa mở chat + sửa `tapInFlight` kẹt

Áp bản vá `CubeDissolve_fix.zip` (kèm ngưỡng nâng từ 600 lên 800 ms theo đúng log thực tế):

- **Exit giả khi vừa mở chat**: Messenger pause thread fragment ngay trong lúc transition
  list → chat còn đang settle; trước đây pause đó replay snapshot thành exit (chat tan ra lộ list).
  Giờ pause trong **800 ms** kể từ lúc chat hiện ra, hoặc trong 800 ms kể từ lúc enter chạy, bị bỏ
  qua (`chat exit skipped (chat just opened, …)`).
- **Không chồng 2 animation**: `play()` huỷ effect trước khi thêm effect mới; exit bị bỏ nếu enter
  còn đang chạy (kèm margin `duration + 120 ms`); replay trùng cùng một bitmap bị bỏ.
- **`tapInFlight` kẹt vĩnh viễn**: callback của capture cũ return sớm khi token bị thay mà không hạ
  cờ, nên mọi tap sau đó bị bỏ ("tap capture skipped (in flight)"). Thêm `tapCaptureToken` (chỉ chủ
  sở hữu mới hạ cờ) và `exitCopySeq` riêng cho PixelCopy dự phòng.
- **Snapshot sai màn hình**: `takeTap` phân biệt ảnh chụp trong chat và ngoài list (`tapFromChat`);
  ảnh sai màn hình bị bỏ trừ khi vừa chụp < 800 ms.
- **Enter lần 2 vào đúng chat**: đọc `wasChatOpen` trước khi bật `chatOpen`; nếu trước đó không có
  chat và vừa có tap trong 1,5 s thì đó chắc chắn là tap mở chat (`recentTapSnapshot`).
- Chẩn đoán thêm dòng `chat: open=… visible=… enter=… effect=…`.

## Bản r15 — không chạy hiệu ứng thoát khi rời app / mở Studio

- `onChatPaused` bỏ qua khi cửa sổ MainActivity **không còn focus** (về Home, mở app khác, mở
  Studio): trước đây rời app từ trong chat vẫn phát hiệu ứng thoát vào nút quay lại.
- Chống gọi trùng: hai class fragment chat cùng pause cho một lần chuyển cảnh, nên lần thứ hai bị
  bỏ qua trong 80 ms thay vì chụp thêm một ảnh.
- Thêm log đầu mỗi lần pause (`open`, `focus`, `tapAge`) và log `effect done (dust/cubes)` để biết
  hiệu ứng kết thúc đúng lúc nào; nới nhật ký từ 64 lên 160 dòng.

## Bản r14 — sửa thời điểm thoát chat + mở lại cùng chat

- **Thoát chat** (`CubeDissolve.onChatPaused`): chụp **đồng bộ** màn hình chat ngay lúc pause
  (`decor.draw()`), rồi chạy hiệu ứng ở **frame kế tiếp** thay vì `postDelayed(200ms)`. Bỏ điều kiện
  `hasWindowFocus()` vốn có thể huỷ hiệu ứng. Nếu `draw()` gặp hardware bitmap (avatar/ảnh bo tròn)
  thì tự chuyển sang `PixelCopy` và chạy ngay khi copy xong.
- **Thêm toggle "Chạy ngay khi bấm nút quay lại"** (`cube_exit_mode`, mặc định tắt, áp dụng ngay):
  bật thì hiệu ứng chạy ngay tại `ACTION_UP` của nút back (trước khi fragment bị pop); tắt thì chờ
  `onPause`. Dùng để so sánh hai cách trên máy.
- **Mở lại cùng một chat**: tách throttle capture của danh sách (`lastListCaptureAt`) khỏi capture
  trong chat, reset khi thoát chat; bỏ chặn 350 ms ở `onChatResumed`; thêm tín hiệu dự phòng
  `lastListCaptureAt` khi `pendingEnter` bị xoá giữa fragment transaction. `chatOpen` được bật ở mọi
  lần chat resume (kể cả khi hiệu ứng bị tắt) để đường thoát luôn biết đang trong chat.
- Mọi nhánh return sớm của enter/exit đều ghi log rõ ràng vào **Chẩn đoán**.
- `cube_recover` trả về mặc định `false` (giá trị `true` là phần dư của r13); hiệu ứng thu hồi thật
  sẽ được nối ở bản sau.

## Bản r13 — hiệu ứng thu hồi (recovery dissolve)

- Thêm toggle **Thu hồi / Recovery** trong Studio (`cube_recover`): blocks/hạt bay **ra ngoài** rồi **tụ lại
  vào đích** (ghép lại thành màn hình đã thu hồi), thay cho motion "suck vào đích" — kiểu undo của Messenger.
- Từ **r20**, cùng key `cube_recover` được dùng cho **hiệu ứng thu hồi tin nhắn** thật (xem mục r20);
  hiệu ứng recover cho màn hình hình như cũ không còn chạy.

## Bản r12 — capture thoát chat không còn giới hạn vùng top-left

- Trong lúc đang mở chat, mọi chạm đều capture ảnh xuất (exit); chỉ tap trên danh sách mới mang tính
  mở chat. Bỏ vùng top-left cứng định để nút back luôn có snapshot.

## Bản r11 — log đầy đủ cho thoát/mở chat

- Thêm log vào `startTapCapture` (skip in-flight / in-chat-not-top-left / throttled) và vào luồng thoát
  (snapshot recycled / no focus / another chat / already playing / play).

## Bản r10 — thoát chat + mở lại đúng đoạn chat

- **Thoát chat**: khi rời khỏi đoạn chat (back vào danh sách chat) phải có animation hút vào nút quay
  lại trên đầu; có fallback capture nếu không còn snapshot từ chạm.
- **Mở lại cùng đoạn chat**: luồng resume giờ chỉ coi là mở chat khi có tap trên danh sách đang chờ
  (flag `pendingEnter`), nên thoát chat xong không còn bị mắc kẹt `chatOpen` — từ đó ấn vào đúng đoạn
  chat trước đó sẽ được replay đúng.

## Bản r11 — log đầy đủ cho thoát/mở chat

- Thêm log vào `startTapCapture` (skip in-flight / in-chat-not-top-left / throttled) và vào luồng thoát
  (snapshot recycled / no focus / another chat / already playing / play).

## Bản r9 — hút vuông + khôi phục thoát/chat cũ

- Thêm kiểu hút **vuông** (`cube_suck_shape`, mặc định xoáy/spiral như trước): các hạt bụi/khối sau
  khi vỡ sẽ **tụ thẳng vào đích** thay vì xoáy. Đổi trong **MessengerLM Studio → Cube dissolve**.
- Ghi nhận lại **Khi thoát chat** bằng fallback: nếu không có snapshot từ chạm (vd. back bằng hệ thống
  hoặc luồng chưa ghi nhận được), bản vẽ lại ảnh hiện tại và hút vào nút quay lại trên đầu.
- Tắt **Hút vào điểm chạm** để quay về kiểu hạt/khối bay toả như bản r7.

## Bản r8 — hút cho cả đoạn chat trong MessengerLM Studio

Bản r7 hút đúng điểm chạm nhưng chỉ chạy được khi **chat là một Activity riêng** (`MsysThreadViewActivity`,
được dùng khi mở từ thông báo / deep link / search). Chat mở thông thường từ danh sách trong
`MainActivity` dưới dạng `MsysThreadViewFragment` (biến thể `X/1oH`) nằm **trong chính** MainActivity,
nên vòng đời Activity của chat không bao giờ chạy → hiệu ứng bị bỏ sót hoàn toàn.

Bản r8 hook thêm `CubeDissolve.onChatResumed` / `CubeDissolve.onChatPaused` vào hai fragment thread
(`X/1oH` = `MsysThreadViewFragment`, `X/1o7` = `ThreadViewFragment`) qua `Fragment.getActivity()`:

- **Mở chat** (danh sách → đoạn chat): hiểu đây là fragment transition, lấy snapshot chụp ở chỗ vừa
  chạm vào dòng (qua `Window.Callback` wrapper có từ bản r7) rồi hút vào đúng điểm đó.
- **Thoát chat** (đoạn chat → danh sách): lấy snapshot tại nút back trong đoạn chat, hút vào nút quay
  lại trên đầu (top-left), giữ nguyên logic tự dò vuốt back hệ thống.

Overlay được thêm vào decor của **MainActivity**, nên chat (dùng fragment) vẫn vẽ phía sau → hủy để lộ.
Activity lifecycle callback của MainActivity vẫn giữ nguyên cho các màn hình Activity khác.

Tắt **Hút vào điểm chạm** để quay về kiểu hạt/khối bay toả như bản r7.

## Bản r7 — hút vào chỗ vừa ấn

Thêm mục **Hút vào điểm chạm** (mặc định bật). Giờ ảnh cũ không chỉ vỡ ra rồi tan, mà các hạt/khối
bị **hút xoáy vào đúng điểm bắt đầu chuyển cảnh**:

- **Mở chat** (danh sách → đoạn chat): hút vào **điểm vừa chạm trên dòng chat** đó, nên cả danh sách
  như bị dòng chat "nuốt" mất.
- **Thoát chat** (đoạn chat → danh sách): hút vào **nút quay lại ở góc trên bên trái**. Nếu bạn bấm
  đúng nút thì dùng đúng toạ độ ngón tay; nếu dùng cử chỉ vuốt back hệ thống thì tự dò nút quay lại
  trong cây view, không dò được thì lấy ước lượng ở góc.
- Tắt mục này để quay lại kiểu vỡ ra bay toả như r6.

Để biết điểm chạm, bản dựng bọc `Window.Callback` của **MainActivity** và **Activity chat** (chỉ
hai màn hình này), ghi lại `ACTION_DOWN` rồi trả mọi sự kiện về callback gốc. Không chặn, không
đổi thao tác chạm. Callback gốc được trả lại ngay khi Activity pause.

## Bản r6 — mở chat chậm vẫn chạy

Khi bật **Mọi màn hình**, ảnh chụp được giữ tới **15 giây** thay vì 2,5 giây. Lý do: chat lạnh của
Messenger có thể mất 3–10 giây mới hiện, trước đây ảnh bị coi là "cũ" và bị bỏ ngay trước khi kịp
chạy hiệu ứng.

Ngoài ra bỏ qua trường hợp danh sách chat tự tan vào chính nó (lúc mở app hoặc xoay màn hình), nên
không còn vệt nhoè thừa khi khởi động.

## Bản r5 — chạy cho mọi màn hình

Mặc định hiệu ứng giờ chạy cho **mọi lần chuyển màn hình** trong Messenger (chat, xem ảnh, cài đặt,
Studio...), không chỉ chat ↔ danh sách chat. Nhờ vậy nếu máy bạn mở chat bằng cách khác thì vẫn thấy
hiệu ứng. Tắt mục **Mọi màn hình** để quay lại chỉ chat ↔ danh sách.

Phần **Chẩn đoán** giờ ghi **tên process**, cờ `all`/`dust`, và ghi lại **mọi** lần pause/resume kèm
tên Activity (trước đây màn hình lạ bị bỏ qua, nên không biết chat có mở hay không).

## Bản r4 — bật/tắt giống các tính năng khác

4 công tắc (bật hiệu ứng, kiểu Telegram, mở chat, thoát chat) giờ được đọc **một lần lúc Messenger
khởi động**, giống các tính năng khác trong Studio. Đổi công tắc sẽ hiện dòng nhắc trong trang và
thanh **Cần khởi động lại** ở màn hình Settings; khởi động lại Messenger là áp dụng. Hai thanh trượt
thời gian/kích thước/độ tản vẫn đổi được ngay.

## Bản r3 — kiểu Telegram

Hiệu ứng mặc định giờ giống animation **xoá tin nhắn của Telegram** ("dust/vaporize"): nội dung cũ
mờ dần rồi vỡ thành ~1.400 hạt bụi nhỏ bay ra và tan, để lộ màn hình mới bên dưới. Kiểu khối vuông
cũ vẫn giữ, tắt mục **Kiểu Telegram (hạt bụi)** là dùng lại.

Bản này cũng thêm **nhật ký sự kiện** vào mục Chẩn đoán (xem phần Giới hạn) để kiểm tra được trên
máy thật.

## Bật / chỉnh hiệu ứng

`MessengerLM Studio` → tab **Tính năng** → **Nhóm tính năng** → thẻ mới **Cube dissolve**.

Bên trong có:

| Mục | Mặc định | Ý nghĩa |
|---|---|---|
| Bật hiệu ứng chuyển cảnh | Bật | Tắt là quay lại chuyển cảnh mặc định. Cần khởi động lại Messenger |
| Mọi màn hình | Bật | Chạy cho mọi lần chuyển màn hình. Cần khởi động lại Messenger |
| Kiểu Telegram (hạt bụi) | Bật | Bật: mờ dần rồi tan thành hạt bụi như Telegram xoá tin nhắn. Tắt: vỡ thành khối vuông lớn. Cần khởi động lại Messenger |
| Hút vào điểm chạm | Bật | Mở chat: hút vào dòng vừa ấn. Thoát chat: hút vào nút quay lại góc trên trái. Tắt: hạt/khối bay toả như cũ. Cần khởi động lại Messenger |
| Khi mở chat | Bật | Danh sách chat vỡ ra và hút vào dòng vừa ấn để lộ đoạn chat. Cần khởi động lại Messenger |
| Khi thoát chat | Bật | Đoạn chat vỡ ra và hút vào nút quay lại để lộ danh sách chat. Cần khởi động lại Messenger |
| Thời gian | 460 ms | 200–900 ms |
| Kích thước hạt/khối | 26 dp | 12–48 dp |
| Độ tản | 55% | 0–100% |
| Xem thử hiệu ứng | — | Chạy thử ngay trên màn hình Studio |
| Chẩn đoán | — | Trạng thái hook chuyển cảnh (để kiểm tra khi hiệu ứng không chạy) |
| Khôi phục mặc định | — | Đưa các giá trị về mặc định |

5 công tắc ở trên cần **khởi động lại Messenger** mới áp dụng (giống các tính năng khác).
Ba thanh trượt thời gian / kích thước / độ tản áp dụng ngay.

## Cách hoạt động

- Chụp màn hình cũ (danh sách chat hoặc đoạn chat) ngay khi chuyển màn hình.
- Ghi lại điểm `ACTION_DOWN` cuối cùng trên danh sách chat (dòng vừa ấn) hoặc trên đoạn chat
  (nút quay lại). Khi thoát bằng cử chỉ back hệ thống, tự dò nút quay lại nhỏ ở góc trên trái;
  không thấy thì dùng ước lượng 30dp / 28dp dưới thanh trạng thái.
- Kiểu mặc định (Telegram): ảnh sắc nét mờ nhanh, khoảng 1.400 hạt bụi (lấy màu từ chính ảnh)
  tách ra rồi **xoáy và tăng tốc vào điểm đích**, nhỏ dần và biến mất. Mỗi hạt có chiều xoáy và
  độ trễ riêng nên ảnh trông như vỡ vụn chứ không phải chỉ thu nhỏ.
- Kiểu khối vuông (tuỳ chọn): băm ảnh thành lưới khoảng 500 khối, mỗi khối xoáy và hút vào đích
  theo hướng riêng.
- Không có điểm đích (mở chat từ thông báo/deep link, hoặc chuyển màn hình không rõ điểm chạm):
  giữ kiểu vỡ ra bay toả như cũ.
- Ảnh chụp được giải phóng khi hiệu ứng kết thúc.
- **Thu hồi tin nhắn (r20)**: một `OnPreDrawListener` lấy mẫu các dòng đang hiện trong đoạn chat mỗi
  120 ms. Dòng đổi thành tombstone → khối cũ vỡ ra rồi ghép lại thành dòng "đã thu hồi"; dòng biến
  mất khi list không cuộn ngay sau một cú chạm → vỡ bay đi như Telegram.

Không sửa file Activity nào của Messenger; chỉ thêm 3 hook trong `SettingsActivity` của Studio (thẻ
tính năng, nút Back, thanh "Cần khởi động lại") và đăng ký lifecycle callback từ `ChatVault.init`.
Điểm chạm được ghi bằng cách bọc `Window.Callback` lúc runtime trên hai màn hình chat/danh sách,
rồi trả callback gốc khi pause.

Bản dựng dùng đúng `ChatVault` của `v1.0.0-vault` (commit `553d8721`), chỉ thêm dòng
`CubeDissolve.install(application);`; không kèm error log hay các thay đổi của release sau.

## Giới hạn cần biết

- Đây là hiệu ứng **ảnh chụp**, không phải morph 3D thật: nền danh sách đứng yên, hạt/khối là các
  lát ảnh 2D.
- Máy chậm có thể thấy **nháy trắng** nếu đoạn chat lâu vẽ xong sau khi khối đã tan. Giảm thời gian
  hoặc tắt một chiều nếu bị.
- Điểm hút khi **mở chat** chỉ có khi bạn chạm vào dòng chat. Mở từ thông báo, deep link hoặc
  phím tắt thì không có toạ độ ngón tay, hiệu ứng quay về kiểu vỡ ra bay toả.
- Nút quay lại của đoạn chat nằm trong giao diện Litho của Messenger, có máy không lộ ra thành
  một `View` riêng. Khi đó bản dựng dùng ước lượng góc trên trái; nếu bạn bấm đúng nút thì luôn
  dùng đúng toạ độ ngón tay.
- Ảnh chụp lấy trên main thread lúc `onPause`: thêm vài ms mỗi lần chuyển và ~3 MB bộ nhớ tạm.
- Ảnh chụp khi thoát chat được **vẽ đồng bộ** (`decor.draw()`) ngay trong `onPause`, nên đúng là
  màn hình chat chứ không phải danh sách chat đã hiện ra; nếu `draw()` gặp hardware bitmap thì tự
  chuyển sang `PixelCopy` và chạy ngay khi copy xong.
- Trang **Cube dissolve** có mục **Chẩn đoán** kèm **nhật ký sự kiện** (create/start/pause/resume/
  stop/destroy của từng Activity, kết quả `PixelCopy`, quyết định chạy, số hạt) và tên process. Mở chat → quay lại →
  mở Studio → **Làm mới** để kiểm tra mà không cần `adb`.
- Hiệu ứng thu hồi chỉ thấy dòng đang nằm trên màn hình; dòng có ảnh/video (hardware bitmap) chỉ
  còn pha ghép lại thành tombstone; "xoá cho tôi" khi list vẫn đang cuộn có thể không chạy.

## Đã kiểm tra

- `javac` + `d8 --min-api 28`
- `DexTool asm` classes17, `check_dex` OK (`classes=136 methods=1820 fields=686`)
- `classes18.dex` có `CubeDissolve`, `CubeDissolve$DustView`, `CubeDissolve$CubeView`,
  `CubeDissolve$RecallView`, `CubeDissolve$RecallRow`, `CubeDissolve$TouchRecorder`,
  `CubeDissolve$Scan`, `CubeDissolve$Target`, `CubeDissolveStudio`
- `classes18.dex` không đóng gói lớp stub `androidx.recyclerview.widget.RecyclerView` (chỉ dùng để
  biên dịch `instanceof`); mọi lời gọi trên list đều là hàm `ViewGroup` không bị obfuscate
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
