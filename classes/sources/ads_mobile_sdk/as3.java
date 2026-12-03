package ads_mobile_sdk;

import ads_mobile_sdk.as3;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.common.base.Splitter;
import defpackage.aw3;
import defpackage.d94;
import defpackage.z94;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class as3 implements z94 {
    public final Context a;
    public final ex0 b;
    public final d94 c;
    public final ms3 d;
    public final rq0 e;
    public final ja1 f;
    public final String g;
    public final String h;
    public final aw3 i;
    public final cn0 j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public Map o;
    public boolean p;
    public int q;
    public final HashSet r;

    public as3(Context context, ex0 ex0Var, d94 d94Var, ms3 ms3Var, rq0 rq0Var, ja1 ja1Var, String str, String str2, aw3 aw3Var, cn0 cn0Var) {
        context.getClass();
        ex0Var.getClass();
        d94Var.getClass();
        ms3Var.getClass();
        rq0Var.getClass();
        ja1Var.getClass();
        str.getClass();
        str2.getClass();
        aw3Var.getClass();
        cn0Var.getClass();
        this.a = context;
        this.b = ex0Var;
        this.c = d94Var;
        this.d = ms3Var;
        this.e = rq0Var;
        this.f = ja1Var;
        this.g = str;
        this.h = str2;
        this.i = aw3Var;
        this.j = cn0Var;
        this.o = dc1.i();
        this.r = new HashSet();
    }

    public final void a(o20 o20Var) {
        String str;
        String strA;
        String strA2;
        PackageManager packageManager;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        PackageInfo packageInfo;
        Double dValueOf = Double.valueOf(0.1d);
        Double dValueOf2 = Double.valueOf(0.03d);
        o20Var.getClass();
        this.j.b();
        sr3.a = this;
        ex0 ex0Var = this.b;
        this.q = ((Number) ex0Var.a("gads:max_duplicate_crash:amount", defpackage.hh3.a(ex0Var, "gads:max_duplicate_crash:amount", "key", 10), yr.f)).intValue();
        String packageName = this.a.getPackageName();
        PackageManager packageManager2 = this.a.getPackageManager();
        if (packageManager2 == null || (packageInfo = packageManager2.getPackageInfo(this.a.getPackageName(), 128)) == null || (str = packageInfo.versionName) == null) {
            str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        try {
            packageManager = this.a.getPackageManager();
        } catch (PackageManager.NameNotFoundException unused) {
        }
        String string = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.a.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null) ? null : bundle.getString("com.google.unity.ads.UNITY_VERSION");
        sh shVarV = a21.v();
        shVarV.getClass();
        shVarV.getClass();
        v11.OS_ANDROID.getClass();
        shVarV.D0();
        String str2 = Build.VERSION.RELEASE;
        str2.getClass();
        str2.getClass();
        shVarV.N0(str2);
        String str3 = Build.MODEL;
        str3.getClass();
        str3.getClass();
        shVarV.I0(str3);
        int i = Build.VERSION.SDK_INT;
        shVarV.E0(i);
        String str4 = this.g;
        str4.getClass();
        shVarV.W0(str4);
        String str5 = this.h;
        str5.getClass();
        shVarV.t0(str5);
        packageName.getClass();
        packageName.getClass();
        shVarV.h0(packageName);
        shVarV.l0(str);
        String country = Locale.getDefault().getCountry();
        country.getClass();
        country.getClass();
        shVarV.C0(country);
        InitializationConfig initializationConfigA = this.f.a();
        if (initializationConfigA != null && (strA2 = initializationConfigA.a()) != null) {
            shVarV.O0(strA2);
        }
        Object obj = this.j.b.get();
        obj.getClass();
        mm0 mm0Var = (mm0) obj;
        mm0Var.getClass();
        shVarV.C(mm0Var);
        shVarV.c0(this.j.d.get());
        Object obj2 = this.j.c.get();
        obj2.getClass();
        om0 om0Var = (om0) obj2;
        om0Var.getClass();
        shVarV.F(om0Var);
        nm0 nm0VarA = this.j.a();
        nm0VarA.getClass();
        shVarV.D(nm0VarA);
        shVarV.e0(((hr) this.b.a).r);
        shVarV.W(((hr) this.b.a).p);
        shVarV.u0(((hr) this.b.a).q);
        if (string != null) {
            shVarV.l(string);
        }
        vz0 vz0VarB = shVarV.b();
        vz0VarB.getClass();
        a21 a21Var = (a21) vz0VarB;
        k1 k1VarW = e11.w();
        k1VarW.getClass();
        k1VarW.getClass();
        ot1.OS_ANDROID.getClass();
        k1VarW.b0();
        str2.getClass();
        str2.getClass();
        k1VarW.d0(str2);
        str3.getClass();
        str3.getClass();
        k1VarW.S(str3);
        k1VarW.H(i);
        String str6 = this.h;
        str6.getClass();
        k1VarW.h0(str6);
        String str7 = this.g;
        str7.getClass();
        k1VarW.D(str7);
        packageName.getClass();
        k1VarW.J(packageName);
        k1VarW.N(str);
        String country2 = Locale.getDefault().getCountry();
        country2.getClass();
        country2.getClass();
        k1VarW.Q(country2);
        if (string != null) {
            k1VarW.m0(string);
        }
        InitializationConfig initializationConfigA2 = this.f.a();
        if (initializationConfigA2 != null && (strA = initializationConfigA2.a()) != null) {
            k1VarW.e0(strA);
        }
        vz0 vz0VarB2 = k1VarW.b();
        vz0VarB2.getClass();
        e11 e11Var = (e11) vz0VarB2;
        a aVar = d02.a;
        double d = aVar.d(1.0d);
        ex0 ex0Var2 = this.b;
        ex0Var2.getClass();
        kr krVar = yr.c;
        this.k = d < ((Number) ex0Var2.a("gads:cui_monitoring_session_sample_rate", dValueOf2, krVar)).doubleValue();
        double d2 = aVar.d(1.0d);
        ex0 ex0Var3 = this.b;
        ex0Var3.getClass();
        this.l = d2 < ((Number) ex0Var3.a("gads:trapped_exception_monitoring_session_sample_rate", dValueOf2, krVar)).doubleValue();
        double d3 = aVar.d(1.0d);
        ex0 ex0Var4 = this.b;
        ex0Var4.getClass();
        this.m = d3 < ((Number) ex0Var4.a("gads:untrapped_exception_monitoring_session_sample_rate", dValueOf, krVar)).doubleValue();
        double d4 = aVar.d(1.0d);
        ex0 ex0Var5 = this.b;
        ex0Var5.getClass();
        this.n = d4 < ((Number) ex0Var5.a("gads:cui_monitoring_trace_failure_stacktrace_rate", Double.valueOf(0.01d), krVar)).doubleValue();
        Map mapN0 = this.b.n0();
        LinkedHashMap linkedHashMap = new LinkedHashMap(cc1.e(mapN0.size()));
        for (Map.Entry entry : mapN0.entrySet()) {
            linkedHashMap.put(entry.getKey(), Boolean.valueOf(d02.a.d(1.0d) < ((Number) entry.getValue()).doubleValue()));
        }
        this.o = linkedHashMap;
        uv uvVar = (uv) this.i.get();
        ms3 ms3Var = this.d;
        ex0 ex0Var6 = this.b;
        ex0Var6.getClass();
        kr krVar2 = yr.c;
        ms3Var.l = ((Number) ex0Var6.a("gads:cui_monitoring_session_sample_rate", dValueOf2, krVar2)).doubleValue();
        ms3 ms3Var2 = this.d;
        Map mapN02 = this.b.n0();
        ms3Var2.getClass();
        mapN02.getClass();
        ms3Var2.m = mapN02;
        ms3 ms3Var3 = this.d;
        uvVar.getClass();
        ms3Var3.a(o20Var, a21Var, uvVar);
        rq0 rq0Var = this.e;
        rq0Var.getClass();
        o20Var.getClass();
        e11Var.getClass();
        uvVar.getClass();
        ex0 ex0Var7 = rq0Var.c;
        ex0Var7.getClass();
        if (((Number) ex0Var7.a("gads:trapped_exception_monitoring_session_sample_rate", dValueOf2, krVar2)).doubleValue() > 0.0d) {
            ex0 ex0Var8 = rq0Var.c;
            ex0Var8.getClass();
            rq0Var.l = (long) (1.0d / ((Number) ex0Var8.a("gads:trapped_exception_monitoring_session_sample_rate", dValueOf2, krVar2)).doubleValue());
        }
        ex0 ex0Var9 = rq0Var.c;
        ex0Var9.getClass();
        if (((Number) ex0Var9.a("gads:untrapped_exception_monitoring_session_sample_rate", dValueOf, krVar2)).doubleValue() > 0.0d) {
            ex0 ex0Var10 = rq0Var.c;
            ex0Var10.getClass();
            rq0Var.m = (long) (1.0d / ((Number) ex0Var10.a("gads:untrapped_exception_monitoring_session_sample_rate", dValueOf, krVar2)).doubleValue());
        }
        rq0Var.a(o20Var, e11Var, uvVar);
        InitializationConfig initializationConfigA3 = this.f.a();
        boolean zH = initializationConfigA3 != null ? initializationConfigA3.h() : false;
        ex0 ex0Var11 = this.b;
        ex0Var11.getClass();
        boolean z = ((Boolean) ex0Var11.a("gads:uncaught_exception_handler", Boolean.TRUE, yr.b)).booleanValue() && !zH;
        this.p = z;
        if (z) {
            a();
        }
    }

    public final void b(Throwable th) {
        th.getClass();
        Splitter splitter = f01.a;
        f01.a(new yr3(th));
        if (this.m) {
            boolean z = false;
            boolean z2 = false;
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                StackTraceElement[] stackTrace = cause.getStackTrace();
                stackTrace.getClass();
                for (StackTraceElement stackTraceElement : stackTrace) {
                    String className = stackTraceElement.getClassName();
                    className.getClass();
                    if (as2.L(className, AdError.GOOGLE_MOBILE_ADS_DOMAIN, false, 2, (Object) null)) {
                        z = true;
                    }
                    if (vz0.a(stackTraceElement.getClassName(), as3.class.getName()) || vz0.a(stackTraceElement.getClassName(), rq0.class.getName())) {
                        z2 = true;
                        break;
                    }
                }
            }
            if (z && !z2) {
                rq0 rq0Var = this.e;
                this.c.getClass();
                rq0Var.a(new tq0(th, "UNTRAPPED_EXCEPTION", null, false, System.currentTimeMillis(), -1, false));
            }
        }
        zn.e(rk1.b, new zr3(this, null));
    }

    public final void a(Throwable th) throws NoSuchAlgorithmException {
        th.getClass();
        if (this.p) {
            Throwable thB = defpackage.zg3.b(th);
            boolean z = false;
            while (thB != null) {
                StackTraceElement[] stackTrace = thB.getStackTrace();
                stackTrace.getClass();
                for (StackTraceElement stackTraceElement : stackTrace) {
                    if (vz0.a(as3.class.getName(), stackTraceElement.getClassName())) {
                        return;
                    }
                    String className = stackTraceElement.getClassName();
                    className.getClass();
                    ex0 ex0Var = this.b;
                    ex0Var.getClass();
                    List listO = tv.o(new String[]{"com.google", "ads_mobile_sdk", "org.chromium", "android.webkit"});
                    listO.getClass();
                    List list = (List) ex0Var.a("gads:uncaught_exception_handler_prefix", listO, yr.g);
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (as2.L(className, (String) it.next(), false, 2, (Object) null)) {
                                    z = true;
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                }
                Throwable cause = thB.getCause();
                thB = cause != null ? defpackage.zg3.b(cause) : null;
            }
            if (z) {
                if (this.q > 0) {
                    if (this.r.size() >= this.q) {
                        return;
                    }
                    Throwable thB2 = defpackage.zg3.b(th);
                    thB2.getClass();
                    StringWriter stringWriter = new StringWriter();
                    thB2.printStackTrace(new PrintWriter(stringWriter));
                    String string = stringWriter.toString();
                    string.getClass();
                    String strA = defpackage.zg3.a(string);
                    if (strA == null) {
                        strA = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                    }
                    if (this.r.contains(strA)) {
                        return;
                    } else {
                        this.r.add(strA);
                    }
                }
                b(th);
            }
        }
    }

    public final void a() {
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: fe3
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                as3.a(this.a, defaultUncaughtExceptionHandler, thread, th);
            }
        });
        Thread thread = Looper.getMainLooper().getThread();
        thread.getClass();
        thread.setUncaughtExceptionHandler(new vr3(this, thread.getUncaughtExceptionHandler()));
    }

    public static final void a(as3 as3Var, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th) {
        as3Var.getClass();
        try {
            th.getClass();
            as3Var.a(th);
            if (uncaughtExceptionHandler == null) {
                return;
            }
        } catch (Throwable unused) {
            if (uncaughtExceptionHandler == null) {
                return;
            }
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }

    public final void a(String str, Throwable th) {
        th.getClass();
        str.getClass();
        Splitter splitter = f01.a;
        f01.a(new wr3(str, th));
        if (this.l) {
            rq0 rq0Var = this.e;
            rr3 rr3Var = hs3.b().a;
            ks3 ks3Var = rr3Var != null ? rr3Var.a : null;
            this.c.getClass();
            rq0Var.a(new tq0(th, str, ks3Var, true, System.currentTimeMillis(), -1, false));
        }
    }

    public final void a(String str, Exception exc) {
        exc.getClass();
        str.getClass();
        Splitter splitter = f01.a;
        f01.a(new xr3(str, exc));
        rq0 rq0Var = this.e;
        rr3 rr3Var = hs3.b().a;
        ks3 ks3Var = rr3Var != null ? rr3Var.a : null;
        this.c.getClass();
        rq0Var.a(new tq0(exc, str, ks3Var, true, System.currentTimeMillis(), -1, true));
    }
}
