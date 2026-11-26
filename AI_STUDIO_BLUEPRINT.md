# AI STUDIO FIDELITY BLUEPRINT — KONK!

This repository is pre-optimized for **Google AI Studio** (< 900 files, zero dropped assets, AI-Studio Gradle 9.3.1 + AGP 9.1.1 + SDK 36 + `debugConfig` signing).

## CRITICAL REBUILD RULES (READ FIRST)
1. **DO NOT invent placeholder graphics or audio when real assets exist!**
   - Load the **exact real images, sprites, backgrounds, UI buttons, fonts, and sound effects** already extracted in `app/src/main/assets/` and `app/src/main/res/`.
   - Check `docs/ASSET_AND_MEDIA_MAP.md` for every image's **exact pixel dimensions (`WxH`)**, audio filename, font, and stage/level data file.
2. **Preserve visual style & feel faithfully:**
   - Match the original app's layout structure, colors (`app/src/main/res/values/colors.xml`), strings (`app/src/main/res/values/strings.xml`), decoded layouts (`docs/original_AndroidManifest.xml`), and exact media assets.
3. **Read the decompiled code before coding:**
   - On-device decompiled Java is in `reference_src/`.
   - If GitHub Actions Cloud JADX has finished running, full PC-grade JADX Java is also in `reference_jadx/`.
4. **Keep the Android Gradle build working:**
   - Replace `app/src/main/java/org/chromium/webapk/a300c6563ff73dea7_v2/MainActivity.kt` with the full app implementation.
   - Keep `signingConfigs { create("debugConfig") ... }` pointing to `${rootDir}/debug.keystore`.

## APP & ENGINE SUMMARY
- **App Name:** KONK!
- **Package:** `org.chromium.webapk.a300c6563ff73dea7_v2` (v1, code 1)
- **Detected Runtime:** Native Android (Java / Kotlin)
- **Extracted Audio Files:** 0
- **Extracted Unique Images / Sprites:** 3 (removed 4 duplicate density copies)
- **Extracted Level / Config Data Files:** 0
- **Decompiled App Classes:** 30 (100% exported, 30 obfuscated symbols renamed)
- **Deobfuscated Resource Paths:** 19

