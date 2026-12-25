# Orbital - Build Instructions

## 🛠️ Prerequisites

- **Android Studio:** Hedgehog (2023.1.1) or later
- **JDK:** 17 or 21
- **Android SDK:** API 34 (Android 14)
- **NDK:** Optional (for native code)

## 📥 Setup

### 1. Clone the Project
```bash
git clone <repository-url>
cd Orbital
```

### 2. Open in Android Studio
1. File → Open
2. Select the `Orbital` folder
3. Wait for Gradle sync to complete

### 3. Accept Permissions
- Allow Android Studio to install required SDK components

## 🚀 Building

### Debug Build
```bash
# From Android Studio:
Build → Assemble 'debug'

# Or from terminal:
./gradlew assembleDebug
```

### Release Build
```bash
# From Android Studio:
Build → Generate Signed Bundle/APK
Follow the wizard

# Or from terminal (requires keystore):
./gradlew assembleRelease
```

### APK Location
- **Debug:** `app/build/outputs/apk/debug/app-debug.apk`
- **Release:** `app/build/outputs/apk/release/app-release.apk`

## 🔧 Configuration

### Build Variants
| Variant | Description | Minify |
|---------|-------------|--------|
| debug | Development build | No |
| release | Production build | Yes |

### Signing Configurations
Default debug keystore is configured. For release, create a new keystore:

```properties
# gradle.properties or local.properties
RELEASE_STORE_FILE=release.keystore
RELEASE_STORE_PASSWORD=your_password
RELEASE_KEY_ALIAS=release_key
RELEASE_KEY_PASSWORD=your_key_password
```

## 📱 Running on Device

### Emulator
1. Tools → Device Manager
2. Create new device
3. Launch emulator

### Physical Device
1. Enable Developer Options
2. Enable USB Debugging
3. Connect via USB
4. Accept debugging prompt

## 🧪 Testing

### Run All Tests
```bash
./gradlew test                    # Unit tests
./gradlew connectedAndroidTest    # Instrumentation tests
```

### Run Specific Test
```bash
./gradlew test --tests "com.orbital.app.*"
```

## 📊 Build Variants

### Debug Features
- Debuggable: true
- Logging enabled
- Mock data available
- Network debugging

### Release Features
- Minification enabled
- ProGuard rules applied
- Debug logs disabled
- Optimized for performance

## 🎯 Deployment

### Internal Testing
1. Upload APK to internal testing track
2. Distribute to test team
3. Collect feedback

### Production Release
1. Create signed release build
2. Upload to Google Play Console
3. Complete Store listing
4. Review and publish

## 🐛 Troubleshooting

### Gradle Sync Failed
```bash
# Clean and rebuild
./gradlew clean
./gradlew --stop
./gradlew assembleDebug --refresh-dependencies
```

### SDK Not Found
1. Tools → SDK Manager
2. Install required SDK versions
3. Set SDK location in project settings

### Signing Issues
1. Check keystore password
2. Verify key alias exists
3. Confirm debug keystore location

## 📚 Resources

- [Official Documentation](docs/)
- [Android Developer Guides](https://developer.android.com)
- [Jetpack Compose Docs](https://developer.android.com/jetpack/compose)

---

## 🎉 Ready to go!

After opening in Android Studio and syncing Gradle, just click the **Run** button to install Orbital on your device!

**Welcome to Orbital!** 🚀