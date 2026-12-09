# Aero Glass

A lightweight Android home screen with a searchable list of installed apps.
It uses Android's native views and has no runtime dependencies.

## Compatibility

- The Oppo A15s ships with Android 10 (API 29); the itel P55 5G ships with
  Android 13 (API 33). Both are supported by this Android 10+ launcher.
- Target Android version: Android 15 (API 35). This does not raise the
  Android 10 minimum.
- For older, lower-powered phones, the interface uses native views,
  density-independent spacing, and a virtualized app list, with no runtime
  dependencies, blur effects, or background services.

## Build

Install JDK 17 and Android SDK Platform 35, then run:

```sh
./gradlew assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`.
Install it on a device with `adb install -r app/build/outputs/apk/debug/app-debug.apk`.
Open Aero Glass and tap **Choose default Home app** to set it as the device's
home screen.

GitHub Actions builds the debug APK on pushes, pull requests, or manual runs.
Download it from the `aero-glass-debug` workflow artifact.

The existing decoded APK files are retained as-is; the buildable app is the
independent clean-room implementation in `app/`.
