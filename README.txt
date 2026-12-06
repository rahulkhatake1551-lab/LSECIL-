LSECIL Energy – Android app (WebView wrapper)
1. Install Android Studio (free), choose File > Open and select this folder.
2. Let Gradle sync, then Build > Build APK(s). APK: app/build/outputs/apk/debug/
3. Copy the APK to your phone and install (allow "install unknown apps").
Data is stored on the phone. CSV downloads go to the Downloads folder. Print saves as PDF.
Charts need internet on first open (Chart.js is loaded from cdnjs); tables, cards and data entry work offline.
To update the dashboard later, replace app/src/main/assets/index.html and rebuild.
