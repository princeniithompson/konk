// Original DEX symbol: (default).q
public final class AppClass_021 /* orig: AppClass_021 */ {
    public SplashActivity AppClass_001;

    public final void run() {
        if (if-nez(AppClass_005)) goto L_f;
        AppClass_001.a(0, Bitmap$CompressFormat.PNG);
      L_f:
        new AppWorker_024(AppClass_001, 0);
        new AppWorker_024(..).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, 0);
        AppClass_001 = AsyncTask.executeOnExecutor(..);
      L_1f:
        return;
    }

}
