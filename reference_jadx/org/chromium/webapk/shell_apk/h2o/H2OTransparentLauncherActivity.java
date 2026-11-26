package org.chromium.webapk.shell_apk.h2o;

import android.content.ComponentName;
import android.content.Context;
import org.chromium.webapk.shell_apk.TransparentLauncherActivity;
import p000.AbstractC0002b;
import p000.AbstractC0006d;
import p000.AbstractC0007d0;
import p000.AbstractC0010g;
import p000.C0008e;

/* compiled from: chromium-WebApk.apk-default-1 */
/* loaded from: classes.dex */
public class H2OTransparentLauncherActivity extends TransparentLauncherActivity {
    @Override // org.chromium.webapk.shell_apk.TransparentLauncherActivity
    /* renamed from: a */
    public final void mo21a(C0008e c0008e) {
        ComponentName componentName;
        ComponentName componentName2;
        if (c0008e != null) {
            AbstractC0007d0.m9b(getApplicationContext(), c0008e);
            boolean m16b = AbstractC0010g.m16b(c0008e);
            Context applicationContext = getApplicationContext();
            boolean z = c0008e.f4a;
            boolean z2 = true;
            if (m16b) {
                boolean z3 = !z;
                int componentEnabledSetting = applicationContext.getPackageManager().getComponentEnabledSetting(new ComponentName(applicationContext, (Class<?>) H2OOpaqueMainActivity.class));
                if (componentEnabledSetting == 0) {
                    z2 = z3;
                } else if (componentEnabledSetting != 1) {
                    z2 = false;
                }
                if (!z2) {
                    componentName = new ComponentName(applicationContext, (Class<?>) H2OMainActivity.class);
                    componentName2 = componentName;
                }
                componentName2 = null;
            } else {
                int componentEnabledSetting2 = applicationContext.getPackageManager().getComponentEnabledSetting(new ComponentName(applicationContext, (Class<?>) H2OMainActivity.class));
                if (componentEnabledSetting2 != 0) {
                    z = componentEnabledSetting2 == 1;
                }
                if (!z) {
                    componentName = new ComponentName(applicationContext, (Class<?>) SplashActivity.class);
                    componentName2 = componentName;
                }
                componentName2 = null;
            }
            if (componentName2 != null) {
                AbstractC0002b.m3a(getApplicationContext(), getIntent(), c0008e.f13j, -1L, componentName2);
            } else if (!m16b) {
                AbstractC0006d.m7a(this, c0008e, null, 268435456, false);
            } else {
                Context applicationContext2 = getApplicationContext();
                AbstractC0002b.m3a(applicationContext2, getIntent(), c0008e.f13j, c0008e.f11h, new ComponentName(applicationContext2, (Class<?>) SplashActivity.class));
            }
        }
    }
}
