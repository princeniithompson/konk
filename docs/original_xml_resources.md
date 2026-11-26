# Decoded APK XML Layouts, Drawables & Configs

## res/drawable-xhdpi/splash_icon.xml (restored from `res/drawable-xhdpi-v4/splash_icon.xml`)
```xml
<?xml version="1.0" encoding="utf-8"?>
<bitmap
  xmlns:android="http://schemas.android.com/apk/res/android" android:src="@mipmap/maskable_app_icon_xxxhdpi">
</bitmap>
```

## res/layout/splash_screen_view.xml (restored from `res/layout-night-v31/splash_screen_view.xml`)
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:background="@color/dark_background_color_non_empty"
  android:layout_width="-1"
  android:layout_height="-1">
  <ImageView
    android:layout_gravity="0x11"
    android:id="@id/splashscreen_icon_view"
    android:layout_width="@dimen/oom_splash_icon_size"
    android:layout_height="@dimen/oom_splash_icon_size"
    android:src="@drawable/splash_icon">
  </ImageView>
</FrameLayout>
```

## res/layout/splash_screen_view.xml (restored from `res/layout-v31/splash_screen_view.xml`)
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:background="@color/background_color_non_empty"
  android:layout_width="-1"
  android:layout_height="-1">
  <ImageView
    android:layout_gravity="0x11"
    android:id="@id/splashscreen_icon_view"
    android:layout_width="@dimen/oom_splash_icon_size"
    android:layout_height="@dimen/oom_splash_icon_size"
    android:src="@drawable/splash_icon">
  </ImageView>
</FrameLayout>
```

## res/layout/host_browser_list_item.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:orientation="0"
  android:layout_width="-1"
  android:layout_height="-2">
  <ImageView
    android:id="@id/browser_icon"
    android:layout_width="36dp"
    android:layout_height="36dp"
    android:layout_marginTop="8dp"
    android:layout_marginBottom="8dp"
    android:contentDescription="@0x00000000">
  </ImageView>
  <TextView
    android:textSize="@dimen/webapk_text_size_large"
    android:textColor="@color/webapk_black_alpha_87"
    android:layout_gravity="0x11"
    android:id="@id/browser_name"
    android:layout_width="-2"
    android:layout_height="-2"
    android:layout_marginTop="8dp"
    android:layout_marginBottom="8dp">
  </TextView>
</LinearLayout>
```

## res/layout/webapp_splash_screen_large.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:id="@id/webapp_splash_screen_layout"
  android:layout_width="-1"
  android:layout_height="-1"
  android:layout_marginBottom="@dimen/webapp_splash_offset">
  <ImageView
    android:id="@id/webapp_splash_screen_icon"
    android:layout_width="-2"
    android:layout_height="-2"
    android:scaleType="7"
    android:adjustViewBounds="true"
    android:maxWidth="@dimen/webapp_splash_image_size_ideal"
    android:maxHeight="@dimen/webapp_splash_image_size_ideal"
    android:layout_centerInParent="true">
  </ImageView>
  <TextView
    android:id="@id/webapp_splash_screen_name"
    android:layout_width="-2"
    android:layout_height="-2"
    android:layout_marginBottom="@dimen/webapp_splash_large_title_margin_bottom"
    android:layout_alignParentBottom="true"
    android:layout_centerHorizontal="true"
    style="@style/WebappSplashScreenTextTheme">
  </TextView>
</RelativeLayout>
```

## res/layout/webapp_splash_screen_no_icon.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:id="@id/webapp_splash_screen_layout"
  android:layout_width="-1"
  android:layout_height="-1">
  <Space
    android:id="@id/webapp_splash_space"
    android:layout_width="-2"
    android:layout_height="@dimen/webapp_splash_offset"
    android:layout_centerInParent="true">
  </Space>
  <TextView
    android:id="@id/webapp_splash_screen_name"
    android:layout_width="-2"
    android:layout_height="-2"
    android:layout_above="@id/webapp_splash_space"
    android:layout_centerHorizontal="true"
    style="@style/WebappSplashScreenTextTheme">
  </TextView>
</RelativeLayout>
```

## res/mipmap-anydpi/ic_launcher.xml (restored from `res/mipmap-anydpi-v26/ic_launcher.xml`)
```xml
<?xml version="1.0" encoding="utf-8"?>
<adaptive-icon
  xmlns:android="http://schemas.android.com/apk/res/android">
  <background android:drawable="@color/white_adaptive_ic_launcher_background">
  </background>
  <foreground android:drawable="@mipmap/maskable_app_icon">
  </foreground>
</adaptive-icon>
```

## res/mipmap-mdpi/app_icon.xml (restored from `res/mipmap-mdpi-v4/app_icon.xml`)
```xml
<?xml version="1.0" encoding="utf-8"?>
<bitmap
  xmlns:android="http://schemas.android.com/apk/res/android" android:src="@mipmap/maskable_app_icon">
</bitmap>
```

## res/mipmap-mdpi/ic_launcher.xml (restored from `res/mipmap-mdpi-v4/ic_launcher.xml`)
```xml
<?xml version="1.0" encoding="utf-8"?>
<bitmap
  xmlns:android="http://schemas.android.com/apk/res/android" android:src="@mipmap/maskable_app_icon">
</bitmap>
```

## res/mipmap-xxxhdpi/maskable_app_icon.xml (restored from `res/mipmap-xxxhdpi-v4/maskable_app_icon.xml`)
```xml
<?xml version="1.0" encoding="utf-8"?>
<bitmap
  xmlns:android="http://schemas.android.com/apk/res/android" android:src="@mipmap/maskable_app_icon_xxxhdpi">
</bitmap>
```

## res/xml/shortcuts.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shortcuts
  xmlns:android="http://schemas.android.com/apk/res/android">
</shortcuts>
```

