// Original DEX symbol: (default).x
public abstract class AppClass_028 /* orig: AppClass_028 */ {
    public static View AppClass_001(Context p0) {
        LayoutInflater.from(p0);
        LayoutInflater.from(..).inflate(0x7F060001, 0);
        p0.getResources();
        Context.getResources(..).getBoolean(0x7f020000);
      L_18:
        if (if-eqz(0)) goto L_3d;
        p0.getResources();
        Context.getResources(..).getDrawable(0x7F050007, 0);
        if (if-eqz(Resources.getDrawable(..))) goto L_2d;
        Resources.getDrawable(..).getBitmap();
      L_2d:
        LayoutInflater.inflate(..).findViewById(0x7F010003);
        Icon.createWithAdaptiveBitmap(BitmapDrawable.getBitmap(..));
        View.findViewById(..).setImageIcon(Icon.createWithAdaptiveBitmap(..));
      L_3d:
        return LayoutInflater.inflate(..);
    }

}
