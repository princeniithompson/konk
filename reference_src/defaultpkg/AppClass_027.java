// Original DEX symbol: (default).w
public abstract class AppClass_027 /* orig: AppClass_027 */ {
    public static FrameLayout AppClass_001(Context p0) {
        p0.getResources();
        Context.getResources(..).getDrawable(0x7F050007, 0);
        if (if-eqz(Resources.getDrawable(..))) goto L_15;
        Resources.getDrawable(..).getBitmap();
      L_15:
      L_16:
        AppClass_008.c(p0);
        if (if-eqz(AppClass_008.c(..))) goto L_24;
        Context.getResources(..).getColor(0x7F030001, 0);
      L_24:
        Context.getResources(..).getColor(0x7f030000, 0);
      L_2a:
        new FrameLayout(p0);
        p0.getResources();
        Context.getResources(..).getBoolean(0x7f020000);
      L_3b:
        Context.getResources(..).getString(0x7F080006);
        AppClass_008.f(Resources.getColor(..));
        p0.getResources();
        if (if-eqz(0)) goto L_6b;
        Context.getResources(..).getDisplayMetrics();
        0.getScaledWidth(Resources.getDisplayMetrics(..));
        0.getScaledHeight(Resources.getDisplayMetrics(..));
        Math.min(Bitmap.getScaledWidth(..), Bitmap.getScaledHeight(..));
        Context.getResources(..).getDimensionPixelSize(0x7F040009);
        if (if-lt(Math.min(..), Resources.getDimensionPixelSize(..))) goto L_6b;
      L_6b:
        LayoutInflater.from(p0);
        LayoutInflater.from(..).inflate(0x7F060002, new FrameLayout(..), 1);
        LayoutInflater.inflate(..).findViewById(0x7F010006);
        View.findViewById(..).setText(Resources.getString(..));
        if (if-eqz(AppClass_008.f(..))) goto L_92;
        p0.getResources();
        Context.getResources(..).getColor(0x7F030007, 0);
        View.findViewById(..).setTextColor(Resources.getColor(..));
      L_92:
        LayoutInflater.inflate(..).findViewById(0x7F010004);
        if (if-eqz(View.findViewById(..))) goto L_ac;
        if (if-eqz(0)) goto L_a9;
        if (if-eqz(0)) goto L_a9;
        Icon.createWithAdaptiveBitmap(0);
        View.findViewById(..).setImageIcon(Icon.createWithAdaptiveBitmap(..));
      L_a9:
        View.findViewById(..).setImageBitmap(0);
      L_ac:
        new FrameLayout(..).setBackgroundColor(Resources.getColor(..));
        return new FrameLayout(..);
    }

}
