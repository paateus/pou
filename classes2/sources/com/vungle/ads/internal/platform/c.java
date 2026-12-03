package com.vungle.ads.internal.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.iab.omid.library.vungle.internal.l;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.executor.j;
import com.vungle.ads.internal.model.j0;
import com.vungle.ads.internal.network.w;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.platform.c;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.as2;
import defpackage.i81;
import defpackage.k81;
import defpackage.l32;
import defpackage.n32;
import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class c implements f {
    public final Context a;
    public final j b;
    public final PowerManager c;
    public final AudioManager d;
    public Long e;
    public String f;
    public Integer g;
    public j0 h;
    public String i;

    public c(Context context, j jVar, PowerManager powerManager, AudioManager audioManager) {
        context.getClass();
        jVar.getClass();
        powerManager.getClass();
        audioManager.getClass();
        this.a = context;
        this.b = jVar;
        this.c = powerManager;
        this.d = audioManager;
        p();
    }

    public final j0 a() {
        j0 j0Var;
        String strA;
        j0 j0Var2 = this.h;
        if (j0Var2 != null && (strA = j0Var2.a()) != null && strA.length() != 0) {
            return j0Var2;
        }
        boolean z = true;
        if (as2.z(Build.MANUFACTURER, "Amazon", true)) {
            j0Var = new j0();
            try {
                ContentResolver contentResolver = this.a.getContentResolver();
                if (Settings.Secure.getInt(contentResolver, "limit_ad_tracking") != 1) {
                    z = false;
                }
                j0Var.b = z;
                j0Var.a = Settings.Secure.getString(contentResolver, "advertising_id");
            } catch (Settings.SettingNotFoundException e) {
                boolean z2 = u.a;
                t.a("AndroidPlatform", "Error getting Amazon advertising info: Setting not found.", e);
            } catch (Exception e2) {
                boolean z3 = u.a;
                t.a("AndroidPlatform", "Error getting Amazon advertising info", e2);
            }
        } else {
            j0 j0Var3 = new j0();
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.a);
                advertisingIdInfo.getClass();
                j0Var3.a(advertisingIdInfo.getId());
                j0Var3.a(advertisingIdInfo.isLimitAdTrackingEnabled());
            } catch (NoClassDefFoundError e3) {
                boolean z4 = u.a;
                StringBuilder sbA = l.a("Play services Not available: ");
                sbA.append(e3.getLocalizedMessage());
                t.b("AndroidPlatform", sbA.toString());
                j0Var3.a(Settings.Secure.getString(this.a.getContentResolver(), "advertising_id"));
            } catch (GooglePlayServicesNotAvailableException e4) {
                boolean z5 = u.a;
                StringBuilder sbA2 = l.a("Play services Not available: ");
                sbA2.append(e4.getLocalizedMessage());
                t.b("AndroidPlatform", sbA2.toString());
            } catch (Exception e5) {
                boolean z6 = u.a;
                StringBuilder sbA3 = l.a("Error getting Google advertising info: ");
                sbA3.append(e5.getLocalizedMessage());
                t.b("AndroidPlatform", sbA3.toString());
            }
            j0Var = j0Var3;
        }
        this.h = j0Var;
        return j0Var;
    }

    public final String b() {
        return this.f;
    }

    public final Integer c() {
        return this.g;
    }

    public final long d() {
        return Build.TIME;
    }

    public final String e() {
        return a.a(this.a);
    }

    public final String f() {
        String str = this.i;
        if (str != null) {
            return str;
        }
        try {
            int i = Build.VERSION.SDK_INT;
            Context context = this.a;
            String str2 = (i >= 33 ? j14.a(context.getPackageManager(), "com.android.vending", i14.a(0L)) : context.getPackageManager().getPackageInfo("com.android.vending", 0)).versionName;
            this.i = str2;
            return str2;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final long g() {
        return System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }

    public final long h() {
        Object objB;
        try {
            l32.a aVar = l32.b;
            int i = Build.VERSION.SDK_INT;
            Context context = this.a;
            objB = l32.b(Long.valueOf((i >= 33 ? j14.a(context.getPackageManager(), AndroidStaticDeviceInfoDataSource.PLATFORM_ANDROID, i14.a(0L)) : context.getPackageManager().getPackageInfo(AndroidStaticDeviceInfoDataSource.PLATFORM_ANDROID, 0)).firstInstallTime));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Throwable thE = l32.e(objB);
        if (thE != null) {
            if (thE instanceof PackageManager.NameNotFoundException) {
                boolean z = u.a;
                StringBuilder sbA = l.a("Error getting OS installation time: ");
                sbA.append(((PackageManager.NameNotFoundException) thE).getLocalizedMessage());
                t.b("AndroidPlatform", sbA.toString());
            }
            objB = -1L;
        }
        return ((Number) objB).longValue();
    }

    public final long i() {
        g81 g81VarB = i81.b(k81.a, new b(this.a));
        Long l = this.e;
        if (l != null) {
            return l.longValue();
        }
        long jA = ((FilePreferences) g81VarB.getValue()).a("sit", 0L);
        if (jA == 0) {
            jA = System.currentTimeMillis();
            ((FilePreferences) g81VarB.getValue()).b("sit", jA).b();
        }
        this.e = Long.valueOf(jA);
        return jA;
    }

    public final String j() {
        return System.getProperty("http.agent");
    }

    public final float k() {
        try {
            float streamVolume = this.d.getStreamVolume(3) / this.d.getStreamMaxVolume(3);
            if (!Float.isNaN(streamVolume)) {
                if (!Float.isInfinite(streamVolume) && streamVolume >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    if (streamVolume > 1.0f) {
                        return 1.0f;
                    }
                    return streamVolume;
                }
            }
        } catch (Exception unused) {
        }
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public final boolean l() {
        return this.c.isPowerSaveMode();
    }

    public final boolean m() {
        try {
            return vz0.a(Environment.getExternalStorageState(), "mounted");
        } catch (Exception e) {
            boolean z = u.a;
            t.a("AndroidPlatform", "Acquiring external storage state failed", e);
            return false;
        }
    }

    public final boolean n() {
        try {
            if (this.d.getRingerMode() != 0) {
                if (this.d.getRingerMode() != 1) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean o() {
        try {
            return this.d.getStreamVolume(3) > 0;
        } catch (Exception unused) {
            return true;
        }
    }

    public final void p() {
        String str = this.f;
        if (str == null || str.length() == 0) {
            try {
                AppSetIdClient appSetIdClientA = AppSet.a(this.a);
                appSetIdClientA.getClass();
                Task taskA = appSetIdClientA.a();
                taskA.getClass();
                taskA.f(new OnSuccessListener() { // from class: qh3
                    public final void onSuccess(Object obj) {
                        c.a(this.a, (AppSetIdInfo) obj);
                    }
                });
            } catch (Exception e) {
                boolean z = u.a;
                StringBuilder sbA = l.a("Error getting AppSetID: ");
                sbA.append(e.getLocalizedMessage());
                t.b("AndroidPlatform", sbA.toString());
            } catch (NoClassDefFoundError e2) {
                boolean z2 = u.a;
                StringBuilder sbA2 = l.a("Required libs to get AppSetID Not available: ");
                sbA2.append(e2.getLocalizedMessage());
                t.b("AndroidPlatform", sbA2.toString());
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ c(Context context, j jVar) {
        Object systemService = context.getSystemService("power");
        systemService.getClass();
        Object systemService2 = context.getSystemService("audio");
        systemService2.getClass();
        this(context, jVar, (PowerManager) systemService, (AudioManager) systemService2);
    }

    public static final void a(c cVar, k00 k00Var) {
        cVar.getClass();
        k00Var.getClass();
        g.a(cVar.a, k00Var);
    }

    public final void a(final w wVar) {
        wVar.getClass();
        this.b.execute(new Runnable() { // from class: sh3
            @Override // java.lang.Runnable
            public final void run() {
                c.a(this.a, wVar);
            }
        });
    }

    public static final void a(c cVar, AppSetIdInfo appSetIdInfo) {
        cVar.getClass();
        if (appSetIdInfo != null) {
            cVar.f = appSetIdInfo.a();
            cVar.g = Integer.valueOf(appSetIdInfo.b());
        }
    }
}
