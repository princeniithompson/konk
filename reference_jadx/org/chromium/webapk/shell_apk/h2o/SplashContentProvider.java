package org.chromium.webapk.shell_apk.h2o;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.view.View;
import java.io.FileOutputStream;
import java.util.concurrent.atomic.AtomicReference;
import p000.AbstractC0003b0;
import p000.AbstractC0026w;
import p000.AbstractC0027x;
import p000.C0025v;
import p000.RunnableC0024u;

/* compiled from: chromium-WebApk.apk-default-1 */
/* loaded from: classes.dex */
public class SplashContentProvider extends ContentProvider implements ContentProvider.PipeDataWriter {

    /* renamed from: b */
    public static Bitmap.CompressFormat f43b;

    /* renamed from: c */
    public static final AtomicReference f44c = new AtomicReference();

    /* renamed from: a */
    public String f45a;

    /* renamed from: a */
    public static byte[] m23a(byte[] bArr) {
        C0025v c0025v;
        if (bArr != null) {
            RunnableC0024u runnableC0024u = new RunnableC0024u();
            c0025v = new C0025v();
            c0025v.f57a = bArr;
            Handler handler = new Handler();
            c0025v.f58b = handler;
            handler.postDelayed(runnableC0024u, 10000L);
        } else {
            c0025v = null;
        }
        C0025v c0025v2 = (C0025v) f44c.getAndSet(c0025v);
        if (c0025v2 == null) {
            return null;
        }
        c0025v2.f58b.removeCallbacksAndMessages(null);
        return c0025v2.f57a;
    }

    /* renamed from: b */
    public final Bitmap m24b() {
        Context applicationContext = getContext().getApplicationContext();
        SharedPreferences m4a = AbstractC0003b0.m4a(applicationContext);
        int i = m4a.getInt("org.chromium.webapk.shell_apk.splash_width", -1);
        int i2 = m4a.getInt("org.chromium.webapk.shell_apk.splash_height", -1);
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        View m27a = Build.VERSION.SDK_INT >= 31 ? AbstractC0027x.m27a(applicationContext) : AbstractC0026w.m26a(applicationContext);
        m27a.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        m27a.layout(0, 0, i, i2);
        int width = m27a.getWidth();
        int height = m27a.getHeight();
        if (width == 0 || height == 0) {
            return null;
        }
        float min = Math.min(1.0f, 1.2582912E7f / ((width << 2) * height));
        int round = Math.round(width * min);
        int round2 = Math.round(height * min);
        Matrix matrix = new Matrix();
        matrix.postScale(min, min);
        Bitmap createBitmap = Bitmap.createBitmap(round, round2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.concat(matrix);
        m27a.draw(canvas);
        return createBitmap;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        if (uri != null && uri.toString().equals(this.f45a)) {
            Bitmap.CompressFormat compressFormat = f43b;
            if (compressFormat == null) {
                SharedPreferences m4a = AbstractC0003b0.m4a(getContext().getApplicationContext());
                compressFormat = m4a.getInt("org.chromium.webapk.shell_apk.splash_height", -1) * m4a.getInt("org.chromium.webapk.shell_apk.splash_width", -1) <= 1048576 ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
                f43b = compressFormat;
            }
            if (compressFormat == Bitmap.CompressFormat.PNG) {
                return "image/png";
            }
            if (f43b == Bitmap.CompressFormat.JPEG) {
                return "image/jpeg";
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        this.f45a = "content://" + (getContext().getPackageName() + ".SplashContentProvider") + "/cached_splash_image";
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) {
        if (uri == null || !uri.toString().equals(this.f45a)) {
            return null;
        }
        return openPipeHelper(uri, null, null, null, this);
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider.PipeDataWriter
    public final void writeDataToPipe(ParcelFileDescriptor parcelFileDescriptor, Uri uri, String str, Bundle bundle, Object obj) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptor.getFileDescriptor());
            try {
                byte[] m23a = m23a(null);
                if (m23a != null) {
                    fileOutputStream.write(m23a);
                } else {
                    Bitmap m24b = m24b();
                    if (m24b != null) {
                        Bitmap.CompressFormat compressFormat = m24b.getWidth() * m24b.getHeight() <= 1048576 ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
                        f43b = compressFormat;
                        m24b.compress(compressFormat, 100, fileOutputStream);
                    }
                }
                fileOutputStream.flush();
                fileOutputStream.close();
            } finally {
            }
        } catch (Exception unused) {
        }
    }
}
