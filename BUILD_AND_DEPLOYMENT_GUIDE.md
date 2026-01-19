# Kyduka Gateway Android App - Build and Deployment Guide

## Overview
This guide provides step-by-step instructions for building, testing, and deploying the Kyduka Gateway Android app.

## Prerequisites

### Software Requirements
1. **Android Studio** (Latest stable version - Arctic Fox or newer)
   - Download from: https://developer.android.com/studio
2. **Java Development Kit (JDK) 8 or higher**
3. **Android SDK** with the following components:
   - Android API Level 23 (Android 6.0) - Minimum
   - Android API Level 34 (Android 14) - Target
   - Android SDK Build-Tools
   - Android Emulator (for testing)

### Hardware Requirements
- **Minimum**: 8GB RAM, 4GB disk space
- **Recommended**: 16GB RAM, 10GB disk space
- **For testing**: Android device or emulator

## Project Setup

### 1. Import Project
1. Open Android Studio
2. Select "Open an existing Android Studio project"
3. Navigate to the `android_project` folder
4. Click "OK" to import

### 2. Sync Project
1. Android Studio will automatically start syncing
2. If prompted, click "Sync Now" in the notification bar
3. Wait for Gradle sync to complete

### 3. Generate App Icons
Before building, you need to generate the app icons:
1. Follow the instructions in `ICON_GENERATION_GUIDE.md`
2. Generate all required icon sizes
3. Place them in the appropriate `mipmap-*` directories

## Building the App

### Debug Build (for testing)
```bash
# Using command line (in project root)
./gradlew assembleDebug

# Or use Android Studio
# Build > Make Project (Ctrl+F9)
# Build > Build Bundle(s) / APK(s) > Build APK(s)
```

### Release Build (for distribution)
```bash
# Using command line
./gradlew assembleRelease
```

## App Signing (Required for Release)

### 1. Generate Signing Key
```bash
keytool -genkey -v -keystore kyduka-gateway-key.keystore -alias kyduka-gateway -keyalg RSA -keysize 2048 -validity 10000
```

### 2. Configure Signing in `app/build.gradle.kts`
Add the signing configuration:
```kotlin
android {
    signingConfigs {
        create("release") {
            storeFile = file("path/to/kyduka-gateway-key.keystore")
            storePassword = "your_store_password"
            keyAlias = "kyduka-gateway"
            keyPassword = "your_key_password"
        }
    }
    
    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            // ... other config
        }
    }
}
```

### 3. Build Signed APK
```bash
./gradlew assembleRelease
```

## Testing

### 1. Unit Testing
```bash
./gradlew test
```

### 2. Device Testing
1. Enable Developer Options on your Android device
2. Enable USB Debugging
3. Connect device via USB
4. Run: `./gradlew installDebug`

### 3. Emulator Testing
1. Create an Android Virtual Device (AVD) in Android Studio
2. Launch the emulator
3. Run the app from Android Studio

## Distribution Options

### 1. Google Play Store
1. **Prepare for Release**:
   - Ensure app is signed with release key
   - Test thoroughly on multiple devices
   - Prepare store listing assets (screenshots, description, etc.)

2. **Upload to Play Console**:
   - Create developer account at https://play.google.com/console
   - Create new app
   - Upload signed APK or AAB (Android App Bundle)
   - Fill in store listing details
   - Submit for review

### 2. Direct Distribution (APK)
1. Build signed release APK
2. Distribute APK file directly
3. **Note**: Users will need to enable "Install from Unknown Sources"

### 3. Firebase App Distribution
1. Set up Firebase project
2. Add Firebase App Distribution to your project
3. Use Firebase console to distribute to testers

## Build Outputs

### Debug Build
- Location: `app/build/outputs/apk/debug/`
- File: `app-debug.apk`
- **Use for**: Testing only, not for distribution

### Release Build
- Location: `app/build/outputs/apk/release/`
- File: `app-release.apk`
- **Use for**: Distribution

## Troubleshooting

### Common Issues

1. **Gradle Sync Failed**
   - Check internet connection
   - Update Android Studio
   - Invalidate caches: File > Invalidate Caches and Restart

2. **Build Failed - SDK Issues**
   - Open SDK Manager (Tools > SDK Manager)
   - Install missing SDK components
   - Update Android SDK Platform-Tools

3. **Signing Issues**
   - Verify keystore path and passwords
   - Ensure signing configuration is correct
   - Check keystore validity

4. **WebView Issues**
   - Test on multiple devices
   - Check WebView version on device
   - Verify internet permissions

### Performance Optimization
1. **Enable R8/ProGuard** (already configured in release build)
2. **Use App Bundle** instead of APK for Play Store
3. **Monitor app size** and optimize resources

## Testing Checklist

Before releasing:
- [ ] App launches successfully
- [ ] Splash screen displays correctly
- [ ] Website loads in WebView
- [ ] Pull-to-refresh works
- [ ] Back button navigation works
- [ ] Error handling works (test with no internet)
- [ ] External links open correctly
- [ ] App icon displays properly
- [ ] Test on different screen sizes
- [ ] Test on different Android versions
- [ ] Performance is acceptable

## Security Considerations

1. **Network Security**:
   - HTTPS only (configured in manifest)
   - Certificate pinning (optional, for enhanced security)

2. **WebView Security**:
   - JavaScript enabled only for Kyduka domain
   - File access restricted
   - Mixed content handling configured

3. **App Security**:
   - Signed release builds
   - ProGuard/R8 obfuscation enabled
   - No sensitive data in logs

## Support and Maintenance

### Regular Updates
1. **Android SDK Updates**: Keep target SDK current
2. **Security Updates**: Update WebView and dependencies
3. **Feature Updates**: Based on website changes

### Monitoring
1. **Crash Reporting**: Consider integrating Firebase Crashlytics
2. **Analytics**: Optional - Firebase Analytics or similar
3. **User Feedback**: Monitor app store reviews

## File Structure Overview
```
android_project/
├── app/
│   ├── build.gradle.kts           # App-level build configuration
│   ├── src/main/
│   │   ├── AndroidManifest.xml    # App manifest
│   │   ├── java/com/kyduka/gateway/
│   │   │   ├── MainActivity.kt     # Main activity
│   │   │   ├── viewmodel/         # ViewModels
│   │   │   └── ui/                # UI components
│   │   └── res/                   # Resources (layouts, strings, etc.)
├── build.gradle.kts               # Project-level build configuration
├── gradle.properties             # Gradle properties
└── settings.gradle.kts           # Project settings
```

This completes the build and deployment guide for the Kyduka Gateway Android app.
