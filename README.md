# Obsidian Quick Append (Android)

Android home-screen widget for quickly appending text to an Obsidian note using **Obsidian URI** (`obsidian://`).

## UX

- Add the widget to your home screen.
- Configure it with:
  - **Vault name** (exact; spaces OK)
  - **File path** (vault-relative), e.g. `Inbox/Quick Capture.md`
- Tap the widget → type → **Append**

The app launches an `obsidian://new` URI with `append=true` to append your text to the target note. A trailing newline is added automatically.

## Build / install (personal use)

Open this folder in Android Studio and run the `app` configuration on a connected device / emulator.

This repo intentionally does **not** include the Gradle wrapper JAR; you can generate it locally if you want a `./gradlew` workflow.

