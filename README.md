# Aero Glass

A lightweight Android home screen with a searchable list of installed apps.
It uses Android's native views and has no runtime dependencies.

## Compatibility

- Minimum Android version: Android 10 (API 29), including the Oppo A15s.
- Target Android version: Android 15 (API 35), including the itel P55 5G.
- The interface uses density-independent spacing and a virtualized native app
  list to work well on 720p phone displays without loading a UI framework.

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
