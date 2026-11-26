// Original DEX symbol: (default).b
public abstract class AppClass_003 /* orig: AppClass_003 */ {
    public static void AppClass_001(Context p0, Intent p1, String p2, long p3, ComponentName p4) {
        p1.getData();
        new Intent("android.intent.action.VIEW", Intent.getData(..));
        new Intent(..).setComponent(p4);
        new Intent(..).setFlags(0x10000000);
        p1.getExtras();
        if (if-eqz(Intent.getExtras(..))) goto L_1c;
        new Intent(..).putExtras(Intent.getExtras(..));
      L_1c:
        if (if-eqz(p2)) goto L_23;
        new Intent(..).putExtra("org.chromium.webapk.selected_share_target_activity_class_name", p2);
      L_23:
        if (if-eqz("org.chromium.webapk.selected_share_target_activity_class_name")) goto L_2e;
        new Intent(..).putExtra("org.chromium.chrome.browser.webapk_launch_time", p3, v11);
      L_2e:
        if (if-eqz(p2)) goto L_b2;
        new ArrayList();
        AppClass_008.a(p1);
        AppClass_008.a(..).size();
      L_41:
        if (if-ge(0, ArrayList.size(..))) goto L_67;
        AppClass_008.a(..).get(0);
        new ArrayList(..).contains(ArrayList.get(..));
        if (if-nez(ArrayList.contains(..))) goto L_66;
        Process.myPid();
        Process.myUid();
        p0.checkUriPermission(ArrayList.get(..), Process.myPid(..), Process.myUid(..), 1);
        if (if-nez(Context.checkUriPermission(..))) goto L_64;
        new ArrayList(..).add(ArrayList.get(..));
      L_64:
      L_66:
      L_67:
        if (if-lez(0)) goto L_81;
        new StringBuilder("Not forwarding ");
        new StringBuilder(..).append(0);
        new StringBuilder(..).append(" shared URI(AppClass_023) the WebAPK cannot read");
        new StringBuilder(..).toString();
        Log.w("cr_WebApkUtils", StringBuilder.toString(..));
      L_81:
        new ArrayList(..).size();
      L_86:
        if (if-ge(0, ArrayList.size(..))) goto L_a4;
        new ArrayList(..).get(0);
        if (if-eqz(ArrayList.get(..))) goto L_a3;
        if (if-nez(0)) goto L_9b;
        ClipData.newRawUri("webapk_share", ArrayList.get(..));
      L_9b:
        new ClipData$Item(ArrayList.get(..));
        ClipData.newRawUri(..).addItem(new ClipData$Item(..));
      L_a3:
      L_a4:
        if (if-eqz(ClipData.newRawUri(..))) goto L_ac;
        new Intent(..).setClipData(ClipData.newRawUri(..));
        new Intent(..).addFlags(Context.checkUriPermission(..));
      L_ac:
        new ArrayList(..).isEmpty();
      L_b2:
        p0.startActivity(new Intent(..));
        if (if-eqz(0)) goto L_d0;
        Log.w("cr_H2OLauncher", "Unable to pass shared URI grants along, launching without them.", ArrayList.isEmpty(..));
        new Intent(..).setClipData(0);
        new Intent(..).getFlags();
        new Intent(..).setFlags(Intent.getFlags(..));
        p0.startActivity(new Intent(..));
      L_cf:
        return;
      L_d0:
        throw Intent.getFlags(..);
    }

}
