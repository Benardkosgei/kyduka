# App Icon Generation Guide

## Overview
This guide explains how to generate the required app icons for the Kyduka Gateway Android app.

## Required Icon Sizes

The following icon files need to be generated and placed in their respective directories:

### Launcher Icons (ic_launcher.png)
- `mipmap-mdpi/ic_launcher.png` - 48x48px
- `mipmap-hdpi/ic_launcher.png` - 72x72px  
- `mipmap-xhdpi/ic_launcher.png` - 96x96px
- `mipmap-xxhdpi/ic_launcher.png` - 144x144px
- `mipmap-xxxhdpi/ic_launcher.png` - 192x192px

### Round Launcher Icons (ic_launcher_round.png)
- `mipmap-mdpi/ic_launcher_round.png` - 48x48px
- `mipmap-hdpi/ic_launcher_round.png` - 72x72px
- `mipmap-xhdpi/ic_launcher_round.png` - 96x96px
- `mipmap-xxhdpi/ic_launcher_round.png` - 144x144px
- `mipmap-xxxhdpi/ic_launcher_round.png` - 192x192px

## Design Specifications

### Colors
- Background: Kyduka Primary (#2a6c6f)
- Foreground: Kyduka White (#ffffff)
- Accent: Kyduka Secondary (#e94c47)

### Design Elements
1. **Background**: Solid Kyduka Primary color
2. **Logo**: Simplified "KY-D" text in white
3. **Style**: Clean, modern, professional

## Generation Methods

### Method 1: Android Studio Image Asset Studio
1. Open Android Studio
2. Right-click on `app/src/main/res`
3. Select "New" > "Image Asset"
4. Choose "Launcher Icons (Adaptive and Legacy)"
5. Use the provided vector drawables or create from the Kyduka logo

### Method 2: Online Icon Generators
1. Use tools like:
   - Android Asset Studio (romannurik.github.io/AndroidAssetStudio/)
   - AppIcon.co
   - IconKitchen.com
2. Upload the Kyduka logo (imgs/KY-DUKA-1.png)
3. Set background color to #2a6c6f
4. Generate all required sizes

### Method 3: Manual Creation
1. Create a 512x512px master icon in your design tool
2. Use the Kyduka brand colors and logo
3. Export to different sizes as listed above
4. Place files in respective mipmap directories

## Source Assets
- Original logo: `imgs/KY-DUKA-1.png`
- Vector logo: `app/src/main/res/drawable/ic_kyduka_logo.xml`
- Adaptive icon resources: Already created in the project

## Notes
- The adaptive icons (API 26+) use separate background and foreground layers
- For older Android versions, traditional PNG icons are used as fallbacks
- Ensure all icons follow Material Design guidelines
- Test icons on different Android launchers and devices
