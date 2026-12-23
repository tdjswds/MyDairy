BUILD THE APK

A) GitHub (no software to install)
 1. Create a new repository on github.com.
 2. Unzip, then "Add file > Upload files" and drag in everything inside DayDiary.
 3. The .github folder is hidden on some computers. If it did not upload, use
    "Add file > Create new file", name it .github/workflows/build-apk.yml and
    paste in the contents of that file.
 4. Open the Actions tab, wait for "Build APK" to finish, open the run and
    download DayDiary-apk. Unzip it to get app-debug.apk.

B) Android Studio
 Open the DayDiary folder, then Build > Build APK(s).

INSTALL (Android 10 or later)
 Copy the APK to the phone, tap it, and allow installation from that source.

Entries are stored only on the phone. Uninstalling the app deletes them.
