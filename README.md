# MindSprint Android app

This project packages the `index.html` MindSprint app in a lightweight Android WebView. The app runs offline; optional sponsor links open in the device browser.

## Download

Install the APK attached to the latest [GitHub Release](https://github.com/pustakduniyaofficial-cyber/mindsprint/releases). Android may ask you to allow installs from your browser or file manager.

## Build

The APK is built automatically when a version tag such as `v1.0.0` is pushed. To build locally, use JDK 17, Android SDK 35, and Gradle 8.9:

```sh
gradle assembleDebug
```

The build copies the root `index.html` into the app assets, so the web app remains the single source of truth.
