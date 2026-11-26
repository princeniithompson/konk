package org.chromium.webapk.shell_apk;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import p000.AbstractC0006d;
import p000.AbstractC0007d0;
import p000.C0008e;
import p000.C0018o;
import p000.C0028y;

/* compiled from: chromium-WebApk.apk-default-1 */
/* loaded from: classes.dex */
public class TransparentLauncherActivity extends Activity {
    /* renamed from: a */
    public void mo21a(C0008e c0008e) {
        if (c0008e != null) {
            AbstractC0007d0.m9b(getApplicationContext(), c0008e);
            AbstractC0006d.m7a(this, c0008e, null, 268435456, false);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        super.onCreate(bundle);
        C0018o c0018o = new C0018o(this);
        C0028y c0028y = new C0028y();
        c0028y.f59a = elapsedRealtime;
        c0028y.f60b = this;
        c0018o.m18a(c0028y);
    }
}
