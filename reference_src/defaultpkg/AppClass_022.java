// Original DEX symbol: (default).r
public final class AppClass_022 /* orig: AppClass_022 */ {
    public long AppClass_001;
    public SplashActivity AppClass_003;

    public final void AppClass_001(AppClass_010 p0, boolean p1) {
        if (if-nez(p0)) goto L_8;
        AppClass_003.finish();
      L_8:
        AppClass_003.getIntent();
        AppClass_009.a(AppClass_003, Activity.getIntent(..), p0, p1, -1L, v5, AppClass_001, v7);
        if (if-nez(AppClass_009.a(..))) goto L_1e;
        AppClass_003.finish();
      L_1e:
        AppClass_003.getApplicationContext();
        AppClass_011.b(AppClass_009.a(..));
        if (if-nez(AppClass_011.b(..))) goto L_58;
        AppClass_007.a(AppClass_003, AppClass_009.a(..), 0, 0x10000000, 0);
        new ComponentName(Context.getApplicationContext(..), H2OMainActivity.class);
        new ComponentName(Context.getApplicationContext(..), H2OOpaqueMainActivity.class);
        AppClass_004.a(Context.getApplicationContext(..));
        AppClass_004.a(..).edit();
        SharedPreferences.edit(..).commit();
        Context.getApplicationContext(..).getPackageManager();
        Context.getPackageManager(..).setComponentEnabledSetting(new ComponentName(..), 1, 1);
        Context.getPackageManager(..).setComponentEnabledSetting(new ComponentName(..), 2, 0);
        AppClass_003.finish();
      L_58:
        AppClass_007 = 2;
        AppClass_007 = 1;
        AppClass_010.a();
      L_61:
        return;
    }

}
