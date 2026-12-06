LSECIL Energy – Android app (WebView wrapper)
1. Install Android Studio (free), choose File > Open and select this folder.
2. Let Gradle sync, then Build > Build APK(s). APK: app/build/outputs/apk/debug/
3. Copy the APK to your phone and install (allow "install unknown apps").
Data is stored on the phone. CSV downloads go to the Downloads folder. Print saves as PDF.
Charts need internet on first open (Chart.js is loaded from cdnjs); tables, cards and data entry work offline.
To update the dashboard later, replace app/src/main/assets/index.html and rebuild.

No Android Studio? Build the APK online (free):
1. Create a free account at github.com and a new private repository.
2. Upload ALL files of this folder (including the hidden .github folder) to the repository's main branch.
3. Open the Actions tab > "Build APK" > Run workflow. After about 5 minutes open the finished run and download "LSECIL-Energy-APK" (a zip containing app-debug.apk).
