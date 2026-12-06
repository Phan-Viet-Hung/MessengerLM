# MessengerLM Reverse

Reverse-engineered `messengerlmv100modmenu.apk` (MessengerLM / Mod Menu on Facebook Messenger 588.1.0.66.98, `com.messenger.lovemeizu`).

This repo publishes **all local reverse-engineering output** originally in `MessengerLM_Reverse`, plus the complete HushMessenger code. See `MODMENU_HushMessenger/MODMENU_REPORT_VI.md` and `MODMENU_HushMessenger/MODMENU_CLASS_INDEX.txt` for the mod breakdown. `APK_RESOURCES/` is decoded with apktool.

## Where the code is

- **`HUSHMESSENGER_FULL/`** — complete HushMessenger package:
  - `decompiled_apk/` — 188 Java files decompiled from the modded APK (171 Hush + 17 Studio/Settings)
  - `base_class_hook/X/C1zg.java` — stock class replaced by the mod (classes16.dex)
  - `upstream_source_v0.31.0/` — full upstream source, 721 files (Gradle, patches, extensions)
- **`FULL_DECOMPILE/`** — full jadx output of `classes15.dex`, `classes16.dex`, `classes17.dex` and the decoded `manifest.xml`
- **`MODMENU_HushMessenger/`** — reports, class index, feature/patch catalogs, upstream zip, decompiled subset, licenses
- **`APK_RESOURCES/`** — apktool-decoded resources, assets, native libs and manifest

## Push notifications

The original attached APK is a **renamed clone** (`com.messenger.lovemeizu`, base `com.facebook.orca`).
HushMessenger documents that push notifications may not reach a clone, and Meta push registration is
tied to the original package name, which no Android permission can change.

A fixed, **non-renamed** build (`com.facebook.orca`, same mods, re-signed) is published in
[Releases](https://github.com/Phan-Viet-Hung/MessengerLM/releases/tag/v1.0.0-noclone). See
[`FIXES/NOTIFICATIONS/`](FIXES/NOTIFICATIONS/README.md) for the analysis, code evidence, install
steps and the ADB scripts (`check_thong_bao.sh` / `fix_thong_bao.sh`). The signing key is stored in
`FIXES/NOTIFICATIONS/SIGNING/` so future builds can update the app in place.

A later build adds a PIN/biometric **chat vault** and flip-to-hide **panic hide** without
adding manifest components: `classes18.dex` plus five hooks in the existing DEX files.
See [`FIXES/VAULT_PANIC/`](FIXES/VAULT_PANIC/README.md) and the
[`v1.0.0-vault`](https://github.com/Phan-Viet-Hung/MessengerLM/releases/tag/v1.0.0-vault)
release.

Copyright: original Messenger app is (c) Meta; HushMessenger and added mods retain original licenses. Nothing here is relicensed.
