package ads_mobile_sdk;

import android.view.View;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.a84;
import defpackage.ac4;
import defpackage.bg4;
import defpackage.c74;
import defpackage.gr3;
import defpackage.n64;
import defpackage.p24;
import defpackage.v94;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class be0 implements p24 {
    public vh1 A;
    public ev3 A0;
    public vh1 B;
    public nv3 B0;
    public defpackage.vl3 C;
    public kv3 C0;
    public sc3 D;
    public gv3 D0;
    public defpackage.vl3 E;
    public ou3 E0;
    public defpackage.vl3 F;
    public hc2 F0;
    public vh1 G;
    public x50 G0;
    public e53 H;
    public z50 H0;
    public defpackage.vl3 I;
    public c60 I0;
    public defpackage.vl3 J;
    public d60 J0;
    public defpackage.vl3 K;
    public u50 K0;
    public defpackage.vl3 L;
    public a60 L0;
    public defpackage.vl3 M;
    public y50 M0;
    public defpackage.vl3 N;
    public b60 N0;
    public defpackage.vl3 O;
    public defpackage.vl3 O0;
    public defpackage.vl3 P;
    public j33 P0;
    public defpackage.vl3 Q;
    public iu1 Q0;
    public defpackage.vl3 R;
    public r50 R0;
    public defpackage.vl3 S;
    public m60 S0;
    public defpackage.vl3 T;
    public h60 T0;
    public defpackage.vl3 U;
    public defpackage.vl3 U0;
    public defpackage.vl3 V;
    public defpackage.vl3 V0;
    public defpackage.vl3 W;
    public iu1 W0;
    public defpackage.vl3 X;
    public defpackage.vl3 X0;
    public defpackage.vl3 Y;
    public defpackage.vl3 Y0;
    public k50 Z;
    public g60 Z0;
    public final vf0 a;
    public n50 a0;
    public defpackage.vl3 a1;
    public vh1 b;
    public m50 b0;
    public defpackage.vl3 b1;
    public defpackage.vl3 c;
    public l50 c0;
    public defpackage.vl3 c1;
    public vh1 d;
    public defpackage.vl3 d0;
    public k60 d1;
    public vh1 e;
    public o50 e0;
    public f60 e1;
    public sh0 f;
    public q50 f0;
    public i60 f1;
    public sh0 g;
    public p50 g0;
    public l60 g1;
    public sh0 h;
    public s50 h0;
    public j60 h1;
    public defpackage.vl3 i;
    public t50 i0;
    public mt0 i1;
    public vh1 j;
    public e60 j0;
    public defpackage.vl3 j1;
    public sh0 k;
    public v50 k0;
    public defpackage.vl3 l;
    public w50 l0;
    public vh1 m;
    public defpackage.vl3 m0;
    public sh0 n;
    public qg2 n0;
    public ol0 o;
    public vh1 o0;
    public my1 p;
    public av3 p0;
    public vh1 q;
    public bv3 q0;
    public defpackage.vl3 r;
    public fv3 r0;
    public defpackage.vl3 s;
    public hv3 s0;
    public defpackage.vl3 t;
    public ol0 t0;
    public ny1 u;
    public iv3 u0;
    public e63 v;
    public jv3 v0;
    public sh0 w;
    public lv3 w0;
    public vh1 x;
    public mv3 x0;
    public vh1 y;
    public cv3 y0;
    public defpackage.vl3 z;
    public dv3 z0;

    public be0(vf0 vf0Var, BaseRequest baseRequest, j53 j53Var, Integer num, i2 i2Var, zy zyVar, ec3 ec3Var, n03 n03Var, tn1 tn1Var, m33 m33Var, zb zbVar, eo2 eo2Var, t91 t91Var, View view, defpackage.xo3 xo3Var, r31 r31Var, h41 h41Var, mb0 mb0Var) {
        this.a = vf0Var;
        a(i2Var, zyVar, n03Var, tn1Var, m33Var, zbVar, view, xo3Var, r31Var, h41Var);
        a(baseRequest, j53Var, num, ec3Var, eo2Var, t91Var);
        g();
        a(mb0Var);
        h();
        i();
    }

    public final void a(BaseRequest baseRequest, j53 j53Var, Integer num, ec3 ec3Var, eo2 eo2Var, t91 t91Var) {
        hx1 hx1Var = new hx1(this.t);
        Object obj = do0.c;
        this.u = new ny1(new do0(hx1Var));
        this.v = new e63(this.d, this.e, this.a.u1);
        this.w = new sh0(this.b);
        this.x = vh1.a(ec3Var);
        this.y = vh1.a(num);
        this.z = new do0(defpackage.wi3.a);
        this.A = vh1.a(eo2Var);
        vh1 vh1VarA = vh1.a(j53Var);
        this.B = vh1VarA;
        this.C = new do0(new ty(vh1VarA));
        int i = sc3.c;
        List listC = v94.c(1);
        List listC2 = v94.c(0);
        defpackage.vl3 vl3Var = this.C;
        boolean z = rc3.c;
        if (!z && vl3Var == null) {
            mn.a("Codegen error? Null provider");
            return;
        }
        listC.add(vl3Var);
        if (!z && v94.b(listC)) {
            mn.a("Codegen error?  Duplicates in the provider list");
            return;
        }
        if (!z && v94.b(listC2)) {
            mn.a("Codegen error?  Duplicates in the provider list");
            return;
        }
        this.D = new sc3(listC, listC2);
        vh1 vh1VarA2 = vh1.a(t91Var);
        vf0 vf0Var = this.a;
        this.E = new do0(new mt3(vf0Var.G, vf0Var.o1, vf0Var.V, this.v, this.w, this.x, this.d, this.i, this.y, vf0Var.h, this.z, vf0Var.N4, this.A, this.o, vf0Var.D2, this.D, vf0Var.t, vh1VarA2));
        vf0 vf0Var2 = this.a;
        this.F = new do0(new gm0(vf0Var2.u, vf0Var2.t, this.i, vf0Var2.G));
        vh1 vh1VarA3 = vh1.a(baseRequest);
        this.G = vh1VarA3;
        vf0 vf0Var3 = this.a;
        this.H = new e53(vf0Var3.U3, vh1VarA3, this.B);
        this.I = new do0(new tc(vf0Var3.w3, vh1VarA3));
        vf0 vf0Var4 = this.a;
        defpackage.vl3 vl3VarA = jk3.a(new q61(vf0Var4.f, vf0Var4.t));
        this.J = vl3VarA;
        vf0 vf0Var5 = this.a;
        this.K = new do0(new no2(vf0Var5.f, this.d, vf0Var5.O4, vf0Var5.t, vf0Var5.G, vl3VarA, vf0Var5.F, vf0Var5.u, vf0Var5.E));
        vf0 vf0Var6 = this.a;
        this.L = new do0(new l4(vf0Var6.e0, this.B, vf0Var6.f0));
        vf0 vf0Var7 = this.a;
        this.M = new do0(new sq2(vf0Var7.x1, vf0Var7.u, this.B, vf0Var7.t, vf0Var7.G));
        vh1 vh1Var = defpackage.cz3.a;
        vh1 vh1Var2 = this.x;
        vf0 vf0Var8 = this.a;
        this.N = new do0(new yj2(vh1Var2, vf0Var8.A0, vf0Var8.A1, this.G, this.B, vh1Var, vf0Var8.s, vf0Var8.F));
        vf0 vf0Var9 = this.a;
        this.O = new do0(new q6(vf0Var9.N1, this.x, this.d, this.D, this.B, vf0Var9.t, vf0Var9.E, vf0Var9.T));
        this.P = new do0(new a10(this.d, this.a.D2));
    }

    @Override // defpackage.xc4
    public final ze2 e() {
        throw null;
    }

    @Override // defpackage.xc4
    public final defpackage.r04 f() {
        return (defpackage.r04) this.W.get();
    }

    public final void g() {
        vf0 vf0Var = this.a;
        af2 af2Var = new af2(vf0Var.O, this.d, vf0Var.t, vf0Var.w);
        Object obj = do0.c;
        do0 do0Var = new do0(af2Var);
        this.Q = do0Var;
        vf0 vf0Var2 = this.a;
        do0 do0Var2 = new do0(new ke2(vf0Var2.w, vf0Var2.x, this.d, vf0Var2.O, this.m, do0Var, vf0Var2.t));
        this.R = do0Var2;
        this.S = new do0(new e04(this.j, do0Var2));
        vf0 vf0Var3 = this.a;
        this.T = new do0(new t93(vf0Var3.z, this.d, vf0Var3.U, vf0Var3.I, this.B, vf0Var3.t));
        vh1 vh1Var = iu1.b;
        gr3 gr3Var = new gr3(15);
        gr3Var.a("MraidAdEventListener", this.u);
        gr3Var.a("TrackingPingMonitorAsAdEventListener", this.E);
        gr3Var.a("DelegatingAdEventListener", this.F);
        gr3Var.a("RequestThrottlerV2AdMonitor", this.H);
        gr3Var.a("AdStatsTrackerListener", this.I);
        gr3Var.a("CustomTabsConnectionInitializationTask", this.a.s2);
        gr3Var.a("PlayPrewarmListener", this.K);
        gr3Var.a("AdLifecycleTrackerListener", this.L);
        gr3Var.a("PreloadAdCloseListener", this.M);
        gr3Var.a("PersistentCacheAdMonitor", this.N);
        gr3Var.a("AdQualityDataHandler", this.O);
        gr3Var.a("ConsentFormActionMonitor", this.P);
        gr3Var.a("WebViewLifecycleMonitor", this.S);
        gr3Var.a("SafeBrowsingLifecycleMonitor", this.T);
        gr3Var.a("OmidMonitorAsAdEventListener", this.R);
        iu1 iu1Var = new iu1(gr3Var.a);
        ol0 ol0Var = this.o;
        vf0 vf0Var4 = this.a;
        ol0.a(ol0Var, new do0(new w3(vf0Var4.u, iu1Var, this.d, vf0Var4.A3)));
        this.U = new do0(new gk1(this.b, this.c, this.d, this.e, this.i, this.k, this.o, this.F, this.a.f0, this.T, this.A, this.q, this.G));
        vf0 vf0Var5 = this.a;
        ol0 ol0Var2 = vf0Var5.u;
        vh1 vh1Var2 = iu1.b;
        this.V = new do0(new g73(ol0Var2, vh1Var2, vf0Var5.A3));
        vf0 vf0Var6 = this.a;
        this.W = new do0(new hp3(this.a.u, this.d, this.o, this.V, new do0(new sq3(vf0Var6.u, vh1Var2, vf0Var6.A3)), defpackage.cz3.a));
        vf0 vf0Var7 = this.a;
        this.X = new do0(new uk0(vf0Var7.f, vf0Var7.u, vf0Var7.b3, vf0Var7.t, this.G, this.d, this.i));
        do0 do0Var3 = new do0(new dk(this.o));
        this.Y = do0Var3;
        this.Z = new k50(do0Var3);
        this.a0 = new n50();
        vf0 vf0Var8 = this.a;
        this.b0 = new m50(vf0Var8.D4);
        this.c0 = new l50(vf0Var8.d3);
        do0 do0Var4 = new do0(new ew(vf0Var8.V, this.o, this.v, vf0Var8.N4, this.d));
        this.d0 = do0Var4;
        this.e0 = new o50(do0Var4);
        vf0 vf0Var9 = this.a;
        this.f0 = new q50(vf0Var9.P4);
        this.g0 = new p50(vf0Var9.B4);
        this.h0 = new s50(vf0Var9.l3);
        vf0 vf0Var10 = this.a;
        this.i0 = new t50(vf0Var10.C4);
        this.j0 = new e60(new do0(new lt1(vf0Var10.v0, this.d)));
    }

    public final void h() {
        vh1 vh1Var = iu1.b;
        gr3 gr3Var = new gr3(13);
        gr3Var.a("/appEvent", this.p0);
        gr3Var.a("/click", this.q0);
        gr3Var.a("/delayPageLoaded", this.r0);
        gr3Var.a("/httpTrack", this.s0);
        gr3Var.a("/open", this.u0);
        gr3Var.a("/result", this.v0);
        gr3Var.a("/video", this.w0);
        gr3Var.a("/videoMeta", this.x0);
        gr3Var.a("/close", this.y0);
        gr3Var.a("/customClose", this.z0);
        gr3Var.a("/delayPageClosed", this.A0);
        gr3Var.a("/backButton", this.B0);
        gr3Var.a("/setPersistentPair", this.C0);
        this.D0 = new gv3(new iu1(gr3Var.a));
        LinkedHashMap linkedHashMapA = v94.a(3);
        gv3 gv3Var = this.D0;
        if (gv3Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("GmsgHandlerInstaller", gv3Var);
        linkedHashMapA.put("SetFollowUrls", defpackage.w34.a);
        linkedHashMapA.put("SetExpanded", n64.a);
        ov3 ov3Var = new ov3(new iu1(linkedHashMapA));
        vf0 vf0Var = this.a;
        vh1 vh1Var2 = vf0Var.f;
        defpackage.vl3 vl3Var = vf0Var.x;
        defpackage.vl3 vl3Var2 = vf0Var.w;
        ol0 ol0Var = vf0Var.u;
        ol0 ol0Var2 = vf0Var.C;
        defpackage.vl3 vl3Var3 = vf0Var.t;
        ol0 ol0Var3 = vf0Var.F;
        defpackage.vl3 vl3Var4 = vf0Var.z;
        vh1 vh1Var3 = this.B;
        vh1 vh1Var4 = this.e;
        vh1 vh1Var5 = this.d;
        defpackage.vl3 vl3Var5 = vf0Var.E;
        ol0 ol0Var4 = this.o;
        defpackage.vl3 vl3Var6 = this.R;
        defpackage.vl3 vl3Var7 = vf0Var.U;
        vh1 vh1Var6 = this.o0;
        defpackage.vl3 vl3Var8 = this.i;
        defpackage.vl3 vl3Var9 = vf0Var.h0;
        defpackage.vl3 vl3Var10 = this.m0;
        defpackage.vl3 vl3Var11 = vf0Var.G;
        this.E0 = new ou3(vh1Var2, vl3Var, vl3Var2, ol0Var, ol0Var2, vl3Var3, ol0Var3, vl3Var4, vh1Var3, vh1Var4, vh1Var5, vl3Var5, ol0Var4, vl3Var6, vl3Var7, vh1Var6, vl3Var8, vl3Var9, ov3Var, vl3Var10, vl3Var11);
        this.F0 = new hc2(vh1Var5, vh1Var4, vf0Var.y1, vf0Var.s1, vl3Var3);
        bp2 bp2Var = new bp2(vh1Var5, vf0Var.h, vh1Var4, ol0Var, vl3Var11, this.v, vl3Var3, vf0Var.o1, this.x);
        Object obj = do0.c;
        do0 do0Var = new do0(bp2Var);
        ol0 ol0Var5 = this.t0;
        vf0 vf0Var2 = this.a;
        ol0.a(ol0Var5, new do0(new bh2(vf0Var2.f, vf0Var2.t, vf0Var2.U, vf0Var2.V, this.o, vf0Var2.E, this.n0, this.E0, this.t, this.B, vf0Var2.r2, vf0Var2.N4, this.d, this.T, this.F0, do0Var, this.J, vf0Var2.F, this.e, vf0Var2.u)));
        this.G0 = new x50(this.t0);
        this.H0 = new z50(this.a.l0);
        this.I0 = new c60(this.a.A4);
        this.J0 = new d60(this.a.z4);
        this.K0 = new u50(this.a.j0);
        this.L0 = new a60(this.a.h3);
        this.M0 = new y50(this.a.j3);
        this.N0 = new b60(this.a.n0);
        do0 do0Var2 = new do0(new h23(this.q));
        this.O0 = do0Var2;
        this.P0 = new j33(do0Var2);
        gr3 gr3Var2 = new gr3(21);
        gr3Var2.a("/appEvent", this.Z);
        gr3Var2.a("/canOpenURLs", this.a0);
        gr3Var2.a("/canOpenIntents", this.b0);
        gr3Var2.a("/canOpenApp", this.c0);
        gr3Var2.a("/click", this.e0);
        gr3Var2.a("/contentHeight", this.f0);
        gr3Var2.a("/delayPageLoaded", this.g0);
        gr3Var2.a("/httpTrack", this.h0);
        gr3Var2.a("/getLocationInfo", this.i0);
        gr3Var2.a("/logScionEvent", this.j0);
        gr3Var2.a("/mraid", this.k0);
        gr3Var2.a("/mraidLoaded", this.l0);
        gr3Var2.a("/open", this.G0);
        gr3Var2.a("/result", this.H0);
        gr3Var2.a("/video", this.I0);
        gr3Var2.a("/videoMeta", this.J0);
        gr3Var2.a("/log", this.K0);
        gr3Var2.a("/setPAIDPersonalizationEnabled", this.L0);
        gr3Var2.a("/resetPAID", this.M0);
        gr3Var2.a("/setPersistentPair", this.N0);
        gr3Var2.a("/refresh", this.P0);
        iu1 iu1Var = new iu1(gr3Var2.a);
        this.Q0 = iu1Var;
        this.R0 = new r50(iu1Var);
        this.S0 = new m60(this.d, this.a.R4);
        this.T0 = new h60(this.d, this.a.S4);
        vh1 vh1Var7 = this.G;
        vf0 vf0Var3 = this.a;
        this.U0 = new do0(new hs0(vh1Var7, vf0Var3.v0, this.d, vf0Var3.u));
        this.V0 = new do0(new dp(this.a.x, this.q));
        LinkedHashMap linkedHashMapA2 = v94.a(2);
        defpackage.vl3 vl3Var12 = this.U0;
        if (vl3Var12 == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA2.put("FirebaseAnalyticsAdEventListener", vl3Var12);
        defpackage.vl3 vl3Var13 = this.V0;
        if (vl3Var13 != null) {
            this.W0 = ac4.a(linkedHashMapA2, "BannerAdVisibilityChangedEventListener", vl3Var13, linkedHashMapA2);
        } else {
            vo.a("provider");
        }
    }

    public final void i() {
        vf0 vf0Var = this.a;
        wd wdVar = new wd(vf0Var.x, this.W0, vf0Var.A3);
        Object obj = do0.c;
        this.X0 = new do0(wdVar);
        this.Y0 = new do0(new nd(this.o));
        vh1 vh1Var = iu1.b;
        LinkedHashMap linkedHashMapA = v94.a(2);
        defpackage.vl3 vl3Var = this.X0;
        if (vl3Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("AdVisibilityChangedEventEmitter", vl3Var);
        defpackage.vl3 vl3Var2 = this.Y0;
        if (vl3Var2 == null) {
            vo.a("provider");
            return;
        }
        iu1 iu1VarA = ac4.a(linkedHashMapA, "AdViewabilityMonitor", vl3Var2, linkedHashMapA);
        vf0 vf0Var2 = this.a;
        do0 do0Var = new do0(new kd(vf0Var2.x, iu1VarA, vf0Var2.A3));
        vf0 vf0Var3 = this.a;
        this.Z0 = new g60(new do0(new pd(vf0Var3.f, vf0Var3.x, do0Var, vf0Var3.u2, this.b, vf0Var3.h, vf0Var3.t, this.B, vf0Var3.E, this.d)));
        sh0 sh0Var = this.k;
        vf0 vf0Var4 = this.a;
        this.a1 = new do0(new m04(sh0Var, vf0Var4.x, vf0Var4.t));
        vf0 vf0Var5 = this.a;
        this.b1 = new do0(new g24(vf0Var5.x, this.k, this.e, vf0Var5.z));
        LinkedHashMap linkedHashMapA2 = v94.a(2);
        defpackage.vl3 vl3Var3 = this.a1;
        if (vl3Var3 == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA2.put("WebViewPauseResumeListener", vl3Var3);
        defpackage.vl3 vl3Var4 = this.b1;
        if (vl3Var4 == null) {
            vo.a("provider");
            return;
        }
        iu1 iu1VarA2 = ac4.a(linkedHashMapA2, "WebViewVisibilityChangedAfmaEventListener", vl3Var4, linkedHashMapA2);
        vf0 vf0Var6 = this.a;
        this.c1 = new do0(new n24(vf0Var6.x, iu1VarA2, vf0Var6.A3));
        LinkedHashMap linkedHashMapA3 = v94.a(2);
        defpackage.vl3 vl3Var5 = this.c1;
        if (vl3Var5 == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA3.put("WebViewVisibilityChangedEventEmitter", vl3Var5);
        defpackage.vl3 vl3Var6 = this.l;
        if (vl3Var6 == null) {
            vo.a("provider");
            return;
        }
        iu1 iu1VarA3 = ac4.a(linkedHashMapA3, "MraidViewabilityEventListener", vl3Var6, linkedHashMapA3);
        vf0 vf0Var7 = this.a;
        do0 do0Var2 = new do0(new a24(vf0Var7.x, iu1VarA3, vf0Var7.A3));
        vf0 vf0Var8 = this.a;
        this.d1 = new k60(new do0(new d24(vf0Var8.f, vf0Var8.x, do0Var2, vf0Var8.u2, this.k, vf0Var8.h, vf0Var8.t, this.B, vf0Var8.E, this.d)));
        this.e1 = new f60(this.o);
        vf0 vf0Var9 = this.a;
        this.f1 = new i60(vf0Var9.T4);
        this.g1 = new l60(new do0(new t24(vf0Var9.v0, vf0Var9.u, vf0Var9.U, vf0Var9.t, this.d, vf0Var9.I)));
        this.h1 = new j60(this.T);
        this.i1 = new mt0(this.q);
        gr3 gr3Var = new gr3(10);
        gr3Var.a("GmsgHandlerInstaller", this.R0);
        gr3Var.a("WriteLocalStorageGmsgHandlerModifier", this.S0);
        gr3Var.a("ClearLocalStorageGmsgHandlerModifier", this.T0);
        gr3Var.a("AdViewabilityMonitorInitializer", this.Z0);
        gr3Var.a("WebViewViewabilityMonitorInitializer", this.d1);
        gr3Var.a("AdEventEmitter", this.e1);
        gr3Var.a("MraidRequestHandler", this.f1);
        gr3Var.a("WebviewFirebaseAnalyticsEventHandler", this.g1);
        gr3Var.a("SafeBrowsingClickListener", this.h1);
        gr3Var.a("RefreshListenerWebViewBinder", this.i1);
        this.j1 = new do0(new n40(new iu1(gr3Var.a)));
    }

    public final void a(i2 i2Var, zy zyVar, n03 n03Var, tn1 tn1Var, m33 m33Var, zb zbVar, View view, defpackage.xo3 xo3Var, r31 r31Var, h41 h41Var) {
        this.b = vh1.a(view);
        a84 a84Var = c74.a;
        Object obj = do0.c;
        this.c = new do0(a84Var);
        this.d = vh1.a(i2Var);
        this.e = vh1.a(zyVar);
        this.f = new sh0(vh1.a(n03Var));
        this.g = new sh0(vh1.a(tn1Var));
        this.h = new sh0(vh1.a(m33Var));
        this.i = new do0(new uy(this.f, this.g, this.h, new sh0(vh1.a(zbVar))));
        vh1 vh1VarA = vh1.a(r31Var);
        this.j = vh1VarA;
        sh0 sh0Var = new sh0(vh1VarA);
        this.k = sh0Var;
        vf0 vf0Var = this.a;
        this.l = new do0(new uz1(vf0Var.M4, sh0Var, vf0Var.x));
        vh1 vh1VarA2 = vh1.a(h41Var);
        this.m = vh1VarA2;
        this.n = new sh0(vh1VarA2);
        ol0 ol0Var = new ol0();
        this.o = ol0Var;
        this.p = new my1(ol0Var);
        vh1 vh1VarA3 = vh1.a(xo3Var);
        this.q = vh1VarA3;
        this.r = new do0(new hp(vh1VarA3));
        vh1 vh1Var = iu1.b;
        LinkedHashMap linkedHashMapA = v94.a(2);
        my1 my1Var = this.p;
        if (my1Var != null) {
            linkedHashMapA.put("AdEventListener", my1Var);
            defpackage.vl3 vl3Var = this.r;
            if (vl3Var != null) {
                iu1 iu1VarA = ac4.a(linkedHashMapA, "BannerMraidEventListener", vl3Var, linkedHashMapA);
                vf0 vf0Var2 = this.a;
                do0 do0Var = new do0(new ay1(vf0Var2.u, iu1VarA, vf0Var2.A3));
                this.s = do0Var;
                vf0 vf0Var3 = this.a;
                this.t = new do0(new cz1(vf0Var3.M4, vf0Var3.x, vf0Var3.u, this.l, this.n, vf0Var3.E, do0Var));
                return;
            }
            vo.a("provider");
            return;
        }
        vo.a("provider");
    }

    @Override // defpackage.xc4
    public final bg4 a() {
        return (ck1) this.U.get();
    }

    public final void a(mb0 mb0Var) {
        vf0 vf0Var = this.a;
        defpackage.vl3 vl3Var = vf0Var.M4;
        defpackage.vl3 vl3Var2 = vf0Var.x;
        gz1 gz1Var = new gz1(vl3Var, vl3Var2);
        defpackage.vl3 vl3Var3 = vf0Var.N;
        ol0 ol0Var = vf0Var.u;
        defpackage.vl3 vl3Var4 = vf0Var.I;
        defpackage.vl3 vl3Var5 = vf0Var.E;
        ey1 ey1Var = new ey1(gz1Var, this.t, vf0Var.Q4, new nz1(vl3Var3, vl3Var, vl3Var2, ol0Var, vl3Var4, vl3Var5, vf0Var.G, this.i), new pz1(this.s), vl3Var5, this.T);
        Object obj = do0.c;
        this.k0 = new v50(new do0(ey1Var));
        vf0 vf0Var2 = this.a;
        this.l0 = new w50(new do0(new ky1(vf0Var2.f, vf0Var2.E, vf0Var2.M4, vf0Var2.z, vf0Var2.x, vf0Var2.N)));
        do0 do0Var = new do0(defpackage.iv3.a);
        this.m0 = do0Var;
        vf0 vf0Var3 = this.a;
        this.n0 = new qg2(vf0Var3.f, vf0Var3.x, vf0Var3.w, vf0Var3.u, vf0Var3.C, vf0Var3.t, vf0Var3.F, vf0Var3.z, this.n, this.B, this.e, this.d, vf0Var3.E, this.o, this.R, vf0Var3.U, do0Var);
        this.o0 = vh1.a(mb0Var);
        this.p0 = new av3(this.Y);
        this.q0 = new bv3(this.d0);
        vf0 vf0Var4 = this.a;
        this.r0 = new fv3(vf0Var4.B4);
        this.s0 = new hv3(vf0Var4.l3);
        ol0 ol0Var2 = new ol0();
        this.t0 = ol0Var2;
        this.u0 = new iv3(ol0Var2);
        this.v0 = new jv3(vf0Var4.l0);
        this.w0 = new lv3(vf0Var4.A4);
        this.x0 = new mv3(vf0Var4.z4);
        this.y0 = new cv3(vf0Var4.N0);
        this.z0 = new dv3(vf0Var4.L0);
        this.A0 = new ev3();
        this.B0 = new nv3(new do0(new i1(this.m0)));
        this.C0 = new kv3(this.a.n0);
    }
}
