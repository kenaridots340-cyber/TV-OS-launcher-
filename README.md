# Insignia F40 — tvOS-inspired Android TV launcher

## Version 27.3
This is a native Android/Fire TV launcher inspired by the supplied design references. It is not Apple tvOS and cannot replace the Fire OS system shell unless the device firmware exposes a supported default Home selection.

## Household screen-time profile feature
Configured Pacific-time schedules:
- Baby Dave: 3:00 PM, no extension.
- Kenari: 6:00 PM, no extension.
- Mommy: 2:00 AM, with an in-app extension setting up to 4:00 AM.

The 27.3 app implements an in-launcher cutoff screen with a periodic foreground check and Mommy-only extension control. **This is not system-wide enforcement.** Android/Fire OS does not let an ordinary third-party launcher forcibly lock the entire device, stop other apps, or reliably seize the Home button. A real household-wide cutoff must also be configured in Fire TV/Amazon parental controls or a parent-managed device-control feature. Do not treat the in-app lock as a substitute for OS-level parental controls.

## Other features
- Six selectable launcher layouts.
- Installed TV app discovery and launching.
- Remote focus navigation and app long-press menu.
- Rename, hide, move and custom icon assignments.
- Custom wallpaper import via Android document picker.
- Launcher settings and Android TV settings shortcuts.
- Android TV / Fire TV target, Full HD interface.

## Build and release
GitHub Actions builds a debug-signed test APK and source ZIP. On success, the workflow publishes both as assets for GitHub Release tag `27.3`. Debug signing is suitable for sideload testing, not a trusted public production distribution.
