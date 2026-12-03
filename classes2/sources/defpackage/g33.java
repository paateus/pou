package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.hardware.SensorEvent;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class g33 {
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public float F;
    public float G;
    public Paint H;
    public Paint I;
    public Paint J;
    public Paint K;
    public Paint L;
    public float M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public ez2 U;
    public ez2 V;
    public ez2 W;
    public ez2 X;
    public dz2 Y;
    public dz2 Z;
    public App a;
    public ez2 a0;
    public float b;
    public j60 b0;
    public float c;
    public j60 c0;
    public float d;
    public ez2[] d0;
    public float e;
    public int e0;
    public float f;
    public int f0;
    public float g;
    public boolean g0;
    public boolean h;
    public boolean h0;
    public boolean i;
    public String i0 = "";
    public zp2 j;
    public Paint j0;
    public boolean k;
    public boolean l;
    public ut1 m;
    public float n;
    public float o;
    public boolean p;
    public Paint q;
    public ez2 r;
    public ez2 s;
    public dz2 t;
    public dz2 u;
    public float v;
    public float w;
    public float x;
    public float y;
    public float z;

    public g33(App app, zp2 zp2Var) {
        y13 y13Var;
        this.a = app;
        this.j = zp2Var;
        boolean z = false;
        boolean z2 = zp2Var != null && ((y13Var = zp2Var.b) == null || y13Var.f);
        this.k = z2;
        if (zp2Var != null && !z2) {
            z = true;
        }
        this.l = z;
    }

    public boolean A(int i, float f, float f2) {
        j60 j60Var = this.b0;
        if (j60Var != null && j60Var.t(f, f2)) {
            this.b0.q(f, f2);
            return true;
        }
        if (this.p) {
            if (this.s.k(f, f2, false)) {
                j60 j60Var2 = this.b0;
                if (j60Var2 == null || !(j60Var2 instanceof py0)) {
                    this.a.m.d(ap2.B);
                    I(new py0(this.a, this.j, this, this.b0));
                }
                return true;
            }
            if (this.k) {
                if (f > this.O && f < this.R && f2 > this.w && f2 < this.x) {
                    j60 j60Var3 = this.b0;
                    if (j60Var3 == null || !(j60Var3 instanceof gq2)) {
                        this.a.m.d(ap2.B);
                        I(new gq2(this.a, this.j, this, this.b0));
                    }
                    return true;
                }
                if (this.r.k(f, f2, false)) {
                    j60 j60Var4 = this.b0;
                    if (j60Var4 == null || !(j60Var4 instanceof lv)) {
                        this.a.m.d(ap2.B);
                        I(new lv(this.a, this.j, this, this.b0, (kv) null));
                    }
                    return true;
                }
            } else if (this.l && this.a0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                AppView.p(this.a.j.e(), this.a.j, null);
                return true;
            }
        }
        return false;
    }

    public boolean C(int i, float f, float f2) {
        j60 j60Var = this.c0;
        if (j60Var == null) {
            return false;
        }
        j60Var.p();
        this.c0 = null;
        return true;
    }

    public void D() {
        this.h0 = true;
        j60 j60Var = this.b0;
        if (j60Var != null) {
            j60Var.i();
        }
    }

    public void E() {
        String str;
        if (this.Y == null) {
            this.Y = new dz2("", 30.0f, -1, 7.0f, -16777216, this.a.z, this.f * 300.0f);
        }
        dz2 dz2Var = this.Y;
        if (this.a.i.equals("")) {
            str = App.X1(xz1.L4) + " !";
        } else {
            str = this.a.i;
        }
        dz2Var.o(str);
    }

    public void F() {
        float f = AppView.j;
        this.b = f;
        float f2 = AppView.k;
        this.c = f2;
        this.d = f / 2.0f;
        this.e = f2 / 2.0f;
        float f3 = this.f * 75.0f;
        this.n = f3;
        this.o = f3;
        J();
        j60 j60Var = this.b0;
        if (j60Var != null) {
            j60Var.s();
        }
        float f4 = this.f;
        float f5 = 20.0f * f4;
        float f6 = f4 * 10.0f;
        for (int i = 0; i < this.e0; i++) {
            ez2 ez2Var = this.d0[i];
            ez2Var.m = f5;
            ez2Var.n = f6;
            ez2Var.o = 10.0f;
        }
    }

    public final void G() {
        if (this.k) {
            ez2 ez2Var = this.r;
            float f = this.f;
            ez2Var.x(f * 15.0f, f * 10.0f);
            dz2 dz2Var = this.t;
            float f2 = this.f;
            dz2Var.l(42.0f * f2, f2 * 62.0f);
            float f3 = this.f;
            float f4 = f3 * 4.0f;
            float f5 = 17.0f * f3;
            float f6 = f3 * 15.0f;
            this.w = f6;
            float f7 = f6 - f4;
            this.y = f7;
            float f8 = 46.0f * f3;
            this.v = f8;
            this.x = f6 + f8;
            float f9 = this.b;
            float f10 = f9 > this.c ? (f9 / 2.0f) - (((4.0f * f8) + (3.0f * f5)) / 2.0f) : f3 * 132.0f;
            this.O = f10;
            this.P = f8 + f10;
            this.V.x(f10 - f4, f7);
            float f11 = this.P + f5;
            this.S = f11;
            this.T = this.v + f11;
            this.X.x(f11 - f4, this.y);
            float f12 = this.T + f5;
            this.M = f12;
            this.N = this.v + f12;
            this.U.x(f12 - f4, this.y);
            float f13 = this.N + f5;
            this.Q = f13;
            this.R = this.v + f13;
            this.W.x(f13 - f4, this.y);
        } else if (this.l) {
            ez2 ez2Var2 = this.a0;
            float f14 = this.f;
            ez2Var2.x(f14 * 15.0f, f14 * 10.0f);
            this.Z.l(this.d, this.f * 55.0f);
        }
        ez2 ez2Var3 = this.s;
        float f15 = this.b;
        float f16 = this.f;
        ez2Var3.x((f15 - (15.0f * f16)) - ez2Var3.e, f16 * 10.0f);
        this.u.l(this.s.i(), this.f * 49.0f);
    }

    public void H(boolean z) {
        this.p = z;
    }

    public void I(j60 j60Var) {
        j60 j60Var2 = this.b0;
        if (j60Var2 != null) {
            j60Var2.i();
        }
        j60Var.r();
        this.b0 = j60Var;
        J();
        boolean zF = f();
        App.w wVarD = j60Var.d(zF);
        if (wVarD == App.w.a || !this.a.s1()) {
            this.a.i2();
        } else {
            this.a.I3(zF, wVarD, null);
        }
        j60Var.s();
        j60Var.l();
    }

    public void J() {
        j60 j60Var;
        boolean zA = a();
        if (zA && (j60Var = this.b0) != null) {
            zA = j60Var.b();
        }
        boolean z = this.p;
        if (!zA) {
            if (z) {
                H(false);
            }
        } else {
            if (!z) {
                H(true);
                P();
            }
            G();
        }
    }

    public void K(double d) {
        this.a.j.N(1.0d, this);
        if (this.k && this.p) {
            float f = this.A;
            double d2 = this.j.k;
            float f2 = (float) (f + ((d2 - f) / 20.0d));
            this.A = f2;
            if (((int) f2) != ((int) d2)) {
                M();
            }
            float f3 = this.C;
            double d3 = this.j.p;
            float f4 = (float) (f3 + ((d3 - f3) / 20.0d));
            this.C = f4;
            if (((int) f4) != ((int) d3)) {
                O();
            }
            float f5 = this.z;
            double d4 = this.j.u;
            float f6 = (float) (f5 + ((d4 - f5) / 20.0d));
            this.z = f6;
            if (((int) f6) != ((int) d4)) {
                N();
            }
            float f7 = this.B;
            double d5 = this.j.x;
            float f8 = (float) (f7 + ((d5 - f7) / 20.0d));
            this.B = f8;
            if (((int) f8) != ((int) d5)) {
                L();
            }
        }
        j60 j60Var = this.b0;
        if (j60Var != null) {
            try {
                j60Var.u(d);
            } catch (Exception unused) {
            }
        }
        for (int i = 0; i < this.e0; i++) {
            ez2 ez2Var = this.d0[i];
            if (ez2Var.l > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ez2Var.C();
                if (ez2Var.l < this.o) {
                    ez2Var.l = -this.c;
                }
            }
        }
    }

    public final void L() {
        float f = this.B / 100.0f;
        this.F = f;
        this.J.setColor(Color.rgb(((double) f) < 0.5d ? 255 : (int) ((1.0d - ((f - 0.5d) * 2.0d)) * 255.0d), ((double) f) <= 0.5d ? (int) (f * 510.0f) : 255, 0));
    }

    public final void M() {
        float f = this.A / 100.0f;
        this.E = f;
        this.I.setColor(Color.rgb(((double) f) < 0.5d ? 255 : (int) ((1.0d - ((f - 0.5d) * 2.0d)) * 255.0d), ((double) f) <= 0.5d ? (int) (f * 510.0f) : 255, 0));
    }

    public final void N() {
        float f = this.z / 100.0f;
        this.D = f;
        this.H.setColor(Color.rgb(((double) f) < 0.5d ? 255 : (int) ((1.0d - ((f - 0.5d) * 2.0d)) * 255.0d), ((double) f) <= 0.5d ? (int) (f * 510.0f) : 255, 0));
    }

    public final void O() {
        float f = this.C / 100.0f;
        this.G = f;
        this.K.setColor(Color.rgb(((double) f) < 0.5d ? 255 : (int) ((1.0d - ((f - 0.5d) * 2.0d)) * 255.0d), ((double) f) <= 0.5d ? (int) (f * 510.0f) : 255, 0));
    }

    public void P() {
        if (this.k) {
            this.t.o(this.j.D.E() + "");
            j60 j60Var = this.b0;
            if (j60Var != null) {
                j60Var.v();
            }
        }
    }

    public void Q() {
        if (this.j != null) {
            this.u.a = this.j.h() + "";
        }
    }

    public boolean a() {
        return true;
    }

    public void c(Canvas canvas, float f) {
        Canvas canvas2;
        b(canvas, f);
        if (this.p) {
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.o, this.q);
            canvas2 = canvas;
            if (this.k) {
                this.r.f(canvas2);
                this.t.c(canvas2);
                canvas2.drawRect(this.O, this.w + ((1.0f - this.E) * this.v), this.P, this.x, this.I);
                this.V.f(canvas2);
                canvas2.drawRect(this.S, this.w + ((1.0f - this.G) * this.v), this.T, this.x, this.K);
                this.X.f(canvas2);
                canvas2.drawRect(this.M, this.w + ((1.0f - this.D) * this.v), this.N, this.x, this.H);
                this.U.f(canvas2);
                canvas2.drawRect(this.Q, this.w + ((1.0f - this.F) * this.v), this.R, this.x, this.J);
                this.W.f(canvas2);
            } else if (this.l) {
                this.a0.f(canvas2);
                this.Z.c(canvas2);
            }
            this.s.f(canvas2);
            this.u.c(canvas2);
        } else {
            canvas2 = canvas;
        }
        j60 j60Var = this.b0;
        if (j60Var != null) {
            j60Var.c(canvas2);
        }
        for (int i = 0; i < this.e0; i++) {
            ez2 ez2Var = this.d0[i];
            if (ez2Var.l > this.o) {
                ez2Var.f(canvas2);
            }
        }
    }

    public void d(float f, float f2) {
        ez2[] ez2VarArr = this.d0;
        int i = this.f0;
        int i2 = i + 1;
        this.f0 = i2;
        ez2 ez2Var = ez2VarArr[i];
        if (i2 == this.e0) {
            this.f0 = 0;
        }
        ez2Var.k = f;
        ez2Var.l = f2;
    }

    public App.w e(boolean z) {
        j60 j60Var = this.b0;
        return j60Var != null ? j60Var.d(z) : App.w.a;
    }

    public boolean f() {
        j60 j60Var = this.b0;
        if (j60Var != null) {
            return j60Var.e();
        }
        return true;
    }

    public int g() {
        return 1;
    }

    public String h() {
        return "coin/coin_sm.png";
    }

    public ut1 i() {
        return this.m;
    }

    public void j() {
        j60 j60Var = this.b0;
        if (j60Var != null) {
            j60Var.i();
            this.b0 = null;
            this.a.i2();
        }
        J();
    }

    public void k() {
        for (int i = 0; i < this.e0; i++) {
            this.d0[i].l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
    }

    public abstract void l();

    public final void m() {
        if (this.i) {
            return;
        }
        this.f = 2.25f;
        this.g = AppView.q;
        Paint paint = new Paint();
        this.q = paint;
        paint.setColor(-1929379841);
        if (this.k) {
            this.r = new ez2(n23.t("coin/coin_add.png"));
            this.t = new dz2("", 20.0f, -1, 6.0f, -16777216, this.a.z, this.f * 85.0f);
            P();
            zp2 zp2Var = this.j;
            this.A = (float) zp2Var.k;
            this.C = (float) zp2Var.p;
            this.z = (float) zp2Var.u;
            this.B = (float) zp2Var.x;
            this.I = new Paint();
            this.K = new Paint();
            this.H = new Paint();
            this.J = new Paint();
            Paint paint2 = new Paint();
            this.L = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            this.L.setStrokeWidth(this.f * 2.0f);
            this.V = new ez2(n23.t("status/fullness.png"));
            this.X = new ez2(n23.t("status/health.png"));
            this.U = new ez2(n23.t("status/fun.png"));
            this.W = new ez2(n23.t("status/energy.png"));
            M();
            O();
            N();
            L();
        } else if (this.l) {
            this.a0 = new ez2(n23.t("icons/home.png"));
            dz2 dz2Var = new dz2(this.j.b.i, 30.0f, -1, 7.0f, -16777216, this.a.z);
            this.Z = dz2Var;
            dz2Var.h(Paint.Align.CENTER);
        }
        this.s = new ez2(n23.t("icons/pou.png"));
        dz2 dz2Var2 = new dz2("", 20.0f, -1, 6.0f, -16777216, this.a.z);
        this.u = dz2Var2;
        dz2Var2.h(Paint.Align.CENTER);
        Q();
        Bitmap bitmapT = n23.t(h());
        int iG = g();
        this.e0 = iG;
        this.d0 = new ez2[iG];
        for (int i = 0; i < this.e0; i++) {
            this.d0[i] = new ez2(bitmapT);
        }
        Paint paint3 = new Paint();
        this.j0 = paint3;
        paint3.setColor(-65536);
        this.j0.setTextSize(this.f * 30.0f);
        this.j0.setAntiAlias(true);
        float f = AppView.j;
        this.b = f;
        float f2 = AppView.k;
        this.c = f2;
        this.d = f / 2.0f;
        this.e = f2 / 2.0f;
        l();
        this.i = true;
    }

    public boolean n() {
        return false;
    }

    public boolean o() {
        return this.p;
    }

    public void p() {
        j60 j60Var = this.b0;
        if (j60Var != null) {
            j60Var.h();
        }
    }

    public boolean s(int i, float f, float f2) {
        j60 j60Var = this.b0;
        return j60Var != null && j60Var.g;
    }

    public boolean t(int i, float f, float f2, float f3, float f4) {
        j60 j60Var = this.b0;
        if (j60Var == null || !j60Var.h) {
            return false;
        }
        j60Var.j(f, f2, f3, f4);
        return true;
    }

    public void u() {
        j60 j60Var = this.b0;
        if (j60Var != null) {
            j60Var.k();
        }
    }

    public boolean x(int i, float f, float f2, float f3, float f4, float f5, float f6) {
        j60 j60Var = this.b0;
        if (j60Var == null || !j60Var.g) {
            return false;
        }
        j60 j60Var2 = this.c0;
        if (j60Var2 != null) {
            j60Var2.n(f3, f4);
            return true;
        }
        if (!j60Var.t(f3, f4)) {
            return true;
        }
        this.c0 = this.b0;
        return true;
    }

    public void z(boolean z) {
        this.g0 = true;
    }

    public void q() {
    }

    public void r() {
    }

    public void v() {
    }

    public void w(float f) {
    }

    public void y(SensorEvent sensorEvent) {
    }

    public void b(Canvas canvas, float f) {
    }

    public void B(int i, float f, float f2) {
    }
}
