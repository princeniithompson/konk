package org.chromium.webapk.shell_apk.h2o;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import p000.AbstractC0002b;

/* compiled from: chromium-WebApk.apk-default-1 */
/* loaded from: classes.dex */
public class H2OOpaqueMainActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        if (!getIntent().getBooleanExtra("org.chromium.webapk.bring_to_front", false)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            super.onCreate(bundle);
            Context applicationContext = getApplicationContext();
            overridePendingTransition(0, 0);
            AbstractC0002b.m3a(applicationContext, getIntent(), null, elapsedRealtime, new ComponentName(applicationContext, (Class<?>) SplashActivity.class));
            finish();
            return;
        }
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        ActivityManager activityManager = (ActivityManager) getSystemService("activity");
        if (activityManager != null) {
            try {
                activityManager.moveTaskToFront(getTaskId(), 0);
            } catch (NullPointerException e) {
                Log.w("H2OOpaqueMainActivity", "Caught expected NPE from Android API, see crbug.com/471434499", e);
            }
        }
        finish();
    }
}
