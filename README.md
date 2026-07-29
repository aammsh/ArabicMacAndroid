# Arabic Mac — Android External Keyboard Layout

An Android app that adds an **Arabic (Mac)** physical-keyboard layout, so an
external/Bluetooth keyboard behaves like the Arabic layout on macOS.

The layout name shown in **Settings → System → Languages & input → Physical
keyboard** is **Arabic Mac**, and the app itself is also named **Arabic Mac**.

## How it works

Android lets apps ship physical-keyboard layouts as a Key Character Map
(`.kcm`) declared via a `BroadcastReceiver` that answers
`android.hardware.input.action.QUERY_KEYBOARD_LAYOUTS`. There is no launcher
activity — the app only provides the layout to the system.

Key files:

- `app/src/main/res/raw/keyboard_layout_arabic_mac.kcm` — the layout mapping.
- `app/src/main/res/xml/keyboard_layouts.xml` — declares the layout and its label.
- `app/src/main/res/values/strings.xml` — the display name (`Arabic Mac`).
- `app/src/main/AndroidManifest.xml` — registers the receiver.

## Build

The APK is built automatically by GitHub Actions on every push to `main`
(`.github/workflows/build-apk.yml`). The built APK is available:

- as a workflow **artifact** (`ArabicMac-apk`) on each run, and
- as the **`latest` release** asset `ArabicMac.apk`.

To build locally (Android SDK + JDK 17 required):

```bash
gradle :app:assembleDebug
# output: app/build/outputs/apk/debug/app-debug.apk
```

## Install & use

1. Install `ArabicMac.apk` (allow installing from unknown sources).
2. Connect the external keyboard.
3. Settings → System → Languages & input → Physical keyboard → pick your
   keyboard → set layout to **Arabic Mac**.

## Credits

Generated from and compatible with the package produced by
[ExKeyMo](https://github.com/ris58h/ExKeyMo) by ris58h. Package id:
`ris58h.exkeymo_keyboard_layout`.
