<img src="https://github.com/d4rken-org/sdmaid-se/raw/main/.assets/banner.png" width="400" alt="Banner">

# SD Maid 2/SE (Fluent Glass Edition)

[![Build APK](https://github.com/MDYOUSUF20007-oss/sdmaid-se/actions/workflows/build-apk.yml/badge.svg)](https://github.com/MDYOUSUF20007-oss/sdmaid-se/actions/workflows/build-apk.yml)
[![Code tests & eval](https://github.com/MDYOUSUF20007-oss/sdmaid-se/actions/workflows/code-checks.yml/badge.svg)](https://github.com/MDYOUSUF20007-oss/sdmaid-se/actions/workflows/code-checks.yml)

> _**Fork of [d4rken-org/sdmaid-se](https://github.com/d4rken-org/sdmaid-se) featuring a Fluent Glass UI overhaul, glassmorphic navigation & cards, and enhanced theming.**_

## What's New in This Fork

* **Fluent Glass UI & Theming:** Translucent glassmorphic surfaces (`FluentGlassColors`, `GlassModifiers`), floating glass navigation bar, glass tool cards, permission cards, storage breakdown bar, and confirmation sheets.
* **Automated APK Builds:** Every push to `main` (or manual trigger) builds a downloadable `Foss Debug` APK in [GitHub Actions](https://github.com/MDYOUSUF20007-oss/sdmaid-se/actions/workflows/build-apk.yml).

## Download APK

1. Open the **[Actions](https://github.com/MDYOUSUF20007-oss/sdmaid-se/actions/workflows/build-apk.yml)** tab on this repository.
2. Click the latest **Build APK** workflow run.
3. Scroll down to **Artifacts** and download `sdmaid-se-foss-debug-apk`.

## Install via ADB (Windows)

Make sure **USB Debugging** is enabled on your Android device and [Android Platform Tools (`adb`)](https://developer.android.com/tools/releases/platform-tools) is installed and available in your `PATH`.

### PowerShell

```powershell
# 1. Verify your device is connected and authorized
adb devices

# 2. Install a downloaded APK (after extracting sdmaid-se-foss-debug-apk.zip)
adb install -r "path\to\app-foss-debug.apk"

# --- OR build from source and install directly ---
.\gradlew.bat :app:assembleFossDebug
adb install -r ".\app\build\outputs\apk\foss\debug\app-foss-debug.apk"

# (Optional) Launch the app
adb shell monkey -p eu.darken.sdmse -c android.intent.category.LAUNCHER 1
```

### CMD (Command Prompt)

```cmd
:: 1. Verify your device is connected and authorized
adb devices

:: 2. Install a downloaded APK (after extracting sdmaid-se-foss-debug-apk.zip)
adb install -r "path\to\app-foss-debug.apk"

:: --- OR build from source and install directly ---
gradlew.bat :app:assembleFossDebug
adb install -r "app\build\outputs\apk\foss\debug\app-foss-debug.apk"

:: (Optional) Launch the app
adb shell monkey -p eu.darken.sdmse -c android.intent.category.LAUNCHER 1
```

[SD Maid SE](https://github.com/d4rken-org/sdmaid-se) (AKA SD Maid 2) is a file management tool for Android that
specialises in maintenance. Its core purpose is freeing up space and removing unwanted data.

Features include:

* Removing data that belongs to apps that are no longer installed (CorpseFinder)
* Deleting expendable files, e.g. caches (AppCleaner)
* User configurable filters for random files (SystemCleaner)
* Scheduling actions (Scheduler)
* Controlling/disabling apps (AppControl)
* Storage overview (StorageAnalyzer)
* Find duplicate data (Deduplicator)
* Image compression (Media Squeeze)
* Swipe assisted deletion (Swiper)
* Root and ADB access (Porter or Shizuku) support

[SD Maid SE](https://github.com/d4rken-org/sdmaid-se) is the successor
to [SD Maid](https://play.google.com/store/apps/details?id=eu.thedarken.sdm). A complete rewrite, optimized for newer
Android versions, with a focus on [SD Maid's](https://play.google.com/store/apps/details?id=eu.thedarken.sdm) most
popular features. More details about SD Maid vs SD Maid SE can be found in
the [FAQ](https://sdmse.darken.eu/faq).

## Download

| Source                                                                                 | Status                                                                                                                                                                                                                          |
|----------------------------------------------------------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| [Google Play (Release)](https://play.google.com/store/apps/details?id=eu.darken.sdmse) | ![https://play.google.com/store/apps/details?id=eu.darken.sdmse](https://img.shields.io/endpoint?color=green&logo=google-play&logoColor=green&url=https%3A%2F%2Fplay.cuzi.workers.dev%2Fplay%3Fi%3Deu.darken.sdmse%26gl%3DUS%26hl%3Den%26l%3DGoogle%2520Play%2520(Release)%26m%3D%24version) |
| [Google Play (Open Testing)](https://play.google.com/apps/testing/eu.darken.sdmse)     | ![https://play.google.com/apps/testing/eu.darken.sdmse](https://img.shields.io/badge/Open%20Test%20Track%20-%20Google%20Play?logo=googleplay&logoColor=googleplay&label=Google%20Play)                                                                                              |
| [Github (Release)](https://github.com/d4rken-org/sdmaid-se/releases)                   | ![https://github.com/d4rken-org/sdmaid-se/releases](https://img.shields.io/github/v/release/d4rken-org/sdmaid-se?display_name=release&logo=github&label=GitHub%20(Release)) ![](https://img.shields.io/github/downloads/d4rken-org/sdmaid-se/latest/total?label=%20)            |
| [Github (Pre-Release)](https://github.com/d4rken-org/sdmaid-se/releases)               | ![https://github.com/d4rken-org/sdmaid-se/releases](https://img.shields.io/github/v/release/d4rken-org/sdmaid-se?include_prereleases&display_name=release&logo=github&label=GitHub%20(Pre-Release)) |
| [F-Droid (Main Repo)](https://f-droid.org/en/packages/eu.darken.sdmse/)                | ![https://f-droid.org/en/packages/eu.darken.sdmse/](https://img.shields.io/f-droid/v/eu.darken.sdmse?logo=f-droid&label=f-droid%20(latest))                                                                                                                                     |
| [F-Droid (IzzyOnDroid)](https://apt.izzysoft.de/packages/eu.darken.sdmse/)             | ![https://apt.izzysoft.de/packages/eu.darken.sdmse/](https://img.shields.io/endpoint?url=https://apt.izzysoft.de/fdroid/api/v1/shield/eu.darken.sdmse&label=IzzyOnDroid%20(latest))                                                                                              |

To verify the authenticity of a downloaded APK, see [SECURITY.md](./SECURITY.md).

## Support the project

SD Maid has no ads and doesn't sell your data.

Development is financed by individual user contributions, i.e. you buying the upgrade on Google Play or becoming a
sponsor ❤️.

* Upgrade to **SD Maid SE Pro** on [Google Play](https://play.google.com/store/apps/details?id=eu.darken.sdmse)
* [Become a sponsor](https://github.com/sponsors/d4rken) on GitHub
* [Buy me a coffee](https://buymeacoffee.com/tydarken) ☕

## Get help

* [Github Discussions](https://github.com/d4rken-org/sdmaid-se/discussions)
* [Discord](https://discord.gg/8Fjy6PTfXu)
* [Documentation](https://sdmse.darken.eu/) and [FAQ](https://sdmse.darken.eu/faq)

## Screenshots

<img src="https://github.com/d4rken-org/sdmaid-se/raw/main/fastlane/metadata/android/en-US/images/phoneScreenshots/1_dashboard.png" width="100"><img src="https://github.com/d4rken-org/sdmaid-se/raw/main/fastlane/metadata/android/en-US/images/phoneScreenshots/2_appcleaner.png" width="100"><img src="https://github.com/d4rken-org/sdmaid-se/raw/main/fastlane/metadata/android/en-US/images/phoneScreenshots/3_corpsefinder.png" width="100"><img src="https://github.com/d4rken-org/sdmaid-se/raw/main/fastlane/metadata/android/en-US/images/phoneScreenshots/4_systemcleaner.png" width="100"><img src="https://github.com/d4rken-org/sdmaid-se/raw/main/fastlane/metadata/android/en-US/images/phoneScreenshots/5_deduplicator.png" width="100"><img src="https://github.com/d4rken-org/sdmaid-se/raw/main/fastlane/metadata/android/en-US/images/phoneScreenshots/6_appcontrol.png" width="100"><img src="https://github.com/d4rken-org/sdmaid-se/raw/main/fastlane/metadata/android/en-US/images/phoneScreenshots/7_analyzer.png" width="100"><img src="https://github.com/d4rken-org/sdmaid-se/raw/main/fastlane/metadata/android/en-US/images/phoneScreenshots/8_scheduler.png" width="100">

## License

SD Maid SE's code is available under a GPL v3 license, this excludes:

* SD Maid SE icons, logos, mascots, marketing materials and assets.
* SD Maid SE animations and videos.
* SD Maid SE documentation.
* Google Play screenshots.
* Google Play texts & descriptions.
* Translations.

## Thanks

* Thanks to [crowdin.com](https://crowdin.com/) for supporting open-source projects
