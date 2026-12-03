package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.a84;
import defpackage.bg4;
import defpackage.c74;
import defpackage.gr3;
import defpackage.t04;
import defpackage.v94;
import defpackage.xc4;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dj0 implements xc4 {
    public defpackage.vl3 A;
    public defpackage.vl3 B;
    public defpackage.vl3 C;
    public defpackage.vl3 D;
    public defpackage.vl3 E;
    public defpackage.vl3 F;
    public defpackage.vl3 G;
    public defpackage.vl3 H;
    public defpackage.vl3 I;
    public vh1 J;
    public defpackage.vl3 K;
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
    public sc3 s;
    public vh1 t;
    public defpackage.vl3 u;
    public defpackage.vl3 v;
    public vh1 w;
    public e53 x;
    public defpackage.vl3 y;
    public defpackage.vl3 z;

    public dj0(vf0 vf0Var, BaseRequest baseRequest, j53 j53Var, Integer num, i2 i2Var, zy zyVar, ec3 ec3Var, n03 n03Var, tn1 tn1Var, m33 m33Var, zb zbVar, eo2 eo2Var, t91 t91Var, t04 t04Var) {
        this.a = vf0Var;
        a(j53Var, num, i2Var, zyVar, ec3Var, n03Var, tn1Var, m33Var, zbVar, eo2Var, t91Var);
        a(baseRequest, t04Var);
    }

    public final void a(BaseRequest baseRequest, t04 t04Var) {
        vf0 vf0Var = this.a;
        gm0 gm0Var = new gm0(vf0Var.u, vf0Var.t, this.h, vf0Var.G);
        Object obj = do0.c;
        this.v = new do0(gm0Var);
        vh1 vh1VarA = vh1.a(baseRequest);
        this.w = vh1VarA;
        vf0 vf0Var2 = this.a;
        this.x = new e53(vf0Var2.U3, vh1VarA, this.q);
        this.y = new do0(new tc(vf0Var2.w3, vh1VarA));
        vf0 vf0Var3 = this.a;
        defpackage.vl3 vl3VarA = jk3.a(new q61(vf0Var3.f, vf0Var3.t));
        vf0 vf0Var4 = this.a;
        this.z = new do0(new no2(vf0Var4.f, this.c, vf0Var4.O4, vf0Var4.t, vf0Var4.G, vl3VarA, vf0Var4.F, vf0Var4.u, vf0Var4.E));
        vf0 vf0Var5 = this.a;
        this.A = new do0(new l4(vf0Var5.e0, this.q, vf0Var5.f0));
        vf0 vf0Var6 = this.a;
        this.B = new do0(new sq2(vf0Var6.x1, vf0Var6.u, this.q, vf0Var6.t, vf0Var6.G));
        vh1 vh1Var = defpackage.cz3.a;
        vh1 vh1Var2 = this.l;
        vf0 vf0Var7 = this.a;
        this.C = new do0(new yj2(vh1Var2, vf0Var7.A0, vf0Var7.A1, this.w, this.q, vh1Var, vf0Var7.s, vf0Var7.F));
        vf0 vf0Var8 = this.a;
        this.D = new do0(new q6(vf0Var8.N1, this.l, this.c, this.s, this.q, vf0Var8.t, vf0Var8.E, vf0Var8.T));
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
        vf0 vf0Var9 = this.a;
        ol0.a(ol0Var, new do0(new w3(vf0Var9.u, iu1Var, this.c, vf0Var9.A3)));
        vf0 vf0Var10 = this.a;
        ol0 ol0Var2 = vf0Var10.u;
        vh1 vh1Var4 = iu1.b;
        this.F = new do0(new g73(ol0Var2, vh1Var4, vf0Var10.A3));
        vf0 vf0Var11 = this.a;
        this.G = new do0(new hp3(this.a.u, this.c, this.p, this.F, new do0(new sq3(vf0Var11.u, vh1Var4, vf0Var11.A3)), vh1Var));
        vh1 vh1VarA2 = vh1.a(t04Var);
        vf0 vf0Var12 = this.a;
        this.H = new do0(new mp3(vf0Var12.u, this.p, this.G, vh1VarA2, vf0Var12.E));
        vf0 vf0Var13 = this.a;
        do0 do0Var = new do0(new t93(vf0Var13.z, this.c, vf0Var13.U, vf0Var13.I, this.q, vf0Var13.t));
        this.I = do0Var;
        this.J = vh1Var;
        this.K = new do0(new vj1(this.b, this.c, this.d, this.h, this.i, this.p, this.v, this.H, this.a.f0, do0Var, this.o, this.w, vh1Var, this.t));
        vf0 vf0Var14 = this.a;
        new do0(new af2(vf0Var14.O, this.c, vf0Var14.t, vf0Var14.w));
    }

    @Override // defpackage.xc4
    public final defpackage.r04 f() {
        return (defpackage.r04) this.G.get();
    }

    @Override // defpackage.xc4
    public final bg4 a() {
        return (sj1) this.K.get();
    }

    public final void a(j53 j53Var, Integer num, i2 i2Var, zy zyVar, ec3 ec3Var, n03 n03Var, tn1 tn1Var, m33 m33Var, zb zbVar, eo2 eo2Var, t91 t91Var) {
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
        int i = sc3.c;
        List listC = v94.c(1);
        List listC2 = v94.c(0);
        defpackage.vl3 vl3Var = this.r;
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
        this.s = new sc3(listC, listC2);
        vh1 vh1VarA2 = vh1.a(t91Var);
        this.t = vh1VarA2;
        vf0 vf0Var = this.a;
        this.u = new do0(new mt3(vf0Var.G, vf0Var.o1, vf0Var.V, this.j, this.k, this.l, this.c, this.h, this.m, vf0Var.h, this.n, vf0Var.N4, this.o, this.p, vf0Var.D2, this.s, vf0Var.t, vh1VarA2));
    }
}
