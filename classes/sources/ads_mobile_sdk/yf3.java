package ads_mobile_sdk;

import android.os.SystemClock;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;
import defpackage.d94;
import defpackage.la4;
import defpackage.ng1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yf3 {
    public final g83 a;
    public final d94 b;
    public final long c;
    public final ng1 d;
    public final ArrayList e;
    public final nq0 f;

    public yf3(ex0 ex0Var, g83 g83Var, d94 d94Var) {
        g83Var.getClass();
        d94Var.getClass();
        ex0Var.getClass();
        this.a = g83Var;
        this.b = d94Var;
        int iI0 = ex0Var.I0();
        this.c = ex0Var.J0();
        this.d = tg1.b(false, 1, (Object) null);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = new nq0(iI0, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, SignalRequest signalRequest, Signals signals, String str2, r10 r10Var) {
        uf3 uf3Var;
        String str3;
        SignalRequest signalRequest2;
        ng1 ng1Var;
        Signals signals2;
        String str4;
        if (r10Var instanceof uf3) {
            uf3Var = (uf3) r10Var;
            int i = uf3Var.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                uf3Var.i = i - Integer.MIN_VALUE;
            } else {
                uf3Var = new uf3(this, r10Var);
            }
        }
        Object obj = uf3Var.g;
        Object objF = xz0.f();
        int i2 = uf3Var.i;
        if (i2 == 0) {
            n32.b(obj);
            ng1 ng1Var2 = this.d;
            uf3Var.a = this;
            uf3Var.b = str;
            uf3Var.c = signalRequest;
            uf3Var.d = signals;
            uf3Var.e = str2;
            uf3Var.f = ng1Var2;
            uf3Var.i = 1;
            if (ng1Var2.c(null, uf3Var) == objF) {
                return objF;
            }
            str3 = str;
            signalRequest2 = signalRequest;
            ng1Var = ng1Var2;
            signals2 = signals;
            str4 = str2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var3 = uf3Var.f;
            String str5 = uf3Var.e;
            Signals signals3 = uf3Var.d;
            SignalRequest signalRequest3 = uf3Var.c;
            String str6 = uf3Var.b;
            yf3 yf3Var = uf3Var.a;
            n32.b(obj);
            str4 = str5;
            signals2 = signals3;
            signalRequest2 = signalRequest3;
            str3 = str6;
            ng1Var = ng1Var3;
            this = yf3Var;
        }
        try {
            nq0 nq0Var = this.f;
            a aVar = s80.b;
            this.b.getClass();
            nq0Var.put(str3, new tf3(u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d), str3, signalRequest2, signals2, str4));
            this.a();
            this.b();
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    public final void b() {
        if (this.e.isEmpty()) {
            return;
        }
        x4 x4VarV = ea3.v();
        x4VarV.getClass();
        x4VarV.getClass();
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            defpackage.lo1 lo1Var = (defpackage.lo1) obj;
            aa3 aa3Var = (aa3) lo1Var.a();
            tf3 tf3Var = (tf3) lo1Var.b();
            List listI = x4VarV.i();
            listI.getClass();
            new lo0(listI);
            ev evVarV = ba3.v();
            evVarV.getClass();
            evVarV.getClass();
            aa3Var.getClass();
            evVarV.h(aa3Var);
            String str = tf3Var.c.C0;
            String str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            if (str == null) {
                str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            evVarV.l(str);
            String str3 = tf3Var.c.K;
            if (str3 != null) {
                str2 = str3;
            }
            evVarV.j(str2);
            x11 x11VarD = tf3Var.b.D();
            x11VarD.getClass();
            evVarV.i(x11VarD);
            vz0 vz0VarB = evVarV.b();
            vz0VarB.getClass();
            ba3 ba3Var = (ba3) vz0VarB;
            ba3Var.getClass();
            x4VarV.h(ba3Var);
        }
        vz0 vz0VarB2 = x4VarV.b();
        vz0VarB2.getClass();
        ea3 ea3Var = (ea3) vz0VarB2;
        g83 g83Var = this.a;
        s11 s11Var = s11.CUI_NAME_SCAR_CACHE_EVICTION;
        ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
        List listL = tv.l();
        if (hs3.b().a == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
            try {
                hs3.a().e().u = ea3Var;
                j03 j03Var = j03.a;
                fu.a(tu2VarA, (Throwable) null);
            } catch (Throwable th) {
                try {
                    tu2VarA.b(th);
                    if (th instanceof la4) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        tu2VarA.a(th);
                    }
                    if (th instanceof dw2) {
                        throw new i21((dw2) th);
                    }
                    if (th instanceof CancellationException) {
                        throw new wz0(th);
                    }
                    if (!(th instanceof w01)) {
                        throw new b01(th);
                    }
                    throw th;
                } finally {
                }
            }
        } else {
            rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                hs3.a().e().u = ea3Var;
                j03 j03Var2 = j03.a;
                fu.a(rr3VarA, (Throwable) null);
            } catch (Throwable th2) {
                try {
                    rr3VarA.b(th2);
                    if (th2 instanceof la4) {
                        throw th2;
                    }
                    if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                        rr3VarA.a(th2);
                    }
                    if (th2 instanceof dw2) {
                        throw new i21((dw2) th2);
                    }
                    if (th2 instanceof CancellationException) {
                        throw new wz0(th2);
                    }
                    if (!(th2 instanceof w01)) {
                        throw new b01(th2);
                    }
                    throw th2;
                } finally {
                }
            }
        }
        this.e.clear();
    }

    public final void a() {
        a aVar = s80.b;
        this.b.getClass();
        long jT = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
        Iterator it = this.f.entrySet().iterator();
        while (it.hasNext()) {
            tf3 tf3Var = (tf3) ((Map.Entry) it.next()).getValue();
            if (s80.o(jT, s80.O(tf3Var.a, this.c)) <= 0) {
                return;
            }
            it.remove();
            this.e.add(new defpackage.lo1(aa3.EVICTION_REASON_EXPIRED, tf3Var));
        }
    }
}
