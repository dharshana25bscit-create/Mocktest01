# Firebase Integration Setup (Optional)

Eventra runs out of the box in **SQLite Demo Mode** when Firebase configuration is missing.

To enable live **Firebase Authentication** and **Cloud Firestore**:

1. Create a project in the [Firebase Console](https://console.firebase.google.com/).
2. Register an Android app with package name:
   ```text
   com.eventra.app
   ```
3. Download `google-services.json` and place it at:
   ```text
   Eventra/app/google-services.json
   ```
4. Add the Google Services plugin to `Eventra/build.gradle`:
   ```groovy
   id 'com.google.gms.google-services' version '4.4.2' apply false
   ```
5. Enable the plugin and Firebase dependencies in `Eventra/app/build.gradle`:
   ```groovy
   id 'com.google.gms.google-services'

   implementation platform('com.google.firebase:firebase-bom:33.5.1')
   implementation 'com.google.firebase:firebase-auth'
   implementation 'com.google.firebase:firebase-firestore'
   ```
6. Sync Gradle in Android Studio. `FirebaseHelper.isFirebaseConfigured(context)` will automatically detect the active Firebase configuration and switch from **SQLite Demo Mode** to **Firebase Cloud Mode**.
