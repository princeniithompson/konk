// Original DEX symbol: (default).i
public final class AppClass_013 /* orig: AppClass_013 */ {
    public AppClass_016 AppClass_001;
    public AppClass_017 AppClass_003;
    public String AppClass_005;

    public final void onClick(DialogInterface p0, int p1) {
        AppClass_001 = 1;
        new StringBuilder("market://details?id=");
        new StringBuilder(..).append(AppClass_005);
        new StringBuilder(..).toString();
        Uri.parse(StringBuilder.toString(..));
        new Intent("android.intent.action.VIEW", Uri.parse(..));
        new Intent(..).addFlags(0x10000000);
        AppClass_003.startActivity(new Intent(..));
        AppClass_001.a(0, 1);
        return;
    }

}
