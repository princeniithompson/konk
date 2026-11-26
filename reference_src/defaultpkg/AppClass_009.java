// Original DEX symbol: (default).e
public final class AppClass_009 /* orig: AppClass_009 */ {
    public boolean AppClass_001;
    public AppClass_010 AppClass_003;
    public boolean AppClass_005;
    public Intent AppClass_007;
    public String AppClass_009;
    public int AppClass_010;
    public boolean AppClass_011;
    public long AppClass_012;
    public long AppClass_013;
    public String AppClass_014;

    public static AppClass_009 AppClass_001(Context p0, Intent p1, AppClass_010 p2, boolean p3, long p4, long p5) {
        AppClass_008.e(p0);
        if (if-eqz(AppClass_008.e(..))) goto L_1b2;
        p1.getLongExtra("org.chromium.chrome.browser.webapk_launch_time", -1L, v5);
        if (if-gtz(0L)) goto L_17;
      L_17:
        p1.getStringExtra("org.chromium.webapk.selected_share_target_activity_class_name");
        p1.getAction();
        "android.intent.action.SEND".equals(Intent.getAction(..));
        if (if-nez(String.equals(..))) goto L_35;
        p1.getAction();
        String.equals(Intent.getAction(..));
        if (if-eqz(String.equals(..))) goto L_40;
      L_35:
        p1.getComponent();
        p1.getComponent();
        Intent.getComponent(..).getClassName();
      L_40:
        if (if-eqz(ComponentName.getClassName(..))) goto L_124;
        p0.getPackageName();
        new ComponentName(Context.getPackageName(..), ComponentName.getClassName(..));
        p0.getPackageManager();
        Context.getPackageManager(..).getActivityInfo(new ComponentName(..), 128);
        if (if-eqz(PackageManager.getActivityInfo(..))) goto L_5e;
      L_5e:
      L_5f:
        if (if-eqz(0)) goto L_8f;
        0.getString("org.chromium.webapk.shell_apk.shareMethod");
        TextUtils.isEmpty(BaseBundle.getString(..));
        if (if-eqz(TextUtils.isEmpty(..))) goto L_6f;
      L_6f:
        0.toUpperCase(Locale.ENGLISH);
        "POST".equals(String.toUpperCase(..));
      L_7b:
        if (if-eqz(String.equals(..))) goto L_85;
        0.getString("org.chromium.webapk.shell_apk.shareAction");
      L_85:
        BaseBundle.getString(..).getString("org.chromium.webapk.shell_apk.shareAction");
        TextUtils.isEmpty(BaseBundle.getString(..));
        if (if-eqz(TextUtils.isEmpty(..))) goto L_92;
      L_8f:
      L_92:
        new ArrayList();
        0.getString("org.chromium.webapk.shell_apk.shareParamTitle");
        p1.getStringExtra("android.intent.extra.SUBJECT");
        new Pair(BaseBundle.getString(..), Intent.getStringExtra(..));
        new ArrayList(..).add(new Pair(..));
        0.getString("org.chromium.webapk.shell_apk.shareParamText");
        p1.getStringExtra("android.intent.extra.TEXT");
        new Pair(BaseBundle.getString(..), Intent.getStringExtra(..));
        new ArrayList(..).add(new Pair(..));
        new Uri$Builder();
        new ArrayList(..).size();
      L_c8:
        if (if-ge(0, ArrayList.size(..))) goto L_f2;
        new ArrayList(..).get(0);
        TextUtils.isEmpty(first);
        if (if-nez(TextUtils.isEmpty(..))) goto L_f1;
        TextUtils.isEmpty(second);
        if (if-nez(TextUtils.isEmpty(..))) goto L_f1;
        new Uri$Builder(..).appendQueryParameter(first, second);
      L_f1:
      L_f2:
        Uri.parse(BaseBundle.getString(..));
        Uri.parse(..).buildUpon();
        new Uri$Builder(..).build();
        Uri$Builder.build(..).toString();
        TextUtils.isEmpty(Uri.toString(..));
        if (if-eqz(TextUtils.isEmpty(..))) goto L_10a;
      L_10a:
        BaseBundle.getString(..).replace("%20", "+");
        String.replace(..).substring(1);
        Uri.buildUpon(..).encodedQuery(String.substring(..));
        Uri.buildUpon(..).build();
        Uri$Builder.build(..).toString();
      L_121:
      L_124:
        p1.getDataString();
        TextUtils.isEmpty(Intent.getDataString(..));
        if (if-nez(TextUtils.isEmpty(..))) goto L_141;
        p1.getDataString();
        p1.getIntExtra("org.chromium.chrome.browser.webapp_source", 9);
        p1.getBooleanExtra("org.chromium.chrome.browser.webapk_force_navigation", 1);
      L_141:
        AppClass_008.e(..).getString("org.chromium.webapk.shell_apk.startUrl");
      L_146:
        if (if-eqz(BaseBundle.getString(..))) goto L_1b2;
        AppClass_008.e(..).getString("org.chromium.webapk.shell_apk.startUrl");
        AppClass_008.e(..).getString("org.chromium.webapk.shell_apk.loggedIntentUrlParam");
        TextUtils.isEmpty(BaseBundle.getString(..));
        if (if-nez(TextUtils.isEmpty(..))) goto L_17b;
        BaseBundle.getString(..).startsWith(BaseBundle.getString(..));
        if (if-eqz(String.startsWith(..))) goto L_16c;
        Uri.parse(BaseBundle.getString(..));
        Uri.parse(..).getQueryParameter(BaseBundle.getString(..));
        TextUtils.isEmpty(Uri.getQueryParameter(..));
        if (if-eqz(TextUtils.isEmpty(..))) goto L_17b;
      L_16c:
        Uri.parse(BaseBundle.getString(..));
        Uri.parse(..).buildUpon();
        Uri.buildUpon(..).appendQueryParameter(BaseBundle.getString(..), BaseBundle.getString(..));
        Uri.buildUpon(..).toString();
      L_17b:
        if (if-eqz(Uri$Builder.toString(..))) goto L_1b2;
        Uri$Builder.toString(..).startsWith("http:");
        if (if-nez(String.startsWith(..))) goto L_18d;
        Uri$Builder.toString(..).startsWith("https:");
        if (if-eqz(String.startsWith(..))) goto L_1b2;
      L_18d:
        AppClass_008.e(..).getBoolean("org.chromium.webapk.shell_apk.isArcChromeOs");
        new Object();
        AppClass_001 = BaseBundle.getBoolean(..);
        AppClass_003 = p2;
        AppClass_005 = p3;
        AppClass_007 = p1;
        AppClass_009 = Uri$Builder.toString(..);
        AppClass_010 = Intent.getIntExtra(..);
        AppClass_011 = Intent.getIntExtra(..);
        AppClass_012 = p4;
        AppClass_013 = p5;
        AppClass_014 = ComponentName.getClassName(..);
      L_1b2:
        return new Object(..);
    }

}
