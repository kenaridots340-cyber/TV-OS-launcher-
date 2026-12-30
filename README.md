# Insignia F40 — tvOS 27.2 Custom Edition

[![Open the clickable home screen](docs/insignia-f40-clickable.svg)](index.html)

**[Open the clickable project preview](index.html)**

Android TV / Fire TV launcher inspired by the supplied Insignia F40 artwork. Includes a remote-friendly home screen, launcher shortcuts, a wallpaper gallery screen, settings screen, and a built-in Android WebView browser with Google Search/address entry/back/forward navigation. Designed for a 1920 × 1080 Full HD presentation. The Jet Black 2012 Kia Carnival / Kia Sedona is represented as the household car.

## Build
GitHub **Actions → Build Insignia F40 APK → Run workflow**. The workflow compiles `app-debug.apk` and creates a source ZIP, then uploads both as the `Insignia-F40-tvOS-Custom-Edition` artifact. The APK uses Android's standard debug signing and is for personal testing.

Target: Android TV / Fire TV, API 23+. Fire OS remains installed. Whether the launcher can become the default HOME app is device/firmware-dependent. This is not Apple's tvOS and cannot install on Apple TV HD. The browser uses Android System WebView, not Safari or Apple's WebKit engine. Some app tiles require the corresponding Android package to be installed.
