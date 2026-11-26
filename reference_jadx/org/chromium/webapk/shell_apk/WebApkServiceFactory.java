package org.chromium.webapk.shell_apk;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.util.Scanner;
import org.chromium.webapk.a300c6563ff73dea7_v2.R;
import p000.AbstractC0000a;
import p000.AbstractC0004c;
import p000.AbstractC0010g;
import p000.BinderC0001a0;
import p000.C0009f;

/* compiled from: chromium-WebApk.apk-default-1 */
/* loaded from: classes.dex */
public class WebApkServiceFactory extends Service {
    /* JADX WARN: Can't wrap try/catch for region: R(17:32|(4:34|35|36|(2:38|39))|42|43|44|45|(1:47)(10:108|109|110|111|112|113|114|116|117|118)|(1:49)|50|(1:52)|53|(5:75|(9:79|80|82|83|84|85|86|(2:87|(1:89)(1:90))|91)|61|62|39)|57|(7:63|64|65|66|67|62|39)|61|62|39) */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x00b2, code lost:
    
        if (r15 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0080, code lost:
    
        android.util.Log.e("cr_HostBrowserClassLoader", "Failed to get remote package info.");
        r10 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v27, types: [a0, android.os.Binder, android.os.IBinder, android.os.IInterface] */
    /* JADX WARN: Type inference failed for: r2v28, types: [android.os.IBinder] */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final IBinder onBind(Intent intent) {
        Context context;
        Scanner scanner;
        int i;
        Scanner scanner2;
        BaseDexClassLoader baseDexClassLoader;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        BaseDexClassLoader baseDexClassLoader2;
        BaseDexClassLoader baseDexClassLoader3;
        int i2;
        C0009f m15a = AbstractC0010g.m15a(this);
        String str = m15a != null ? m15a.f14a : null;
        if (!AbstractC0010g.f16a.contains(str)) {
            Log.w("cr_WebApkServiceFactory", "Host browser does not support WebAPK notification delegation.");
            return null;
        }
        try {
            context = getApplicationContext().createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            context = null;
        }
        int i3 = -1;
        if (context == null) {
            Log.w("cr_HostBrowserClassLoader", "Failed to get remote context.");
            baseDexClassLoader3 = null;
            baseDexClassLoader = null;
        } else {
            if (AbstractC0004c.f3a != null) {
                int i4 = getSharedPreferences("org.chromium.webapk.shell_apk", 0).getInt("org.chromium.webapk.shell_apk.version_code", -1);
                try {
                    i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    Log.e("cr_HostBrowserClassLoader", "Failed to get remote package info.");
                    i2 = -1;
                }
                if (i2 == i4) {
                    baseDexClassLoader = null;
                    baseDexClassLoader3 = AbstractC0004c.f3a;
                }
            }
            SharedPreferences sharedPreferences = getSharedPreferences("org.chromium.webapk.shell_apk", 0);
            int i5 = sharedPreferences.getInt("org.chromium.webapk.shell_apk.dex_version", -1);
            int i6 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            if (sharedPreferences.getInt("org.chromium.webapk.shell_apk.version_code", -1) == i6) {
                i = -1;
            } else {
                try {
                    scanner2 = new Scanner(context.getAssets().open("webapk_dex_version.txt"));
                    try {
                        try {
                            i = scanner2.nextInt();
                            try {
                                scanner2.close();
                            } catch (Exception unused2) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            scanner = scanner2;
                            if (scanner != null) {
                                try {
                                    scanner.close();
                                } catch (Exception unused3) {
                                }
                            }
                            throw th;
                        }
                    } catch (Exception unused4) {
                        i = -1;
                    }
                } catch (Exception unused5) {
                    i = -1;
                    scanner2 = null;
                } catch (Throwable th2) {
                    th = th2;
                    scanner = null;
                }
                try {
                    scanner2.close();
                } catch (Exception unused6) {
                }
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("org.chromium.webapk.shell_apk.version_code", i6);
                edit.putInt("org.chromium.webapk.shell_apk.dex_version", i);
                edit.apply();
            }
            if (i == -1) {
                i = i5;
            }
            File dir = getDir("dex", 0);
            if (i != i5) {
                Log.w("cr_HostBrowserClassLoader", "Delete cached dex files.");
                AbstractC0000a.m0a(dir);
            }
            String str2 = "webapk" + i + ".dex";
            File file = new File(dir, str2);
            if (!file.exists() || file.length() == 0) {
                if (dir.exists() || dir.mkdirs()) {
                    try {
                        inputStream = context.getAssets().open(str2);
                        try {
                            fileOutputStream = new FileOutputStream(file);
                        } catch (IOException unused7) {
                            baseDexClassLoader = null;
                            fileOutputStream = null;
                        }
                    } catch (IOException unused8) {
                        baseDexClassLoader = null;
                        inputStream = null;
                        fileOutputStream = null;
                    }
                    try {
                        byte[] bArr = new byte[16384];
                        while (true) {
                            int read = inputStream.read(bArr, 0, 16384);
                            if (read == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                        }
                        inputStream.close();
                        fileOutputStream.close();
                    } catch (IOException unused9) {
                        baseDexClassLoader = null;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused10) {
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused11) {
                            }
                        }
                        Log.w("cr.DexLoader", "Could not extract dex from assets");
                        baseDexClassLoader2 = baseDexClassLoader;
                        AbstractC0004c.f3a = baseDexClassLoader2;
                        baseDexClassLoader3 = AbstractC0004c.f3a;
                        if (baseDexClassLoader3 == null) {
                        }
                        return baseDexClassLoader;
                    }
                }
                baseDexClassLoader2 = null;
                baseDexClassLoader = null;
                AbstractC0004c.f3a = baseDexClassLoader2;
                baseDexClassLoader3 = AbstractC0004c.f3a;
            }
            File file2 = new File(dir, "optimized");
            if (file2.exists() || file2.mkdirs()) {
                try {
                    baseDexClassLoader = null;
                } catch (Exception e2) {
                    e = e2;
                    baseDexClassLoader = null;
                }
                try {
                    baseDexClassLoader2 = new BaseDexClassLoader(file.getPath(), file2, null, ClassLoader.getSystemClassLoader());
                    baseDexClassLoader2.loadClass("org.chromium.webapk.lib.runtime_library.WebApkServiceImpl");
                } catch (Exception e3) {
                    e = e3;
                    String path = file2.getPath();
                    Log.w("cr.DexLoader", "Could not load dex from " + file.getPath() + " with optimized directory " + path);
                    e.printStackTrace();
                    baseDexClassLoader2 = baseDexClassLoader;
                    AbstractC0004c.f3a = baseDexClassLoader2;
                    baseDexClassLoader3 = AbstractC0004c.f3a;
                    if (baseDexClassLoader3 == null) {
                    }
                    return baseDexClassLoader;
                }
                AbstractC0004c.f3a = baseDexClassLoader2;
                baseDexClassLoader3 = AbstractC0004c.f3a;
            }
            baseDexClassLoader2 = null;
            baseDexClassLoader = null;
            AbstractC0004c.f3a = baseDexClassLoader2;
            baseDexClassLoader3 = AbstractC0004c.f3a;
        }
        if (baseDexClassLoader3 == null) {
            Log.w("cr_WebApkServiceFactory", "Unable to create ClassLoader.");
        } else {
            try {
                Constructor<?> constructor = baseDexClassLoader3.loadClass("org.chromium.webapk.lib.runtime_library.WebApkServiceImpl").getConstructor(Context.class, Bundle.class);
                if (str != null) {
                    try {
                        i3 = getPackageManager().getApplicationInfo(str, 128).uid;
                    } catch (PackageManager.NameNotFoundException e4) {
                        e4.printStackTrace();
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putInt("small_icon_id", R.drawable.notification_badge);
                bundle.putInt("host_browser_uid", i3);
                IBinder iBinder = (IBinder) constructor.newInstance(this, bundle);
                ?? binderC0001a0 = new BinderC0001a0();
                binderC0001a0.attachInterface(binderC0001a0, "org.chromium.webapk.lib.runtime_library.IWebApkApi");
                binderC0001a0.f2c = this;
                binderC0001a0.f1b = iBinder;
                binderC0001a0.f0a = i3;
                return binderC0001a0;
            } catch (Exception e5) {
                Log.w("cr_WebApkServiceFactory", "Unable to create WebApkServiceImpl.");
                e5.printStackTrace();
            }
        }
        return baseDexClassLoader;
    }
}
