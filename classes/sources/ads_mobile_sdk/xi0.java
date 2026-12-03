package ads_mobile_sdk;

import android.view.View;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.swipeableinterstitial.SwipeableInterstitialRequest;
import defpackage.a84;
import defpackage.ac4;
import defpackage.bg4;
import defpackage.c74;
import defpackage.gr3;
import defpackage.n64;
import defpackage.v94;
import defpackage.xc4;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xi0 implements xc4 {
    public defpackage.vl3 A;
    public ol0 A0;
    public sc3 B;
    public iv3 B0;
    public defpackage.vl3 C;
    public jv3 C0;
    public defpackage.vl3 D;
    public lv3 D0;
    public vh1 E;
    public mv3 E0;
    public e53 F;
    public cv3 F0;
    public defpackage.vl3 G;
    public dv3 G0;
    public defpackage.vl3 H;
    public ev3 H0;
    public defpackage.vl3 I;
    public nv3 I0;
    public defpackage.vl3 J;
    public kv3 J0;
    public defpackage.vl3 K;
    public gv3 K0;
    public defpackage.vl3 L;
    public ou3 L0;
    public defpackage.vl3 M;
    public hc2 M0;
    public defpackage.vl3 N;
    public x50 N0;
    public vh1 O;
    public z50 O0;
    public defpackage.vl3 P;
    public c60 P0;
    public defpackage.vl3 Q;
    public d60 Q0;
    public defpackage.vl3 R;
    public u50 R0;
    public defpackage.vl3 S;
    public a60 S0;
    public defpackage.vl3 T;
    public y50 T0;
    public defpackage.vl3 U;
    public b60 U0;
    public defpackage.vl3 V;
    public iu1 V0;
    public defpackage.vl3 W;
    public r50 W0;
    public defpackage.vl3 X;
    public m60 X0;
    public vh1 Y;
    public h60 Y0;
    public defpackage.vl3 Z;
    public defpackage.vl3 Z0;
    public final vf0 a;
    public defpackage.vl3 a0;
    public defpackage.vl3 a1;
    public defpackage.vl3 b;
    public defpackage.vl3 b0;
    public defpackage.vl3 b1;
    public vh1 c;
    public vh1 c0;
    public g60 c1;
    public vh1 d;
    public defpackage.vl3 d0;
    public k60 d1;
    public sh0 e;
    public defpackage.vl3 e0;
    public f60 e1;
    public sh0 f;
    public defpackage.vl3 f0;
    public i60 f1;
    public sh0 g;
    public k50 g0;
    public l60 g1;
    public defpackage.vl3 h;
    public n50 h0;
    public j60 h1;
    public vh1 i;
    public m50 i0;
    public defpackage.vl3 i1;
    public sh0 j;
    public l50 j0;
    public defpackage.vl3 k;
    public defpackage.vl3 k0;
    public vh1 l;
    public o50 l0;
    public sh0 m;
    public q50 m0;
    public ol0 n;
    public p50 n0;
    public my1 o;
    public s50 o0;
    public defpackage.vl3 p;
    public t50 p0;
    public defpackage.vl3 q;
    public e60 q0;
    public ny1 r;
    public v50 r0;
    public e63 s;
    public w50 s0;
    public vh1 t;
    public defpackage.vl3 t0;
    public sh0 u;
    public qg2 u0;
    public vh1 v;
    public vh1 v0;
    public vh1 w;
    public av3 w0;
    public defpackage.vl3 x;
    public bv3 x0;
    public vh1 y;
    public fv3 y0;
    public vh1 z;
    public hv3 z0;

    public xi0(vf0 vf0Var, BaseRequest baseRequest, j53 j53Var, Integer num, i2 i2Var, zy zyVar, ec3 ec3Var, n03 n03Var, tn1 tn1Var, m33 m33Var, zb zbVar, eo2 eo2Var, t91 t91Var, r31 r31Var, View view, SwipeableInterstitialRequest swipeableInterstitialRequest, h41 h41Var, mb0 mb0Var, AdSize adSize) {
        this.a = vf0Var;
        a(i2Var, zyVar, n03Var, tn1Var, m33Var, zbVar, r31Var, h41Var);
        a(baseRequest, j53Var, num, ec3Var, eo2Var, t91Var, view, swipeableInterstitialRequest);
        a(adSize);
        a(mb0Var);
        g();
        h();
    }

    public final void a(AdSize adSize) {
        vf0 vf0Var = this.a;
        g24 g24Var = new g24(vf0Var.x, this.j, this.d, vf0Var.z);
        Object obj = do0.c;
        this.Q = new do0(g24Var);
        vh1 vh1Var = iu1.b;
        LinkedHashMap linkedHashMapA = v94.a(2);
        defpackage.vl3 vl3Var = this.P;
        if (vl3Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("WebViewPauseResumeListener", vl3Var);
        defpackage.vl3 vl3Var2 = this.Q;
        if (vl3Var2 == null) {
            vo.a("provider");
            return;
        }
        iu1 iu1VarA = ac4.a(linkedHashMapA, "WebViewVisibilityChangedAfmaEventListener", vl3Var2, linkedHashMapA);
        vf0 vf0Var2 = this.a;
        this.R = new do0(new n24(vf0Var2.x, iu1VarA, vf0Var2.A3));
        LinkedHashMap linkedHashMapA2 = v94.a(2);
        defpackage.vl3 vl3Var3 = this.R;
        if (vl3Var3 == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA2.put("WebViewVisibilityChangedEventEmitter", vl3Var3);
        defpackage.vl3 vl3Var4 = this.k;
        if (vl3Var4 == null) {
            vo.a("provider");
            return;
        }
        iu1 iu1VarA2 = ac4.a(linkedHashMapA2, "MraidViewabilityEventListener", vl3Var4, linkedHashMapA2);
        vf0 vf0Var3 = this.a;
        do0 do0Var = new do0(new a24(vf0Var3.x, iu1VarA2, vf0Var3.A3));
        vf0 vf0Var4 = this.a;
        do0 do0Var2 = new do0(new d24(vf0Var4.f, vf0Var4.x, do0Var, vf0Var4.u2, this.j, vf0Var4.h, vf0Var4.t, this.z, vf0Var4.E, this.c));
        this.S = do0Var2;
        vf0 vf0Var5 = this.a;
        this.T = new do0(new sv0(vf0Var5.x, vf0Var5.u, vf0Var5.z, this.l, vf0Var5.V, this.c, this.O, vf0Var5.E, vf0Var5.G, this.s, vf0Var5.h, vf0Var5.t, do0Var2));
        vf0 vf0Var6 = this.a;
        do0 do0Var3 = new do0(new af2(vf0Var6.O, this.c, vf0Var6.t, vf0Var6.w));
        this.U = do0Var3;
        vf0 vf0Var7 = this.a;
        do0 do0Var4 = new do0(new ke2(vf0Var7.w, vf0Var7.x, this.c, vf0Var7.O, this.l, do0Var3, vf0Var7.t));
        this.V = do0Var4;
        this.W = new do0(new e04(this.i, do0Var4));
        vf0 vf0Var8 = this.a;
        this.X = new do0(new t93(vf0Var8.z, this.c, vf0Var8.U, vf0Var8.I, this.z, vf0Var8.t));
        gr3 gr3Var = new gr3(16);
        gr3Var.a("MraidAdEventListener", this.r);
        gr3Var.a("TrackingPingMonitorAsAdEventListener", this.C);
        gr3Var.a("DelegatingAdEventListener", this.D);
        gr3Var.a("RequestThrottlerV2AdMonitor", this.F);
        gr3Var.a("AdStatsTrackerListener", this.G);
        gr3Var.a("CustomTabsConnectionInitializationTask", this.a.s2);
        gr3Var.a("PlayPrewarmListener", this.I);
        gr3Var.a("AdLifecycleTrackerListener", this.J);
        gr3Var.a("PreloadAdCloseListener", this.K);
        gr3Var.a("PersistentCacheAdMonitor", this.L);
        gr3Var.a("AdQualityDataHandler", this.M);
        gr3Var.a("ConsentFormActionMonitor", this.N);
        gr3Var.a("SwipeableInterstitialAdCoreAsInternalAdEventListener", this.T);
        gr3Var.a("WebViewLifecycleMonitor", this.W);
        gr3Var.a("SafeBrowsingLifecycleMonitor", this.X);
        gr3Var.a("OmidMonitorAsAdEventListener", this.V);
        iu1 iu1Var = new iu1(gr3Var.a);
        ol0 ol0Var = this.n;
        vf0 vf0Var9 = this.a;
        ol0.a(ol0Var, new do0(new w3(vf0Var9.u, iu1Var, this.c, vf0Var9.A3)));
        vh1 vh1VarA = vh1.a(adSize);
        this.Y = vh1VarA;
        this.Z = new do0(new do1(this.b, this.c, this.d, this.h, this.j, this.n, this.D, this.a.f0, this.X, this.y, this.t, vh1VarA, this.T, this.E));
        vf0 vf0Var10 = this.a;
        ol0 ol0Var2 = vf0Var10.u;
        vh1 vh1Var2 = iu1.b;
        this.a0 = new do0(new g73(ol0Var2, vh1Var2, vf0Var10.A3));
        vf0 vf0Var11 = this.a;
        do0 do0Var5 = new do0(new sq3(vf0Var11.u, vh1Var2, vf0Var11.A3));
        this.b0 = do0Var5;
        vh1 vh1Var3 = defpackage.cz3.a;
        this.c0 = vh1Var3;
        this.d0 = new do0(new hp3(this.a.u, this.c, this.n, this.a0, do0Var5, vh1Var3));
        vf0 vf0Var12 = this.a;
        this.e0 = new do0(new uk0(vf0Var12.f, vf0Var12.u, vf0Var12.b3, vf0Var12.t, this.E, this.c, this.h));
        do0 do0Var6 = new do0(new dk(this.n));
        this.f0 = do0Var6;
        this.g0 = new k50(do0Var6);
        this.h0 = new n50();
        this.i0 = new m50(this.a.D4);
        this.j0 = new l50(this.a.d3);
    }

    @Override // defpackage.xc4
    public final ze2 e() {
        throw null;
    }

    @Override // defpackage.xc4
    public final defpackage.r04 f() {
        return (defpackage.r04) this.d0.get();
    }

    public final void g() {
        vf0 vf0Var = this.a;
        this.D0 = new lv3(vf0Var.A4);
        this.E0 = new mv3(vf0Var.z4);
        this.F0 = new cv3(vf0Var.N0);
        this.G0 = new dv3(vf0Var.L0);
        this.H0 = new ev3();
        i1 i1Var = new i1(this.t0);
        Object obj = do0.c;
        this.I0 = new nv3(new do0(i1Var));
        this.J0 = new kv3(this.a.n0);
        vh1 vh1Var = iu1.b;
        gr3 gr3Var = new gr3(13);
        gr3Var.a("/appEvent", this.w0);
        gr3Var.a("/click", this.x0);
        gr3Var.a("/delayPageLoaded", this.y0);
        gr3Var.a("/httpTrack", this.z0);
        gr3Var.a("/open", this.B0);
        gr3Var.a("/result", this.C0);
        gr3Var.a("/video", this.D0);
        gr3Var.a("/videoMeta", this.E0);
        gr3Var.a("/close", this.F0);
        gr3Var.a("/customClose", this.G0);
        gr3Var.a("/delayPageClosed", this.H0);
        gr3Var.a("/backButton", this.I0);
        gr3Var.a("/setPersistentPair", this.J0);
        this.K0 = new gv3(new iu1(gr3Var.a));
        LinkedHashMap linkedHashMapA = v94.a(3);
        gv3 gv3Var = this.K0;
        if (gv3Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("GmsgHandlerInstaller", gv3Var);
        linkedHashMapA.put("SetFollowUrls", defpackage.w34.a);
        linkedHashMapA.put("SetExpanded", n64.a);
        ov3 ov3Var = new ov3(new iu1(linkedHashMapA));
        vf0 vf0Var2 = this.a;
        vh1 vh1Var2 = vf0Var2.f;
        defpackage.vl3 vl3Var = vf0Var2.x;
        defpackage.vl3 vl3Var2 = vf0Var2.w;
        ol0 ol0Var = vf0Var2.u;
        ol0 ol0Var2 = vf0Var2.C;
        defpackage.vl3 vl3Var3 = vf0Var2.t;
        ol0 ol0Var3 = vf0Var2.F;
        defpackage.vl3 vl3Var4 = vf0Var2.z;
        vh1 vh1Var3 = this.z;
        vh1 vh1Var4 = this.d;
        vh1 vh1Var5 = this.c;
        defpackage.vl3 vl3Var5 = vf0Var2.E;
        ol0 ol0Var4 = this.n;
        defpackage.vl3 vl3Var6 = this.V;
        defpackage.vl3 vl3Var7 = vf0Var2.U;
        vh1 vh1Var6 = this.v0;
        defpackage.vl3 vl3Var8 = this.h;
        defpackage.vl3 vl3Var9 = vf0Var2.h0;
        defpackage.vl3 vl3Var10 = this.t0;
        defpackage.vl3 vl3Var11 = vf0Var2.G;
        this.L0 = new ou3(vh1Var2, vl3Var, vl3Var2, ol0Var, ol0Var2, vl3Var3, ol0Var3, vl3Var4, vh1Var3, vh1Var4, vh1Var5, vl3Var5, ol0Var4, vl3Var6, vl3Var7, vh1Var6, vl3Var8, vl3Var9, ov3Var, vl3Var10, vl3Var11);
        this.M0 = new hc2(vh1Var5, vh1Var4, vf0Var2.y1, vf0Var2.s1, vl3Var3);
        do0 do0Var = new do0(new bp2(vh1Var5, vf0Var2.h, vh1Var4, ol0Var, vl3Var11, this.s, vl3Var3, vf0Var2.o1, this.v));
        ol0 ol0Var5 = this.A0;
        vf0 vf0Var3 = this.a;
        ol0.a(ol0Var5, new do0(new bh2(vf0Var3.f, vf0Var3.t, vf0Var3.U, vf0Var3.V, this.n, vf0Var3.E, this.u0, this.L0, this.q, this.z, vf0Var3.r2, vf0Var3.N4, this.c, this.X, this.M0, do0Var, this.H, vf0Var3.F, this.d, vf0Var3.u)));
        this.N0 = new x50(this.A0);
        this.O0 = new z50(this.a.l0);
        this.P0 = new c60(this.a.A4);
        this.Q0 = new d60(this.a.z4);
        this.R0 = new u50(this.a.j0);
        this.S0 = new a60(this.a.h3);
        this.T0 = new y50(this.a.j3);
        this.U0 = new b60(this.a.n0);
        gr3 gr3Var2 = new gr3(20);
        gr3Var2.a("/appEvent", this.g0);
        gr3Var2.a("/canOpenURLs", this.h0);
        gr3Var2.a("/canOpenIntents", this.i0);
        gr3Var2.a("/canOpenApp", this.j0);
        gr3Var2.a("/click", this.l0);
        gr3Var2.a("/contentHeight", this.m0);
        gr3Var2.a("/delayPageLoaded", this.n0);
        gr3Var2.a("/httpTrack", this.o0);
        gr3Var2.a("/getLocationInfo", this.p0);
        gr3Var2.a("/logScionEvent", this.q0);
        gr3Var2.a("/mraid", this.r0);
        gr3Var2.a("/mraidLoaded", this.s0);
        gr3Var2.a("/open", this.N0);
        gr3Var2.a("/result", this.O0);
        gr3Var2.a("/video", this.P0);
        gr3Var2.a("/videoMeta", this.Q0);
        gr3Var2.a("/log", this.R0);
        gr3Var2.a("/setPAIDPersonalizationEnabled", this.S0);
        gr3Var2.a("/resetPAID", this.T0);
        gr3Var2.a("/setPersistentPair", this.U0);
        this.V0 = new iu1(gr3Var2.a);
    }

    public final void h() {
        this.W0 = new r50(this.V0);
        vh1 vh1Var = this.c;
        vf0 vf0Var = this.a;
        this.X0 = new m60(vh1Var, vf0Var.R4);
        this.Y0 = new h60(vh1Var, vf0Var.S4);
        hs0 hs0Var = new hs0(this.E, vf0Var.v0, vh1Var, vf0Var.u);
        Object obj = do0.c;
        this.Z0 = new do0(hs0Var);
        vh1 vh1Var2 = iu1.b;
        LinkedHashMap linkedHashMapA = v94.a(1);
        defpackage.vl3 vl3Var = this.Z0;
        if (vl3Var == null) {
            vo.a("provider");
            return;
        }
        iu1 iu1VarA = ac4.a(linkedHashMapA, "FirebaseAnalyticsAdEventListener", vl3Var, linkedHashMapA);
        vf0 vf0Var2 = this.a;
        this.a1 = new do0(new wd(vf0Var2.x, iu1VarA, vf0Var2.A3));
        this.b1 = new do0(new nd(this.n));
        LinkedHashMap linkedHashMapA2 = v94.a(3);
        defpackage.vl3 vl3Var2 = this.a1;
        if (vl3Var2 == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA2.put("AdVisibilityChangedEventEmitter", vl3Var2);
        defpackage.vl3 vl3Var3 = this.b1;
        if (vl3Var3 == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA2.put("AdViewabilityMonitor", vl3Var3);
        defpackage.vl3 vl3Var4 = this.T;
        if (vl3Var4 == null) {
            vo.a("provider");
            return;
        }
        iu1 iu1VarA2 = ac4.a(linkedHashMapA2, "SwipeableInterstitialAdCore", vl3Var4, linkedHashMapA2);
        vf0 vf0Var3 = this.a;
        do0 do0Var = new do0(new kd(vf0Var3.x, iu1VarA2, vf0Var3.A3));
        vf0 vf0Var4 = this.a;
        this.c1 = new g60(new do0(new pd(vf0Var4.f, vf0Var4.x, do0Var, vf0Var4.u2, this.t, vf0Var4.h, vf0Var4.t, this.z, vf0Var4.E, this.c)));
        this.d1 = new k60(this.S);
        this.e1 = new f60(this.n);
        vf0 vf0Var5 = this.a;
        this.f1 = new i60(vf0Var5.T4);
        this.g1 = new l60(new do0(new t24(vf0Var5.v0, vf0Var5.u, vf0Var5.U, vf0Var5.t, this.c, vf0Var5.I)));
        this.h1 = new j60(this.X);
        gr3 gr3Var = new gr3(9);
        gr3Var.a("GmsgHandlerInstaller", this.W0);
        gr3Var.a("WriteLocalStorageGmsgHandlerModifier", this.X0);
        gr3Var.a("ClearLocalStorageGmsgHandlerModifier", this.Y0);
        gr3Var.a("AdViewabilityMonitorInitializer", this.c1);
        gr3Var.a("WebViewViewabilityMonitorInitializer", this.d1);
        gr3Var.a("AdEventEmitter", this.e1);
        gr3Var.a("MraidRequestHandler", this.f1);
        gr3Var.a("WebviewFirebaseAnalyticsEventHandler", this.g1);
        gr3Var.a("SafeBrowsingClickListener", this.h1);
        this.i1 = new do0(new n40(new iu1(gr3Var.a)));
    }

    public final void a(BaseRequest baseRequest, j53 j53Var, Integer num, ec3 ec3Var, eo2 eo2Var, t91 t91Var, View view, SwipeableInterstitialRequest swipeableInterstitialRequest) {
        vh1 vh1VarA = vh1.a(view);
        this.t = vh1VarA;
        this.u = new sh0(vh1VarA);
        this.v = vh1.a(ec3Var);
        this.w = vh1.a(num);
        defpackage.pk3 pk3Var = defpackage.wi3.a;
        Object obj = do0.c;
        this.x = new do0(pk3Var);
        this.y = vh1.a(eo2Var);
        vh1 vh1VarA2 = vh1.a(j53Var);
        this.z = vh1VarA2;
        this.A = new do0(new ty(vh1VarA2));
        int i = sc3.c;
        List listC = v94.c(1);
        List listC2 = v94.c(0);
        defpackage.vl3 vl3Var = this.A;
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
        this.B = new sc3(listC, listC2);
        vh1 vh1VarA3 = vh1.a(t91Var);
        vf0 vf0Var = this.a;
        this.C = new do0(new mt3(vf0Var.G, vf0Var.o1, vf0Var.V, this.s, this.u, this.v, this.c, this.h, this.w, vf0Var.h, this.x, vf0Var.N4, this.y, this.n, vf0Var.D2, this.B, vf0Var.t, vh1VarA3));
        vf0 vf0Var2 = this.a;
        this.D = new do0(new gm0(vf0Var2.u, vf0Var2.t, this.h, vf0Var2.G));
        vh1 vh1VarA4 = vh1.a(baseRequest);
        this.E = vh1VarA4;
        vf0 vf0Var3 = this.a;
        this.F = new e53(vf0Var3.U3, vh1VarA4, this.z);
        this.G = new do0(new tc(vf0Var3.w3, vh1VarA4));
        vf0 vf0Var4 = this.a;
        defpackage.vl3 vl3VarA = jk3.a(new q61(vf0Var4.f, vf0Var4.t));
        this.H = vl3VarA;
        vf0 vf0Var5 = this.a;
        this.I = new do0(new no2(vf0Var5.f, this.c, vf0Var5.O4, vf0Var5.t, vf0Var5.G, vl3VarA, vf0Var5.F, vf0Var5.u, vf0Var5.E));
        vf0 vf0Var6 = this.a;
        this.J = new do0(new l4(vf0Var6.e0, this.z, vf0Var6.f0));
        vf0 vf0Var7 = this.a;
        this.K = new do0(new sq2(vf0Var7.x1, vf0Var7.u, this.z, vf0Var7.t, vf0Var7.G));
        vh1 vh1Var = defpackage.cz3.a;
        vh1 vh1Var2 = this.v;
        vf0 vf0Var8 = this.a;
        this.L = new do0(new yj2(vh1Var2, vf0Var8.A0, vf0Var8.A1, this.E, this.z, vh1Var, vf0Var8.s, vf0Var8.F));
        vf0 vf0Var9 = this.a;
        this.M = new do0(new q6(vf0Var9.N1, this.v, this.c, this.B, this.z, vf0Var9.t, vf0Var9.E, vf0Var9.T));
        this.N = new do0(new a10(this.c, this.a.D2));
        this.O = vh1.a(swipeableInterstitialRequest);
        sh0 sh0Var = this.j;
        vf0 vf0Var10 = this.a;
        this.P = new do0(new m04(sh0Var, vf0Var10.x, vf0Var10.t));
    }

    @Override // defpackage.xc4
    public final bg4 a() {
        return (zn1) this.Z.get();
    }

    public final void a(mb0 mb0Var) {
        vf0 vf0Var = this.a;
        ew ewVar = new ew(vf0Var.V, this.n, this.s, vf0Var.N4, this.c);
        Object obj = do0.c;
        do0 do0Var = new do0(ewVar);
        this.k0 = do0Var;
        this.l0 = new o50(do0Var);
        vf0 vf0Var2 = this.a;
        this.m0 = new q50(vf0Var2.P4);
        this.n0 = new p50(vf0Var2.B4);
        this.o0 = new s50(vf0Var2.l3);
        this.p0 = new t50(vf0Var2.C4);
        this.q0 = new e60(new do0(new lt1(vf0Var2.v0, this.c)));
        vf0 vf0Var3 = this.a;
        defpackage.vl3 vl3Var = vf0Var3.M4;
        defpackage.vl3 vl3Var2 = vf0Var3.x;
        gz1 gz1Var = new gz1(vl3Var, vl3Var2);
        defpackage.vl3 vl3Var3 = vf0Var3.N;
        ol0 ol0Var = vf0Var3.u;
        defpackage.vl3 vl3Var4 = vf0Var3.I;
        defpackage.vl3 vl3Var5 = vf0Var3.E;
        this.r0 = new v50(new do0(new ey1(gz1Var, this.q, vf0Var3.Q4, new nz1(vl3Var3, vl3Var, vl3Var2, ol0Var, vl3Var4, vl3Var5, vf0Var3.G, this.h), new pz1(this.p), vl3Var5, this.X)));
        vf0 vf0Var4 = this.a;
        this.s0 = new w50(new do0(new ky1(vf0Var4.f, vf0Var4.E, vf0Var4.M4, vf0Var4.z, vf0Var4.x, vf0Var4.N)));
        do0 do0Var2 = new do0(defpackage.iv3.a);
        this.t0 = do0Var2;
        vf0 vf0Var5 = this.a;
        this.u0 = new qg2(vf0Var5.f, vf0Var5.x, vf0Var5.w, vf0Var5.u, vf0Var5.C, vf0Var5.t, vf0Var5.F, vf0Var5.z, this.m, this.z, this.d, this.c, vf0Var5.E, this.n, this.V, vf0Var5.U, do0Var2);
        this.v0 = vh1.a(mb0Var);
        this.w0 = new av3(this.f0);
        this.x0 = new bv3(this.k0);
        vf0 vf0Var6 = this.a;
        this.y0 = new fv3(vf0Var6.B4);
        this.z0 = new hv3(vf0Var6.l3);
        ol0 ol0Var2 = new ol0();
        this.A0 = ol0Var2;
        this.B0 = new iv3(ol0Var2);
        this.C0 = new jv3(vf0Var6.l0);
    }

    public final void a(i2 i2Var, zy zyVar, n03 n03Var, tn1 tn1Var, m33 m33Var, zb zbVar, r31 r31Var, h41 h41Var) {
        a84 a84Var = c74.a;
        Object obj = do0.c;
        this.b = new do0(a84Var);
        this.c = vh1.a(i2Var);
        this.d = vh1.a(zyVar);
        this.e = new sh0(vh1.a(n03Var));
        this.f = new sh0(vh1.a(tn1Var));
        this.g = new sh0(vh1.a(m33Var));
        this.h = new do0(new uy(this.e, this.f, this.g, new sh0(vh1.a(zbVar))));
        vh1 vh1VarA = vh1.a(r31Var);
        this.i = vh1VarA;
        sh0 sh0Var = new sh0(vh1VarA);
        this.j = sh0Var;
        vf0 vf0Var = this.a;
        this.k = new do0(new uz1(vf0Var.M4, sh0Var, vf0Var.x));
        vh1 vh1VarA2 = vh1.a(h41Var);
        this.l = vh1VarA2;
        this.m = new sh0(vh1VarA2);
        ol0 ol0Var = new ol0();
        this.n = ol0Var;
        this.o = new my1(ol0Var);
        vh1 vh1Var = iu1.b;
        LinkedHashMap linkedHashMapA = v94.a(1);
        my1 my1Var = this.o;
        if (my1Var != null) {
            linkedHashMapA.put("AdEventListener", my1Var);
            iu1 iu1Var = new iu1(linkedHashMapA);
            vf0 vf0Var2 = this.a;
            do0 do0Var = new do0(new ay1(vf0Var2.u, iu1Var, vf0Var2.A3));
            this.p = do0Var;
            vf0 vf0Var3 = this.a;
            do0 do0Var2 = new do0(new cz1(vf0Var3.M4, vf0Var3.x, vf0Var3.u, this.k, this.m, vf0Var3.E, do0Var));
            this.q = do0Var2;
            this.r = new ny1(new do0(new hx1(do0Var2)));
            this.s = new e63(this.c, this.d, this.a.u1);
            return;
        }
        vo.a("provider");
    }
}
