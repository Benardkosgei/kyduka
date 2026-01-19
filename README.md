# Kyduka Gateway - Android App

A native Android application that serves as a lightweight gateway to the Kyduka website (https://kyduka.com/), built with Kotlin and Jetpack Compose.

## 📱 Features

- **Seamless WebView Integration**: Full website functionality within a native app
- **Splash Screen**: Branded loading screen with Kyduka logo
- **Network Error Handling**: Custom error screens with retry functionality
- **Pull-to-Refresh**: Intuitive refresh gesture
- **Smart Navigation**: Back button handles WebView history
- **External Link Handling**: Proper handling of mailto, tel, and external links
- **File Upload Support**: Camera and file access for website forms
- **Responsive Design**: Optimized for all Android screen sizes
- **Material Design 3**: Modern UI following Android design guidelines

## 🎨 Design

### Brand Colors
- **Primary**: #2a6c6f (Teal)
- **Secondary**: #e94c47 (Coral Red)  
- **Background**: #ffffff (White)

### UI Framework
- **Jetpack Compose**: Modern declarative UI toolkit
- **Material Design 3**: Latest Material Design system
- **Adaptive Icons**: Support for Android 8.0+ adaptive icons

## 🛠 Technical Specifications

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Minimum SDK**: API 23 (Android 6.0)
- **Target SDK**: API 34 (Android 14)
- **Architecture**: MVVM with ViewModels

## 📋 Requirements

- Android Studio Arctic Fox or newer
- Android SDK API 23+
- JDK 8 or higher
- Minimum 8GB RAM for development

## 🚀 Quick Start

1. **Clone or Download** the project
2. **Open** in Android Studio
3. **Sync** the project (Gradle will download dependencies)
4. **Generate App Icons** (see ICON_GENERATION_GUIDE.md)
5. **Build and Run** on device or emulator

## 📦 Project Structure

```
app/src/main/
├── java/com/kyduka/gateway/
│   ├── MainActivity.kt              # Main app entry point
│   ├── viewmodel/
│   │   └── WebViewViewModel.kt      # State management
│   └── ui/
│       ├── components/              # Reusable UI components
│       │   ├── WebViewScreen.kt     # Main WebView interface
│       │   ├── LoadingScreen.kt     # Splash/loading screen
│       │   └── ErrorScreen.kt       # Error handling UI
│       └── theme/                   # App theming
│           ├── Color.kt             # Kyduka brand colors
│           ├── Theme.kt             # Material 3 theme
│           └── Type.kt              # Typography
├── res/
│   ├── drawable/                    # Vector graphics and icons
│   ├── mipmap-*/                    # App launcher icons
│   ├── values/                      # Strings, colors, themes
│   └── xml/                         # Configuration files
└── AndroidManifest.xml              # App configuration
```

## 🔧 Key Components

### WebViewScreen
- Main interface hosting the WebView
- Handles loading states and error conditions
- Implements pull-to-refresh functionality

### WebViewViewModel
- Manages WebView state and navigation
- Network connectivity monitoring
- URL validation and domain restriction

### Custom WebViewClient
- Domain-specific URL handling
- External link delegation
- Error state management

## 🌐 WebView Configuration

- **JavaScript**: Enabled for Kyduka domain
- **DOM Storage**: Enabled for website functionality
- **File Access**: Configured for uploads
- **Mixed Content**: Compatibility mode
- **Security**: Restricted to HTTPS and Kyduka domain

## 🔒 Security Features

- **HTTPS Only**: No cleartext traffic allowed
- **Domain Restriction**: WebView limited to kyduka.com
- **File Access**: Restricted and sandboxed
- **External Links**: Safely handled by system browser
- **Permissions**: Minimal required permissions

## 📱 Supported Features

### Website Features
- ✅ Full website navigation
- ✅ Shopping cart and checkout
- ✅ User accounts and authentication
- ✅ Product browsing and search
- ✅ Form submissions
- ✅ Image uploads
- ✅ Responsive design

### Mobile Features
- ✅ Offline detection
- ✅ Pull-to-refresh
- ✅ Back button navigation
- ✅ Deep link support
- ✅ Share functionality
- ✅ External app integration

## 🧪 Testing

### Included Tests
- Unit tests for ViewModel logic
- WebView functionality tests
- Network connectivity tests

### Manual Testing Checklist
- [ ] App launch and splash screen
- [ ] Website loading and navigation
- [ ] Network error handling
- [ ] Pull-to-refresh functionality
- [ ] Back button behavior
- [ ] External link handling
- [ ] File upload functionality

## 📚 Documentation

- [`BUILD_AND_DEPLOYMENT_GUIDE.md`](BUILD_AND_DEPLOYMENT_GUIDE.md) - Complete build and release instructions
- [`ICON_GENERATION_GUIDE.md`](ICON_GENERATION_GUIDE.md) - App icon creation guide

## 🔄 Version History

### v1.0.0 (Initial Release)
- WebView integration with kyduka.com
- Splash screen with Kyduka branding
- Network error handling
- Pull-to-refresh functionality
- External link handling
- File upload support
- Material Design 3 UI

## 📄 License

This project is created for Kyduka and incorporates their branding and assets.

## 🤝 Support

For technical issues or questions:
1. Check the build and deployment guide
2. Verify all prerequisites are installed
3. Test on a different device or emulator
4. Check Android Studio logs for detailed error messages

---

**Built with ❤️ using Kotlin and Jetpack Compose**
