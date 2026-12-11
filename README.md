# ComPrioZ 2.0.0 — Native Android source
**Speak. Prioritize. Achieve.** · Developed by Compsavvy Solutions

This archive contains the complete source of the version 2 local-first application, with the original company logo and ComPrioZ CP/checkmark launcher artwork. It is not a compiled APK. Package ID remains `com.compsavvy.comprioz` for update compatibility.

## GitHub build (recommended)
1. Create a private empty GitHub repository, or update your existing source repository on a new branch.
2. Extract the ZIP. Upload/commit the **contents** of the extracted folder, not the ZIP itself. Include the hidden `.github` directory. The workflow must be at `.github/workflows/android.yml` in the **repository root**. GitHub Desktop or Git CLI is recommended to avoid missing hidden files.
3. Ensure `settings.gradle`, `app/`, `tests/`, and `.github/` are in the repository root. The preflight also accepts a single nested project folder, provided the workflow itself remains at the root.
4. Push to `main` or `master`, or choose **Actions → Build ComPrioZ Android → Run workflow**. GitHub Actions quotas and network availability apply.
5. The workflow installs the pinned toolchain, runs standalone Java tests, assembles the debug APK, runs Android unit tests, runs strict lint, verifies the APK signature/package ID and computes SHA-256. Only after all required checks pass, download the `ComPrioZ-APK` artifact from the completed run. It includes `ComPrioZ_v2.0.0-debug.apk` and a checksum.
6. On a failure, download `ComPrioZ-build-diagnostics`. It contains the SDK-install, compile, test and lint logs that were reached, and available Android reports. Fix the first actual exception, not only the final Gradle exit-code message.

### Git CLI (from the extracted root)
```bash
git init
git add .
git commit -m "ComPrioZ 2.0.0"
git branch -M main
git remote add origin YOUR_REPOSITORY_URL
git push -u origin main
```
For an existing repository, use its established clone/branch/remote and do not overwrite its history. The workflow has no account credentials or signing secrets. Debug APKs are for testing only. GitHub Actions may generate a different debug signing key on each run; uninstalling a differently signed prior build removes data unless it was backed up. For stable updates/public distribution, sign release builds with your own securely backed-up release key.

## Pinned build configuration
- Android Gradle Plugin 8.13.0; Gradle 8.13; JDK 17.
- compile SDK 36; Build Tools 35.0.0; target SDK 35; minimum Android 8.0/API 26.
- AndroidX Biometric 1.1.0, AppCompat 1.7.0, Fragment 1.8.5; JUnit 4.13.2.
- Official compatibility reference: https://developer.android.com/build/releases/agp-8-13-0-release-notes
- Biometric reference: https://developer.android.com/reference/androidx/biometric/BiometricPrompt
- No wrapper binary or SDK bundled; the GitHub workflow installs Gradle directly. No dynamic dependency versions.

### Local Android Studio
Install JDK 17, SDK 36 and Build Tools 35.0.0, and Gradle 8.13. Open the project root in Android Studio. Choose the installed Gradle distribution if requested, sync, and run on an emulator or device. Alternatively run:
```bash
gradle --no-daemon :app:assembleDebug
gradle --no-daemon :app:testDebugUnitTest
gradle --no-daemon :app:lintDebug
```
APK output: `app/build/outputs/apk/debug/app-debug.apk`. Use Android Studio's Generate Signed App Bundle or APK wizard for a release build. Keep signing keys private and backed up; never commit them. Install only from trusted sources. This source targets SDK 35; review current Google Play target requirements if publishing there.

## Account and security
- First launch: full name, email, optional phone and company, password and confirmation, local-account consent. Fields are validated. No cloud account, OTP, email verification, login server or recovery service.
- Existing V1 tasks remain in local app storage when updating with the same signing key; users complete local registration on the first V2 launch.
- Settings → Account & security: enable supported enrolled face/fingerprint biometrics (confirm current password and authenticate through Android), set or change a six-to-nine-dot gesture pattern (confirm twice), remove pattern, change password, disable biometrics, lock now.
- Android chooses the available biometric modality. Face unlock requires a supported enrolled Class 2 or Class 3 biometric; some devices only offer fingerprint or no suitable biometric. The app does not use the camera or store face/fingerprint images. On Android 8, biometric compatibility is generally fingerprint only.
- Password and pattern are salted PBKDF2-HMAC-SHA256 verifiers (210,000 iterations), not plaintext. Five failed password/pattern attempts trigger a persistent 60-second cooldown. Android provides its own biometric rate limiting.
- App locks on fresh launch and after one minute in the background, plus manual Lock now. Screenshots/recent-app previews are restricted by FLAG_SECURE. A long external activity (voice provider or file picker) may require unlocking again and retrying that action. A password is always available as fallback.
- This is a local UI access lock, not separately encrypted storage. Tasks/profile use Android app-private storage; rooted/compromised devices are outside this protection. The local pattern has lower entropy than a strong password. Existing enrolled biometrics on the device may unlock this profile after enabling; the app does not identify a particular person or sensor. No remote password recovery; without a working unlock method, clearing app data removes the account and tasks. JSON and CSV exports are unencrypted; store them securely.

## Productivity features
- Native mobile dashboard, responsive rows and scrollable forms; company palette, animated gradient hero, progress animation, tap ripples and mouse hover scaling, animated screen content, light/dark dashboard themes. Touchscreens use tap interactions rather than hover.
- Manual task creation, five priorities, search/filter, deadline and notes, editable workspace/category, bulk text input and Android shared text import. Voice draft confirmation using installed speech service; 19 language choices including device default. Local parser handles basic English time/priority and Marathi/Hindi relative-day/priority words. Device support varies; internet may be required. Not universal AI language interpretation.
- Agenda and top-three priority suggestion, inexact deadline reminders and restart rescheduling; Android notification permission and power-management constraints apply. Notifications hide task text.
- Completion XP, on-time bonus, achievement levels and badges, reversal of XP on reopening; focus countdown; daily/weekly/monthly/yearly/all-time reports, CSV export and JSON backup/restore. Reports reflect current tasks, not immutable history. Focus completion is not a background notification.
- No cloud AI, full recurring scheduling, calendar sync, OCR, PDF/XLSX export, team collaboration or server sync yet. These are not placeholder controls in the app.

## Verification
`tests/results.txt` records the actual 7 voice-parser cases and 12 credential checks that passed locally (compiled with Java 17 language target). The Android SDK/Gradle are unavailable in the creation environment and external SDK download DNS failed. Android compilation, Gradle unit tests, lint, emulator/device and GitHub workflow execution remain unverified. See `QA_AND_BUILD_NOTES.md`. A clean GitHub run and device testing are mandatory before distribution; no claim of error-free software is made.
