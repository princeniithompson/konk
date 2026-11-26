package org.chromium.webapk.shell_apk.h2o;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import java.util.Iterator;
import p000.AbstractC0003b0;
import p000.AbstractC0006d;
import p000.AbstractC0007d0;
import p000.AbstractC0026w;
import p000.AbstractC0027x;
import p000.AbstractC0029z;
import p000.C0008e;
import p000.C0018o;
import p000.C0019p;
import p000.C0021r;
import p000.RunnableC0020q;
import p000.ViewTreeObserverOnGlobalLayoutListenerC0022s;

/* compiled from: chromium-WebApk.apk-default-1 */
/* loaded from: classes.dex */
public class SplashActivity extends Activity {

    /* renamed from: g */
    public static final /* synthetic */ int f36g = 0;

    /* renamed from: a */
    public AsyncTask f37a;

    /* renamed from: b */
    public View f38b;

    /* renamed from: c */
    public Bitmap f39c;

    /* renamed from: d */
    public C0008e f40d;

    /* renamed from: e */
    public byte f41e;

    /* renamed from: f */
    public final C0019p f42f;

    public SplashActivity() {
        RunnableC0020q runnableC0020q = new RunnableC0020q();
        runnableC0020q.f51a = this;
        C0019p c0019p = new C0019p();
        c0019p.f46a = runnableC0020q;
        this.f42f = c0019p;
    }

    /* renamed from: a */
    public final void m22a(byte[] bArr, Bitmap.CompressFormat compressFormat) {
        int width = this.f38b.getWidth();
        int height = this.f38b.getHeight();
        Bitmap.CompressFormat compressFormat2 = SplashContentProvider.f43b;
        SharedPreferences.Editor edit = AbstractC0003b0.m4a(this).edit();
        edit.putInt("org.chromium.webapk.shell_apk.splash_width", width);
        edit.putInt("org.chromium.webapk.shell_apk.splash_height", height);
        edit.apply();
        SplashContentProvider.f43b = compressFormat;
        SplashContentProvider.m23a(bArr);
        C0008e c0008e = this.f40d;
        Log.v("cr_H2OLauncher", "WebAPK Launch URL: " + c0008e.f8e);
        Bundle bundle = new Bundle();
        bundle.putBoolean("org.chromium.chrome.browser.webapk.splash_provided_by_webapk", true);
        AbstractC0006d.m7a(this, c0008e, bundle, 65536, true);
        this.f40d = null;
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (this.f41e == 2 || i2 != 0) {
            return;
        }
        this.f41e = (byte) 1;
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        ComponentName componentName;
        int i;
        View m26a;
        super.onCreate(bundle);
        if (this.f38b == null) {
            Bundle m12e = AbstractC0007d0.m12e(this);
            int m28a = (int) AbstractC0029z.m28a(m12e, "org.chromium.webapk.shell_apk.themeColor", -1L);
            int m28a2 = (int) AbstractC0029z.m28a(m12e, "org.chromium.webapk.shell_apk.darkThemeColor", (int) AbstractC0029z.m28a(m12e, "org.chromium.webapk.shell_apk.themeColor", -16777216L));
            if (!AbstractC0007d0.m10c(this)) {
                m28a2 = m28a;
            }
            Window window = getWindow();
            window.addFlags(Integer.MIN_VALUE);
            if (AbstractC0007d0.m11d(this)) {
                window.setStatusBarColor(-16777216);
            } else {
                window.setStatusBarColor(m28a2);
            }
            boolean m13f = AbstractC0007d0.m13f(m28a);
            View rootView = getWindow().getDecorView().getRootView();
            int systemUiVisibility = rootView.getSystemUiVisibility();
            rootView.setSystemUiVisibility((m13f || AbstractC0007d0.m11d(this)) ? systemUiVisibility & (-8193) : systemUiVisibility | 8192);
            String string = m12e.getString("org.chromium.webapk.shell_apk.orientation");
            if (string == null || !string.equals("natural")) {
                i = -1;
            } else {
                Display defaultDisplay = ((WindowManager) getSystemService("window")).getDefaultDisplay();
                int rotation = defaultDisplay.getRotation();
                i = 0;
                if (rotation == 0 || rotation == 2 ? defaultDisplay.getHeight() >= defaultDisplay.getWidth() : defaultDisplay.getHeight() < defaultDisplay.getWidth()) {
                    i = 1;
                }
            }
            if (i != -1) {
                setRequestedOrientation(i);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                m26a = AbstractC0027x.m27a(this);
                this.f38b = m26a;
            } else {
                m26a = AbstractC0026w.m26a(this);
                this.f38b = m26a;
            }
            ViewTreeObserver viewTreeObserver = m26a.getViewTreeObserver();
            ViewTreeObserverOnGlobalLayoutListenerC0022s viewTreeObserverOnGlobalLayoutListenerC0022s = new ViewTreeObserverOnGlobalLayoutListenerC0022s();
            viewTreeObserverOnGlobalLayoutListenerC0022s.f54a = this;
            viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC0022s);
            setContentView(this.f38b);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ComponentName componentName2 = new ComponentName(this, (Class<?>) SplashActivity.class);
        int taskId = getTaskId();
        Iterator<ActivityManager.AppTask> it = ((ActivityManager) getSystemService("activity")).getAppTasks().iterator();
        while (true) {
            if (!it.hasNext()) {
                componentName = null;
                break;
            }
            try {
                ActivityManager.RecentTaskInfo taskInfo = it.next().getTaskInfo();
                if (taskInfo != null && taskInfo.id == taskId) {
                    componentName = taskInfo.topActivity;
                    break;
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        if (componentName2.equals(componentName)) {
            C0018o c0018o = new C0018o(this);
            C0021r c0021r = new C0021r();
            c0021r.f52a = elapsedRealtime;
            c0021r.f53b = this;
            c0018o.m18a(c0021r);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        SplashContentProvider.m23a(null);
        AsyncTask asyncTask = this.f37a;
        if (asyncTask != null) {
            asyncTask.cancel(false);
            this.f37a = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.f41e = (byte) 2;
        C0019p c0019p = this.f42f;
        c0019p.f50e = false;
        c0019p.f49d = false;
        c0019p.f48c = false;
        C0018o c0018o = new C0018o(this);
        C0021r c0021r = new C0021r();
        c0021r.f52a = -1L;
        c0021r.f53b = this;
        c0018o.m18a(c0021r);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f41e == 1) {
            finish();
            return;
        }
        this.f41e = (byte) 0;
        C0019p c0019p = this.f42f;
        c0019p.f48c = true;
        c0019p.m25a();
    }
}
