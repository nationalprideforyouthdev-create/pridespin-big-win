# DashGo Premium Android

This folder is reserved for the separate DashGo Android rebuild. The existing PrideSpin web app at the repository root is intentionally untouched.

## Integration plan
- Keep DashGo Android source under `dashgo-android/` only.
- Build the Android APK with a dedicated GitHub Actions workflow in this folder.
- Preserve the original PrideSpin `index.html`, Firebase configuration, and existing workflows.
- DashGo continues to use its third-party H5 service for login, games, wallet and payment processing; this repository does not create or promise withdrawals.

## Safety note
The DashGo provider reportedly asks for a first K20 deposit before withdrawal. This is unverified and is a serious warning sign. Do not pay an unexplained deposit to unlock a displayed balance.

The Android source archive must be extracted into this folder before the APK workflow can be run. No live PrideSpin files have been changed.