package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import com.google.android.libraries.ads.mobile.sdk.internal.webview.PerAdNativeJavscriptEngineJsContext;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonObject;
import defpackage.a84;
import defpackage.ac4;
import defpackage.bg4;
import defpackage.c74;
import defpackage.gr3;
import defpackage.n64;
import defpackage.v94;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lh0 implements defpackage.gj3 {
    public defpackage.vl3 A;
    public defpackage.vl3 A0;
    public j72 B;
    public defpackage.vl3 B0;
    public i72 C;
    public defpackage.vl3 C0;
    public defpackage.vl3 D;
    public defpackage.vl3 D0;
    public d82 E;
    public defpackage.vl3 E0;
    public ol0 F;
    public defpackage.vl3 F0;
    public b82 G;
    public defpackage.vl3 G0;
    public defpackage.vl3 H;
    public defpackage.vl3 H0;
    public qg2 I;
    public defpackage.vl3 I0;
    public vh1 J;
    public defpackage.vl3 J0;
    public av3 K;
    public defpackage.vl3 K0;
    public defpackage.vl3 L;
    public sh0 L0;
    public bv3 M;
    public w12 M0;
    public fv3 N;
    public defpackage.vl3 N0;
    public hv3 O;
    public defpackage.vl3 O0;
    public ol0 P;
    public defpackage.vl3 P0;
    public iv3 Q;
    public defpackage.vl3 Q0;
    public jv3 R;
    public defpackage.vl3 R0;
    public lv3 S;
    public defpackage.vl3 S0;
    public mv3 T;
    public defpackage.vl3 T0;
    public cv3 U;
    public defpackage.vl3 U0;
    public dv3 V;
    public defpackage.vl3 V0;
    public ev3 W;
    public defpackage.vl3 W0;
    public nv3 X;
    public defpackage.vl3 X0;
    public kv3 Y;
    public defpackage.vl3 Y0;
    public gv3 Z;
    public defpackage.vl3 Z0;
    public final i2 a;
    public ou3 a0;
    public defpackage.vl3 a1;
    public final vf0 b;
    public hc2 b0;
    public defpackage.vl3 b1;
    public defpackage.vl3 c;
    public vh1 c0;
    public vh1 d;
    public defpackage.vl3 d0;
    public vh1 e;
    public defpackage.vl3 e0;
    public sh0 f;
    public c82 f0;
    public sh0 g;
    public z72 g0;
    public sh0 h;
    public defpackage.vl3 h0;
    public defpackage.vl3 i;
    public vh1 i0;
    public vh1 j;
    public defpackage.vl3 j0;
    public defpackage.vl3 k;
    public a82 k0;
    public vh1 l;
    public vh1 l0;
    public ol0 m;
    public vh1 m0;
    public my1 n;
    public defpackage.vl3 n0;
    public defpackage.vl3 o;
    public defpackage.vl3 o0;
    public ny1 p;
    public v12 p0;
    public defpackage.vl3 q;
    public sc3 q0;
    public vh1 r;
    public defpackage.vl3 r0;
    public vh1 s;
    public vh1 s0;
    public vh1 t;
    public e53 t0;
    public vh1 u;
    public defpackage.vl3 u0;
    public vh1 v;
    public defpackage.vl3 v0;
    public defpackage.vl3 w;
    public defpackage.vl3 w0;
    public defpackage.vl3 x;
    public defpackage.vl3 x0;
    public defpackage.vl3 y;
    public defpackage.vl3 y0;
    public e63 z;
    public defpackage.vl3 z0;

    public lh0(vf0 vf0Var, BaseRequest baseRequest, j53 j53Var, Integer num, i2 i2Var, zy zyVar, ec3 ec3Var, n03 n03Var, tn1 tn1Var, m33 m33Var, zb zbVar, eo2 eo2Var, t91 t91Var, defpackage.g44 g44Var, s02 s02Var, PerAdNativeJavscriptEngineJsContext perAdNativeJavscriptEngineJsContext, mb0 mb0Var, JsonObject jsonObject, NativeRequest nativeRequest) {
        this.b = vf0Var;
        this.a = i2Var;
        a(i2Var, zyVar, n03Var, tn1Var, m33Var, zbVar, s02Var, jsonObject);
        a(j53Var, g44Var, mb0Var, nativeRequest);
        a(ec3Var);
        a(baseRequest, num, eo2Var, t91Var);
        a(perAdNativeJavscriptEngineJsContext);
        g();
    }

    public final void a(PerAdNativeJavscriptEngineJsContext perAdNativeJavscriptEngineJsContext) {
        a10 a10Var = new a10(this.d, this.b.D2);
        Object obj = do0.c;
        this.A0 = new do0(a10Var);
        this.B0 = new do0(new y52(this.u));
        this.C0 = new do0(new q72(this.D));
        vh1 vh1Var = iu1.b;
        gr3 gr3Var = new gr3(17);
        gr3Var.a("MraidAdEventListener", this.p);
        gr3Var.a("hideValidatorOverlayGmsgHandlerAsAdEventListener", this.k0);
        gr3Var.a("TrackingPingMonitorAsAdEventListener", this.r0);
        gr3Var.a("DelegatingAdEventListener", this.y);
        gr3Var.a("RequestThrottlerV2AdMonitor", this.t0);
        gr3Var.a("AdStatsTrackerListener", this.u0);
        gr3Var.a("CustomTabsConnectionInitializationTask", this.b.s2);
        gr3Var.a("PlayPrewarmListener", this.v0);
        gr3Var.a("AdLifecycleTrackerListener", this.w0);
        gr3Var.a("PreloadAdCloseListener", this.x0);
        gr3Var.a("PersistentCacheAdMonitor", this.y0);
        gr3Var.a("AdQualityDataHandler", this.z0);
        gr3Var.a("ConsentFormActionMonitor", this.A0);
        gr3Var.a("NativeJavascriptEngineLifeCycleMonitor", this.B0);
        gr3Var.a("NativeOnePointFiveOverlayMonitor", this.C0);
        gr3Var.a("SafeBrowsingLifecycleMonitor", this.w);
        gr3Var.a("OmidMonitorAsAdEventListener", this.x);
        iu1 iu1Var = new iu1(gr3Var.a);
        ol0 ol0Var = this.m;
        vf0 vf0Var = this.b;
        ol0.a(ol0Var, new do0(new w3(vf0Var.u, iu1Var, this.d, vf0Var.A3)));
        do0 do0Var = new do0(new il1(this.s));
        this.D0 = do0Var;
        vf0 vf0Var2 = this.b;
        this.E0 = new do0(new u32(vf0Var2.x, vf0Var2.u, this.s, vf0Var2.t, do0Var, vf0Var2.Z1, this.s0, this.r));
        vh1 vh1Var2 = this.s0;
        vf0 vf0Var3 = this.b;
        this.F0 = new do0(new hs0(vh1Var2, vf0Var3.v0, this.d, vf0Var3.u));
        this.G0 = new do0(new y32(this.j0));
        LinkedHashMap linkedHashMapA = v94.a(2);
        defpackage.vl3 vl3Var = this.F0;
        if (vl3Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("FirebaseAnalyticsAdEventListener", vl3Var);
        defpackage.vl3 vl3Var2 = this.G0;
        if (vl3Var2 == null) {
            vo.a("provider");
            return;
        }
        iu1 iu1VarA = ac4.a(linkedHashMapA, "NativeAdViewVisibilityChangedEventListener", vl3Var2, linkedHashMapA);
        vf0 vf0Var4 = this.b;
        this.H0 = new do0(new wd(vf0Var4.x, iu1VarA, vf0Var4.A3));
        this.I0 = new do0(new m62(this.b.t, this.j0, this.v));
        LinkedHashMap linkedHashMapA2 = v94.a(1);
        defpackage.vl3 vl3Var3 = this.I0;
        if (vl3Var3 == null) {
            vo.a("provider");
            return;
        }
        iu1 iu1VarA2 = ac4.a(linkedHashMapA2, "NativeMediaViewFullyVisibleEventListener", vl3Var3, linkedHashMapA2);
        vf0 vf0Var5 = this.b;
        this.J0 = new do0(new yu1(vf0Var5.x, iu1VarA2, vf0Var5.A3));
        LinkedHashMap linkedHashMapA3 = v94.a(2);
        defpackage.vl3 vl3Var4 = this.H0;
        if (vl3Var4 == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA3.put("AdVisibilityChangedEventEmitter", vl3Var4);
        defpackage.vl3 vl3Var5 = this.J0;
        if (vl3Var5 == null) {
            vo.a("provider");
            return;
        }
        iu1 iu1VarA3 = ac4.a(linkedHashMapA3, "MediaViewFullyVisibleEventEmitter", vl3Var5, linkedHashMapA3);
        vf0 vf0Var6 = this.b;
        do0 do0Var2 = new do0(new kd(vf0Var6.x, iu1VarA3, vf0Var6.A3));
        vf0 vf0Var7 = this.b;
        this.K0 = new do0(new c42(new do0(new a42(vf0Var7.f, vf0Var7.x, do0Var2, vf0Var7.u2, vf0Var7.h, vf0Var7.t, vf0Var7.E, this.d)), this.G0, this.I0));
        this.L0 = new sh0(vh1.a(perAdNativeJavscriptEngineJsContext));
        vf0 vf0Var8 = this.b;
        w12 w12Var = new w12(this.b.t, new do0(new uk0(vf0Var8.f, vf0Var8.u, vf0Var8.b3, vf0Var8.t, this.s0, this.d, this.i)));
        this.M0 = w12Var;
        vf0 vf0Var9 = this.b;
        this.N0 = new do0(new rm1(vf0Var9.x, this.c, this.d, this.e, this.i, this.j, this.m, this.y, this.s, this.j0, this.E0, this.K0, this.D0, this.L0, vf0Var9.f0, this.w, vf0Var9.F, this.i0, vf0Var9.t, this.s0, w12Var));
        vf0 vf0Var10 = this.b;
        ol0 ol0Var2 = vf0Var10.u;
        vh1 vh1Var3 = iu1.b;
        this.O0 = new do0(new g73(ol0Var2, vh1Var3, vf0Var10.A3));
        vf0 vf0Var11 = this.b;
        this.P0 = new do0(new sq3(vf0Var11.u, vh1Var3, vf0Var11.A3));
    }

    @Override // defpackage.gj3
    public final defpackage.yq3 d() {
        ImmutableMap.Builder builderB = ImmutableMap.b(12);
        i2 i2Var = this.a;
        ah2 ah2Var = (ah2) this.P.get();
        i2Var.getClass();
        ah2Var.getClass();
        builderB.g("/open", new kp2(i2Var, ah2Var));
        i2 i2Var2 = this.a;
        dw dwVar = (dw) this.L.get();
        i2Var2.getClass();
        dwVar.getClass();
        builderB.g("/click", new kp2(i2Var2, dwVar));
        i2 i2Var3 = this.a;
        gc0 gc0Var = (gc0) this.R0.get();
        i2Var3.getClass();
        gc0Var.getClass();
        builderB.g("/nativeAdCustomClick", new kp2(i2Var3, gc0Var));
        i2 i2Var4 = this.a;
        a52 a52Var = (a52) this.S0.get();
        i2Var4.getClass();
        a52Var.getClass();
        builderB.g("/clickRecorded", new kp2(i2Var4, a52Var));
        i2 i2Var5 = this.a;
        j52 j52Var = (j52) this.T0.get();
        i2Var5.getClass();
        j52Var.getClass();
        builderB.g("/nativeImpression", new kp2(i2Var5, j52Var));
        i2 i2Var6 = this.a;
        l52 l52Var = (l52) this.U0.get();
        i2Var6.getClass();
        l52Var.getClass();
        builderB.g("/nativeImpressionFlowControl", new kp2(i2Var6, l52Var));
        i2 i2Var7 = this.a;
        us1 us1Var = (us1) this.V0.get();
        i2Var7.getClass();
        us1Var.getClass();
        builderB.g("/loadHtml", new kp2(i2Var7, us1Var));
        i2 i2Var8 = this.a;
        ge3 ge3Var = (ge3) this.X0.get();
        i2Var8.getClass();
        ge3Var.getClass();
        builderB.g("/showOverlay", new kp2(i2Var8, ge3Var));
        i2 i2Var9 = this.a;
        e61 e61Var = (e61) this.Y0.get();
        i2Var9.getClass();
        e61Var.getClass();
        builderB.g("/hideOverlay", new kp2(i2Var9, e61Var));
        i2 i2Var10 = this.a;
        kt1 kt1Var = (kt1) this.Z0.get();
        i2Var10.getClass();
        kt1Var.getClass();
        builderB.g("/logScionEvent", new kp2(i2Var10, kt1Var));
        i2 i2Var11 = this.a;
        at1 at1Var = (at1) this.a1.get();
        i2Var11.getClass();
        at1Var.getClass();
        builderB.g("/loadNativeAdPolicyViolations", new kp2(i2Var11, at1Var));
        i2 i2Var12 = this.a;
        je3 je3Var = (je3) this.b1.get();
        i2Var12.getClass();
        je3Var.getClass();
        builderB.g("/showValidatorOverlay", new kp2(i2Var12, je3Var));
        ImmutableMap immutableMapA = builderB.a();
        immutableMapA.getClass();
        ImmutableMap immutableMapO = ImmutableMap.o("GmsgHandlerInstaller", new jp2(immutableMapA));
        immutableMapO.getClass();
        return new defpackage.yq3(immutableMapO);
    }

    @Override // defpackage.xc4
    public final defpackage.r04 f() {
        return (defpackage.r04) this.Q0.get();
    }

    public final void g() {
        hp3 hp3Var = new hp3(this.b.u, this.d, this.m, this.O0, this.P0, defpackage.cz3.a);
        Object obj = do0.c;
        this.Q0 = new do0(hp3Var);
        vf0 vf0Var = this.b;
        new do0(new af2(vf0Var.O, this.d, vf0Var.t, vf0Var.w));
        this.R0 = new do0(new hc0(this.m));
        this.S0 = new do0(new b52(this.m));
        this.T0 = new do0(new k52(this.m));
        this.U0 = new do0(new m52(this.m, this.z));
        this.V0 = new do0(new vs1(this.j0, this.u));
        vf0 vf0Var2 = this.b;
        do0 do0Var = new do0(new k92(vf0Var2.f, vf0Var2.z, this.c, vf0Var2.T0, this.j, vf0Var2.h));
        this.W0 = do0Var;
        this.X0 = new do0(new he3(this.b.w, this.j0, do0Var));
        this.Y0 = new do0(new f61(this.b.x, this.j0, this.W0));
        this.Z0 = new do0(new lt1(this.b.v0, this.d));
        vf0 vf0Var3 = this.b;
        this.a1 = new do0(new bt1(vf0Var3.t, this.j0, this.u, vf0Var3.b1, vf0Var3.x, this.q));
        this.b1 = new do0(new ke3(this.b.w, this.j0));
    }

    public final void a(j53 j53Var, defpackage.g44 g44Var, mb0 mb0Var, NativeRequest nativeRequest) {
        this.t = vh1.a(nativeRequest);
        this.u = vh1.a(g44Var);
        vh1 vh1VarA = vh1.a(j53Var);
        this.v = vh1VarA;
        vf0 vf0Var = this.b;
        t93 t93Var = new t93(vf0Var.z, this.d, vf0Var.U, vf0Var.I, vh1VarA, vf0Var.t);
        Object obj = do0.c;
        do0 do0Var = new do0(t93Var);
        this.w = do0Var;
        vf0 vf0Var2 = this.b;
        this.x = new do0(new wf2(vf0Var2.w, vf0Var2.u, this.r, this.d, vf0Var2.O, this.s, vf0Var2.t, do0Var));
        vf0 vf0Var3 = this.b;
        this.y = new do0(new gm0(vf0Var3.u, vf0Var3.t, this.i, vf0Var3.G));
        this.z = new e63(this.d, this.e, this.b.u1);
        do0 do0Var2 = new do0(new sb3(this.u));
        this.A = do0Var2;
        this.B = new j72(this.d, do0Var2);
        vh1 vh1Var = iu1.b;
        LinkedHashMap linkedHashMapA = v94.a(1);
        j72 j72Var = this.B;
        if (j72Var != null) {
            linkedHashMapA.put("/sendMessageToSdk", j72Var);
            this.C = new i72(new iu1(linkedHashMapA));
            LinkedHashMap linkedHashMapA2 = v94.a(1);
            i72 i72Var = this.C;
            if (i72Var != null) {
                linkedHashMapA2.put("GmsgHandlerInstaller", i72Var);
                k72 k72Var = new k72(new iu1(linkedHashMapA2));
                vf0 vf0Var4 = this.b;
                this.D = new do0(new o72(vf0Var4.G, vf0Var4.h0, k72Var));
                vh1 vh1Var2 = this.d;
                this.E = new d82(vh1Var2, this.A);
                ol0 ol0Var = new ol0();
                this.F = ol0Var;
                this.G = new b82(vh1Var2, ol0Var);
                do0 do0Var3 = new do0(defpackage.iv3.a);
                this.H = do0Var3;
                vf0 vf0Var5 = this.b;
                this.I = new qg2(vf0Var5.f, vf0Var5.x, vf0Var5.w, vf0Var5.u, vf0Var5.C, vf0Var5.t, vf0Var5.F, vf0Var5.z, this.l, this.v, this.e, this.d, vf0Var5.E, this.m, this.x, vf0Var5.U, do0Var3);
                this.J = vh1.a(mb0Var);
                this.K = new av3(new do0(new dk(this.m)));
                vf0 vf0Var6 = this.b;
                do0 do0Var4 = new do0(new ew(vf0Var6.V, this.m, this.z, vf0Var6.N4, this.d));
                this.L = do0Var4;
                this.M = new bv3(do0Var4);
                this.N = new fv3(this.b.B4);
                return;
            }
            vo.a("provider");
            return;
        }
        vo.a("provider");
    }

    public final void a(ec3 ec3Var) {
        vf0 vf0Var = this.b;
        this.O = new hv3(vf0Var.l3);
        ol0 ol0Var = new ol0();
        this.P = ol0Var;
        this.Q = new iv3(ol0Var);
        this.R = new jv3(vf0Var.l0);
        this.S = new lv3(vf0Var.A4);
        this.T = new mv3(vf0Var.z4);
        this.U = new cv3(vf0Var.N0);
        this.V = new dv3(vf0Var.L0);
        this.W = new ev3();
        i1 i1Var = new i1(this.H);
        Object obj = do0.c;
        this.X = new nv3(new do0(i1Var));
        this.Y = new kv3(this.b.n0);
        vh1 vh1Var = iu1.b;
        gr3 gr3Var = new gr3(13);
        gr3Var.a("/appEvent", this.K);
        gr3Var.a("/click", this.M);
        gr3Var.a("/delayPageLoaded", this.N);
        gr3Var.a("/httpTrack", this.O);
        gr3Var.a("/open", this.Q);
        gr3Var.a("/result", this.R);
        gr3Var.a("/video", this.S);
        gr3Var.a("/videoMeta", this.T);
        gr3Var.a("/close", this.U);
        gr3Var.a("/customClose", this.V);
        gr3Var.a("/delayPageClosed", this.W);
        gr3Var.a("/backButton", this.X);
        gr3Var.a("/setPersistentPair", this.Y);
        this.Z = new gv3(new iu1(gr3Var.a));
        LinkedHashMap linkedHashMapA = v94.a(3);
        gv3 gv3Var = this.Z;
        if (gv3Var != null) {
            linkedHashMapA.put("GmsgHandlerInstaller", gv3Var);
            linkedHashMapA.put("SetFollowUrls", defpackage.w34.a);
            linkedHashMapA.put("SetExpanded", n64.a);
            ov3 ov3Var = new ov3(new iu1(linkedHashMapA));
            vf0 vf0Var2 = this.b;
            vh1 vh1Var2 = vf0Var2.f;
            defpackage.vl3 vl3Var = vf0Var2.x;
            defpackage.vl3 vl3Var2 = vf0Var2.w;
            ol0 ol0Var2 = vf0Var2.u;
            ol0 ol0Var3 = vf0Var2.C;
            defpackage.vl3 vl3Var3 = vf0Var2.t;
            ol0 ol0Var4 = vf0Var2.F;
            defpackage.vl3 vl3Var4 = vf0Var2.z;
            vh1 vh1Var3 = this.v;
            vh1 vh1Var4 = this.e;
            vh1 vh1Var5 = this.d;
            this.a0 = new ou3(vh1Var2, vl3Var, vl3Var2, ol0Var2, ol0Var3, vl3Var3, ol0Var4, vl3Var4, vh1Var3, vh1Var4, vh1Var5, vf0Var2.E, this.m, this.x, vf0Var2.U, this.J, this.i, vf0Var2.h0, ov3Var, this.H, vf0Var2.G);
            this.b0 = new hc2(vh1Var5, vh1Var4, vf0Var2.y1, vf0Var2.s1, vl3Var3);
            vh1 vh1VarA = vh1.a(ec3Var);
            this.c0 = vh1VarA;
            vh1 vh1Var6 = this.d;
            vf0 vf0Var3 = this.b;
            this.d0 = new do0(new bp2(vh1Var6, vf0Var3.h, this.e, vf0Var3.u, vf0Var3.G, this.z, vf0Var3.t, vf0Var3.o1, vh1VarA));
            vf0 vf0Var4 = this.b;
            defpackage.vl3 vl3VarA = jk3.a(new q61(vf0Var4.f, vf0Var4.t));
            this.e0 = vl3VarA;
            ol0 ol0Var5 = this.P;
            vf0 vf0Var5 = this.b;
            ol0.a(ol0Var5, new do0(new bh2(vf0Var5.f, vf0Var5.t, vf0Var5.U, vf0Var5.V, this.m, vf0Var5.E, this.I, this.a0, this.o, this.v, vf0Var5.r2, vf0Var5.N4, this.d, this.w, this.b0, this.d0, vl3VarA, vf0Var5.F, this.e, vf0Var5.u)));
            this.f0 = new c82(this.P);
            LinkedHashMap linkedHashMapA2 = v94.a(3);
            d82 d82Var = this.E;
            if (d82Var != null) {
                linkedHashMapA2.put("/sendMessageToSdk", d82Var);
                b82 b82Var = this.G;
                if (b82Var != null) {
                    linkedHashMapA2.put("/hideValidatorOverlay", b82Var);
                    c82 c82Var = this.f0;
                    if (c82Var != null) {
                        linkedHashMapA2.put("/open", c82Var);
                        this.g0 = new z72(new iu1(linkedHashMapA2));
                        return;
                    } else {
                        vo.a("provider");
                        return;
                    }
                }
                vo.a("provider");
                return;
            }
            vo.a("provider");
            return;
        }
        vo.a("provider");
    }

    public final void a(BaseRequest baseRequest, Integer num, eo2 eo2Var, t91 t91Var) {
        vh1 vh1Var = iu1.b;
        LinkedHashMap linkedHashMapA = v94.a(1);
        z72 z72Var = this.g0;
        if (z72Var != null) {
            linkedHashMapA.put("GmsgHandlerInstaller", z72Var);
            e82 e82Var = new e82(new iu1(linkedHashMapA));
            vf0 vf0Var = this.b;
            u72 u72Var = new u72(vf0Var.G, vf0Var.h0, e82Var);
            Object obj = do0.c;
            this.h0 = new do0(u72Var);
            vh1 vh1VarA = vh1.a(eo2Var);
            this.i0 = vh1VarA;
            vh1 vh1Var2 = this.r;
            vf0 vf0Var2 = this.b;
            do0 do0Var = new do0(new cv0(vh1Var2, vf0Var2.x, vf0Var2.u, vf0Var2.V, this.s, vf0Var2.b1, this.t, vf0Var2.G, this.i, vf0Var2.h, this.u, this.x, this.y, this.z, this.m, this.D, this.h0, this.v, this.d, vf0Var2.d, vf0Var2.t, this.w, vf0Var2.F, vh1VarA));
            this.j0 = do0Var;
            ol0.a(this.F, new do0(new i61(this.b.x, this.q, do0Var)));
            this.k0 = new a82(this.F);
            vh1 vh1Var3 = defpackage.cz3.a;
            this.l0 = vh1Var3;
            this.m0 = vh1.a(num);
            this.n0 = new do0(defpackage.wi3.a);
            this.o0 = new do0(new ty(this.v));
            this.p0 = new v12(new sh0(this.t));
            int i = sc3.c;
            List listC = v94.c(1);
            List listC2 = v94.c(1);
            defpackage.vl3 vl3Var = this.o0;
            boolean z = rc3.c;
            if (!z && vl3Var == null) {
                mn.a("Codegen error? Null provider");
                return;
            }
            listC.add(vl3Var);
            v12 v12Var = this.p0;
            if (!z && v12Var == null) {
                mn.a("Codegen error? Null provider");
                return;
            }
            listC2.add(v12Var);
            if (!z && v94.b(listC)) {
                mn.a("Codegen error?  Duplicates in the provider list");
                return;
            }
            if (!z && v94.b(listC2)) {
                mn.a("Codegen error?  Duplicates in the provider list");
                return;
            }
            this.q0 = new sc3(listC, listC2);
            vh1 vh1VarA2 = vh1.a(t91Var);
            vf0 vf0Var3 = this.b;
            this.r0 = new do0(new mt3(vf0Var3.G, vf0Var3.o1, vf0Var3.V, this.z, this.l0, this.c0, this.d, this.i, this.m0, vf0Var3.h, this.n0, vf0Var3.N4, this.i0, this.m, vf0Var3.D2, this.q0, vf0Var3.t, vh1VarA2));
            vh1 vh1VarA3 = vh1.a(baseRequest);
            this.s0 = vh1VarA3;
            vf0 vf0Var4 = this.b;
            this.t0 = new e53(vf0Var4.U3, vh1VarA3, this.v);
            this.u0 = new do0(new tc(vf0Var4.w3, vh1VarA3));
            vf0 vf0Var5 = this.b;
            this.v0 = new do0(new no2(vf0Var5.f, this.d, vf0Var5.O4, vf0Var5.t, vf0Var5.G, this.e0, vf0Var5.F, vf0Var5.u, vf0Var5.E));
            vf0 vf0Var6 = this.b;
            this.w0 = new do0(new l4(vf0Var6.e0, this.v, vf0Var6.f0));
            vf0 vf0Var7 = this.b;
            this.x0 = new do0(new sq2(vf0Var7.x1, vf0Var7.u, this.v, vf0Var7.t, vf0Var7.G));
            vh1 vh1Var4 = this.c0;
            vf0 vf0Var8 = this.b;
            this.y0 = new do0(new yj2(vh1Var4, vf0Var8.A0, vf0Var8.A1, this.s0, this.v, vh1Var3, vf0Var8.s, vf0Var8.F));
            vf0 vf0Var9 = this.b;
            this.z0 = new do0(new q6(vf0Var9.N1, this.c0, this.d, this.q0, this.v, vf0Var9.t, vf0Var9.E, vf0Var9.T));
            return;
        }
        vo.a("provider");
    }

    @Override // defpackage.xc4
    public final bg4 a() {
        return (InternalNativeAd) this.N0.get();
    }

    public final void a(i2 i2Var, zy zyVar, n03 n03Var, tn1 tn1Var, m33 m33Var, zb zbVar, s02 s02Var, JsonObject jsonObject) {
        a84 a84Var = c74.a;
        Object obj = do0.c;
        this.c = new do0(a84Var);
        this.d = vh1.a(i2Var);
        this.e = vh1.a(zyVar);
        this.f = new sh0(vh1.a(n03Var));
        this.g = new sh0(vh1.a(tn1Var));
        this.h = new sh0(vh1.a(m33Var));
        this.i = new do0(new uy(this.f, this.g, this.h, new sh0(vh1.a(zbVar))));
        vh1 vh1Var = defpackage.cz3.a;
        this.j = vh1Var;
        vf0 vf0Var = this.b;
        this.k = new do0(new uz1(vf0Var.M4, vh1Var, vf0Var.x));
        this.l = vh1Var;
        ol0 ol0Var = new ol0();
        this.m = ol0Var;
        this.n = new my1(ol0Var);
        vh1 vh1Var2 = iu1.b;
        LinkedHashMap linkedHashMapA = v94.a(1);
        my1 my1Var = this.n;
        if (my1Var != null) {
            linkedHashMapA.put("AdEventListener", my1Var);
            iu1 iu1Var = new iu1(linkedHashMapA);
            vf0 vf0Var2 = this.b;
            do0 do0Var = new do0(new ay1(vf0Var2.u, iu1Var, vf0Var2.A3));
            vf0 vf0Var3 = this.b;
            do0 do0Var2 = new do0(new cz1(vf0Var3.M4, vf0Var3.x, vf0Var3.u, this.k, this.l, vf0Var3.E, do0Var));
            this.o = do0Var2;
            this.p = new ny1(new do0(new hx1(do0Var2)));
            this.q = new do0(defpackage.dp3.a);
            this.r = vh1.a(jsonObject);
            this.s = vh1.a(s02Var);
            return;
        }
        vo.a("provider");
    }
}
