// Original DEX symbol: (default).h
public final class AppClass_012 /* orig: AppClass_012 */ extends Binder {
    public final IdentityService AppClass_001;

    public AppClass_012(IdentityService p0) {
        AppClass_001 = p0;
        new Binder();
        new Binder(..).attachInterface(new Binder(..), "org.chromium.webapk.lib.common.identity_service.IIdentityService");
        return;
    }

    public final IBinder asBinder() {
        return this;
    }

    public final boolean onTransact(int p0, Parcel p1, Parcel p2, int p3) {
        if (if-lt(p0, 1)) goto L_d;
        if (if-gt(p0, 16777215)) goto L_d;
        p1.enforceInterface("org.chromium.webapk.lib.common.identity_service.IIdentityService");
      L_d:
        if (if-eq(p0, 1)) goto L_14;
        Binder.onTransact(p0, p1, p2, p3);
      L_14:
        AppClass_001.getApplicationContext();
        AppClass_011.a(Context.getApplicationContext(..));
        if (if-eqz(AppClass_011.a(..))) goto L_23;
      L_23:
      L_24:
        p2.writeNoException();
        p2.writeString(0);
      L_2a:
        return Binder.onTransact(..);
    }

}
