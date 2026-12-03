package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import defpackage.a84;
import defpackage.ac4;
import defpackage.bg4;
import defpackage.c34;
import defpackage.c74;
import defpackage.gr3;
import defpackage.ke4;
import defpackage.v94;
import defpackage.xc4;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jj0 implements xc4 {
    public defpackage.vl3 A;
    public defpackage.vl3 B;
    public defpackage.vl3 C;
    public defpackage.vl3 D;
    public defpackage.vl3 E;
    public vh1 F;
    public vh1 G;
    public defpackage.vl3 H;
    public defpackage.vl3 I;
    public defpackage.vl3 J;
    public defpackage.vl3 K;
    public defpackage.vl3 L;
    public iu1 M;
    public defpackage.vl3 N;
    public defpackage.vl3 O;
    public defpackage.vl3 P;
    public defpackage.vl3 Q;
    public vh1 R;
    public defpackage.vl3 S;
    public defpackage.vl3 T;
    public defpackage.vl3 U;
    public aq3 V;
    public defpackage.vl3 W;
    public defpackage.vl3 X;
    public final vf0 a;
    public defpackage.vl3 b;
    public vh1 c;
    public vh1 d;
    public sh0 e;
    public sh0 f;
    public sh0 g;
    public defpackage.vl3 h;
    public vh1 i;
    public e63 j;
    public vh1 k;
    public vh1 l;
    public vh1 m;
    public defpackage.vl3 n;
    public vh1 o;
    public ol0 p;
    public vh1 q;
    public defpackage.vl3 r;
    public v12 s;
    public sc3 t;
    public defpackage.vl3 u;
    public defpackage.vl3 v;
    public vh1 w;
    public e53 x;
    public defpackage.vl3 y;
    public defpackage.vl3 z;

    public jj0(vf0 vf0Var, BaseRequest baseRequest, j53 j53Var, Integer num, i2 i2Var, zy zyVar, ec3 ec3Var, n03 n03Var, tn1 tn1Var, m33 m33Var, zb zbVar, eo2 eo2Var, t91 t91Var, c34 c34Var, s02 s02Var) {
        this.a = vf0Var;
        a(j53Var, num, i2Var, zyVar, ec3Var, n03Var, tn1Var, m33Var, zbVar, eo2Var);
        a(baseRequest, t91Var, c34Var, s02Var);
        g();
    }

    public final void a(BaseRequest baseRequest, t91 t91Var, c34 c34Var, s02 s02Var) {
        vh1 vh1VarA = vh1.a(t91Var);
        vf0 vf0Var = this.a;
        mt3 mt3Var = new mt3(vf0Var.G, vf0Var.o1, vf0Var.V, this.j, this.k, this.l, this.c, this.h, this.m, vf0Var.h, this.n, vf0Var.N4, this.o, this.p, vf0Var.D2, this.t, vf0Var.t, vh1VarA);
        Object obj = do0.c;
        this.u = new do0(mt3Var);
        vf0 vf0Var2 = this.a;
        this.v = new do0(new gm0(vf0Var2.u, vf0Var2.t, this.h, vf0Var2.G));
        vh1 vh1VarA2 = vh1.a(baseRequest);
        this.w = vh1VarA2;
        vf0 vf0Var3 = this.a;
        this.x = new e53(vf0Var3.U3, vh1VarA2, this.q);
        this.y = new do0(new tc(vf0Var3.w3, vh1VarA2));
        vf0 vf0Var4 = this.a;
        defpackage.vl3 vl3VarA = jk3.a(new q61(vf0Var4.f, vf0Var4.t));
        vf0 vf0Var5 = this.a;
        this.z = new do0(new no2(vf0Var5.f, this.c, vf0Var5.O4, vf0Var5.t, vf0Var5.G, vl3VarA, vf0Var5.F, vf0Var5.u, vf0Var5.E));
        vf0 vf0Var6 = this.a;
        this.A = new do0(new l4(vf0Var6.e0, this.q, vf0Var6.f0));
        vf0 vf0Var7 = this.a;
        this.B = new do0(new sq2(vf0Var7.x1, vf0Var7.u, this.q, vf0Var7.t, vf0Var7.G));
        vh1 vh1Var = defpackage.cz3.a;
        vh1 vh1Var2 = this.l;
        vf0 vf0Var8 = this.a;
        this.C = new do0(new yj2(vh1Var2, vf0Var8.A0, vf0Var8.A1, this.w, this.q, vh1Var, vf0Var8.s, vf0Var8.F));
        vf0 vf0Var9 = this.a;
        this.D = new do0(new q6(vf0Var9.N1, this.l, this.c, this.t, this.q, vf0Var9.t, vf0Var9.E, vf0Var9.T));
        this.E = new do0(new a10(this.c, this.a.D2));
        vh1 vh1Var3 = iu1.b;
        gr3 gr3Var = new gr3(11);
        gr3Var.a("TrackingPingMonitorAsAdEventListener", this.u);
        gr3Var.a("DelegatingAdEventListener", this.v);
        gr3Var.a("RequestThrottlerV2AdMonitor", this.x);
        gr3Var.a("AdStatsTrackerListener", this.y);
        gr3Var.a("CustomTabsConnectionInitializationTask", this.a.s2);
        gr3Var.a("PlayPrewarmListener", this.z);
        gr3Var.a("AdLifecycleTrackerListener", this.A);
        gr3Var.a("PreloadAdCloseListener", this.B);
        gr3Var.a("PersistentCacheAdMonitor", this.C);
        gr3Var.a("AdQualityDataHandler", this.D);
        gr3Var.a("ConsentFormActionMonitor", this.E);
        iu1 iu1Var = new iu1(gr3Var.a);
        ol0 ol0Var = this.p;
        vf0 vf0Var10 = this.a;
        ol0.a(ol0Var, new do0(new w3(vf0Var10.u, iu1Var, this.c, vf0Var10.A3)));
        this.F = vh1.a(s02Var);
        vh1 vh1VarA3 = vh1.a(c34Var);
        this.G = vh1VarA3;
        vf0 vf0Var11 = this.a;
        this.H = new do0(new wp3(vf0Var11.u, vf0Var11.x, vh1VarA3, this.p, this.c, vf0Var11.b1));
        do0 do0Var = new do0(new il1(this.F));
        this.I = do0Var;
        vf0 vf0Var12 = this.a;
        this.J = new do0(new u32(vf0Var12.x, vf0Var12.u, this.F, vf0Var12.t, do0Var, vf0Var12.Z1, this.w, ke4.a));
        vh1 vh1Var4 = this.w;
        vf0 vf0Var13 = this.a;
        this.K = new do0(new hs0(vh1Var4, vf0Var13.v0, this.c, vf0Var13.u));
        this.L = new do0(new y32(this.H));
        LinkedHashMap linkedHashMapA = v94.a(2);
        defpackage.vl3 vl3Var = this.K;
        if (vl3Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA.put("FirebaseAnalyticsAdEventListener", vl3Var);
        defpackage.vl3 vl3Var2 = this.L;
        if (vl3Var2 == null) {
            vo.a("provider");
            return;
        }
        iu1 iu1VarA = ac4.a(linkedHashMapA, "NativeAdViewVisibilityChangedEventListener", vl3Var2, linkedHashMapA);
        this.M = iu1VarA;
        vf0 vf0Var14 = this.a;
        this.N = new do0(new wd(vf0Var14.x, iu1VarA, vf0Var14.A3));
    }

    @Override // defpackage.xc4
    public final defpackage.r04 f() {
        return (defpackage.r04) this.X.get();
    }

    public final void g() {
        m62 m62Var = new m62(this.a.t, this.H, this.q);
        Object obj = do0.c;
        this.O = new do0(m62Var);
        vh1 vh1Var = iu1.b;
        LinkedHashMap linkedHashMapA = v94.a(1);
        defpackage.vl3 vl3Var = this.O;
        if (vl3Var == null) {
            vo.a("provider");
            return;
        }
        iu1 iu1VarA = ac4.a(linkedHashMapA, "NativeMediaViewFullyVisibleEventListener", vl3Var, linkedHashMapA);
        vf0 vf0Var = this.a;
        this.P = new do0(new yu1(vf0Var.x, iu1VarA, vf0Var.A3));
        LinkedHashMap linkedHashMapA2 = v94.a(2);
        defpackage.vl3 vl3Var2 = this.N;
        if (vl3Var2 == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA2.put("AdVisibilityChangedEventEmitter", vl3Var2);
        defpackage.vl3 vl3Var3 = this.P;
        if (vl3Var3 == null) {
            vo.a("provider");
            return;
        }
        iu1 iu1VarA2 = ac4.a(linkedHashMapA2, "MediaViewFullyVisibleEventEmitter", vl3Var3, linkedHashMapA2);
        vf0 vf0Var2 = this.a;
        do0 do0Var = new do0(new kd(vf0Var2.x, iu1VarA2, vf0Var2.A3));
        vf0 vf0Var3 = this.a;
        this.Q = new do0(new c42(new do0(new a42(vf0Var3.f, vf0Var3.x, do0Var, vf0Var3.u2, vf0Var3.h, vf0Var3.t, vf0Var3.E, this.c)), this.L, this.O));
        this.R = defpackage.cz3.a;
        vf0 vf0Var4 = this.a;
        this.S = new do0(new t93(vf0Var4.z, this.c, vf0Var4.U, vf0Var4.I, this.q, vf0Var4.t));
        vf0 vf0Var5 = this.a;
        do0 do0Var2 = new do0(new uk0(vf0Var5.f, vf0Var5.u, vf0Var5.b3, vf0Var5.t, this.w, this.c, this.h));
        vf0 vf0Var6 = this.a;
        defpackage.vl3 vl3Var4 = vf0Var6.t;
        this.T = new do0(new rm1(vf0Var6.x, this.b, this.c, this.d, this.h, this.i, this.p, this.v, this.F, this.H, this.J, this.Q, this.I, this.R, vf0Var6.f0, this.S, vf0Var6.F, this.o, vl3Var4, this.w, new w12(vl3Var4, do0Var2)));
        vf0 vf0Var7 = this.a;
        this.U = new do0(new g73(vf0Var7.u, iu1.b, vf0Var7.A3));
        this.V = new aq3(new do0(new cr3(this.F, this.a.x)));
        LinkedHashMap linkedHashMapA3 = v94.a(1);
        aq3 aq3Var = this.V;
        if (aq3Var == null) {
            vo.a("provider");
            return;
        }
        linkedHashMapA3.put("provideThirdPartyVideoEventListener", aq3Var);
        iu1 iu1Var = new iu1(linkedHashMapA3);
        vf0 vf0Var8 = this.a;
        this.W = new do0(new sq3(vf0Var8.u, iu1Var, vf0Var8.A3));
        this.X = new do0(new hp3(this.a.u, this.c, this.p, this.U, this.W, new sh0(this.G)));
        vf0 vf0Var9 = this.a;
        new do0(new af2(vf0Var9.O, this.c, vf0Var9.t, vf0Var9.w));
    }

    @Override // defpackage.xc4
    public final bg4 a() {
        return (InternalNativeAd) this.T.get();
    }

    public final void a(j53 j53Var, Integer num, i2 i2Var, zy zyVar, ec3 ec3Var, n03 n03Var, tn1 tn1Var, m33 m33Var, zb zbVar, eo2 eo2Var) {
        a84 a84Var = c74.a;
        Object obj = do0.c;
        this.b = new do0(a84Var);
        this.c = vh1.a(i2Var);
        this.d = vh1.a(zyVar);
        this.e = new sh0(vh1.a(n03Var));
        this.f = new sh0(vh1.a(tn1Var));
        this.g = new sh0(vh1.a(m33Var));
        this.h = new do0(new uy(this.e, this.f, this.g, new sh0(vh1.a(zbVar))));
        vh1 vh1Var = defpackage.cz3.a;
        this.i = vh1Var;
        this.j = new e63(this.c, this.d, this.a.u1);
        this.k = vh1Var;
        this.l = vh1.a(ec3Var);
        this.m = vh1.a(num);
        this.n = new do0(defpackage.wi3.a);
        this.o = vh1.a(eo2Var);
        this.p = new ol0();
        vh1 vh1VarA = vh1.a(j53Var);
        this.q = vh1VarA;
        this.r = new do0(new ty(vh1VarA));
        this.s = new v12(vh1Var);
        int i = sc3.c;
        List listC = v94.c(1);
        List listC2 = v94.c(1);
        defpackage.vl3 vl3Var = this.r;
        boolean z = rc3.c;
        if (!z && vl3Var == null) {
            mn.a("Codegen error? Null provider");
            return;
        }
        listC.add(vl3Var);
        v12 v12Var = this.s;
        if (!z && v12Var == null) {
            mn.a("Codegen error? Null provider");
            return;
        }
        listC2.add(v12Var);
        if (!z && v94.b(listC)) {
            mn.a("Codegen error?  Duplicates in the provider list");
        } else if (z || !v94.b(listC2)) {
            this.t = new sc3(listC, listC2);
        } else {
            mn.a("Codegen error?  Duplicates in the provider list");
        }
    }
}
