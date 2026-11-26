// Original DEX symbol: (default).g
public abstract class AppClass_011 /* orig: AppClass_011 */ {
    public static final HashSet AppClass_001;

    static <clinit>() {
        Arrays.asList(v1);
        new HashSet(Arrays.asList(..));
        AppClass_001 = new HashSet(..);
        return;
    }

    public static AppClass_010 AppClass_001(Context p0) {
        AppClass_008.e(p0);
        if (if-nez(AppClass_008.e(..))) goto L_9;
      L_9:
        0.getString("org.chromium.webapk.shell_apk.runtimeHost");
      L_f:
        TextUtils.isEmpty(BaseBundle.getString(..));
        if (if-nez(TextUtils.isEmpty(..))) goto L_2a;
        p0.getPackageManager();
        TextUtils.isEmpty(BaseBundle.getString(..));
        if (if-nez(TextUtils.isEmpty(..))) goto L_27;
        Context.getPackageManager(..).getApplicationInfo(BaseBundle.getString(..), 0);
      L_27:
      L_28:
        if (if-nez(0)) goto L_2b;
      L_2a:
      L_2b:
        TextUtils.isEmpty(0);
        if (if-nez(TextUtils.isEmpty(..))) goto L_3c;
        new Object();
        AppClass_001 = 0;
        AppClass_003 = 0;
      L_3c:
        new Object(..).getPackageManager();
        new Intent();
        new Intent(..).setAction("android.intent.action.VIEW");
        Intent.setAction(..).addCategory("android.intent.category.BROWSABLE");
        Uri.parse("http://");
        Intent.addCategory(..).setData(Uri.parse(..));
        Context.getPackageManager(..).resolveActivity(Intent.setData(..), 0x10000);
        if (if-eqz(PackageManager.resolveActivity(..))) goto L_73;
        if (if-eqz(activityInfo)) goto L_73;
        new ComponentName(packageName, name);
      L_73:
      L_74:
        if (if-eqz(new Object(..))) goto L_9f;
        new Object(..).getPackageName();
        TextUtils.isEmpty(ComponentName.getPackageName(..));
        if (if-nez(TextUtils.isEmpty(..))) goto L_9f;
        new Object(..).getPackageName();
        TextUtils.isEmpty(ComponentName.getPackageName(..));
        if (if-nez(TextUtils.isEmpty(..))) goto L_90;
        Context.getPackageManager(..).getApplicationInfo(ComponentName.getPackageName(..), 0);
      L_90:
        if (if-eqz(enabled)) goto L_9f;
        new Object();
        new Object(..).getPackageName();
        AppClass_001 = ComponentName.getPackageName(..);
        AppClass_003 = new Object(..);
      L_9f:
        return new Object(..);
    }

    public static boolean AppClass_003(AppClass_009 p0) {
        if (if-nez(AppClass_001)) goto L_1c;
        AppClass_001.equals("org.chromium.arc.intent_helper");
        if (if-nez(String.equals(..))) goto L_1c;
        AppClass_001.equals("org.chromium.arc.webapk");
        if (if-nez(String.equals(..))) goto L_1c;
      L_1c:
      L_1d:
        return 0;
    }

}
