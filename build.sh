#!/bin/bash

# Kyduka Gateway Android App Build Script
# This script helps automate the build process

set -e  # Exit on any error

echo "🚀 Kyduka Gateway Android App Build Script"
echo "============================================"

# Check if we're in the right directory
if [ ! -f "app/build.gradle.kts" ]; then
    echo "❌ Error: Please run this script from the android_project root directory"
    exit 1
fi

# Function to check if command exists
command_exists() {
    command -v "$1" >/dev/null 2>&1
}

# Check for required tools
echo "🔍 Checking prerequisites..."

if ! command_exists java; then
    echo "❌ Java is not installed. Please install JDK 8 or higher."
    exit 1
fi

echo "✅ Java found: $(java -version 2>&1 | head -n 1)"

# Check Gradle wrapper
if [ ! -f "gradlew" ]; then
    echo "❌ Gradle wrapper not found. Please ensure you're in the correct directory."
    exit 1
fi

echo "✅ Gradle wrapper found"

# Make gradlew executable
chmod +x gradlew

# Build type selection
echo ""
echo "📋 Select build type:"
echo "1. Debug build (for testing)"
echo "2. Release build (for distribution)"
echo "3. Clean project"
echo "4. Run tests"
read -p "Enter your choice (1-4): " choice

case $choice in
    1)
        echo "🔨 Building debug APK..."
        ./gradlew assembleDebug
        echo "✅ Debug build completed!"
        echo "📱 APK location: app/build/outputs/apk/debug/app-debug.apk"
        ;;
    2)
        echo "🔨 Building release APK..."
        echo "⚠️  Note: Make sure you have configured signing keys for release build"
        ./gradlew assembleRelease
        echo "✅ Release build completed!"
        echo "📱 APK location: app/build/outputs/apk/release/app-release.apk"
        ;;
    3)
        echo "🧹 Cleaning project..."
        ./gradlew clean
        echo "✅ Project cleaned!"
        ;;
    4)
        echo "🧪 Running tests..."
        ./gradlew test
        echo "✅ Tests completed!"
        ;;
    *)
        echo "❌ Invalid choice. Exiting."
        exit 1
        ;;
esac

echo ""
echo "🎉 Build script completed successfully!"
echo ""
echo "📖 Next steps:"
echo "   • For debug builds: Install on device with 'adb install app/build/outputs/apk/debug/app-debug.apk'"
echo "   • For release builds: Follow the deployment guide in BUILD_AND_DEPLOYMENT_GUIDE.md"
echo "   • Need app icons? See ICON_GENERATION_GUIDE.md"
