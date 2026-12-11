# ComPrioZ 2.0 — Build quality and regression checklist

## Lessons applied from ExpenseDown history
| Earlier problem | Preventive change |
|---|---|
| SDK-install failure before compilation | Explicit SDK 36 and build-tools 35.0.0; check installed android.jar and apksigner; SDK log retained |
| Repository root/nested folder confusion | Preflight finds root or one nested project; actionable missing-file errors; workflow at repository root |
| Combined Gradle command hid the failing phase | Separate assembleDebug, testDebugUnitTest and lintDebug steps; pipefail and stacktrace logs |
| WrongConstant lint errors | Explicit LinearLayout.HORIZONTAL / VERTICAL constants; no numeric orientation literals |
| NewApi theme resource error | API 27 navigation-bar light attribute in values-v27; API 35 edge-to-edge opt-out only in values-v35 |
| Hard to distinguish APK success from full QA success | Verify debug APK package and signature; SHA-256; publish artifact only after strict lint and tests; upload diagnostics always |

## Local results vs pending checks
- PASS: standalone voice parser (7 cases).
- PASS: credential verifier (12 checks, including salt uniqueness, wrong password, malformed input, valid pattern, invalid pattern and pattern verification).
- Pending: Android unit tests (`CoreTest`), complete APK compile, Android lint, device/emulator tests, GitHub execution. Local environment has no SDK/Gradle, DNS lookup for SDK download failed. No APK or signing keys are included.

## Manual acceptance checklist (after successful CI)
- Fresh install: logo, exact ComPrioZ spelling; registration validates name/email/optional phone and password mismatch; back does not bypass account gate.
- First launch after update: existing tasks preserved if package and signing key match; account registration required.
- Password: incorrect attempts, 60-second cooldown, restart during cooldown, correct password after timeout; change password then confirm old no longer works.
- Pattern: short gesture rejected; second draw mismatch restarts enrollment; set six or more nodes, manual lock and unlock; wrong pattern, fallback password, remove pattern.
- Biometrics: device with supported face, device with fingerprint, device with no enrollment, enrollment disabled/changed, cancellation, repeated failures and fallback; verify Android system prompt selects supported modality.
- Lock: manual lock, app restart, return from background after 60 seconds, screen rotation, voice/file picker return, share-intent entry when locked; app task contents not shown before auth.
- Visual: Android 8, 13, 15, 16; small and large phone, large font, landscape, light and dark mode, keyboard opens on registration, touch ripple, mouse hover (optional), navigation/status bar and accessibility using password fallback.
- Tasks: add, edit, search, filter each priority, delete, complete/reopen, XP and reports. Voice: English, Marathi, Hindi and unsupported provider. Verify edited transcripts before save.
- Deadline notification with permission granted and denied, process restart, device reboot, no task title in notification. Inexact alarm timing may vary.
- Agenda, focus timer, CSV and JSON export/import, reject invalid backup, verify restore confirmation and persistence.
- Release: sign with owner's release key, verify signature, test upgrade from prior signed version with data retained. Debug build is not a release build.
