// Original DEX symbol: (default).d
public abstract class AppClass_007 /* orig: AppClass_007 */ {
    public static void AppClass_001(Activity p0, AppClass_009 p1, Bundle p2, int p3, boolean p4) {
        p0.getApplicationContext();
        Context.getApplicationContext(..).getSystemService(ShortcutManager.class);
        ManageDataLauncherActivity.b(Context.getApplicationContext(..), AppClass_001);
        if (if-nez(ManageDataLauncherActivity.b(..))) goto L_24;
        Collections.singletonList("android.support.customtabs.action.SITE_SETTINGS_SHORTCUT");
        Context.getSystemService(..).removeDynamicShortcuts(Collections.singletonList(..));
      L_24:
        new Intent(Collections.singletonList(..), ManageDataLauncherActivity.class);
        new Intent(..).setAction("android.support.customtabs.action.ACTION_MANAGE_TRUSTED_WEB_ACTIVITY_DATA");
        new Intent(..).putExtra("SITE_SETTINGS_URL", AppClass_009);
        new Intent(..).putExtra("PROVIDER_PACKAGE", AppClass_001);
        new ShortcutInfo$Builder(Collections.singletonList(..), "android.support.customtabs.action.SITE_SETTINGS_SHORTCUT");
        Collections.singletonList(..).getString(0x7F080013);
        new ShortcutInfo$Builder(..).setShortLabel(Context.getString(..));
        Collections.singletonList(..).getString(0x7F080012);
        ShortcutInfo$Builder.setLongLabel(Context.getString(..));
        Icon.createWithResource(Collections.singletonList(..), 0x7f050000);
        ShortcutInfo$Builder.setIcon(Icon.createWithResource(..));
        ShortcutInfo$Builder.setIcon(..).setIntent(new Intent(..));
        ShortcutInfo$Builder.setIntent(..).build();
        Collections.singletonList(ShortcutInfo$Builder.build(..));
        Context.getSystemService(..).addDynamicShortcuts(Collections.singletonList(..));
      L_70:
        p0.getApplicationContext();
        TextUtils.isEmpty(AppClass_001);
        if (if-eqz(TextUtils.isEmpty(..))) goto L_81;
      L_81:
        AppClass_008.e(0);
        if (if-nez(AppClass_008.e(..))) goto L_8a;
      L_8a:
        0.getString("org.chromium.webapk.shell_apk.runtimeHost");
      L_90:
        TextUtils.isEmpty(BaseBundle.getString(..));
        if (if-nez(TextUtils.isEmpty(..))) goto L_ab;
        0.getPackageManager();
        TextUtils.isEmpty(BaseBundle.getString(..));
        if (if-nez(TextUtils.isEmpty(..))) goto L_a7;
        Context.getPackageManager(..).getApplicationInfo(BaseBundle.getString(..), 0);
      L_a7:
      L_a8:
        if (if-eqz(0)) goto L_ab;
      L_ab:
        TextUtils.equals(AppClass_001, BaseBundle.getString(..));
      L_af:
        Uri.parse(AppClass_009);
        if (if-eqz(TextUtils.equals(..))) goto L_c6;
        new Intent();
        new Intent(..).setAction("com.google.android.apps.chrome.webapps.WebappManager.ACTION_START_WEBAPP");
      L_c6:
        new Intent("android.intent.action.VIEW", "com.google.android.apps.chrome.webapps.WebappManager.ACTION_START_WEBAPP");
      L_cb:
        if (if-eqz(AppClass_003)) goto L_ed;
        new Intent();
        new Intent(..).setAction("android.intent.action.VIEW");
        Intent.setAction(..).addCategory("android.intent.category.BROWSABLE");
        Uri.parse("http://");
        Intent.addCategory(..).setData(Uri.parse(..));
        new Intent(..).setSelector(Intent.setData(..));
        new Intent(..).setComponent(AppClass_003);
      L_ed:
        new Intent(..).setPackage(Intent.setData(..));
      L_f0:
        new Intent(..).setFlags(p3);
        AppClass_007.getExtras();
        if (if-eqz(Intent.getExtras(..))) goto L_fe;
        new Intent(..).putExtras(Intent.getExtras(..));
      L_fe:
        new Intent(..).removeExtra("org.chromium.webapk.relaunch");
        new Intent(..).putExtra("org.chromium.chrome.browser.webapp_url", AppClass_009);
        Intent.putExtra(..).putExtra("org.chromium.chrome.browser.webapp_source", AppClass_010);
        p0.getPackageName();
        Intent.putExtra(..).putExtra("org.chromium.chrome.browser.webapk_package_name", Context.getPackageName(..));
        Intent.putExtra(..).putExtra("org.chromium.webapk.selected_share_target_activity_class_name", AppClass_014);
        Intent.putExtra(..).putExtra("org.chromium.chrome.browser.webapk_force_navigation", AppClass_011);
        if (if-eqz(p2)) goto L_12f;
        new Intent(..).putExtras(p2);
      L_12f:
        if (if-nez(AppClass_005)) goto L_140;
        if (if-ltz(AppClass_009)) goto L_140;
        new Intent(..).putExtra("org.chromium.chrome.browser.webapk_launch_time", AppClass_012, Intent.putExtra(..));
      L_140:
        if (if-ltz(Intent.putExtra(..))) goto L_14b;
        new Intent(..).putExtra("org.chromium.webapk.new_style_splash_shown_time", AppClass_013, AppClass_012);
      L_14b:
        if (if-eqz(p4)) goto L_151;
        p0.startActivityForResult(new Intent(..), 0);
      L_151:
        p0.startActivity(new Intent(..));
        Log.w("cr_HostBrowserLauncher", "Unable to launch browser in WebAPK mode.");
        p0.printStackTrace();
      L_160:
        return;
    }

}
