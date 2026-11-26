package org.chromium.webapk.shell_apk;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: chromium-WebApk.apk-default-1 */
/* loaded from: classes.dex */
public class NotificationPermissionRequestActivity extends Activity {

    /* renamed from: d */
    public static final /* synthetic */ int f32d = 0;

    /* renamed from: a */
    public String f33a;

    /* renamed from: b */
    public String f34b;

    /* renamed from: c */
    public Messenger f35c;

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT < 33) {
            Log.w("PermissionRequestActivity", "Cannot request notification permission before Android T.");
            finish();
            return;
        }
        String stringExtra = getIntent().getStringExtra("notificationChannelName");
        String stringExtra2 = getIntent().getStringExtra("notificationChannelId");
        Messenger messenger = (Messenger) getIntent().getParcelableExtra("messenger");
        if (stringExtra == null || stringExtra2 == null || messenger == null) {
            Log.w("PermissionRequestActivity", "Finishing because not all required extras were provided.");
            finish();
            return;
        }
        this.f33a = stringExtra;
        this.f34b = stringExtra2;
        this.f35c = messenger;
        if (getApplicationContext().getApplicationInfo().targetSdkVersion < 33) {
            ((NotificationManager) getSystemService("notification")).createNotificationChannel(new NotificationChannel(this.f34b, this.f33a, "default_channel_id_high".equals(this.f34b) ? 4 : 3));
        }
        requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        boolean z = 0;
        z = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= strArr.length) {
                break;
            }
            if (strArr[i2].equals("android.permission.POST_NOTIFICATIONS")) {
                getApplicationContext().getSharedPreferences("org.chromium.webapk.shell_apk.PrefUtils", 0).edit().putBoolean("HAS_REQUESTED_NOTIFICATION_PERMISSION", true).apply();
                if (iArr[i2] == 0) {
                    z = 1;
                }
            } else {
                i2++;
            }
        }
        if (z == 0) {
            z = ((NotificationManager) getSystemService("notification")).areNotificationsEnabled();
        }
        Messenger messenger = this.f35c;
        Bundle bundle = new Bundle();
        bundle.putInt("permissionStatus", !z);
        Message obtain = Message.obtain();
        obtain.setData(bundle);
        try {
            messenger.send(obtain);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        finish();
    }
}
