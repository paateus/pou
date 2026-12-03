package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.SystemClock;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import me.pou.app.App;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ut1 {
    public boolean A;
    public boolean B;
    public double C;
    public nn1 D;
    public st0 E;
    public ez2 F;
    public p73 G;
    public ez2 H;
    public fu0 I;
    public ez2 J;
    public rf1 K;
    public ez2 L;
    public j2 M;
    public ez2 N;
    public nq2 O;
    public ez2 P;
    public lj1 Q;
    public ez2 R;
    public vk2 S;
    public ez2 T;
    public ez2 U;
    public wt1 V;
    public Path W;
    public Paint X;
    public xt1 Y;
    public float Z;
    public App a;
    public float a0;
    public zp2 b;
    public float b0;
    public float c0;
    public float d;
    public float d0;
    public float e;
    public float e0;
    public float f;
    public boolean f0;
    public float g;
    public float g0;
    public float h;
    public float h0;
    public float i;
    public float i0;
    public float j0;
    public float k;
    public float k0;
    public float l;
    public ez2 l0;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public vt1 t;
    public mm u;
    public double v;
    public double w;
    public float x;
    public float y;
    public float z;
    public float c = 2.25f;
    public int j = 5;
    public float n = 1.0f;
    public float m = 1.0f;

    public ut1(App app, zp2 zp2Var) {
        this.a = app;
        this.b = zp2Var;
        f0(zp2Var.W.d);
        this.V = new wt1(zp2Var);
        a0(zp2Var.N.d);
        ez2 ez2Var = new ez2(null);
        this.F = ez2Var;
        ez2Var.o();
        b0(zp2Var.Z.d);
        ez2 ez2Var2 = new ez2(null);
        this.H = ez2Var2;
        ez2Var2.o();
        k0(zp2Var.X.d);
        ez2 ez2Var3 = new ez2(null);
        this.J = ez2Var3;
        ez2Var3.o();
        c0(zp2Var.Y.d);
        ez2 ez2Var4 = new ez2(null);
        this.L = ez2Var4;
        ez2Var4.o();
        d0(zp2Var.T.b);
        ez2 ez2Var5 = new ez2(null);
        this.N = ez2Var5;
        ez2Var5.o();
        Z(zp2Var.U.d);
        ez2 ez2Var6 = new ez2(null);
        this.P = ez2Var6;
        ez2Var6.o();
        j0(zp2Var.a0.d);
        ez2 ez2Var7 = new ez2(null);
        this.R = ez2Var7;
        ez2Var7.o();
        e0(zp2Var.b0.d);
        ez2 ez2Var8 = new ez2(null);
        this.U = ez2Var8;
        ez2Var8.o();
        ez2 ez2Var9 = new ez2(null);
        this.T = ez2Var9;
        ez2Var9.o();
        this.T.r = -1.0f;
        h0(zp2Var.n0.d);
        this.W = new Path();
        Paint paint = new Paint(1);
        this.X = paint;
        paint.setColor(-15658735);
        this.X.setStyle(Paint.Style.STROKE);
        this.X.setStrokeWidth(this.c * 4.0f);
        this.Y = new xt1(app, zp2Var);
        boolean z = zp2Var.y;
        float f = this.c;
        if (z) {
            this.y = f * 0.1f;
        } else {
            this.y = f * 0.2f;
        }
        i0(zp2Var.j);
        this.g0 = 10.0f;
        this.h0 = 0.5f;
        this.k0 = 3.0f;
    }

    public static final int h() {
        return 10;
    }

    public static final int i() {
        return 30;
    }

    public static final int j() {
        return 45;
    }

    public static final int k() {
        return 75;
    }

    public static final int l() {
        return 30;
    }

    public static final int m() {
        return 5;
    }

    public static final JSONObject n(zp2 zp2Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sz", zp2Var.j);
            jSONObject.put("ob", zp2Var.l);
            jSONObject.put("bCo", zp2Var.N.d.e());
            jSONObject.put("eCo", zp2Var.O.d.e());
            nn1 nn1Var = zp2Var.W.d;
            if (nn1Var != null) {
                jSONObject.put("ouf", nn1Var.e());
            }
            lj1 lj1Var = zp2Var.b0.d;
            if (lj1Var != null) {
                jSONObject.put("nek", lj1Var.e());
            }
            oe0 oe0Var = zp2Var.R.d;
            if (oe0Var != null) {
                jSONObject.put("ela", oe0Var.e());
            }
            af0 af0Var = zp2Var.P.d;
            if (af0Var != null) {
                jSONObject.put("eli", af0Var.e());
            }
            mf0 mf0Var = zp2Var.Q.d;
            if (mf0Var != null) {
                jSONObject.put("esh", mf0Var.e());
            }
            zd0 zd0Var = zp2Var.S.d;
            if (zd0Var != null) {
                jSONObject.put("egl", zd0Var.e());
            }
            ic1 ic1Var = zp2Var.r0.d;
            if (ic1Var != null) {
                jSONObject.put("msk", ic1Var.e());
            }
            rf1 rf1Var = zp2Var.T.b;
            if (rf1Var != null) {
                jSONObject.put("mus", ((gl2) rf1Var).c);
            }
            j2 j2Var = zp2Var.U.d;
            if (j2Var != null) {
                jSONObject.put("brd", j2Var.e());
            }
            r91 r91Var = zp2Var.V.b;
            if (r91Var != null) {
                jSONObject.put("lip", ((gl2) r91Var).c);
            }
            p73 p73Var = zp2Var.X.d;
            if (p73Var != null) {
                jSONObject.put("wig", p73Var.e());
            }
            fu0 fu0Var = zp2Var.Y.d;
            if (fu0Var != null) {
                jSONObject.put("hBa", fu0Var.e());
            }
            st0 st0Var = zp2Var.Z.d;
            if (st0Var != null) {
                jSONObject.put("hat", st0Var.e());
            }
            nq2 nq2Var = zp2Var.a0.d;
            if (nq2Var != null) {
                jSONObject.put("stk", nq2Var.e());
            }
            vk2 vk2Var = zp2Var.n0.d;
            if (vk2Var != null) {
                jSONObject.put("sho", vk2Var.e());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static final int s() {
        return 165;
    }

    public static final int t() {
        return 150;
    }

    public static final int u() {
        return Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE;
    }

    public static final int v() {
        return 300;
    }

    public static final int w() {
        return 171;
    }

    public void A(float f, float f2) {
        float fR = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f3 = f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0.0f : f - this.f;
        if (f2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            fR = r() + (f2 - this.g);
        }
        this.V.h(f3, fR);
        this.c0 = (float) Math.max(-r9, Math.min(f3 * 0.1d, this.e0));
        this.d0 = (float) Math.max(-r8, Math.min(fR * 0.1d, this.e0));
    }

    public void B() {
        this.t.p = true;
    }

    public boolean C(hj0 hj0Var, float f, float f2, g33 g33Var) {
        xt1 xt1Var = this.Y;
        int i = xt1Var.w;
        if (i == xt1.T || i == xt1.X) {
            return false;
        }
        xt1Var.r();
        double dA = ed1.a(this.d, this.e, f, f2);
        double d = this.Z;
        zp2 zp2Var = this.b;
        if (dA >= d) {
            zp2Var.q();
            return false;
        }
        if (!zp2Var.y(hj0Var, this, g33Var)) {
            X();
            return false;
        }
        boolean zU = hj0Var.w().u();
        this.Y.o(SystemClock.elapsedRealtime() / 1000.0d, zU ? 0.6d : 1.5d, zU);
        this.a.m.d(zU ? ap2.i : ap2.h);
        return true;
    }

    public void D(hj0 hj0Var) {
        int i = this.Y.w;
        if (i == xt1.S || i == xt1.T || i == xt1.X || !this.b.P(hj0Var)) {
            return;
        }
        this.Y.h();
        this.a.m.d(ap2.g);
    }

    public void E() {
        this.V.C();
    }

    public void F() {
        this.V.D();
    }

    public void G() {
        if (this.b.z) {
            return;
        }
        this.y = this.c * 0.2f;
        this.V.E();
    }

    public void H() {
        if (!this.b.q) {
            this.y = this.c * 0.2f;
            this.V.E();
        }
        xt1 xt1Var = this.Y;
        if (xt1Var.w == xt1.U) {
            xt1Var.w = 0;
        }
    }

    public void I() {
        this.V.F();
        this.y = this.c * 0.1f;
    }

    public void J() {
        this.V.b();
    }

    public boolean K(g33 g33Var) {
        this.V.b();
        if (!this.b.t) {
            return false;
        }
        vt1 vt1Var = this.t;
        vt1Var.p = false;
        return vt1Var.g(g33Var);
    }

    public void L() {
        this.y = this.c * 0.1f;
        this.V.F();
    }

    public boolean M(double d) {
        if (this.b.m || d - this.v <= 0.9d) {
            return false;
        }
        this.v = d;
        this.V.b();
        N(d);
        return true;
    }

    public boolean N(double d) {
        if (d - this.w > 2.0d) {
            boolean z = Math.random() < 0.5d;
            if (this.Y.p(d, z ? 0.4d : 0.9d)) {
                this.w = d;
                this.a.m.f(z ? ap2.n : ap2.m, 1.25f - (this.b.j * 0.25f));
                return true;
            }
        }
        return false;
    }

    public void O() {
        zp2 zp2Var = this.b;
        if (zp2Var.z || zp2Var.q) {
            this.V.F();
        } else {
            this.V.E();
            this.y = this.c * 0.2f;
        }
        this.V.i();
        this.V.l();
    }

    public boolean P(g33 g33Var) {
        this.V.b();
        if (!this.b.t) {
            return false;
        }
        vt1 vt1Var = this.t;
        vt1Var.p = false;
        return vt1Var.h(g33Var);
    }

    public void Q() {
        xt1 xt1Var = this.Y;
        int i = xt1Var.w;
        if (i == xt1.S || i == xt1.T) {
            return;
        }
        xt1Var.h();
    }

    public void R() {
        this.a0 = this.c0;
        this.b0 = this.d0;
        this.V.j();
    }

    public void S() {
        this.d = this.f;
        this.e = this.g;
    }

    public void T() {
        g0(this.n);
    }

    public final void U() {
        st0 st0Var = this.E;
        if (st0Var != null) {
            rt0 rt0VarV = st0Var.v();
            this.F.s(rt0VarV.y() * this.c, ((this.G != null ? r1.v().r() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) + rt0VarV.z()) * this.c);
        }
    }

    public final void V() {
        float f = this.m;
        vt1 vt1Var = this.t;
        this.o = 2.0f * f * vt1Var.i * 0.76f;
        this.p = f * (vt1Var.f - vt1Var.k) * 0.68f;
        this.q = t() * this.m * this.b.j * this.c;
        this.r = s() * this.m * this.b.j * this.c;
        this.s = k() * this.m * this.c;
    }

    public void W() {
        f0(null);
        e0(null);
        this.V.o(null);
        this.V.p(null);
        this.V.q(null);
        this.V.n(null);
        this.V.s(null);
        d0(null);
        Z(null);
        this.Y.n(null);
        k0(null);
        c0(null);
        b0(null);
        j0(null);
        h0(null);
    }

    public void X() {
        this.Y.l(SystemClock.elapsedRealtime() / 1000.0d);
    }

    public void Y(ez2 ez2Var) {
        this.l0 = ez2Var;
    }

    public void Z(j2 j2Var) {
        if (j2Var == null || this.b.j < 1.0f) {
            this.M = null;
        } else if (this.M != j2Var) {
            this.M = j2Var;
            il ilVar = j2Var.a;
            this.N.q(ilVar.o());
            this.N.s(ilVar.u() * this.c, ilVar.v() * this.c);
        }
    }

    public void a() {
        this.Y.p(SystemClock.elapsedRealtime() / 1000.0d, 0.9d);
    }

    public void a0(mm mmVar) {
        if (mmVar != null) {
            this.u = mmVar;
            int i = mmVar.v().c - 16777216;
            this.t.i(i);
            this.V.r(i);
        }
    }

    public void b(float f, float f2) {
        this.f = f;
        this.d = f;
        this.g = f2;
        this.e = f2;
    }

    public void b0(st0 st0Var) {
        if (st0Var == null || this.b.j < 1.0f) {
            this.E = null;
            return;
        }
        if (this.E != st0Var) {
            Bitmap bitmapT = st0Var.v().t(false);
            if (bitmapT == null) {
                this.E = null;
                return;
            }
            this.E = st0Var;
            this.F.q(bitmapT);
            U();
        }
    }

    public void c() {
        this.Y.r();
    }

    public void c0(fu0 fu0Var) {
        if (fu0Var == null || this.b.j < 1.0f) {
            this.I = null;
            return;
        }
        if (this.I != fu0Var) {
            Bitmap bitmapQ = fu0Var.v().q(false);
            if (bitmapQ == null) {
                this.I = null;
                return;
            }
            this.I = fu0Var;
            this.J.q(bitmapQ);
            this.J.s(r1.v() * this.c, r1.w() * this.c);
        }
    }

    public void d(Canvas canvas) {
        canvas.save();
        canvas.translate(this.d, this.e);
        float f = this.m;
        canvas.scale(f, f);
        canvas.rotate(this.k);
        if (this.f0) {
            canvas.rotate(this.i0);
        }
        this.t.a(canvas);
        if (this.S != null) {
            this.T.f(canvas);
            this.U.f(canvas);
        }
        if (this.Q != null) {
            this.R.f(canvas);
        }
        canvas.translate(this.a0, this.b0);
        this.V.c(canvas);
        this.t.b(canvas);
        if (this.M != null) {
            this.N.f(canvas);
        }
        if (this.O != null) {
            this.P.f(canvas);
        }
        this.Y.g(canvas);
        if (this.K != null) {
            this.L.f(canvas);
        }
        canvas.save();
        canvas.translate((-this.a0) * 0.5f, (-this.b0) * 0.5f);
        if (this.I != null) {
            this.J.f(canvas);
        }
        if (this.G != null) {
            this.H.f(canvas);
        }
        if (this.E != null) {
            this.F.f(canvas);
        }
        canvas.restore();
        wt1 wt1Var = this.V;
        if (wt1Var.v) {
            wt1Var.e(canvas);
        }
        wt1 wt1Var2 = this.V;
        if (wt1Var2.s) {
            wt1Var2.d(canvas);
        }
        ez2 ez2Var = this.l0;
        if (ez2Var != null) {
            ez2Var.f(canvas);
        }
        canvas.restore();
    }

    public void d0(rf1 rf1Var) {
        if (rf1Var == null) {
            this.K = null;
            return;
        }
        if (this.K != rf1Var) {
            Bitmap bitmapK = rf1Var.k(this.a);
            if (bitmapK == null) {
                this.K = null;
                return;
            }
            this.L.q(bitmapK);
            this.L.s(rf1Var.p() * this.c, rf1Var.q() * this.c);
            this.K = rf1Var;
        }
    }

    public void e(Canvas canvas, float f) {
        canvas.save();
        canvas.translate(this.d + (this.h * f), this.e + (this.i * f));
        float f2 = this.m;
        canvas.scale(f2, f2);
        canvas.rotate(this.k);
        if (this.f0) {
            canvas.rotate(this.i0);
        }
        this.t.a(canvas);
        if (this.S != null) {
            this.T.f(canvas);
            this.U.f(canvas);
        }
        if (this.Q != null) {
            this.R.f(canvas);
        }
        canvas.translate(this.a0, this.b0);
        this.V.c(canvas);
        this.t.b(canvas);
        if (this.M != null) {
            this.N.f(canvas);
        }
        if (this.O != null) {
            this.P.f(canvas);
        }
        this.Y.g(canvas);
        if (this.K != null) {
            this.L.f(canvas);
        }
        canvas.save();
        canvas.translate((-this.a0) * 0.5f, (-this.b0) * 0.5f);
        if (this.I != null) {
            this.J.f(canvas);
        }
        if (this.G != null) {
            this.H.f(canvas);
        }
        if (this.E != null) {
            this.F.f(canvas);
        }
        canvas.restore();
        wt1 wt1Var = this.V;
        if (wt1Var.v) {
            wt1Var.e(canvas);
        }
        wt1 wt1Var2 = this.V;
        if (wt1Var2.s) {
            wt1Var2.d(canvas);
        }
        ez2 ez2Var = this.l0;
        if (ez2Var != null) {
            ez2Var.f(canvas);
        }
        canvas.restore();
    }

    public void e0(lj1 lj1Var) {
        if (lj1Var == null || this.b.j < 1.0f) {
            this.Q = null;
            return;
        }
        if (this.Q != lj1Var) {
            Bitmap bitmapO = lj1Var.v().o(1.0f);
            if (bitmapO == null) {
                this.Q = null;
                return;
            }
            this.R.q(bitmapO);
            ez2 ez2Var = this.R;
            ez2Var.x((-ez2Var.g) + (r1.s() * this.c), r1.t() * this.c);
            this.Q = lj1Var;
        }
    }

    public void f() {
        this.Y.o(SystemClock.elapsedRealtime() / 1000.0d, 0.5d, false);
        this.a.m.d(ap2.i);
    }

    public void f0(nn1 nn1Var) {
        if (nn1Var == null || this.b.j < nn1Var.v().d) {
            this.t = new vt1(this.a, this, this.b);
            this.D = null;
        } else if (this.D != nn1Var) {
            vt1 vt1VarR = nn1Var.v().r(this.a, this, this.b);
            this.t = vt1VarR;
            if (vt1VarR == null) {
                this.t = new vt1(this.a, this, this.b);
            }
            this.D = nn1Var;
        }
        this.t.j(this.b.j);
        if (this.u != null) {
            this.t.i(r4.v().c - 16777216);
        }
    }

    public Bitmap g() {
        float f;
        float f2 = this.t.f();
        st0 st0Var = this.E;
        float f3 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float fMin = Math.min(f2, Math.min(st0Var == null ? 0.0f : this.F.l, this.G == null ? 0.0f : this.H.l));
        float fC = this.t.c();
        float fMin2 = Math.min(this.t.e(), Math.min(this.E == null ? 0.0f : this.F.k, this.G == null ? 0.0f : this.H.k));
        float fD = this.t.d();
        if (this.E == null) {
            f = 0.0f;
        } else {
            ez2 ez2Var = this.F;
            f = ez2Var.k + ez2Var.e;
        }
        if (this.G != null) {
            ez2 ez2Var2 = this.H;
            f3 = ez2Var2.e + ez2Var2.k;
        }
        float fMax = Math.max(fD, Math.max(f, f3));
        float f4 = -fMin2;
        float f5 = f4 > fMax ? f4 * 2.0f : fMax * 2.0f;
        float f6 = this.m;
        float f7 = f5 * f6;
        double d = (fC - fMin) * f6;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) Math.ceil(f7), (int) Math.ceil(d), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.translate(f7 / 2.0f, ((float) Math.ceil(d)) - (fC * this.m));
        float f8 = this.m;
        canvas.scale(f8, f8);
        this.t.a(canvas);
        if (this.Q != null) {
            this.R.f(canvas);
        }
        this.V.f(canvas, true);
        this.t.b(canvas);
        this.Y.g(canvas);
        return bitmapCreateBitmap;
    }

    public void g0(float f) {
        this.m = f;
        V();
    }

    public void h0(vk2 vk2Var) {
        if (vk2Var == null) {
            this.S = null;
            return;
        }
        if (this.S != vk2Var) {
            Bitmap bitmapW = vk2Var.v().w();
            if (bitmapW == null) {
                this.S = null;
                return;
            }
            this.S = vk2Var;
            this.T.q(bitmapW);
            this.U.q(bitmapW);
            r0();
        }
    }

    public void i0(float f) {
        this.t.j(f);
        this.x = m() * f * this.c;
        this.V.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (-k()) * this.c);
        this.Z = this.c * 70.0f;
        this.e0 = i() * 0.5f * f * this.c;
        if (this.S != null) {
            r0();
        }
        V();
    }

    public void j0(nq2 nq2Var) {
        if (nq2Var == null || this.b.j < 1.0f) {
            this.O = null;
            return;
        }
        if (this.O != nq2Var) {
            Bitmap bitmapQ = nq2Var.v().q();
            if (bitmapQ == null) {
                this.O = null;
                return;
            }
            this.P.q(bitmapQ);
            this.P.s(r1.u() * this.c, r1.v() * this.c);
            this.O = nq2Var;
        }
    }

    public void k0(p73 p73Var) {
        if (p73Var == null || this.b.j < 1.0f) {
            this.G = null;
        } else if (this.G != p73Var) {
            Bitmap bitmapQ = p73Var.v().q(false);
            if (bitmapQ != null) {
                this.G = p73Var;
                this.H.q(bitmapQ);
                this.H.s(r1.w() * this.c, r1.x() * this.c);
            } else {
                this.G = null;
            }
        }
        U();
    }

    public Bitmap l0() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) Math.ceil(this.o), (int) Math.ceil(this.p), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.translate(this.o / 2.0f, this.p / 2.0f);
        float f = this.m;
        canvas.scale(f, f);
        this.t.a(canvas);
        this.V.f(canvas, false);
        this.Y.g(canvas);
        return bitmapCreateBitmap;
    }

    public void m0(boolean z) {
        this.j0 = this.g0 * (z ? 1 : -1);
        this.f0 = true;
    }

    public void n0() {
        this.f0 = false;
    }

    public float o(float f) {
        return s() * f * this.b.j * this.c;
    }

    public void o0(double d) {
        if (this.A) {
            float f = this.z + this.y;
            this.z = f;
            if (f > this.x) {
                this.A = false;
                this.B = true;
            }
        } else if (this.B) {
            float f2 = this.z - this.y;
            this.z = f2;
            if (f2 < (-this.x)) {
                this.B = false;
            }
        } else if (d > this.C) {
            this.A = true;
            this.C = d + 2.0d + (Math.random() * 2.0d);
        }
        this.t.l(d);
        this.V.G(d);
        this.Y.s(d);
        float f3 = this.a0;
        float f4 = this.c0;
        if (f3 != f4) {
            float f5 = f3 + ((f4 - f3) / 5.0f);
            this.a0 = f5;
            if (Math.abs(f5 - f4) < this.c) {
                this.a0 = this.c0;
            }
        }
        float f6 = this.b0;
        float f7 = this.d0;
        if (f6 != f7) {
            float f8 = f6 + ((f7 - f6) / 5.0f);
            this.b0 = f8;
            if (Math.abs(f8 - f7) < this.c) {
                this.b0 = this.d0;
            }
        }
        if (this.f0) {
            float f9 = this.i0;
            float f10 = this.j0;
            float f11 = f9 + ((f10 - f9) / this.k0);
            this.i0 = f11;
            if (Math.abs(f10 - f11) < this.h0) {
                this.j0 *= -1.0f;
            }
        }
    }

    public float p(float f) {
        return o(f) * 0.67f;
    }

    public void p0() {
        float f = this.k;
        float f2 = this.l;
        if (f != f2) {
            this.k = f + ((f2 - f) / 5.0f);
        }
    }

    public float q() {
        return this.m;
    }

    public void q0() {
        float f = this.m;
        float f2 = this.n;
        if (f != f2) {
            float f3 = f + ((f2 - f) / 5.0f);
            this.m = f3;
            if (Math.abs(f3 - f2) < this.c) {
                this.m = this.n;
                V();
            }
        }
    }

    public float r() {
        return (this.s * this.n) / this.m;
    }

    public final void r0() {
        tk2 tk2VarV = this.S.v();
        this.U.s(tk2VarV.x() * this.c * this.b.j, tk2VarV.y() * this.c * this.b.j);
        this.T.s(-this.U.i(), this.U.j());
        ez2 ez2Var = this.U;
        float f = this.b.j;
        ez2Var.z(f, f);
        ez2 ez2Var2 = this.T;
        float f2 = this.b.j;
        ez2Var2.z(-f2, f2);
    }

    public void s0() {
        float f = this.h;
        if (f != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.d += f;
        }
    }

    public void t0() {
        float f = this.d;
        float f2 = this.f;
        if (f != f2) {
            float f3 = f + ((f2 - f) / this.j);
            this.d = f3;
            if (Math.abs(f3 - f2) < this.c) {
                this.d = this.f;
            }
        }
    }

    public void u0() {
        float f = this.i;
        if (f != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.e += f;
        }
    }

    public void v0() {
        float f = this.e;
        float f2 = this.g;
        if (f != f2) {
            float f3 = f + ((f2 - f) / this.j);
            this.e = f3;
            if (Math.abs(f3 - f2) < this.c) {
                this.e = this.g;
            }
        }
    }

    public void w0(JSONObject jSONObject) {
        rf1 rf1Var = (rf1) this.b.T.f(jSONObject.optInt("mus"));
        r91 r91VarF = this.b.V.f(jSONObject.optInt("lip"));
        a0((mm) this.b.N.i(jSONObject.optInt("bCo")));
        f0((nn1) this.b.W.i(jSONObject.optInt("ouf")));
        e0((lj1) this.b.b0.i(jSONObject.optInt("nek")));
        this.V.m((ld0) this.b.O.i(jSONObject.optInt("eCo")));
        this.V.o((oe0) this.b.R.i(jSONObject.optInt("ela")));
        this.V.p((af0) this.b.P.i(jSONObject.optInt("eli")));
        this.V.q((mf0) this.b.Q.i(jSONObject.optInt("esh")));
        this.V.n((zd0) this.b.S.i(jSONObject.optInt("egl")));
        this.V.s((ic1) this.b.r0.i(jSONObject.optInt("msk")));
        if (rf1Var != null) {
            d0(rf1Var);
        }
        Z(this.b.U.i(jSONObject.optInt("brd")));
        if (r91VarF != null) {
            this.Y.n(r91VarF);
        }
        k0((p73) this.b.X.i(jSONObject.optInt("wig")));
        c0((fu0) this.b.Y.i(jSONObject.optInt("hBa")));
        b0((st0) this.b.Z.i(jSONObject.optInt("hat")));
        j0((nq2) this.b.a0.i(jSONObject.optInt("stk")));
        h0((vk2) this.b.n0.i(jSONObject.optInt("sho")));
    }

    public boolean x(float f, float f2) {
        return ed1.a(f, f2, this.d, this.e) < ((double) this.r);
    }

    public boolean y(ez2 ez2Var) {
        return ez2Var.d(this.d, this.e) < ((double) this.r);
    }

    public void z(float f, float f2) {
        float f3 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f4 = f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0.0f : f - this.d;
        if (f2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f3 = this.s + (f2 - this.e);
        }
        this.V.h(f4, f3);
        this.c0 = (float) Math.max(-r9, Math.min(f4 * 0.1d, this.e0));
        this.d0 = (float) Math.max(-r8, Math.min(f3 * 0.1d, this.e0));
        if (SystemClock.elapsedRealtime() / 1000.0d < this.v + 1.0d) {
            this.d0 = -this.d0;
            this.c0 = -this.c0;
        }
    }
}
