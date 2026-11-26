// Original DEX symbol: (default).d0
public abstract class AppClass_008 /* orig: AppClass_008 */ {
    public static ArrayList AppClass_001(Intent p0) {
        new ArrayList();
        if (if-lt(Build$VERSION.SDK_INT, 34)) goto L_12;
        AppClass_006.b(p0);
      L_12:
        p0.getParcelableArrayListExtra("android.intent.extra.STREAM");
      L_16:
        if (if-nez(Intent.getParcelableArrayListExtra(..))) goto L_30;
        new ArrayList(1);
        if (if-lt(Build$VERSION.SDK_INT, 34)) goto L_27;
        AppClass_006.a(p0);
      L_27:
        AppClass_006.a(..).getParcelableExtra("android.intent.extra.STREAM");
      L_2b:
        new ArrayList(..).add(Intent.getParcelableExtra(..));
      L_30:
        new ArrayList(..).size();
      L_35:
        if (if-ge(0, ArrayList.size(..))) goto L_45;
        new ArrayList(..).get(0);
        if (if-eqz(ArrayList.get(..))) goto L_44;
        new ArrayList(..).add(ArrayList.get(..));
      L_44:
      L_45:
        return new ArrayList(..);
    }

    public static void AppClass_003(Context p0, AppClass_009 p1) {
        if (if-eqz(AppClass_014)) goto L_2b;
        AppClass_008.a(AppClass_007);
        AppClass_008.a(..).size();
      L_f:
        if (if-ge(0, ArrayList.size(..))) goto L_2b;
        AppClass_008.a(..).get(0);
        p0.grantUriPermission(AppClass_001, ArrayList.get(..), 1);
        Log.w("cr_WebApkUtils", "Unable to grant Uri permission", ArrayList.get(..));
      L_2a:
      L_2b:
        return;
    }

    public static boolean AppClass_005(Context p0) {
        p0.getResources();
        Context.getResources(..).getConfiguration();
        if (if-ne(uiMode, 32)) goto L_12;
      L_12:
      L_13:
        return 0;
    }

    public static boolean AppClass_007(SplashActivity p0) {
        p0.getApplicationContext();
        Context.getApplicationContext(..).getPackageManager();
        Context.getPackageManager(..).hasSystemFeature("android.hardware.type.automotive");
        Log.e("cr_WebApkUtils", "Unable to query for Automotive system feature", PackageManager.hasSystemFeature(..));
      L_18:
        return 0;
    }

    public static Bundle AppClass_009(Context p0) {
        p0.getPackageManager();
        p0.getPackageName();
        Context.getPackageManager(..).getApplicationInfo(Context.getPackageName(..), 128);
      L_12:
        return 0;
    }

    public static boolean AppClass_010(int p0) {
        Color.red(p0);
        Color.green(p0);
        Color.blue(p0);
        if (if-gez(v3)) goto L_2b;
      L_2b:
        Math.pow(v9, v10, 2.4000000953674316, v5);
      L_33:
        if (if-gez(v3)) goto L_39;
      L_39:
        Math.pow(Color.green(..), v3, 2.4000000953674316, v5);
      L_41:
        if (if-gez(1025565713)) goto L_47;
      L_47:
        Math.pow(1065814589, 1029785518, 2.4000000953674316, v5);
      L_4f:
        Math.abs(1065772646);
        return Math.abs(..);
    }

}
