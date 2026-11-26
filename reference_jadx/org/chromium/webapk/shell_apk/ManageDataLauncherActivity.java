package org.chromium.webapk.shell_apk;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.Toast;
import org.chromium.webapk.a300c6563ff73dea7_v2.R;
import p000.AbstractC0007d0;

/* compiled from: chromium-WebApk.apk-default-1 */
/* loaded from: classes.dex */
public class ManageDataLauncherActivity extends Activity {

    /* renamed from: c */
    public static final /* synthetic */ int f29c = 0;

    /* renamed from: a */
    public String f30a;

    /* renamed from: b */
    public Uri f31b;

    /* renamed from: b */
    public static boolean m19b(Context context, String str) {
        Bundle m12e = AbstractC0007d0.m12e(context);
        if (m12e == null || !m12e.getBoolean("org.chromium.webapk.shell_apk.enableSiteSettingsShortcut", false)) {
            return false;
        }
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        intent.addCategory("androidx.browser.trusted.category.LaunchWebApkSiteSettings");
        intent.setPackage(str);
        return context.getPackageManager().queryIntentServices(intent, 64).size() > 0;
    }

    /* renamed from: a */
    public final void m20a() {
        String str;
        try {
            str = getPackageManager().getApplicationLabel(getPackageManager().getApplicationInfo(this.f30a, 0)).toString();
        } catch (PackageManager.NameNotFoundException unused) {
            str = this.f30a;
        }
        Toast.makeText(this, getString(R.string.no_support_for_launch_settings, str), 1).show();
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f30a = getIntent().getStringExtra("PROVIDER_PACKAGE");
        this.f31b = Uri.parse(getIntent().getStringExtra("SITE_SETTINGS_URL"));
        if (!m19b(this, this.f30a)) {
            m20a();
            return;
        }
        View progressBar = new ProgressBar(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        progressBar.setLayoutParams(layoutParams);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.addView(progressBar);
        setContentView(frameLayout);
        Intent intent = new Intent();
        intent.setAction("android.support.customtabs.action.ACTION_MANAGE_TRUSTED_WEB_ACTIVITY_DATA");
        intent.setPackage(this.f30a);
        intent.setData(this.f31b);
        intent.putExtra("org.chromium.webapk.is_webapk", true);
        try {
            startActivityForResult(intent, 0);
            finish();
        } catch (ActivityNotFoundException unused) {
            m20a();
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        finish();
    }
}
