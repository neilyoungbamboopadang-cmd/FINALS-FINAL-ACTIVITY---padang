# FINALS FINAL ACTIVITY – Android (Java) + Firebase Realtime Database

## Open the project
Android Studio → **File → Open** → select the `FINALS_FINAL_ACTIVITY` folder (the one containing `settings.gradle.kts`).
Wait for Gradle sync. Needs JDK 17 (Android Studio's bundled JDK is fine). If Android Studio offers to upgrade AGP/Gradle, you can accept.

## Add your Firebase config (required)
1. https://console.firebase.google.com → create a project.
2. **Build → Realtime Database → Create Database → Start in test mode** (do this FIRST).
3. Project settings → **Add app → Android**, package name: `com.example.firebaseentries`.
4. Download `google-services.json` and put it in the `app/` folder (next to `app/build.gradle.kts`).
   If you downloaded it before creating the database, download it again.
5. Database **Rules** tab (testing only):
```
{ "rules": { ".read": true, ".write": true } }
```
Without `google-services.json` the build fails with "File google-services.json is missing".

If your database URL ends in a region (e.g. `.asia-southeast1.firebasedatabase.app`), change the line in `MainActivity.java` to
`FirebaseDatabase.getInstance("https://<project>-default-rtdb.<region>.firebasedatabase.app").getReference("entries");`

## Changing the package name
Change it in: the Java files' `package` line + folder, `namespace` and `applicationId` in `app/build.gradle.kts`, and Firebase.

## What to record
Launch → enter text in both fields → submit (toast, fields clear) → repeat several times → tap VIEW → records show in the list.
