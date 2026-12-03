package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.ac4;
import defpackage.gr3;
import defpackage.v94;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rg0 implements defpackage.ej3 {
    public zh3 A;
    public defpackage.vl3 A0;
    public bi3 B;
    public sh0 B0;
    public ai3 C;
    public defpackage.vl3 C0;
    public pn1 D;
    public defpackage.vl3 D0;
    public wh3 E;
    public defpackage.vl3 E0;
    public ci3 F;
    public fi3 G;
    public uh3 H;
    public gi3 I;
    public hi3 J;
    public ii3 K;
    public ji3 L;
    public li3 M;
    public pi3 N;
    public si3 O;
    public vi3 P;
    public mi3 Q;
    public wi3 R;
    public xi3 S;
    public zi3 T;
    public aj3 U;
    public ij3 V;
    public vh3 W;
    public hj3 X;
    public yh3 Y;
    public cj3 Z;
    public final vf0 a;
    public dj3 a0;
    public defpackage.vl3 b;
    public fj3 b0;
    public vh1 c;
    public di3 c0;
    public defpackage.vl3 d;
    public vh1 d0;
    public defpackage.vl3 e;
    public vh1 e0;
    public vh1 f;
    public ej3 f0;
    public vh1 g;
    public gj3 g0;
    public vh1 h;
    public qi3 h0;
    public zm1 i;
    public ti3 i0;
    public on1 j;
    public ei3 j0;
    public hn1 k;
    public ni3 k0;
    public kn1 l;
    public ki3 l0;
    public nn1 m;
    public yi3 m0;
    public sn1 n;
    public bj3 n0;
    public fn1 o;
    public ek3 o0;
    public defpackage.vl3 p;
    public ad3 p0;
    public sh0 q;
    public yc3 q0;
    public defpackage.vl3 r;
    public wc3 r0;
    public ox s;
    public defpackage.vl3 s0;
    public xh3 t;
    public defpackage.vl3 t0;
    public oi3 u;
    public defpackage.vl3 u0;
    public c61 v;
    public ym1 v0;
    public ri3 w;
    public gn1 w0;
    public ui3 x;
    public ln1 x0;
    public vh1 y;
    public jn1 y0;
    public vh1 z;
    public defpackage.vl3 z0;

    public rg0(vf0 vf0Var, j53 j53Var, BaseRequest baseRequest, n03 n03Var, tn1 tn1Var, md1 md1Var, Boolean bool, m13 m13Var, Boolean bool2, Boolean bool3, pb pbVar) {
        this.a = vf0Var;
        a(j53Var, baseRequest, md1Var, bool3, pbVar);
        a(bool, bool2);
        a(m13Var);
        b();
        a(n03Var, tn1Var);
    }

    public final void a(n03 n03Var, tn1 tn1Var) {
        vh1 vh1Var = defpackage.cz3.a;
        vh1 vh1Var2 = this.g;
        defpackage.vl3 vl3Var = this.p;
        defpackage.vl3 vl3Var2 = this.s0;
        vf0 vf0Var = this.a;
        sm2 sm2Var = new sm2(vh1Var2, vl3Var, vl3Var2, vf0Var.A0, vf0Var.n1, this.c, this.t0, vf0Var.t, vf0Var.F, vh1Var);
        Object obj = do0.c;
        this.u0 = new do0(new an1(this.g, this.c, this.t0, new do0(sm2Var), this.a.A0));
        this.v0 = new ym1(this.h);
        defpackage.vl3 vl3Var3 = this.b;
        vh1 vh1Var3 = this.g;
        vf0 vf0Var2 = this.a;
        this.w0 = new gn1(new do0(new rc(vl3Var3, vh1Var3, vf0Var2.w3, vf0Var2.h)));
        vf0 vf0Var3 = this.a;
        this.x0 = new ln1(vf0Var3.V3);
        this.y0 = new jn1(vf0Var3.s2);
        vh1 vh1Var4 = iu1.b;
        LinkedHashMap linkedHashMapA = v94.a(5);
        ym1 ym1Var = this.v0;
        if (ym1Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("InspectorAdLifecycleMonitorLoadListener", ym1Var);
        gn1 gn1Var = this.w0;
        if (gn1Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("adUnitStatsTrackerAdLoadListener", gn1Var);
        ln1 ln1Var = this.x0;
        if (ln1Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("debugSignalsAdLoadListener", ln1Var);
        jn1 jn1Var = this.y0;
        if (jn1Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("customTabsConnectionInitializationTaskInternalAdLoadListener", jn1Var);
        defpackage.vl3 vl3Var4 = this.t0;
        if (vl3Var4 == null) {
            vo.a("provider");
            return;
        }
        iu1 iu1VarA = ac4.a(linkedHashMapA, "NetworkTransactionRequesterLoadListener", vl3Var4, linkedHashMapA);
        vf0 vf0Var4 = this.a;
        do0 do0Var = new do0(new ki1(vf0Var4.u, iu1VarA, vf0Var4.A3));
        this.z0 = do0Var;
        vf0 vf0Var5 = this.a;
        this.A0 = new do0(new w33(vf0Var5.u, vf0Var5.h, vf0Var5.u1, vf0Var5.o1, do0Var, this.f, this.e));
        this.B0 = new sh0(vh1.a(n03Var));
        do0 do0Var2 = new do0(new rn1(this.B0, new sh0(vh1.a(tn1Var))));
        this.C0 = do0Var2;
        vf0 vf0Var6 = this.a;
        do0 do0Var3 = new do0(new ip1(vf0Var6.q4, do0Var2, this.g, this.j, this.e, this.b, this.c, this.z, this.h, vf0Var6.r4, this.f));
        vf0 vf0Var7 = this.a;
        this.D0 = new do0(new ti1(this.b, this.e, this.f, this.u0, new wi2(vf0Var7.u, vf0Var7.C, vf0Var7.T3, vf0Var7.h, this.A0, do0Var3), this.C0, this.p, vf0Var7.t, this.z0));
        this.E0 = new do0(new lj1(this.b, this.e, this.C0, this.p, this.t0, this.a.t));
    }

    public final void b() {
        vf0 vf0Var = this.a;
        defpackage.vl3 vl3Var = vf0Var.t;
        vh1 vh1Var = vf0Var.f;
        defpackage.vl3 vl3Var2 = vf0Var.h;
        defpackage.vl3 vl3Var3 = vf0Var.H0;
        defpackage.vl3 vl3Var4 = vf0Var.E;
        defpackage.vl3 vl3Var5 = vf0Var.E1;
        ol0 ol0Var = vf0Var.u;
        defpackage.vl3 vl3Var6 = vf0Var.G;
        ol0 ol0Var2 = vf0Var.f1;
        vh1 vh1Var2 = this.g;
        vh1 vh1Var3 = this.e0;
        this.f0 = new ej3(new k93(vl3Var, this.y, this.d0, new c93(vl3Var, vh1Var, vl3Var2, vl3Var3, vl3Var4, vl3Var5, ol0Var, vl3Var6, ol0Var2, vh1Var2, vh1Var3), this.c, vh1Var2), vl3Var);
        this.g0 = new gj3(vf0Var.L3, vl3Var);
        this.h0 = new qi3(vf0Var.M3, vl3Var);
        this.i0 = new ti3(new yg1(vf0Var.P0), vl3Var);
        this.j0 = new ei3(vf0Var.N3, vl3Var);
        this.k0 = new ni3(new yn0(vh1Var), vl3Var);
        this.l0 = new ki3(vf0Var.O3, vl3Var);
        zi2 zi2Var = new zi2(vh1Var3);
        Object obj = do0.c;
        do0 do0Var = new do0(zi2Var);
        vf0 vf0Var2 = this.a;
        defpackage.vl3 vl3Var7 = vf0Var2.t;
        this.m0 = new yi3(do0Var, vl3Var7);
        this.n0 = new bj3(new hn2(vf0Var2.f, vf0Var2.u2, vl3Var7, vf0Var2.w1), vl3Var7);
        int i = sc3.c;
        rc3 rc3Var = new rc3(41, 0);
        rc3Var.a(this.s);
        rc3Var.a(this.t);
        rc3Var.a(this.u);
        rc3Var.a(this.w);
        rc3Var.a(this.x);
        rc3Var.a(this.A);
        rc3Var.a(this.B);
        rc3Var.a(this.C);
        rc3Var.a(this.F);
        rc3Var.a(this.G);
        rc3Var.a(this.H);
        rc3Var.a(this.I);
        rc3Var.a(this.J);
        rc3Var.a(this.K);
        rc3Var.a(this.L);
        rc3Var.a(this.M);
        rc3Var.a(this.N);
        rc3Var.a(this.O);
        rc3Var.a(this.P);
        rc3Var.a(this.Q);
        rc3Var.a(this.R);
        rc3Var.a(this.S);
        rc3Var.a(this.T);
        rc3Var.a(this.U);
        rc3Var.a(this.V);
        rc3Var.a(this.W);
        rc3Var.a(this.X);
        rc3Var.a(this.Y);
        rc3Var.a(this.Z);
        rc3Var.a(this.a0);
        rc3Var.a(this.b0);
        rc3Var.a(this.c0);
        rc3Var.a(this.f0);
        rc3Var.a(this.g0);
        rc3Var.a(this.h0);
        rc3Var.a(this.i0);
        rc3Var.a(this.j0);
        rc3Var.a(this.k0);
        rc3Var.a(this.l0);
        rc3Var.a(this.m0);
        rc3Var.a(this.n0);
        sc3 sc3VarA = rc3Var.a();
        vf0 vf0Var3 = this.a;
        this.o0 = new ek3(sc3VarA, vf0Var3.x, vf0Var3.u, vf0Var3.t, this.g, this.p);
        this.p0 = new ad3(vf0Var3.Q);
        defpackage.vl3 vl3Var8 = vf0Var3.w1;
        this.q0 = new yc3(vl3Var8);
        this.r0 = new wc3(vl3Var8);
        vh1 vh1Var4 = iu1.b;
        LinkedHashMap linkedHashMapA = v94.a(6);
        ad3 ad3Var = this.p0;
        if (ad3Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("setCookie", ad3Var);
        defpackage.vl3 vl3Var9 = this.a.P3;
        if (vl3Var9 == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("setInspectorGesture", vl3Var9);
        defpackage.vl3 vl3Var10 = this.a.Q3;
        if (vl3Var10 == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("setInspectorServerData", vl3Var10);
        defpackage.vl3 vl3Var11 = this.a.R3;
        if (vl3Var11 == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("setTestMode", vl3Var11);
        yc3 yc3Var = this.q0;
        if (yc3Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("setZenithTotalInflightAdLimit", yc3Var);
        wc3 wc3Var = this.r0;
        if (wc3Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("setServingGdprApplies", wc3Var);
        this.s0 = new do0(new l(new iu1(linkedHashMapA)));
        vh1 vh1Var5 = defpackage.cz3.a;
        vf0 vf0Var4 = this.a;
        do0 do0Var2 = new do0(new k43(vf0Var4.t, vf0Var4.Q, vf0Var4.F, vf0Var4.S3, vh1Var5, vf0Var4.u3, vf0Var4.d0, vf0Var4.K, vf0Var4.f));
        vf0 vf0Var5 = this.a;
        this.t0 = new do0(new cb2(vf0Var5.d0, this.r, this.o0, this.g, this.c, this.p, this.s0, do0Var2, vf0Var5.T3, vf0Var5.U3, vf0Var5.t, vf0Var5.w0, vf0Var5.F, vf0Var5.M2, vf0Var5.u));
    }

    public final void a(Boolean bool, Boolean bool2) {
        c61 c61Var = this.v;
        vf0 vf0Var = this.a;
        defpackage.vl3 vl3Var = vf0Var.t;
        this.w = new ri3(c61Var, vl3Var);
        this.x = new ui3(new tp1(vf0Var.f, vl3Var, vf0Var.w1), vl3Var);
        vh1 vh1Var = defpackage.cz3.a;
        this.y = vh1Var;
        this.z = vh1.a(bool);
        vh1 vh1VarA = vh1.a(bool2);
        vf0 vf0Var2 = this.a;
        z8 z8Var = new z8(vf0Var2.h, this.g, this.y, vf0Var2.J0, vf0Var2.f, this.c, this.z, vf0Var2.t, vf0Var2.B3, vh1VarA, this.q);
        Object obj = do0.c;
        do0 do0Var = new do0(z8Var);
        vf0 vf0Var3 = this.a;
        defpackage.vl3 vl3Var2 = vf0Var3.t;
        this.A = new zh3(do0Var, vl3Var2);
        this.B = new bi3(new vb(vf0Var3.V), vl3Var2);
        vh1 vh1Var2 = this.y;
        vh1 vh1Var3 = this.c;
        this.C = new ai3(new nb(vh1Var2, vh1Var, vh1Var3, vf0Var3.f, vl3Var2, vf0Var3.u2), vl3Var2);
        this.D = new pn1(vh1Var3);
        this.E = new wh3(this.g);
        int i = sc3.c;
        List listC = v94.c(1);
        List listC2 = v94.c(1);
        pn1 pn1Var = this.D;
        boolean z = rc3.c;
        if (!z && pn1Var == null) {
            mn.a("Codegen error? Null provider");
            return;
        }
        listC.add(pn1Var);
        wh3 wh3Var = this.E;
        if (!z && wh3Var == null) {
            mn.a("Codegen error? Null provider");
            return;
        }
        listC2.add(wh3Var);
        if (!z && v94.b(listC)) {
            mn.a("Codegen error?  Duplicates in the provider list");
            return;
        }
        if (!z && v94.b(listC2)) {
            mn.a("Codegen error?  Duplicates in the provider list");
            return;
        }
        ec ecVar = new ec(new sc3(listC, listC2));
        vf0 vf0Var4 = this.a;
        defpackage.vl3 vl3Var3 = vf0Var4.t;
        this.F = new ci3(ecVar, vl3Var3);
        this.G = new fi3(vf0Var4.C3, vl3Var3);
        this.H = new uh3(vf0Var4.j2, vl3Var3);
        this.I = new gi3(vf0Var4.D3, vl3Var3);
        this.J = new hi3(vf0Var4.V2, vl3Var3);
        this.K = new ii3(vf0Var4.X2, vl3Var3);
        this.L = new ji3(new zv(this.c, vf0Var4.H0, this.g, vf0Var4.S1), vl3Var3);
    }

    public final void a(m13 m13Var) {
        vf0 vf0Var = this.a;
        defpackage.vl3 vl3Var = vf0Var.E3;
        defpackage.vl3 vl3Var2 = vf0Var.t;
        this.M = new li3(vl3Var, vl3Var2);
        defpackage.vl3 vl3VarA = jk3.a(new ar0(vl3Var2));
        vf0 vf0Var2 = this.a;
        defpackage.vl3 vl3Var3 = vf0Var2.t;
        this.N = new pi3(vl3VarA, vl3Var3);
        this.O = new si3(vf0Var2.F3, vl3Var3);
        this.P = new vi3(vl3Var3, new qw1(vf0Var2.e0));
        this.Q = new mi3(new gn0(vf0Var2.f, vf0Var2.H), vl3Var3);
        this.R = new wi3(vf0Var2.G3, vl3Var3);
        this.S = new xi3(vf0Var2.l2, vl3Var3);
        this.T = new zi3(vf0Var2.H3, vl3Var3);
        this.U = new aj3(vf0Var2.I3, vl3Var3);
        this.V = new ij3(vf0Var2.p2, vl3Var3);
        defpackage.vl3 vl3VarA2 = jk3.a(new xn3(vf0Var2.y1));
        vf0 vf0Var3 = this.a;
        defpackage.vl3 vl3Var4 = vf0Var3.t;
        this.W = new vh3(vl3VarA2, vl3Var4);
        this.X = new hj3(vf0Var3.J3, vl3Var4);
        this.Y = new yh3(vf0Var3.h2, vl3Var4);
        e13 e13Var = new e13(vf0Var3.w3, this.g, vf0Var3.e0, this.d);
        Object obj = do0.c;
        this.Z = new cj3(new do0(e13Var), this.a.t);
        do0 do0Var = new do0(new q43(this.b));
        vf0 vf0Var4 = this.a;
        defpackage.vl3 vl3Var5 = vf0Var4.t;
        this.a0 = new dj3(do0Var, vl3Var5);
        this.b0 = new fj3(vf0Var4.n2, vl3Var5);
        this.c0 = new di3(vf0Var4.K3, vl3Var5);
        this.d0 = defpackage.cz3.a;
        this.e0 = vh1.a(m13Var);
    }

    @Override // defpackage.ej3
    public final defpackage.nq3 a() {
        return (defpackage.nq3) this.E0.get();
    }

    public final void a(j53 j53Var, BaseRequest baseRequest, md1 md1Var, Boolean bool, pb pbVar) {
        mn1 mn1Var = new mn1(this.a.w0);
        Object obj = do0.c;
        this.b = new do0(mn1Var);
        vh1 vh1VarA = vh1.a(j53Var);
        this.c = vh1VarA;
        do0 do0Var = new do0(new in1(this.a.D2, vh1VarA));
        this.d = do0Var;
        this.e = new do0(new qn1(do0Var));
        this.f = vh1.a(pbVar);
        this.g = vh1.a(baseRequest);
        vh1 vh1VarA2 = vh1.a(md1Var);
        this.h = vh1VarA2;
        this.i = new zm1(vh1VarA2);
        vf0 vf0Var = this.a;
        on1 on1Var = new on1(vf0Var.h);
        this.j = on1Var;
        this.k = new hn1(new do0(new rl3(vf0Var.w3, vf0Var.D2, this.b, on1Var)));
        vf0 vf0Var2 = this.a;
        this.l = new kn1(vf0Var2.s2);
        this.m = new nn1(vf0Var2.x3);
        this.n = new sn1(vf0Var2.y3);
        this.o = new fn1(vf0Var2.z3);
        vh1 vh1Var = iu1.b;
        gr3 gr3Var = new gr3(7);
        gr3Var.a("configLoaderRefreshSignalRequestedListener", this.a.v3);
        gr3Var.a("InspectorAdLifecycleMonitorRequestListener", this.i);
        gr3Var.a("adUnitStatsTrackerSignalsRequestedListener", this.k);
        gr3Var.a("customTabsConnectionInitializationTask", this.l);
        gr3Var.a("nativeSingletonPreloaderAsInternalAdRequestEventListener", this.m);
        gr3Var.a("webViewProfileOptimizerAdRequestListener", this.n);
        gr3Var.a("webViewPrefetchAdRequestListener", this.o);
        iu1 iu1Var = new iu1(gr3Var.a);
        vf0 vf0Var3 = this.a;
        this.p = new do0(new fj1(vf0Var3.u, iu1Var, vf0Var3.A3));
        sh0 sh0Var = new sh0(vh1.a(bool));
        this.q = sh0Var;
        vf0 vf0Var4 = this.a;
        this.r = new do0(new la2(vf0Var4.d0, vf0Var4.Q, vf0Var4.I, vf0Var4.A, vf0Var4.t, vf0Var4.h, this.p, sh0Var, vf0Var4.F));
        vf0 vf0Var5 = this.a;
        defpackage.vl3 vl3Var = vf0Var5.S2;
        defpackage.vl3 vl3Var2 = vf0Var5.t;
        this.s = new ox(vl3Var, vl3Var2);
        this.t = new xh3(vf0Var5.P2, vl3Var2);
        this.u = new oi3(new iq0(vf0Var5.Q), vl3Var2);
        this.v = new c61(vf0Var5.f, vl3Var2, vf0Var5.w1);
    }
}
