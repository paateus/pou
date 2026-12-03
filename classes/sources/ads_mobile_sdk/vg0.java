package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import defpackage.ac4;
import defpackage.cb4;
import defpackage.gr3;
import defpackage.v94;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vg0 implements defpackage.ej3 {
    public ui3 A;
    public ln1 A0;
    public sh0 B;
    public jn1 B0;
    public vh1 C;
    public defpackage.vl3 C0;
    public zh3 D;
    public defpackage.vl3 D0;
    public bi3 E;
    public sh0 E0;
    public ai3 F;
    public defpackage.vl3 F0;
    public pn1 G;
    public vh1 G0;
    public wh3 H;
    public vh1 H0;
    public ci3 I;
    public defpackage.vl3 I0;
    public fi3 J;
    public k82 J0;
    public uh3 K;
    public defpackage.vl3 K0;
    public gi3 L;
    public defpackage.vl3 L0;
    public hi3 M;
    public ii3 N;
    public ji3 O;
    public li3 P;
    public pi3 Q;
    public si3 R;
    public vi3 S;
    public mi3 T;
    public wi3 U;
    public xi3 V;
    public zi3 W;
    public aj3 X;
    public ij3 Y;
    public vh3 Z;
    public final vf0 a;
    public hj3 a0;
    public defpackage.vl3 b;
    public yh3 b0;
    public vh1 c;
    public cj3 c0;
    public defpackage.vl3 d;
    public defpackage.vl3 d0;
    public defpackage.vl3 e;
    public dj3 e0;
    public vh1 f;
    public fj3 f0;
    public vh1 g;
    public di3 g0;
    public vh1 h;
    public vh1 h0;
    public zm1 i;
    public ej3 i0;
    public on1 j;
    public gj3 j0;
    public hn1 k;
    public qi3 k0;
    public kn1 l;
    public ti3 l0;
    public nn1 m;
    public ei3 m0;
    public sn1 n;
    public ni3 n0;
    public fn1 o;
    public ki3 o0;
    public vh1 p;
    public yi3 p0;
    public defpackage.vl3 q;
    public bj3 q0;
    public defpackage.vl3 r;
    public ek3 r0;
    public sh0 s;
    public ad3 s0;
    public defpackage.vl3 t;
    public yc3 t0;
    public vh1 u;
    public wc3 u0;
    public y82 v;
    public defpackage.vl3 v0;
    public ox w;
    public defpackage.vl3 w0;
    public xh3 x;
    public defpackage.vl3 x0;
    public oi3 y;
    public ym1 y0;
    public ri3 z;
    public gn1 z0;

    public vg0(vf0 vf0Var, j53 j53Var, BaseRequest baseRequest, n03 n03Var, tn1 tn1Var, md1 md1Var, Boolean bool, m13 m13Var, Boolean bool2, Boolean bool3, pb pbVar, Integer num, NativeRequest nativeRequest, Boolean bool4, defpackage.hp3 hp3Var) {
        this.a = vf0Var;
        a(j53Var, baseRequest, md1Var, bool3, pbVar, num, nativeRequest);
        a(bool, bool2);
        b();
        a(m13Var);
        a(n03Var, tn1Var, bool4, hp3Var);
        c();
    }

    public final void a(n03 n03Var, tn1 tn1Var, Boolean bool, defpackage.hp3 hp3Var) {
        vh1 vh1Var = iu1.b;
        LinkedHashMap linkedHashMapA = v94.a(6);
        ad3 ad3Var = this.s0;
        if (ad3Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("setCookie", ad3Var);
        defpackage.vl3 vl3Var = this.a.P3;
        if (vl3Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("setInspectorGesture", vl3Var);
        defpackage.vl3 vl3Var2 = this.a.Q3;
        if (vl3Var2 == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("setInspectorServerData", vl3Var2);
        defpackage.vl3 vl3Var3 = this.a.R3;
        if (vl3Var3 == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("setTestMode", vl3Var3);
        yc3 yc3Var = this.t0;
        if (yc3Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("setZenithTotalInflightAdLimit", yc3Var);
        wc3 wc3Var = this.u0;
        if (wc3Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("setServingGdprApplies", wc3Var);
        l lVar = new l(new iu1(linkedHashMapA));
        Object obj = do0.c;
        this.v0 = new do0(lVar);
        sh0 sh0Var = new sh0(this.u);
        vf0 vf0Var = this.a;
        do0 do0Var = new do0(new k43(vf0Var.t, vf0Var.Q, vf0Var.F, vf0Var.S3, sh0Var, vf0Var.u3, vf0Var.d0, vf0Var.K, vf0Var.f));
        vf0 vf0Var2 = this.a;
        this.w0 = new do0(new cb2(vf0Var2.d0, this.t, this.r0, this.g, this.c, this.r, this.v0, do0Var, vf0Var2.T3, vf0Var2.U3, vf0Var2.t, vf0Var2.w0, vf0Var2.F, vf0Var2.M2, vf0Var2.u));
        sh0 sh0Var2 = new sh0(this.p);
        vh1 vh1Var2 = this.g;
        defpackage.vl3 vl3Var4 = this.r;
        defpackage.vl3 vl3Var5 = this.v0;
        vf0 vf0Var3 = this.a;
        this.x0 = new do0(new an1(this.g, this.c, this.w0, new do0(new sm2(vh1Var2, vl3Var4, vl3Var5, vf0Var3.A0, vf0Var3.n1, this.c, this.w0, vf0Var3.t, vf0Var3.F, sh0Var2)), this.a.A0));
        this.y0 = new ym1(this.h);
        defpackage.vl3 vl3Var6 = this.b;
        vh1 vh1Var3 = this.g;
        vf0 vf0Var4 = this.a;
        this.z0 = new gn1(new do0(new rc(vl3Var6, vh1Var3, vf0Var4.w3, vf0Var4.h)));
        vf0 vf0Var5 = this.a;
        this.A0 = new ln1(vf0Var5.V3);
        this.B0 = new jn1(vf0Var5.s2);
        LinkedHashMap linkedHashMapA2 = v94.a(6);
        ym1 ym1Var = this.y0;
        if (ym1Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA2.put("InspectorAdLifecycleMonitorLoadListener", ym1Var);
        gn1 gn1Var = this.z0;
        if (gn1Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA2.put("adUnitStatsTrackerAdLoadListener", gn1Var);
        ln1 ln1Var = this.A0;
        if (ln1Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA2.put("debugSignalsAdLoadListener", ln1Var);
        jn1 jn1Var = this.B0;
        if (jn1Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA2.put("customTabsConnectionInitializationTaskInternalAdLoadListener", jn1Var);
        defpackage.vl3 vl3Var7 = this.w0;
        if (vl3Var7 == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA2.put("NetworkTransactionRequesterLoadListener", vl3Var7);
        defpackage.vl3 vl3Var8 = this.q;
        if (vl3Var8 == null) {
            vo.a("provider");
            return;
        }
        iu1 iu1VarA = ac4.a(linkedHashMapA2, "persistentCacheRefillListener", vl3Var8, linkedHashMapA2);
        vf0 vf0Var6 = this.a;
        do0 do0Var2 = new do0(new ki1(vf0Var6.u, iu1VarA, vf0Var6.A3));
        this.C0 = do0Var2;
        vf0 vf0Var7 = this.a;
        this.D0 = new do0(new w33(vf0Var7.u, vf0Var7.h, vf0Var7.u1, vf0Var7.o1, do0Var2, this.f, this.e));
        this.E0 = new sh0(vh1.a(n03Var));
        this.F0 = new do0(new rn1(this.E0, new sh0(vh1.a(tn1Var))));
        this.G0 = vh1.a(bool);
        vh1 vh1VarA = vh1.a(hp3Var);
        this.H0 = vh1VarA;
        vf0 vf0Var8 = this.a;
        this.I0 = new do0(new bq(vf0Var8.W3, this.F0, this.g, this.u, cb4.a, this.C, this.j, this.e, this.b, this.G0, vh1VarA, vf0Var8.Y3, this.h, this.f));
        this.J0 = new k82(this.a.B0);
    }

    public final void b() {
        vf0 vf0Var = this.a;
        defpackage.vl3 vl3Var = vf0Var.D3;
        defpackage.vl3 vl3Var2 = vf0Var.t;
        this.L = new gi3(vl3Var, vl3Var2);
        this.M = new hi3(vf0Var.V2, vl3Var2);
        this.N = new ii3(vf0Var.X2, vl3Var2);
        this.O = new ji3(new zv(this.c, vf0Var.H0, this.g, vf0Var.S1), vl3Var2);
        this.P = new li3(vf0Var.E3, vl3Var2);
        defpackage.vl3 vl3VarA = jk3.a(new ar0(vl3Var2));
        vf0 vf0Var2 = this.a;
        defpackage.vl3 vl3Var3 = vf0Var2.t;
        this.Q = new pi3(vl3VarA, vl3Var3);
        this.R = new si3(vf0Var2.F3, vl3Var3);
        this.S = new vi3(vl3Var3, new qw1(vf0Var2.e0));
        this.T = new mi3(new gn0(vf0Var2.f, vf0Var2.H), vl3Var3);
        this.U = new wi3(vf0Var2.G3, vl3Var3);
        this.V = new xi3(vf0Var2.l2, vl3Var3);
        this.W = new zi3(vf0Var2.H3, vl3Var3);
        this.X = new aj3(vf0Var2.I3, vl3Var3);
        this.Y = new ij3(vf0Var2.p2, vl3Var3);
        defpackage.vl3 vl3VarA2 = jk3.a(new xn3(vf0Var2.y1));
        vf0 vf0Var3 = this.a;
        defpackage.vl3 vl3Var4 = vf0Var3.t;
        this.Z = new vh3(vl3VarA2, vl3Var4);
        this.a0 = new hj3(vf0Var3.J3, vl3Var4);
        this.b0 = new yh3(vf0Var3.h2, vl3Var4);
        e13 e13Var = new e13(vf0Var3.w3, this.g, vf0Var3.e0, this.d);
        Object obj = do0.c;
        this.c0 = new cj3(new do0(e13Var), this.a.t);
        this.d0 = new do0(new q43(this.b));
    }

    public final void c() {
        v82 v82Var = new v82(this.a.Z3, this.F0, this.g, this.u, this.j, this.e, this.b, this.c, this.p, this.C, this.h, this.G0, this.H0, this.J0, this.f);
        Object obj = do0.c;
        do0 do0Var = new do0(new l02(this.I0, new do0(v82Var), this.a.a4, this.F0, this.g, this.u, this.j, this.e, this.b, this.c, this.p, this.C, this.h, this.G0, this.H0, this.J0, this.f));
        vf0 vf0Var = this.a;
        this.K0 = new do0(new ti1(this.b, this.e, this.f, this.x0, new wi2(vf0Var.u, vf0Var.C, vf0Var.T3, vf0Var.h, this.D0, do0Var), this.F0, this.r, vf0Var.t, this.C0));
        this.L0 = new do0(new lj1(this.b, this.e, this.F0, this.r, this.w0, this.a.t));
    }

    public final void a(Boolean bool, Boolean bool2) {
        vf0 vf0Var = this.a;
        defpackage.vl3 vl3Var = vf0Var.S2;
        defpackage.vl3 vl3Var2 = vf0Var.t;
        this.w = new ox(vl3Var, vl3Var2);
        this.x = new xh3(vf0Var.P2, vl3Var2);
        this.y = new oi3(new iq0(vf0Var.Q), vl3Var2);
        vh1 vh1Var = vf0Var.f;
        defpackage.vl3 vl3Var3 = vf0Var.w1;
        this.z = new ri3(new c61(vh1Var, vl3Var2, vl3Var3), vl3Var2);
        this.A = new ui3(new tp1(vh1Var, vl3Var2, vl3Var3), vl3Var2);
        this.B = new sh0(this.u);
        this.C = vh1.a(bool);
        vh1 vh1VarA = vh1.a(bool2);
        vf0 vf0Var2 = this.a;
        z8 z8Var = new z8(vf0Var2.h, this.g, this.B, vf0Var2.J0, vf0Var2.f, this.c, this.C, vf0Var2.t, vf0Var2.B3, vh1VarA, this.s);
        Object obj = do0.c;
        do0 do0Var = new do0(z8Var);
        vf0 vf0Var3 = this.a;
        defpackage.vl3 vl3Var4 = vf0Var3.t;
        this.D = new zh3(do0Var, vl3Var4);
        this.E = new bi3(new vb(vf0Var3.V), vl3Var4);
        vh1 vh1Var2 = defpackage.cz3.a;
        sh0 sh0Var = this.B;
        vh1 vh1Var3 = this.c;
        this.F = new ai3(new nb(sh0Var, vh1Var2, vh1Var3, vf0Var3.f, vl3Var4, vf0Var3.u2), vl3Var4);
        this.G = new pn1(vh1Var3);
        this.H = new wh3(this.g);
        int i = sc3.c;
        List listC = v94.c(1);
        List listC2 = v94.c(1);
        pn1 pn1Var = this.G;
        boolean z = rc3.c;
        if (!z && pn1Var == null) {
            mn.a("Codegen error? Null provider");
            return;
        }
        listC.add(pn1Var);
        wh3 wh3Var = this.H;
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
        defpackage.vl3 vl3Var5 = vf0Var4.t;
        this.I = new ci3(ecVar, vl3Var5);
        this.J = new fi3(vf0Var4.C3, vl3Var5);
        this.K = new uh3(vf0Var4.j2, vl3Var5);
    }

    public final void a(m13 m13Var) {
        defpackage.vl3 vl3Var = this.d0;
        vf0 vf0Var = this.a;
        defpackage.vl3 vl3Var2 = vf0Var.t;
        this.e0 = new dj3(vl3Var, vl3Var2);
        this.f0 = new fj3(vf0Var.n2, vl3Var2);
        this.g0 = new di3(vf0Var.K3, vl3Var2);
        this.h0 = defpackage.cz3.a;
        vh1 vh1VarA = vh1.a(m13Var);
        vf0 vf0Var2 = this.a;
        defpackage.vl3 vl3Var3 = vf0Var2.t;
        vh1 vh1Var = vf0Var2.f;
        defpackage.vl3 vl3Var4 = vf0Var2.h;
        defpackage.vl3 vl3Var5 = vf0Var2.H0;
        defpackage.vl3 vl3Var6 = vf0Var2.E;
        defpackage.vl3 vl3Var7 = vf0Var2.E1;
        ol0 ol0Var = vf0Var2.u;
        defpackage.vl3 vl3Var8 = vf0Var2.G;
        ol0 ol0Var2 = vf0Var2.f1;
        vh1 vh1Var2 = this.g;
        this.i0 = new ej3(new k93(vl3Var3, this.B, this.h0, new c93(vl3Var3, vh1Var, vl3Var4, vl3Var5, vl3Var6, vl3Var7, ol0Var, vl3Var8, ol0Var2, vh1Var2, vh1VarA), this.c, vh1Var2), vl3Var3);
        this.j0 = new gj3(vf0Var2.L3, vl3Var3);
        this.k0 = new qi3(vf0Var2.M3, vl3Var3);
        this.l0 = new ti3(new yg1(vf0Var2.P0), vl3Var3);
        this.m0 = new ei3(vf0Var2.N3, vl3Var3);
        this.n0 = new ni3(new yn0(vh1Var), vl3Var3);
        this.o0 = new ki3(vf0Var2.O3, vl3Var3);
        zi2 zi2Var = new zi2(vh1VarA);
        Object obj = do0.c;
        do0 do0Var = new do0(zi2Var);
        vf0 vf0Var3 = this.a;
        defpackage.vl3 vl3Var9 = vf0Var3.t;
        this.p0 = new yi3(do0Var, vl3Var9);
        this.q0 = new bj3(new hn2(vf0Var3.f, vf0Var3.u2, vl3Var9, vf0Var3.w1), vl3Var9);
        int i = sc3.c;
        rc3 rc3Var = new rc3(42, 0);
        rc3Var.a(this.v);
        rc3Var.a(this.w);
        rc3Var.a(this.x);
        rc3Var.a(this.y);
        rc3Var.a(this.z);
        rc3Var.a(this.A);
        rc3Var.a(this.D);
        rc3Var.a(this.E);
        rc3Var.a(this.F);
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
        rc3Var.a(this.e0);
        rc3Var.a(this.f0);
        rc3Var.a(this.g0);
        rc3Var.a(this.i0);
        rc3Var.a(this.j0);
        rc3Var.a(this.k0);
        rc3Var.a(this.l0);
        rc3Var.a(this.m0);
        rc3Var.a(this.n0);
        rc3Var.a(this.o0);
        rc3Var.a(this.p0);
        rc3Var.a(this.q0);
        sc3 sc3VarA = rc3Var.a();
        vf0 vf0Var4 = this.a;
        this.r0 = new ek3(sc3VarA, vf0Var4.x, vf0Var4.u, vf0Var4.t, this.g, this.r);
        this.s0 = new ad3(vf0Var4.Q);
        defpackage.vl3 vl3Var10 = vf0Var4.w1;
        this.t0 = new yc3(vl3Var10);
        this.u0 = new wc3(vl3Var10);
    }

    public final void a(j53 j53Var, BaseRequest baseRequest, md1 md1Var, Boolean bool, pb pbVar, Integer num, NativeRequest nativeRequest) {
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
        vh1 vh1VarA3 = vh1.a(num);
        this.p = vh1VarA3;
        vf0 vf0Var3 = this.a;
        this.q = new do0(new pk2(vf0Var3.A1, vf0Var3.A0, this.g, this.c, vh1VarA3, vf0Var3.F, vf0Var3.s));
        vh1 vh1Var = iu1.b;
        gr3 gr3Var = new gr3(8);
        gr3Var.a("configLoaderRefreshSignalRequestedListener", this.a.v3);
        gr3Var.a("InspectorAdLifecycleMonitorRequestListener", this.i);
        gr3Var.a("adUnitStatsTrackerSignalsRequestedListener", this.k);
        gr3Var.a("customTabsConnectionInitializationTask", this.l);
        gr3Var.a("nativeSingletonPreloaderAsInternalAdRequestEventListener", this.m);
        gr3Var.a("webViewProfileOptimizerAdRequestListener", this.n);
        gr3Var.a("webViewPrefetchAdRequestListener", this.o);
        gr3Var.a("persistentCacheRefillRequestListener", this.q);
        iu1 iu1Var = new iu1(gr3Var.a);
        vf0 vf0Var4 = this.a;
        this.r = new do0(new fj1(vf0Var4.u, iu1Var, vf0Var4.A3));
        sh0 sh0Var = new sh0(vh1.a(bool));
        this.s = sh0Var;
        vf0 vf0Var5 = this.a;
        this.t = new do0(new la2(vf0Var5.d0, vf0Var5.Q, vf0Var5.I, vf0Var5.A, vf0Var5.t, vf0Var5.h, this.r, sh0Var, vf0Var5.F));
        vh1 vh1VarA4 = vh1.a(nativeRequest);
        this.u = vh1VarA4;
        vf0 vf0Var6 = this.a;
        ol0 ol0Var = vf0Var6.u;
        defpackage.vl3 vl3Var = vf0Var6.t;
        this.v = new y82(new e32(ol0Var, vh1VarA4, vl3Var, vf0Var6.Z1, this.g, vf0Var6.U, this.p), vl3Var);
    }

    @Override // defpackage.ej3
    public final defpackage.nq3 a() {
        return (defpackage.nq3) this.L0.get();
    }
}
