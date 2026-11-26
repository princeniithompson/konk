// Original DEX symbol: (default).a
public abstract class AppClass_001 /* orig: AppClass_001 */ {
    public static void AppClass_001(File p0) {
        if (if-eqz(p0)) goto L_37;
        p0.isDirectory();
        if (if-eqz(File.isDirectory(..))) goto L_1a;
        p0.listFiles();
        if (if-eqz(File.listFiles(..))) goto L_1a;
      L_10:
        if (if-ge(0, v1)) goto L_1a;
        AppClass_001.a(v3);
      L_1a:
        p0.delete();
        if (if-nez(File.delete(..))) goto L_37;
        p0.getAbsolutePath();
        new StringBuilder("Failed to delete : ");
        new StringBuilder(..).append(File.getAbsolutePath(..));
        new StringBuilder(..).toString();
        Log.e("cr.DexLoader", StringBuilder.toString(..));
      L_37:
        return;
    }

}
