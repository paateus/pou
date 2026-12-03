package ads_mobile_sdk;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.a64;
import defpackage.y44;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class st1 implements y44, defpackage.k34, a64 {
    public static final ra u = (ra) ra.v().h().b();
    public final Context a;
    public final defpackage.zt3 b;
    public final ExecutorService c;
    public final defpackage.b04 d;
    public final boolean e;
    public final String f;
    public final long g;
    public final long h;
    public final double i;
    public final String j;
    public final ma k;
    public final long l;
    public final AtomicBoolean m = new AtomicBoolean(false);
    public final Object n = new Object();
    public final Object o = new Object();
    public final Object p = new Object();
    public final hq q = xa.v();
    public final ArrayList r = new ArrayList();
    public boolean s = false;
    public final HashMap t = new HashMap();

    public st1(Context context, defpackage.zt3 zt3Var, ExecutorService executorService, defpackage.b04 b04Var, Random random, String str, long j, long j2, double d, String str2, ma maVar, long j3) {
        this.a = context;
        this.b = zt3Var;
        this.c = executorService;
        this.d = b04Var;
        this.f = str;
        this.g = j;
        this.h = j2;
        this.i = d;
        this.j = str2;
        this.k = maVar;
        this.l = j3;
        this.e = random.nextDouble() < d;
    }

    public final void a(int i, long j, Throwable th, String str) {
        if (this.e) {
            synchronized (this.o) {
                try {
                    this.r.add(new rt1(i, j, th, str, a(i)));
                    if (!this.s) {
                        this.s = true;
                        this.b.a(new Runnable() { // from class: s74
                            @Override // java.lang.Runnable
                            public final void run() throws IOException {
                                this.a.c();
                            }
                        }, this.h);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void b() {
        in0 in0Var;
        if (!this.e || this.m.getAndSet(true)) {
            return;
        }
        Context context = this.a;
        String str = this.j;
        ma maVar = this.k;
        double d = this.i;
        long j = this.l;
        Locale locale = Locale.getDefault();
        j61 j61VarA = j61.a(maVar.getNumber());
        if (j61VarA == null) {
            j61VarA = j61.UNKNOWN_HOST_TYPE;
        }
        hq hqVarR = xa.v().h(Build.VERSION.SDK_INT).w(Build.MODEL).v(locale.getLanguage()).s(locale.getCountry()).t(str).i(j61VarA).y().p(context.getPackageName()).r(j);
        if (d > 0.0d) {
            hqVarR.u(Math.round(1.0d / d));
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            hqVarR.q(packageManager.getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (Exception unused) {
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                in0Var = in0.DEVICE_TYPE_AUTO;
            } else if (packageManager.hasSystemFeature("android.hardware.type.watch")) {
                in0Var = in0.DEVICE_TYPE_WATCH;
            } else if (packageManager.hasSystemFeature("android.hardware.type.pc")) {
                in0Var = in0.DEVICE_TYPE_PC;
            } else {
                UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
                in0Var = (uiModeManager == null || uiModeManager.getCurrentModeType() != 4) ? in0.DEVICE_TYPE_PHONE : in0.DEVICE_TYPE_TV;
            }
            hqVarR.l(in0Var);
        } catch (RuntimeException unused2) {
        }
        xa xaVar = (xa) hqVarR.b();
        synchronized (this.n) {
            this.q.a((hq) xaVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() throws IOException {
        hq hqVar;
        ImmutableList immutableListV;
        String string;
        StringWriter stringWriter;
        PrintWriter printWriter;
        synchronized (this.n) {
            hqVar = (hq) this.q.m1clone();
        }
        synchronized (this.o) {
            immutableListV = ImmutableList.v(this.r);
            this.r.clear();
            this.s = false;
        }
        UnmodifiableIterator it = immutableListV.iterator();
        int i = 0;
        while (it.hasNext()) {
            rt1 rt1Var = (rt1) it.next();
            if (i >= this.g) {
                a((xa) hqVar.b());
                hqVar.x();
                i = 0;
            }
            v5 v5VarH = gt1.v().l(rt1Var.a).n(rt1Var.b).h(rt1Var.e);
            String str = rt1Var.d;
            if (str != null) {
                v5VarH.j(str);
            }
            Throwable th = rt1Var.c;
            v5VarH.i(th == null ? vl3.STATUS_SUCCESS : vl3.STATUS_FAIL);
            if (th != null) {
                v5 v5VarM = v5VarH.m(th.getClass().getName());
                try {
                    stringWriter = new StringWriter();
                    try {
                        printWriter = new PrintWriter(stringWriter);
                    } catch (Throwable th2) {
                        try {
                            stringWriter.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (IOException unused) {
                    string = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                }
                try {
                    th.printStackTrace(printWriter);
                    string = stringWriter.toString();
                    printWriter.close();
                    stringWriter.close();
                    v5VarM.p(string);
                } catch (Throwable th4) {
                    try {
                        printWriter.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            }
            hqVar.j((gt1) v5VarH.b());
            i++;
        }
        if (i > 0) {
            a((xa) hqVar.b());
            hqVar.x();
        }
    }

    @Override // defpackage.k34
    public final ListenableFuture a() {
        return Futures.l(new Runnable() { // from class: t74
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b();
            }
        }, this.c);
    }

    public final long a(int i) {
        long jLongValue;
        synchronized (this.p) {
            try {
                Long l = (Long) this.t.get(Integer.valueOf(i));
                if (l == null) {
                    l = 0L;
                }
                jLongValue = l.longValue() + 1;
                this.t.put(Integer.valueOf(i), Long.valueOf(jLongValue));
            } catch (Throwable th) {
                throw th;
            }
        }
        return jLongValue;
    }

    public final void a(xa xaVar) {
        try {
            ib ibVar = (ib) ib.v().i(u).h((gb) gb.v().h(xaVar).b()).b();
            ((q71) this.d).a(this.f, true, ibVar.c(), "application/x-protobuf");
        } catch (RuntimeException unused) {
        }
    }
}
