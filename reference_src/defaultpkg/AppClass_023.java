// Original DEX symbol: (default).s
public final class AppClass_023 /* orig: AppClass_023 */ {
    public SplashActivity AppClass_001;

    public final void onGlobalLayout() {
        AppClass_003.getWidth();
        if (if-eqz(View.getWidth(..))) goto L_67;
        AppClass_003.getHeight();
        if (if-eqz(View.getHeight(..))) goto L_67;
        AppClass_003.getViewTreeObserver();
        View.getViewTreeObserver(..).removeOnGlobalLayoutListener(this);
        AppClass_003.getWidth();
        AppClass_003.getHeight();
        if (if-eqz(View.getWidth(..))) goto L_5c;
        if (if-eqz(View.getHeight(..))) goto L_5c;
        Math.min(1.0f, 0x4b400000);
        Math.round(View.getWidth(..));
        Math.round(View.getHeight(..));
        new Matrix();
        new Matrix(..).postScale(Math.min(..), Math.min(..));
        Bitmap.createBitmap(Math.round(..), Math.round(..), Bitmap$Config.ARGB_8888);
        new Canvas(Bitmap.createBitmap(..));
        new Canvas(..).concat(new Matrix(..));
        AppClass_003.draw(new Canvas(..));
      L_5c:
      L_5d:
        AppClass_005 = 0;
        AppClass_003 = 1;
        AppClass_010.a();
      L_67:
        return;
    }

}
