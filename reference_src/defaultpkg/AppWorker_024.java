// Original DEX symbol: (default).t
public final class AppWorker_024 /* orig: AppWorker_024 */ extends AsyncTask {
    public final Bitmap AppClass_001;
    public final SplashActivity AppClass_003;

    public AppWorker_024(SplashActivity p0, Bitmap p1) {
        AppClass_001 = p1;
        AppClass_003 = p0;
        new AsyncTask();
        return;
    }

    public final Object doInBackground(Object[] p0) {
        new ByteArrayOutputStream();
        AppClass_001.getWidth();
        AppClass_001.getHeight();
        if (if-gt(Bitmap.getWidth(..), 0x100000)) goto L_19;
      L_19:
      L_1b:
        AppClass_001.compress(Bitmap$CompressFormat.JPEG, 100, new ByteArrayOutputStream(..));
        new ByteArrayOutputStream(..).toByteArray();
        Pair.create(ByteArrayOutputStream.toByteArray(..), Bitmap$CompressFormat.JPEG);
        new ByteArrayOutputStream(..).close();
        new ByteArrayOutputStream(..).close();
        Pair.create(..).addSuppressed(new ByteArrayOutputStream(..));
      L_35:
        throw Pair.create(..);
      L_37:
        return 0;
    }

    public final void onPostExecute(Object p0) {
        AppClass_001 = 0;
        if (if-nez(p0)) goto L_c;
      L_c:
      L_14:
        AppClass_003.a(first, second);
        return;
    }

}
