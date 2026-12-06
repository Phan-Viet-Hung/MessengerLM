# MessengerLM Studio Chat Vault + chat-list Liquid Glass

New APK source lives here. Builds on `FIXES/VAULT_PANIC` `MessengerLM-1.0.0-vault-panic-arm64-v8a.apk`. Original `messengerlmv100modmenu.zip` / `messengerlmv100modmenu.apk` and the base vault APK are never modified; output is a new APK.

## What this adds

### Chat Vault inside MessengerLM Studio
- Native MessengerLM Studio section `Chat Vault`, rendered with `SettingsUi` panels, buttons, toggles and `StudioControls.GlassSlider` styling. Not a separate dialog requirement.
- Uses existing `ChatVault` encrypted store in `app.hushmessenger.extension.ChatVault`.
- Shows vaulted chats, `Open vault`, `Lock now`, `Remove`, `Panic hide` toggle.
- Panic hide remains available from chat long-press menu.
- Long-press a chat → `Move to vault` / `Remove from vault` remains.
- Package stays `com.facebook.orca`, versionCode `347617610`, versionName `1.0.0`, arm64-v8a; no clone package rename, so push notifications are not renamed away.

### Chat-list image/video/Liquid Glass
- MessengerLM Studio section `Chat list background & Liquid Glass`.
- Choose image, video, Liquid Glass, or none.
- Image picker `ACTION_OPEN_DOCUMENT image/*`, video picker `ACTION_OPEN_DOCUMENT video/*`.
- Selected media copied to app internal `files/inbox_look_image` / `files/inbox_look_video`. Request codes `7111` / `7112` handled by `SettingsActivity.onActivityResult` → `InboxLook.pictureResult`.
- Video loops silently; image center-crops.
- Opaque theme backgrounds on root/descendants cleared so backdrop shows.
- Hook at `TabSwipe.wrap(View,Object)` for `X.1jY` (`M4TabNavigationFragment`) home root; attaches background + glass.
- `InboxLook.attach` adds background at index 0 and glass on top.

### Liquid Glass controls
Adjustable sliders, Studio `GlassSlider`:
- Glass strength (`inbox_glass_strength`, default `100`, 0..100)
- Scattering / refraction (`inbox_scattering`, default `35`, 0..100)
- Transparency (`inbox_transparency`, default `18`, 0..90)
- Depth (`inbox_depth`, default `12`, 0..100)
- Border on/off (`inbox_border`, default `true`)

Each slider has a per-slider restore-default button; `Restore glass defaults` restores all. Glass uses `RenderEffect` blur when available plus `InboxLook.ChatGlassView` tint/sheen/scattering/depth/border.

### Editable presets / auto suggestions
- Built-in suggestions: `Clear glass`, `Frosted`, `Deep`, `Minimal`.
- `Save current preset` saves editable custom preset in prefs `hushmessenger` `inbox_custom_presets`.
- Applying a preset updates all glass keys and reapplies to attached views.
- Prefs store `messengerlm`? No: `hushmessenger`, separate from Studio `messengerlm_studio`.

### Facebook app switch
- Patch `IabStrategy.AnX` before `MessengerBrowserLauncher.A0M`.
- `FacebookAppSwitch.open(Context,Uri)` launches native `com.facebook.katana` with `ACTION_VIEW`, `setPackage("com.facebook.katana")`, `CATEGORY_BROWSABLE`, `FLAG_ACTIVITY_NEW_TASK`, preserving target URI and `messengerlm_original_url` extra.
- Falls back to `PackageManager.getLaunchIntentForPackage("com.facebook.katana")`; if no Facebook app, falls back to original Messenger IAB `IabStrategy`.
- `com.facebook.katana` is already in manifest `<queries>` in vault build.

### Error log in MessengerLM Studio Info
- `ErrorLog.java` adds a native section `Error log` / `Nhật ký lỗi` on `SettingsActivity` `appContent`, in **Info / `Thông tin` (`app`)** tab.
- Records swallowed `Throwable`s from `ChatVaultStudio`, `InboxLook`, `ChatVault`, `FacebookAppSwitch`, plus uncaught `Thread.UncaughtExceptionHandler`, to `files/messengerlm-errors.log`.
- Mirrors `android.util.Log.e("MessengerLM", ...)`. `adb logcat -s MessengerLM`.
- Native buttons `View log`, `Copy`, `Share`, `Clear`, `Record test entry`. `Share` sends `ACTION_SEND text/plain` with package/version/Android/device + log.
- Best-effort `redact` for `password`, `token`, `oauth`, `api_key`, `secret`, `keystore`, `gho_`, `ghp_`, `github_pat_`. Review before sending; no `adb bugreport` by default.
- `ChatVault.init` calls `ErrorLog.attach`; `ErrorLog.addSection` calls `attach`.

### Litho/X.4w3 NPE guard
- `InboxLook.clearOpaque` no longer clears `ImageView` backgrounds. `X.1SD` extends `X.4w3` (SwipeRefreshLayout); `X.4w3.setEnabled(false)` → `X.4w3.A07()` calls `A0A.getBackground().setAlpha(255)` on `X.1j6`. Clearing `X.1j6` `ShapeDrawable` caused `NullPointerException`.
- `X.4w3.A07` also null-checks `A0A.getBackground()` before `Drawable.setAlpha(255)`, so an absent background cannot crash Litho.

## Sources
- `src/app/hushmessenger/extension/FacebookAppSwitch.java`
- `src/app/hushmessenger/extension/ErrorLog.java`
- `src/app/hushmessenger/extension/ChatVaultStudio.java`
- `src/app/hushmessenger/extension/InboxLook.java`
- `FIXES/VAULT_PANIC/src/app/hushmessenger/extension/ChatVault.java` (public API additions)
- `patches/apply_patches.py` (smali hooks: `SettingsActivity`, `StudioAppearance` call-site, `TabSwipe`, `IabStrategy`)
- `patches/build.sh`
- `src-stub/` compile stubs only; stubs are not shipped in DEX.

## Build
```bash
SRC_APK=MessengerLM-1.0.0-vault-panic-arm64-v8a.apk \
APKTOOL_JAR=apktool.jar \
DEXTOOL_DIR=/path/to/DexTool \
ANDROID_JAR=android-35.jar \
D8_JAR=d8.jar \
KEYSTORE=messengerlm-noclone.jks \
WORK=studio-chatlist-build \
bash FIXES/STUDIO_CHATLIST/patches/build.sh
```

Output `studio-chatlist-build/apk/MessengerLM-1.0.0-studio-chatlist-log-arm64-v8a.apk`. `zipalign -p -f 4`, `apksigner sign --v2 --v3`, `apksigner verify`. Signed `CN=MessengerLM Non-Clone`; not renamed `com.facebook.orca`.

## Verification (this session)
- `javac` source 8 + `d8 --min-api 28`.
- `DexTool asm` classes17/classes6/classes18.
- `apksigner verify --verbose --print-certs`: `Verifies`, v3 true, `CN=MessengerLM Non-Clone`.
- `aapt2 dump badging`: `name='com.facebook.orca' versionCode='347617610' versionName='1.0.0'`.
- APK contains `classes17.dex`, `classes6.dex`, `classes18.dex`; original 17 ChatVault classes preserved; no stub classes in DEX.
- Original APK untouched.

## Limits
- No on-device/adb install test in this environment (signed `com.facebook.orca` conflicts; no root/adb). Cannot verify visual chat-list transparency, video playback, Facebook hand-off or push delivery on device.
- Liquid Glass is Studio-consistent custom rendering; not a pixel-perfect native `LiquidGlassTabsView` for chat list. `RenderEffect` blur requires Android 12+; fallback glass draws without blur.
- Image/video background correctness depends on Messenger view hierarchy; opaque background clearing is heuristic.
- Facebook native launch requires `com.facebook.katana` installed; if not, falls back to Messenger IAB. Original Facebook appswitch behavior retained when `FacebookAppSwitch.open` returns false.
