# Insignia F40 — tvOS Custom Edition 27.3

Native Android TV / Fire TV launcher with a tvOS-inspired UI. The project includes six layout presets, installed TV app discovery, D-pad focus, long-press app actions, persistent app rename/order/hide state, custom icon import, custom wallpaper import, home and TV Settings shortcuts, screen-time profile settings, and an in-app tvOS setup/installer screen.

## Household screen-time schedule

All cutoff times are America/Los_Angeles (Pacific Time), as recorded for the household:
- Baby Dave: 3:00 PM daily; no extension.
- Kenari: 6:00 PM daily; no extension.
- Mommy: 2:00 AM daily; a Mommy-only extension may be set to 3:00 AM or 4:00 AM.
- Mommy controls the household profiles from Settings → Screen-time profiles.

Important limitation: this is app-level enforcement. Android/Fire OS does not allow an ordinary third-party app to enforce a device-wide lock after its process is stopped, nor reliably block the system Home button, uninstall, alternate profiles, or other apps. Fire TV firmware may not expose third-party default Home selection. For fully authoritative household device restrictions, use the TV/streamer's supported parental controls or supervised account controls in addition to this app. The app does not claim device-administrator or system privileges.

## Build and release

GitHub Actions builds the debug APK and source ZIP. A successful run publishes a GitHub Release tagged `27.3`. The APK size depends on compiler output, resources and dependencies; 69.7 MB is a target request, not a build guarantee. This app is an Android launcher inspired by tvOS; it is not Apple's tvOS and cannot be installed on Apple TV hardware.
