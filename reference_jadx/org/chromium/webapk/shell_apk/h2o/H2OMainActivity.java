package org.chromium.webapk.shell_apk.h2o;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import org.chromium.webapk.shell_apk.TransparentLauncherActivity;
import p000.AbstractC0003b0;
import p000.AbstractC0006d;
import p000.AbstractC0010g;
import p000.C0008e;

/* compiled from: chromium-WebApk.apk-default-1 */
/* loaded from: classes.dex */
public class H2OMainActivity extends TransparentLauncherActivity {
    @Override // org.chromium.webapk.shell_apk.TransparentLauncherActivity
    /* renamed from: a */
    public final void mo21a(C0008e c0008e) {
        if (c0008e != null) {
            Context applicationContext = getApplicationContext();
            if (AbstractC0010g.m16b(c0008e)) {
                if (System.currentTimeMillis() - AbstractC0003b0.m4a(applicationContext).getLong("org.chromium.webapk.shell_apk.request_host_browser_relaunch_timestamp", -1L) > 20000) {
                    long currentTimeMillis = System.currentTimeMillis();
                    SharedPreferences.Editor edit = getSharedPreferences("org.chromium.webapk.shell_apk", 0).edit();
                    edit.putLong("org.chromium.webapk.shell_apk.request_host_browser_relaunch_timestamp", currentTimeMillis);
                    edit.commit();
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("org.chromium.webapk.relaunch", true);
                    AbstractC0006d.m7a(this, c0008e, bundle, 268435456, false);
                    ComponentName componentName = new ComponentName(applicationContext, (Class<?>) H2OOpaqueMainActivity.class);
                    ComponentName componentName2 = getComponentName();
                    AbstractC0003b0.m4a(applicationContext).edit().commit();
                    PackageManager packageManager = applicationContext.getPackageManager();
                    packageManager.setComponentEnabledSetting(componentName, 1, 1);
                    packageManager.setComponentEnabledSetting(componentName2, 2, 0);
                    return;
                }
            }
            AbstractC0006d.m7a(this, c0008e, null, 268435456, false);
        }
    }
}
