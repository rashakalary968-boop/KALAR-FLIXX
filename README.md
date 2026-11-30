# KALAR FLIX — Android visual-match build

This is a native Android/Kotlin project. The two supplied reference screenshots are used as the exact visual surfaces:
- `login_reference.jpg` — login screen from the supplied image.
- `home_reference.jpg` — home screen from the supplied image.

## Current behavior
- Opens on the reference login screen.
- Username and password are native editable fields positioned over the screenshot.
- LOGIN checks that both fields are filled, then opens the home reference screen.
- Profile/back hotspot returns to login.

## Important limitations
This is the visual/native front-end foundation only. Authentication is not real yet: no server, database, account creation, movie API, streaming URLs, downloads, Telegram key-request endpoint, or push notifications are configured. The filled login currently advances locally and must not be treated as secure authentication. These services can be connected after you provide server/API details.

## Build APK
Open this folder in Android Studio and build `app` > `assembleDebug`, or push to GitHub and run the **Build KALAR FLIX APK** workflow. APK output: `app/build/outputs/apk/debug/app-debug.apk`.
