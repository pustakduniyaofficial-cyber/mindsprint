# MindSprint Android app

This project packages the `index.html` MindSprint app in a lightweight Android WebView. When online, the app loads the latest version from GitHub Pages; if the site is unavailable, it falls back to the HTML bundled in the APK. Optional sponsor links open in the device browser.

Updates to the game HTML published on GitHub Pages appear in the Android app on its next launch. Changes to the Android wrapper itself require a new APK release.

The uploaded MindSprint icons are used for the Android launcher and the website's installable-app manifest.

## Download

Download the latest APK directly from [GitHub Releases](https://github.com/pustakduniyaofficial-cyber/mindsprint/releases/latest/download/MindSprint.apk). Android may ask you to allow installs from your browser or file manager.

## Build

The APK is built automatically when a version tag such as `v1.0.0` is pushed. To build locally, use JDK 17, Android SDK 35, and Gradle 8.9:

```sh
gradle assembleDebug
```

The build copies the root `index.html` into the app assets, so the web app remains the single source of truth.
