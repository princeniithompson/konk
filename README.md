# KONK! — GO BIG A-TO-Z BLUEPRINT

## AI REBUILD & UPLOAD GUIDE
- **App Name**: KONK!
- **Package Name**: `org.chromium.webapk.a300c6563ff73dea7_v2`
- **Version**: 1 (code 1)
- **SDK**: minSdk=24, targetSdk=33
- **APK Size**: 146 KB
- **App Classes Exported**: 30 / 30 (100% — ZERO CAPS)
- **Decoded XML Files**: 11
- **Text Assets**: 0
- **Binary Media / Fonts / Raw**: 12
- **Native Libraries (.so)**: 0
- **Export Truncated**: NO (100% complete A-to-Z)

### How to Rebuild This App in AI Studio, Gemini, or ChatGPT
1. **Best for AI Studio**: Unzip this Go Big bundle and push the `app/` + `gradle/` structure to GitHub, then import into AI Studio (or upload files from `decompiled/java/`, `app/src/main/res/`, and `AndroidManifest.xml`).
2. **Best for Chat without Token Crashes**: Use the files in `ai_parts/` (0 Java part(s), 0 Smali part(s)). Each part stays under ~1.5 MB (~375K tokens) so Gemini and ChatGPT will never fail with `exceeded the maximum number of tokens allowed`.
3. **Exact Logic & UI**: `decompiled/java/` has full constant-propagated pseudo-Java (no line caps), `decompiled/smali/` has exact Dalvik bytecode, and `app/src/main/res/` has decoded layouts, vector icons, strings, colors, and raw images/fonts.

## 1. RECONSTRUCTED GRADLE SETUP
### `settings.gradle.kts`
```kotlin
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}
rootProject.name = "KONK"
include(":app")
```

### `app/build.gradle.kts`
```kotlin
// Reconstructed from APK metadata, AndroidManifest.xml, and DEX library signatures.
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "org.chromium.webapk.a300c6563ff73dea7_v2"
    compileSdk = 35

    defaultConfig {
        applicationId = "org.chromium.webapk.a300c6563ff73dea7_v2"
        minSdk = 24
        targetSdk = 33
        versionCode = 1
        versionName = "1"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
}
```

## 2. ANDROID MANIFEST (DECODED)
```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:versionCode="1"
  android:versionName="1"
  android:compileSdkVersion="37"
  android:compileSdkVersionCodename="DEV"
  package="org.chromium.webapk.a300c6563ff73dea7_v2"
  platformBuildVersionCode="37"
  platformBuildVersionName="DEV">
  <uses-sdk
    android:minSdkVersion="24"
    android:targetSdkVersion="33">
  </uses-sdk>
  <uses-permission android:name="android.permission.POST_NOTIFICATIONS">
  </uses-permission>
  <uses-permission android:name="android.permission.REORDER_TASKS">
  </uses-permission>
  <queries>
    <intent>
      <action android:name="android.intent.action.VIEW">
      </action>
      <category android:name="android.intent.category.BROWSABLE">
      </category>
      <data android:scheme="https">
      </data>
    </intent>
    <intent>
      <action android:name="android.support.customtabs.action.ACTION_MANAGE_TRUSTED_WEB_ACTIVITY_DATA">
      </action>
      <data android:scheme="https">
      </data>
    </intent>
  </queries>
  <application
    android:label="@string/short_name"
    android:icon="@mipmap/ic_launcher"
    android:allowBackup="false"
    android:supportsRtl="true">
    <activity
      android:theme="@0x01030010"
      android:name="org.chromium.webapk.shell_apk.h2o.H2OTransparentLauncherActivity"
      android:exported="true"
      android:excludeFromRecents="true"
      android:relinquishTaskIdentity="true">
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
        <category android:name="android.intent.category.BROWSABLE">
        </category>
        <data
          android:scheme="https"
          android:host="konk.world"
          android:pathPrefix="">
        </data>
      </intent-filter>
      <intent-filter>
        <action android:name="android.nfc.action.NDEF_DISCOVERED">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
        <data
          android:scheme="https"
          android:host="konk.world"
          android:pathPrefix="">
        </data>
      </intent-filter>
    </activity>
    <activity
      android:theme="@0x01030010"
      android:name="org.chromium.webapk.shell_apk.ManageDataLauncherActivity">
    </activity>
    <activity
      android:theme="@style/SplashTheme"
      android:name="org.chromium.webapk.shell_apk.h2o.H2OOpaqueMainActivity"
      android:enabled="true"
      android:exported="true"
      android:screenOrientation="10"
      android:relinquishTaskIdentity="true">
      <intent-filter>
        <action android:name="android.intent.action.MAIN">
        </action>
        <category android:name="android.intent.category.LAUNCHER">
        </category>
      </intent-filter>
      <meta-data
        android:name="android.app.shortcuts"
        android:resource="@xml/shortcuts">
      </meta-data>
    </activity>
    <activity
      android:theme="@style/SplashTheme"
      android:name="org.chromium.webapk.shell_apk.h2o.SplashActivity"
      android:launchMode="2"
      android:screenOrientation="10">
    </activity>
    <provider
      android:name="org.chromium.webapk.shell_apk.h2o.SplashContentProvider"
      android:exported="true"
      android:authorities="org.chromium.webapk.a300c6563ff73dea7_v2.SplashContentProvider">
    </provider>
    <activity
      android:theme="@0x01030010"
      android:name="org.chromium.webapk.shell_apk.h2o.H2OMainActivity"
      android:enabled="false"
      android:exported="true"
      android:excludeFromRecents="true">
      <intent-filter>
        <action android:name="android.intent.action.MAIN">
        </action>
        <category android:name="android.intent.category.LAUNCHER">
        </category>
      </intent-filter>
      <meta-data
        android:name="android.app.shortcuts"
        android:resource="@xml/shortcuts">
      </meta-data>
    </activity>
    <activity
      android:theme="@style/PermissionRequestTheme"
      android:name="org.chromium.webapk.shell_apk.NotificationPermissionRequestActivity">
    </activity>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.shellApkVersion"
      android:value="194">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.runtimeHost"
      android:value="com.android.chrome">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.runtimeHostApplicationName"
      android:value="Chrome">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.startUrl"
      android:value="https://konk.world/play/">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.scope"
      android:value="https://konk.world/">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.displayMode"
      android:value="standalone">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.orientation"
      android:value="any">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.themeColor"
      android:value="-15131877L">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.darkThemeColor"
      android:value="">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.backgroundColor"
      android:value="-15461614L">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.darkBackgroundColor"
      android:value="">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.defaultBackgroundColorId"
      android:resource="@color/webapp_default_bg">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.iconId"
      android:resource="@mipmap/app_icon">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.maskableIconId"
      android:resource="@mipmap/maskable_app_icon">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.splashId"
      android:resource="@drawable/splash_icon">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.isSplashIconMaskableBooleanId"
      android:resource="@bool/is_splash_icon_maskable">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.distributor"
      android:value="browser">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.iconUrlsAndIconMurmur2Hashes"
      android:value="https://konk.world/assets/konk-app-icon-maskable-512.png 7470849267015831885">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.webManifestUrl"
      android:value="https://konk.world/manifest.webmanifest">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.webManifestId"
      android:value="https://konk.world/play/">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.appKey"
      android:value="https://konk.world/play/">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.isArcChromeOs"
      android:value="false">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.enableSiteSettingsShortcut"
      android:value="true">
    </meta-data>
    <meta-data
      android:name="org.chromium.webapk.shell_apk.hasCustomName"
      android:value="false">
    </meta-data>
    <service
      android:name="org.chromium.webapk.shell_apk.WebApkServiceFactory"
      android:exported="true">
      <intent-filter>
        <action android:name="android.intent.action.MAIN">
        </action>
        <category android:name="android.intent.category.WEBAPK_API">
        </category>
      </intent-filter>
    </service>
    <service
      android:name="org.chromium.webapk.shell_apk.IdentityService"
      android:exported="true">
      <intent-filter>
        <action android:name="org.webapk.IDENTITY_SERVICE_API">
        </action>
      </intent-filter>
    </service>
  </application>
</manifest>

```

## 3. ALL APP RESOURCES (resources.arsc — ZERO CAPS)
### Strings (20)
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <string name="choose_host_browser">Choose a browser that supports this app:</string>
    <string name="choose_host_browser_dialog_quit">CLOSE</string>
    <string name="choose_host_browser_dialog_title" formatted="false">%1$s requires a web browser</string>
    <string name="host_browser_item_not_supporting_webapks" formatted="false">%1$s\nUnsupported</string>
    <string name="install_host_browser_dialog_install_button">INSTALL</string>
    <string name="install_host_browser_dialog_title" formatted="false">%1$s requires the following app:</string>
    <string name="name">KONK! Bottle-Cap Football</string>
    <string name="no_support_for_launch_settings" formatted="false">To open site settings, update or reinstall %1$s</string>
    <string name="notification_channel_name">General</string>
    <string name="short_name">KONK!</string>
    <string name="shortcut_1_name">Shortcut 1</string>
    <string name="shortcut_1_short_name">Shortcut 1</string>
    <string name="shortcut_2_name">Shortcut 2</string>
    <string name="shortcut_2_short_name">Shortcut 2</string>
    <string name="shortcut_3_name">Shortcut 3</string>
    <string name="shortcut_3_short_name">Shortcut 3</string>
    <string name="shortcut_4_name">Shortcut 4</string>
    <string name="shortcut_4_short_name">Shortcut 4</string>
    <string name="site_settings_long_label">Site settings</string>
    <string name="site_settings_short_label">Site settings</string>
</resources>
```

### Colors (8)
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="background_color_non_empty">#FF141312</color>
    <color name="dark_background_color_non_empty">#FF141312</color>
    <color name="webapk_black_alpha_38">#61000000</color>
    <color name="webapk_black_alpha_54">#8A000000</color>
    <color name="webapk_black_alpha_87">#DE000000</color>
    <color name="webapp_default_bg">#FFF8F9FA</color>
    <color name="webapp_grey_900">#FF202124</color>
    <color name="white_adaptive_ic_launcher_background">#FFFFFFFF</color>
</resources>
```

### Dimens (12)
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <dimen name="dialog_content_padding">24.0dp</dimen>
    <dimen name="dialog_content_top_padding">6.0dp</dimen>
    <dimen name="headline_size_medium">20.0sp</dimen>
    <dimen name="list_column_padding">16.0dp</dimen>
    <dimen name="title_bottom_padding">6.0dp</dimen>
    <dimen name="webapk_text_size_large">16.0sp</dimen>
    <dimen name="webapk_text_size_medium_dense">12.0sp</dimen>
    <dimen name="webapp_splash_image_size_ideal">128.0dp</dimen>
    <dimen name="webapp_splash_image_size_minimum">16.0dp</dimen>
    <dimen name="webapp_splash_large_title_margin_bottom">16.0dp</dimen>
    <dimen name="webapp_splash_offset">32.0dp</dimen>
    <dimen name="oom_splash_icon_size">240.0dp</dimen>
</resources>
```

### Drawables & Mipmaps (52)
- ic_site_settings -> res/drawable-mdpi-v4/ic_site_settings.png
- notification_badge -> res/drawable-mdpi-v4/notification_badge.png
- shortcut_1_icon -> res/drawable-mdpi-v4/shortcut_1_icon.png
- shortcut_2_icon -> res/drawable-mdpi-v4/shortcut_2_icon.png
- shortcut_3_icon -> res/drawable-mdpi-v4/shortcut_3_icon.png
- shortcut_4_icon -> res/drawable-mdpi-v4/shortcut_4_icon.png
- ic_site_settings -> res/drawable-hdpi-v4/ic_site_settings.png
- last_resort_runtime_host_logo -> res/drawable-hdpi-v4/last_resort_runtime_host_logo.png
- notification_badge -> res/drawable-hdpi-v4/notification_badge.png
- shortcut_1_icon -> res/drawable-hdpi-v4/shortcut_1_icon.png
- shortcut_2_icon -> res/drawable-hdpi-v4/shortcut_2_icon.png
- shortcut_3_icon -> res/drawable-hdpi-v4/shortcut_3_icon.png
- shortcut_4_icon -> res/drawable-hdpi-v4/shortcut_4_icon.png
- ic_site_settings -> res/drawable-xhdpi-v4/ic_site_settings.png
- notification_badge -> res/drawable-xhdpi-v4/notification_badge.png
- shortcut_1_icon -> res/drawable-xhdpi-v4/shortcut_1_icon.png
- shortcut_2_icon -> res/drawable-xhdpi-v4/shortcut_2_icon.png
- shortcut_3_icon -> res/drawable-xhdpi-v4/shortcut_3_icon.png
- shortcut_4_icon -> res/drawable-xhdpi-v4/shortcut_4_icon.png
- splash_icon -> res/drawable-xhdpi-v4/splash_icon.xml
- ic_site_settings -> res/drawable-xxhdpi-v4/ic_site_settings.png
- notification_badge -> res/drawable-xxhdpi-v4/notification_badge.png
- shortcut_1_icon -> res/drawable-xxhdpi-v4/shortcut_1_icon.png
- shortcut_2_icon -> res/drawable-xxhdpi-v4/shortcut_2_icon.png
- shortcut_3_icon -> res/drawable-xxhdpi-v4/shortcut_3_icon.png
- shortcut_4_icon -> res/drawable-xxhdpi-v4/shortcut_4_icon.png
- ic_site_settings -> res/drawable-xxxhdpi-v4/ic_site_settings.png
- notification_badge -> res/drawable-xxxhdpi-v4/notification_badge.png
- shortcut_1_icon -> res/drawable-xxxhdpi-v4/shortcut_1_icon.png
- shortcut_2_icon -> res/drawable-xxxhdpi-v4/shortcut_2_icon.png
- shortcut_3_icon -> res/drawable-xxxhdpi-v4/shortcut_3_icon.png
- shortcut_4_icon -> res/drawable-xxxhdpi-v4/shortcut_4_icon.png
- app_icon -> res/mipmap-mdpi-v4/app_icon.xml
- ic_launcher -> res/mipmap-mdpi-v4/ic_launcher.xml
- ic_launcher_background -> res/mipmap-mdpi-v4/ic_launcher_background.png
- ic_launcher_foreground -> res/mipmap-mdpi-v4/ic_launcher_foreground.png
- maskable_app_icon -> res/mipmap-xxxhdpi-v4/maskable_app_icon.xml
- ic_launcher -> res/mipmap-anydpi-v26/ic_launcher.xml
- app_icon_hdpi -> res/mipmap-nodpi-v4/app_icon_hdpi.png
- app_icon_mdpi -> res/mipmap-nodpi-v4/app_icon_mdpi.png
- app_icon_xhdpi -> res/mipmap-nodpi-v4/app_icon_xhdpi.png
- app_icon_xxhdpi -> res/mipmap-nodpi-v4/app_icon_xxhdpi.png
- app_icon_xxxhdpi -> res/mipmap-nodpi-v4/app_icon_xxxhdpi.png
- maskable_app_icon_hdpi -> res/mipmap-nodpi-v4/maskable_app_icon_hdpi.png
- maskable_app_icon_mdpi -> res/mipmap-nodpi-v4/maskable_app_icon_mdpi.png
- maskable_app_icon_xhdpi -> res/mipmap-nodpi-v4/maskable_app_icon_xhdpi.png
- maskable_app_icon_xxhdpi -> res/mipmap-nodpi-v4/maskable_app_icon_xxhdpi.png
- maskable_app_icon_xxxhdpi -> res/mipmap-nodpi-v4/maskable_app_icon_xxxhdpi.png
- maskable_splash_icon_xxhdpi -> res/mipmap-nodpi-v4/maskable_splash_icon_xxhdpi.png
- maskable_splash_icon_xxxhdpi -> res/mipmap-nodpi-v4/maskable_splash_icon_xxxhdpi.png
- splash_icon_xxhdpi -> res/mipmap-nodpi-v4/splash_icon_xxhdpi.png
- splash_icon_xxxhdpi -> res/mipmap-nodpi-v4/splash_icon_xxxhdpi.png

## 4. DECODED XML & TEXT ASSET INDEX
- `app/src/main/res/drawable-xhdpi-v4/splash_icon.xml`
- `app/src/main/res/layout-night-v31/splash_screen_view.xml`
- `app/src/main/res/layout-v31/splash_screen_view.xml`
- `app/src/main/res/layout/host_browser_list_item.xml`
- `app/src/main/res/layout/webapp_splash_screen_large.xml`
- `app/src/main/res/layout/webapp_splash_screen_no_icon.xml`
- `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml`
- `app/src/main/res/mipmap-mdpi-v4/app_icon.xml`
- `app/src/main/res/mipmap-mdpi-v4/ic_launcher.xml`
- `app/src/main/res/mipmap-xxxhdpi-v4/maskable_app_icon.xml`
- `app/src/main/res/xml/shortcuts.xml`

## 5. DETECTED LIBRARIES, NATIVE LIBS & CERTIFICATES
- org.chromium.* (10 classes)
- Cert [META-INF/APP.RSA] OU=WebAPK,O=Google | SHA256withRSA | SHA-256: 80:D9:A9:B8:E6:15:58:A8:CF:17:F3:A2:78:36:EE:5A:7D:C1:93:04:FD:1D:0E:AB:34:62:34:A3:E0:DF:39:A3
- Cert [META-INF/BROWSER.RSA] CN=CA,OU=Chrome WebAPK,O=Google,C=US | SHA256withRSA | SHA-256: F9:A8:F7:5A:7F:0B:5D:2C:CA:E8:C2:B5:70:85:56:40:E7:09:99:55:58:CD:97:06:AF:74:B8:4E:68:96:2F:AA

## 6. URLS, ENDPOINTS, PROMPTS & KEY STRINGS
- `http://`
- `content://`
- "Cannot request notification permission before Android T."
- "Should NOT reach WebApkServiceImplWrapper#finishAndRemoveTaskSdk23()"
- "Should NOT reach WebApkServiceImplWrapper#notifyNotificationWithChannel(String, int, Notification, String)"
- "Should NOT reach WebApkServiceImplWrapper#notificationPermissionEnabled()."
- "Should NOT reach WebApkServiceImplWrapper#cancelNotification(String, int)."
- "Should NOT reach WebApkServiceImplWrapper#getSmallIconId()."
- "does not match expected host="
- "shared URI(s) the WebAPK cannot read"
- "Unable to pass shared URI grants along, launching without them."
- "Unable to launch browser in WebAPK mode."
- "Unable to grant Uri permission"
- "Unable to query for Automotive system feature"
- "Package name of the WebAPK:"

## 7. BINARY MEDIA, FONTS & RAW ASSETS (12)
- `res/drawable-hdpi-v4/ic_site_settings.png` (602 B)
- `res/drawable-hdpi-v4/last_resort_runtime_host_logo.png` (1 KB)
- `res/drawable-hdpi-v4/notification_badge.png` (255 B)
- `res/drawable-mdpi-v4/ic_site_settings.png` (438 B)
- `res/drawable-mdpi-v4/notification_badge.png` (190 B)
- `res/drawable-xhdpi-v4/ic_site_settings.png` (772 B)
- `res/drawable-xhdpi-v4/notification_badge.png` (255 B)
- `res/drawable-xxhdpi-v4/ic_site_settings.png` (1 KB)
- `res/drawable-xxhdpi-v4/notification_badge.png` (396 B)
- `res/drawable-xxxhdpi-v4/ic_site_settings.png` (1 KB)
- `res/drawable-xxxhdpi-v4/notification_badge.png` (479 B)
- `res/mipmap-nodpi-v4/maskable_app_icon_xxxhdpi.png` (24 KB)

## 8. COMPLETE APP PACKAGE & CLASS MAP
- **(default)** (30): a, a0, b, b0, c, c0, d, d0, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z

