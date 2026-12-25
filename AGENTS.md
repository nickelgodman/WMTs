# AGENTS.md — WMT

## Identity (never change)
- applicationId: `com.famo2004.hampardeh`
- Working repo: `nickelgodman/wmt` (fork of `famo2004/wmt`; upstream is read-only for our token)
- Signing: new release key created for this fork and stored in GitHub Secrets. Public fingerprint (SHA-256): `e4377091628e0839ee20eda47fc9362207a0ff5b249f4d921fa7c44225ca2a20`.
- Key backup: local `~/shen-keys/wmt/release.jks` + `CREDENTIALS.txt` (2026-12-25). Never print passwords.
- Upgrade note: this fork has a different signing key from the original `com.famo2004.hampardeh` release, so replacing the old APK needs one-time uninstall, or the original key must be supplied.

## Non-negotiable rules
1. Never generate, replace or commit a keystore.
2. No debug builds. Releases only when the user asks; tag vX.Y.Z == VERSION_NAME.
3. Never change applicationId, signing config, CI guards, or reuse/move a tag.
4. Ask before each change batch; report after.

## Current state
- Latest release: none in fork. Upstream v1.0.0 exists. Next planned: v1.1.0 Batch 1.
- Stack: Kotlin 2.0.21, Compose BOM 2024.12.01, AGP 8.7.3, Gradle 8.11.1, minSdk 26, targetSdk 35.
- Languages: 33 locales (fa/en authoritative). Fonts: Vazirmatn + Yellowtail. Themes: WMT defaults unchanged.

## Decisions (2026-12-25)
- Keep all WMT features; upgrade Music section with Pixel Player-like capabilities using existing libraries only.
- Strict RTL for new UI; Persian + English strings, other locales via translate script.
- Batch 1: favorites + smart filters, persisted EQ presets/bands/BassBoost/speed, synced LRC lyrics, Pixel-style Now Playing touches.
