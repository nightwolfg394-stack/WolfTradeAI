# WOLF TRADE AI — Android starter project

This is the first Android project scaffold for WOLF TRADE AI.

## What is included
- Native Android app written in Kotlin.
- Dark dashboard screen with planned EMA 9/21, RSI, VWAP, volume and options-data modules.
- GitHub Actions workflow that builds a debug APK and uploads it as an artifact.

## Important limitations in Version 1.0
- No live NSE/NIFTY feed is connected.
- No live option-chain / OI / Greeks data is connected.
- No buy/sell recommendations or order placement.
- The dashboard is an initial app shell; indicator calculations and verified data integration are future steps.

## Build on GitHub
1. Upload the *contents* of this project folder to the root of your `WolfTradeAI` repository (not just this ZIP).
2. Commit the files to the `main` branch.
3. Open the repository's **Actions** tab.
4. Select **Build Android APK** and run the workflow, or wait for the push workflow.
5. Open the completed workflow run and download the `WolfTradeAI-debug-apk` artifact.

## Build locally
Open this folder in Android Studio and let Gradle sync. Then run the `assembleDebug` Gradle task.

Package: `com.wolftradeai.app`
Minimum Android version: Android 6.0 (API 23)
