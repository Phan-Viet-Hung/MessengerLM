# Cube dissolve transition (built on `v1.0.0-vault`)

Adds a snapshot-based "cube dissolve" transition between the chat list and a chat:

- opening a chat: the chat list image is sliced into dust/cubes that curl into **the row that was
  pressed**, revealing the chat underneath;
- leaving a chat: the chat image dissolves into **the top-left back button**, revealing the chat
  list underneath;
- with **Suck into the tap point** off, the fragments simply burst outwards like the earlier build.
- the **Suction shape** control (spiral / square) was added in the Studio page (`cube_suck_shape`);
  square pulls the dust/cubes straight into the target instead of circling.

It is built on **`v1.0.0-vault`** (`MessengerLM-1.0.0-vault-panic-arm64-v8a.apk`, SHA-256
`33ae618d65d01b860d538f9d4efff4a5db4b52fb45bb95d536984460a9874cfc`) and does not include the
later chat-list glass / Studio sections.

## Studio entry

`MessengerLM Studio` → **Tính năng / Features** → **Nhóm tính năng / Feature groups** → new tile
**Cube dissolve**.

> Changelog: bản **r8** mở rộng hook chuyển cảnh sang chat fragment nằm trong `MainActivity` (đang bị
> bỏ sót khi không có activity pause), nên hiệu ứng hút vào điểm chạm giờ chạy được cho cả chat mở/đóng
> thông thường; bản **r7** vẫn giữ cho các Activity chat (`MsysThreadViewActivity`).

The tile opens a native Studio page (same panels, buttons, switches and sliders as the rest of the
app):

| Control | Default | Key |
|---|---|---|
| Enable the transition effect | on | `cube_enabled` |
| Telegram style (dust) | on | `cube_dust` |
| Suck into the tap point | on | `cube_suck` |
| Suction shape (spiral / square) | on (spiral) | `cube_suck_shape` |
| Message recall / unsend | on | `cube_recover` |
| Every screen | on | `cube_all` |
| When opening a chat | on | `cube_enter` |
| When leaving a chat | on | `cube_exit` |
| Exit runs on the back tap (`cube_exit_mode`) | off (sync on pause) | `cube_exit_mode` |
| Duration (200–900 ms) | 460 | `cube_duration` |
| Particle/cube size (12–48 dp) | 26 | `cube_size` |
| Scatter (0–100 %) | 55 | `cube_spread` |
| Preview effect | — | — |
| Restore defaults | — | — |

The six switches are read once in `CubeDissolve.install()` (`bootEnabled`/`bootEnter`/`bootExit`/
`bootDust`/`bootAll`/`bootSuck`), so — like the built-in features — changing one takes effect after
restarting Messenger.
The **Suction shape** switch is read live in `CubeDissolve.play()`, so it applies immediately.
The **Message recall** switch (`cube_recover`) is read live too; it now controls the recall
animation instead of an exit style.
The **Exit runs on the back tap** (`cube_exit_mode`) switch is also read live: off = capture at
`onPause` with a synchronous draw, on = run the dissolve on the back-arrow `ACTION_UP`.
`CubeDissolve.restartPending()` compares the current values with that snapshot; the Studio page shows
a "restart needed" note plus a toast, and `SettingsActivity.updateRestartRow` counts it, which lights
up the usual **Restart needed** bar. The sliders are read at play time, so they apply immediately.

Preferences live in the existing `hushmessenger` shared preferences file, so they are independent
from the mod menu's `Settings` store.

## How it works

No host activity is patched for the transition itself:

0. With **Every screen** on (default), any activity change is animated, not just
   `MainActivity` ↔ `*ThreadViewActivity`; the two direction switches then only matter when it is off.
1. `CubeDissolve.install(Application)` is called from `ChatVault.init` (already hooked into
   `MessengerApplication.onCreate` in the vault build). It registers
   `Application.ActivityLifecycleCallbacks`.
2. While the list/chat is resumed, a pass-through `Window.Callback` records the last `ACTION_DOWN`
   (the callback is restored in `onActivityPaused`). On the list that is the chat row; on the chat
   it is the back button. If the chat is left with a system back gesture, the view tree is scanned
   for a small top-left button (content description `back`/`up`/`quay lại`, or a small clickable
   view) and a corner estimate is the last resort.
3. `onActivityPaused` snapshots the window of the chat list
   (`com.facebook.messenger.neue.MainActivity`) or a chat (`*ThreadViewActivity`) with
   `PixelCopy.request(Window, Bitmap, …)` into a downscaled `ARGB_8888` bitmap (max 1280 px), then
   remembers the class name and the suction target. `PixelCopy` is used instead of `decor.draw()`
   because Messenger draws avatars and photos as hardware bitmaps, which throw
   `IllegalArgumentException: Software rendering doesn't support hardware bitmaps` on a software
   `Canvas` — that was why the effect silently never ran while the Studio preview did.
4. `onActivityResumed` of the other side replays it, driven by `postInvalidateOnAnimation()`:
   - default **Telegram "dust" style** (`KEY_DUST`): the sharp snapshot fades out and ~1,400
     particles sampled from the snapshot break away, spiral and accelerate into the target while
     shrinking and fading (with `KEY_SUCK` off they drift outwards instead, like the old build);
   - optional **cube style**: the bitmap is cut into a grid of ~500 cells, each with its own delay,
     spin, translation, scale and alpha, pulled into the same target.
5. The snapshot is recycled when the animation ends, when it is replaced, or when it is not replayed
   (older than 2.5 s in chat/list mode or 15 s in "every screen" mode, same direction, effect
   disabled, unrelated activity). In "every screen" mode a list dissolving into itself is skipped.

Because the incoming activity is already drawn underneath, the effect also hides part of the chat
loading time instead of delaying the launch.

### Chat fragments (r8+, timing reworked in r14)

In this build a chat is a fragment over `MainActivity`, so the activity never pauses. The two thread
fragments (`X/1oH` = `MsysThreadViewFragment`, `X/1o7` = `ThreadViewFragment`) call
`CubeDissolve.onChatResumed` / `onChatPaused` from their own `onResume` / `onPause` (classes9.dex).

- **Enter**: the snapshot taken by the list tap is replayed when the chat resumes. The list capture
  timestamp is a backup signal for `pendingEnter`, so a pause dispatched in the middle of the
  fragment transaction cannot swallow the animation (this was the "re-opening the same chat has no
  effect" bug).
- **Exit**: `onChatPaused` first draws the chat synchronously (`decor.draw()`), which is the screen
  that is still on display, and (since r18) attaches the overlay synchronously in the same callback
  instead of posting it to the next frame — Messenger's Fragment transaction used to win that race
  and hide the animation. If the draw hits a hardware bitmap it falls back to `PixelCopy` and plays
  as soon as the copy finishes. The optional `cube_exit_mode` switch instead plays on the back-arrow
  `ACTION_UP`, before the fragment is popped, and an edge swipe starting inside the side strip also
  plays on `ACTION_UP` when Android delivers the gesture to the app. All paths share an
  `exitPlayedAt` guard so the animation never runs twice, and a pause whose window no longer has
  focus (Home, another app, the Studio) is ignored — leaving the app is not a chat dismissal.
  Both hooked fragments pause for the same transition, so a second pause within 80 ms is skipped.
- **Settling pauses (r16)**: Messenger also pauses the thread fragment while the list → chat
  transaction settles. A pause within 600 ms of the chat becoming visible, or of the enter dissolve
  starting, is treated as settling and is ignored. `play()` also supersedes any effect still on
  screen, so two dissolves can never stack (the exit is dropped while an enter is still running,
  with a `duration + 120 ms` margin since the stray pause in the r15 log landed exactly at the end
  of the enter animation).
- **Capture ownership (r16)**: only the owner of the in-flight tap capture clears `tapInFlight`
  (a superseded copy used to leave it stuck and silence every later dissolve), and the PixelCopy
  exit fallback uses its own sequence instead of invalidating the tap token. A snapshot taken on
  the wrong screen (list vs chat) is dropped unless it is less than 800 ms old.
- **Cached thread fragment (r17)**: when the list comes back to the foreground Messenger resumes
  the cached chat fragment. That resume used to raise `chatOpen`, so the next row tap was classified
  as an in-chat tap: no list capture, `pendingEnter` cleared, and the second visit to the same thread
  had no dissolve. A chat resume within 350 ms of its own host activity resuming no longer raises
  `chatOpen`, and `chatVisibleAt` is only set for a chat that really appeared.
- **Exit ownership (r17)**: `discardTap()` runs on every activity pause, including transparent
  activities opened over a chat, and used to clear `chatOpen` there; `chatOpen` now belongs to the
  thread fragment callbacks only. A chat exit dissolve also holds the screen for
  `duration + 40 ms` (`chatExitUntil`): incidental activities that Messenger resumes right after the
  thread pops no longer replay a snapshot over it, which is what made the back animation disappear.
- **Navigation evidence (r18)**: a chat pause no longer clears `pendingEnter` / `lastListCaptureAt`
  when a list row tap happened less than 1.5 s ago — Messenger pauses the cached thread fragment
  inside the very transaction that opens the next chat, and clearing it there skipped the dissolve.
  The tap is only preserved when it is newer than the enter that already played
  (`lastListCaptureAt > enterPlayedAt`), so a quick back-press cannot replay it as an enter. Old
  evidence is expired after 1.5 s in `onChatResumed`.
- **Edge-back gesture (r18)**: `TouchRecorder` detects a horizontal swipe that starts inside the side
  strip and plays the exit at `ACTION_UP` before forwarding the event to Messenger. If Android
  consumes the system gesture and delivers no touch events, the synchronous `onChatPaused` path is
  still the fallback. The snapshot stays the one taken at `ACTION_DOWN`; a plain scroll still
  refreshes it so the exit animates the scrolled position.

### Message recall (r20 → r21)

The shipped APK obfuscates `RecyclerView`'s adapter API (`getAdapter`, `registerAdapterDataObserver`
and the observer class have all been renamed), so the mod cannot subscribe to the adapter. Instead,
while a chat is open, an `OnPreDrawListener` samples the visible rows of the largest attached
`RecyclerView` every 120 ms (three picture captures per pass, 12 MB / 512 px cap) and compares them
with the previous pass:

- **Recall for everyone**: the same row starts reading as a tombstone and still sits in the same
  place. The cached picture of the old bubble scatters and fades, then the tombstone picture
  reassembles from the same blocks (`RecallView`, two phases).
- **Rebuilt row**: Messenger sometimes replaces the view instead of rebinding it. A vanished row and
  a fresh tombstone that overlap by half or more (`sameSlot`) are treated as the same recall, so a
  recall made by the other person animates too, with no touch needed.
- **Delete for me**: a row disappears while the list was still, the row was fully inside the list,
  and the user touched the screen less than 10 s ago. Its cached picture shatters and drifts outward
  in one phase, like Telegram. Short receipt rows ("Seen", "typing", "đã xem") are excluded.
- **Stillness** is inferred without `RecyclerView` scroll state: a drag within 700 ms, a row shifting
  more than 3 px between polls, or a list whose bounds changed (keyboard) all postpone animation by
  260 ms. Rows clipped by an edge (`visible == false`) are never animated as deletions.
- Tombstone matching normalises case and Vietnamese diacritics and matches whole words
  (a recall verb plus `tin nhắn`/`message`), so ordinary messages that merely contain the words do
  not fire.
- Rows drawn with hardware bitmaps cannot be copied with `View.draw()`; they keep the tombstone
  (assemble) phase and lose the old-bubble shatter. The sample is skipped instead of falling back to
  a full-window screenshot. The effect is posted after the current pre-draw pass so adding the
  overlay never forces an extra layout in that frame.

### Studio hooks (the only smali changes)

`SettingsActivity` (classes17.dex):

- `buildControls`: right after the `:cond_2` label (after the category grid is built), call
  `CubeDissolveStudio.addTile(this)`.
- `onBackPressed`: call `CubeDissolveStudio.closeIfOpen(this)` first and return when the Cube
  dissolve page was open.
- `updateRestartRow`: after `RestartWaiting.count(…)`, OR in `CubeDissolve.restartPending(this)` so
  the restart bar also reports pending Cube dissolve toggles.

`CubeDissolveStudio.addTile` uses reflection only for the private `categoryList` field; the rest uses
the package-private `SettingsUi` / `SettingsText` API from the same `app.hushmessenger.extension`
package.

## Files

- `src/app/hushmessenger/extension/CubeDissolve.java` — lifecycle hook, snapshot, dust/cube views, settings.
- `src/app/hushmessenger/extension/CubeDissolveStudio.java` — feature tile + Studio page.
- `src-vault/app/hushmessenger/extension/ChatVault.java` — the exact `v1.0.0-vault` `ChatVault`
  (commit `553d8721`) with one added line, `CubeDissolve.install(application);`.
- `src-stub/` — compile-only stubs for `SettingsActivity`, `SettingsUi`, `SettingsText`,
  `StudioControls`; never shipped.
- `patches/apply_patches.py` — the three `SettingsActivity` hooks.
- `patches/build.sh` — end-to-end rebuild.

The later releases' `ChatVault` changes (error log, Studio vault list API) are intentionally not
included: the APK keeps the `v1.0.0-vault` behaviour and has no `ErrorLog` class.

## Build

```bash
export SRC_APK=.../MessengerLM-1.0.0-vault-panic-arm64-v8a.apk
export APKTOOL_JAR=.../apktool.jar
export DEXTOOL_DIR=.../DexTool
export ANDROID_JAR=.../android.jar
export D8_JAR=.../d8.jar
export KEYSTORE=.../messengerlm-noclone.jks
export WORK=.../cubebuild
bash FIXES/CUBE_DISSOLVE/patches/build.sh
```

Only `classes17.dex` (Studio) and `classes18.dex` (new classes) are replaced; the rest of the base
APK is untouched.

## Known limits

- The effect is a screenshot transition, not a real shared-element morph: the chat list stays static
  underneath and the particles/cubes are 2D slices.
- On a slow first draw the chat can appear after the cubes are gone (short white flash). Lower the
  duration or disable one direction.
- Leaving a chat within 600 ms of opening it does not animate: that window is reserved for the
  settling pause Messenger emits during the list → chat transaction.
- Message recall is inferred from the visible rows, not from the message list's adapter: the row
  must be on screen when it changes, and a row whose text is a hardware bitmap (photo/video bubble)
  keeps only the tombstone phase. Detecting "delete for me" also requires the list to be still, so a
  delete performed while the conversation is still scrolling may not animate.
- A video chat-list background (`SurfaceView`) is not captured by `PixelCopy(Window)`, so that area
  can be black in the snapshot. The vault base has no video background feature, so this only matters
  if another build adds one.
- The snapshot is taken on the main thread during `onPause`; expect a few extra milliseconds per
  transition and ~3 MB transient allocation.
- With **Every screen** off the effect only runs for `MainActivity` ↔ `*ThreadViewActivity`. Opening
  a chat from a notification or another entry point without the list in between does not animate.
- Normal chats open as a `*ThreadViewFragment` **inside** `MainActivity`, not as
  `*ThreadViewActivity`. The fragment lifecycle hooks (`onChatResumed` / `onChatPaused`) now cover
  both the msys (`X/1oH`) and legacy (`X/1o7`) fragments, so the chat list → chat and chat → list
  transitions animate even though the activity itself never pauses.
- The suction target for opening a chat exists only when the chat was opened by a tap on the row.
  Notifications, deep links and keyboard shortcuts have no finger position, so the fragments use the
  old outward burst. For a system back gesture the top-left button is scanned; on builds where
  Litho does not expose it as a `View`, a 30dp/28dp corner estimate is used.
- The Studio page has a **Diagnostics** panel (`process`, `installed`, `pause`, `resume`, `decision`,
  snapshot size/age/target, `PixelCopy` error, play info) plus a 64-entry event history (`create`/`start`/`pause`/
  `resume`/`stop`/`destroy` per activity, copy results, play decision). The history survives a Studio
  visit, so the last chat transition can still be inspected without `adb`.

## Verification (static only)

- `javac -source 8 -target 8` against `android.jar` + stubs.
- `d8 --min-api 28`.
- `DexTool asm` classes17; `check_dex.py` → `classes=136 methods=1820 fields=686`, class set
  unchanged.
- `apksigner verify` → `Verifies`, v3 only, `CN=MessengerLM Non-Clone`.
- `aapt2 dump badging` → `com.facebook.orca`, `versionCode=347617610`, `versionName=1.0.0`.
- `unzip -t` OK; `classes18.dex` contains `CubeDissolve`, `CubeDissolve$CubeView`,
  `CubeDissolveStudio`, `CubeDissolveStudio$CubeIconView`.
- Base APK SHA-256 unchanged: `33ae618d…4cfc`.
- No on-device test was possible (signature conflict with the official `com.facebook.orca`).
