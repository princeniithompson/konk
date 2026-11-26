package org.chromium.webapk.shell_apk;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import p000.BinderC0011h;

/* compiled from: chromium-WebApk.apk-default-1 */
/* loaded from: classes.dex */
public class IdentityService extends Service {

    /* renamed from: a */
    public final BinderC0011h f28a = new BinderC0011h(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f28a;
    }
}
