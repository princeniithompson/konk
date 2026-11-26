// Original DEX symbol: (default).a0
public final class AppClass_002 /* orig: AppClass_002 */ extends Binder {
    public int AppClass_001;
    public IBinder AppClass_003;
    public WebApkServiceFactory AppClass_005;

    public final int AppClass_001(String p0) {
        if (if-eqz(AppClass_003)) goto L_25;
        AppClass_003.getClass();
        Object.getClass(..).getSuperclass();
        Class.getSuperclass(..).getDeclaredField(p0);
        Class.getDeclaredField(..).setAccessible(1);
        Class.getDeclaredField(..).get(0);
        Field.get(..).intValue();
        Field.get(..).printStackTrace();
      L_25:
        return Integer.intValue(..);
    }

    public final IBinder asBinder() {
        return this;
    }

    public final boolean AppClass_003(int p0, Parcel p1, Parcel p2, int p3) {
        if (if-lt(p0, 1)) goto L_f;
        if (if-gt(p0, 16777215)) goto L_f;
        p1.enforceInterface("org.chromium.webapk.lib.runtime_library.IWebApkApi");
      L_f:
        if (if-eq(p0, 1598968902)) goto L_164;
        Binder.onTransact(p0, p1, p2, p3);
        return Binder.onTransact(..);
        p1.readString();
        p1.readString();
        if (if-ge(Build$VERSION.SDK_INT, 33)) goto L_36;
        Log.w("cr_WebApkServiceImplWrapper", "Cannot request notification permission before Android T.");
      L_36:
        AppClass_005.getApplicationContext();
        new Intent(Context.getApplicationContext(..), NotificationPermissionRequestActivity.class);
        new Intent(..).putExtra("notificationChannelName", "Cannot request notification permission before Android T.");
        new Intent(..).putExtra("notificationChannelId", Parcel.readString(..));
        if (if-lt(Build$VERSION.SDK_INT, 31)) goto L_54;
      L_54:
      L_55:
        AppClass_005.getApplicationContext();
        PendingIntent.getActivity(Context.getApplicationContext(..), 0, new Intent(..), 0);
      L_5d:
        p2.writeNoException();
        if (if-eqz(PendingIntent.getActivity(..))) goto L_69;
        p2.writeInt(Binder.onTransact(..));
        PendingIntent.getActivity(..).writeToParcel(p2, Binder.onTransact(..));
        return Binder.onTransact(..);
      L_69:
        p2.writeInt(0);
        return Binder.onTransact(..);
        AppClass_005.getSystemService("notificationChannelName");
        Context.getSystemService(..).areNotificationsEnabled();
        if (if-ne(NotificationManager.areNotificationsEnabled(..), Binder.onTransact(..))) goto L_91;
        AppClass_005.getApplicationContext();
        Context.getApplicationContext(..).getSharedPreferences("org.chromium.webapk.shell_apk.PrefUtils", 0);
        Context.getSharedPreferences(..).getBoolean("HAS_REQUESTED_NOTIFICATION_PERMISSION", 0);
        if (if-nez(SharedPreferences.getBoolean(..))) goto L_91;
        if (if-lt(Build$VERSION.SDK_INT, 33)) goto L_91;
      L_91:
        p2.writeNoException();
        p2.writeInt(2);
        return Binder.onTransact(..);
        Log.w("cr_WebApkServiceImplWrapper", "Should NOT reach WebApkServiceImplWrapper#finishAndRemoveTaskSdk23()");
        p2.writeNoException();
        p2.writeInt(0);
        return Binder.onTransact(..);
        Parcel.readString();
        Parcel.readInt();
        Parcel.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_b6;
        Notification.CREATOR.createFromParcel("HAS_REQUESTED_NOTIFICATION_PERMISSION");
      L_b6:
        Parcel.readString();
        Log.w("cr_WebApkServiceImplWrapper", "Should NOT reach WebApkServiceImplWrapper#notifyNotificationWithChannel(String, int, Notification, String)");
        p2.writeNoException();
        return Binder.onTransact(..);
        Log.w("cr_WebApkServiceImplWrapper", "Should NOT reach WebApkServiceImplWrapper#notificationPermissionEnabled().");
        p2.writeNoException();
        p2.writeInt(0);
        return Binder.onTransact(..);
        Parcel.readString();
        Parcel.readInt();
        Log.w("cr_WebApkServiceImplWrapper", "Should NOT reach WebApkServiceImplWrapper#cancelNotification(String, int).");
        p2.writeNoException();
        return Binder.onTransact(..);
        Parcel.readString();
        Parcel.readInt();
        Parcel.readInt();
        if (if-eqz(Parcel.readInt(..))) goto L_f3;
        Notification.CREATOR.createFromParcel("HAS_REQUESTED_NOTIFICATION_PERMISSION");
      L_f3:
        Notification.getChannelId();
        if (if-nez(Notification.getChannelId(..))) goto L_fd;
      L_fd:
        "default_channel_id_high".equals("default_channel_id");
        if (if-eqz(String.equals(..))) goto L_107;
      L_107:
      L_108:
        AppClass_005.getString(0x7F080008);
        new NotificationChannel("default_channel_id", Context.getString(..), 3);
        AppClass_005.getSystemService("notificationChannelName");
        Context.getSystemService(..).createNotificationChannel(new NotificationChannel(..));
        Notification$Builder.recoverBuilder(AppClass_005, Parcelable$Creator.createFromParcel(..));
        Notification$Builder.setChannelId("default_channel_id");
        Notification$Builder.build();
        if (if-eqz(AppClass_003)) goto L_153;
        AppClass_003.getClass();
        Object.getClass(..).getMethod("notifyNotification", v3);
        Class.getMethod(..).setAccessible(Binder.onTransact(..));
        Integer.valueOf(Parcel.readInt(..));
        Class.getMethod(..).invoke(AppClass_003, v8);
        AppClass_003.printStackTrace();
      L_153:
        p2.writeNoException();
        Log.w(Context.getString(..), "Should NOT reach WebApkServiceImplWrapper#getSmallIconId().");
        p2.writeNoException();
        p2.writeInt(-1);
      L_164:
        p2.writeString("notifyNotification");
      L_167:
        return Binder.onTransact(..);
    }

    public final boolean onTransact(int p0, Parcel p1, Parcel p2, int p3) {
        Binder.getCallingUid();
        if (if-ne(AppClass_001, Binder.getCallingUid(..))) goto L_5c;
        AppClass_002.a("TRANSACTION_notifyNotification");
        if (if-eq(p0, AppClass_002.a(..))) goto L_57;
        AppClass_002.a("TRANSACTION_checkNotificationPermission");
        if (if-eq(p0, AppClass_002.a(..))) goto L_57;
        AppClass_002.a("TRANSACTION_requestNotificationPermission");
        if (if-eq(p0, AppClass_002.a(..))) goto L_57;
        if (if-eqz(AppClass_003)) goto L_5b;
        AppClass_003.getClass();
        Object.getClass(..).getMethod("onTransact", v3);
        Class.getMethod(..).setAccessible(1);
        Integer.valueOf(p0);
        Integer.valueOf(p3);
        Class.getMethod(..).invoke(AppClass_003, v6);
        Method.invoke(..).booleanValue();
        Method.invoke(..).printStackTrace();
      L_57:
        Method.invoke(..).b(v6, p1, p2, Integer.valueOf(..));
      L_5b:
        return AppClass_002.b(..);
      L_5c:
        new StringBuilder("Unauthorized caller ");
        new StringBuilder(..).append(AppClass_002.b(..));
        new StringBuilder(..).append(" does not match expected host=");
        new StringBuilder(..).append(Class.getMethod(..));
        new StringBuilder(..).toString();
        new RemoteException(StringBuilder.toString(..));
        throw new RemoteException(..);
    }

}
