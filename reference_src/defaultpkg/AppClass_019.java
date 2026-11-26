// Original DEX symbol: (default).o
public final class AppClass_019 /* orig: AppClass_019 */ {
    public final Context AppClass_001;
    public final Activity AppClass_003;

    public AppClass_019(Activity p0) {
        new Object();
        AppClass_003 = p0;
        p0.getApplicationContext();
        AppClass_001 = Context.getApplicationContext(..);
        return;
    }

    public final void AppClass_001(AppClass_018 p0) {
        AppClass_008.e(AppClass_001);
        if (if-nez(AppClass_008.e(..))) goto L_e;
        p0.a(0, 0);
        return;
      L_e:
        AppClass_001.getPackageName();
        new StringBuilder("Package name of the WebAPK:");
        new StringBuilder(..).append(Context.getPackageName(..));
        new StringBuilder(..).toString();
        Log.v("cr_LaunchHostBrowserSelector", StringBuilder.toString(..));
        AppClass_011.a(AppClass_001);
        if (if-eqz(AppClass_011.a(..))) goto L_37;
        TextUtils.isEmpty(AppClass_001);
        if (if-nez(TextUtils.isEmpty(..))) goto L_37;
        p0.a(AppClass_011.a(..), 0);
        return;
      L_37:
        AppClass_008.e(..).getString("org.chromium.webapk.shell_apk.runtimeHost");
        AppClass_008.e(..).getString("org.chromium.webapk.shell_apk.runtimeHostApplicationName");
        TextUtils.isEmpty(BaseBundle.getString(..));
        if (if-eqz(TextUtils.isEmpty(..))) goto L_4d;
      L_4d:
        new Object();
        AppClass_001 = p0;
        AppClass_003 = this;
        AppClass_001.getString(0x7F080006);
        LayoutInflater.from(AppClass_003);
        LayoutInflater.from(..).inflate(0x7f060000, 0);
        new TextView(AppClass_003);
        AppClass_003.getString(0x7F080005, TextView.<init>(..));
        new TextView(..).setText(Context.getString(..));
        AppClass_003.getResources();
        Context.getResources(..).getColor(0x7F030004, 0);
        new TextView(..).setTextColor(Resources.getColor(..));
        Context.getResources(..).getDimension(0x7F040002);
        new TextView(..).setTextSize(0, Resources.getDimension(..));
        Context.getResources(..).getDimensionPixelSize(0x7f040000);
        Context.getResources(..).getDimensionPixelSize(0x7F040005);
        new TextView(..).setPaddingRelative(Resources.getDimensionPixelSize(..), Resources.getDimensionPixelSize(..), Resources.getDimensionPixelSize(..), Resources.getDimensionPixelSize(..));
        Context.getResources(..).getDimensionPixelSize(0x7F040001);
        LayoutInflater.inflate(..).setPaddingRelative(Resources.getDimensionPixelSize(..), Resources.getDimensionPixelSize(..), Resources.getDimensionPixelSize(..), Resources.getDimensionPixelSize(..));
        LayoutInflater.inflate(..).findViewById(0x7F010001);
        View.findViewById(..).setImageResource(0x7F050001);
        LayoutInflater.inflate(..).findViewById(0x7F010002);
        View.findViewById(..).setText("Google Chrome");
        AppClass_003.getResources();
        Context.getResources(..).getDimensionPixelSize(0x7F040003);
        View.findViewById(..).setPaddingRelative(Resources.getDimensionPixelSize(..), 0, 0, 0);
        new Object();
        new ContextThemeWrapper(AppClass_003, 16974130);
        new AlertDialog$Builder(new ContextThemeWrapper(..));
        new AlertDialog$Builder(..).setCustomTitle(new TextView(..));
        AlertDialog$Builder.setView(LayoutInflater.inflate(..));
        new Object();
        AlertDialog$Builder.setView(..).setNegativeButton(0x7F080001, new Object(..));
        new Object();
        AppClass_001 = new Object(..);
        AppClass_003 = new Object(..);
        AppClass_005 = "com.android.chrome";
        AlertDialog$Builder.setPositiveButton(0x7F080004, new Object(..));
        new AlertDialog$Builder(..).create();
        new Object();
        AppClass_001 = new Object(..);
        AppClass_003 = new Object(..);
        AlertDialog$Builder.create(..).setOnDismissListener(new Object(..));
        AlertDialog$Builder.create(..).show();
        return;
    }

}
