package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.hardware.SensorEvent;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class zv0 extends uo0 {
    public Paint A1;
    public int B1;
    public float[] C1;
    public float[] D1;
    public ez2 E1;
    public float F1;
    public ua3 G1;
    public boolean H1;
    public bo0 I1;
    public km J1;
    public ez2 K1;
    public ez2 L1;
    public km M1;
    public Paint N0;
    public km N1;
    public Paint O0;
    public km O1;
    public Paint P0;
    public km P1;
    public dz2 Q0;
    public km Q1;
    public float R0;
    public Object R1;
    public float S0;
    public Object S1;
    public float T0;
    public ez2 T1;
    public float U0;
    public float U1;
    public float V0;
    public float V1;
    public float W0;
    public boolean X0;
    public boolean Y0;
    public boolean Z0;
    public double a1;
    public ho0 b1;
    public ut1 c1;
    public boolean d1;
    public float e1;
    public float f1;
    public ho0 g1;
    public int h1;
    public float i1;
    public Bitmap j1;
    public ArrayList k1;
    public float l1;
    public float m1;
    public float n1;
    public float o1;
    public boolean p1;
    public boolean q1;
    public boolean r1;
    public float s1;
    public float t1;
    public float u1;
    public float v1;
    public float w1;
    public float x1;
    public Paint y1;
    public Paint z1;

    public zv0(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    private void S0() {
        this.G1.m(new a());
    }

    @Override // defpackage.g33
    public void B(int i, float f, float f2) {
        if (this.b0 != null || this.Y0) {
            return;
        }
        if (!this.q1 && this.p1 && f2 > this.o) {
            this.q1 = true;
        }
        if (this.q1) {
            this.w1 = f;
            this.x1 = f2;
            this.E1.y = ((((float) Math.atan2(this.u1 - f2, this.t1 - f)) * 180.0f) / 3.14f) + 90.0f;
            float f3 = (((this.t1 - f) * 3.0f) * this.g) / this.f;
            float f4 = (this.u1 - f2) * 3.0f;
            float f5 = this.F1 * 2.5f;
            for (int i2 = 0; i2 < this.B1; i2++) {
                float f6 = (i2 * 0.15f) + 0.15f;
                this.C1[i2] = (f3 * f6) + this.t1;
                this.D1[i2] = (((float) Math.pow(f6, 2.0d)) * f5) + (f6 * f4) + this.u1;
            }
        }
    }

    @Override // defpackage.g33
    public boolean C(int i, float f, float f2) {
        if (!super.C(i, f, f2) && this.b0 == null && this.q1 && !this.Y0) {
            this.q1 = false;
            float f3 = this.t1;
            this.l1 = f3;
            float f4 = this.u1;
            this.m1 = f4;
            float f5 = (f3 - f) * 3.0f * this.g;
            float f6 = this.f;
            this.n1 = f5 / f6;
            this.o1 = (f4 - f2) * 3.0f;
            this.r1 = true;
            ut1 ut1Var = this.c1;
            float f7 = ut1Var.e;
            ut1Var.i = (f7 - (f4 - (f6 * 20.0f))) * (-0.15f);
            this.f1 = (f7 - (f4 - (f6 * 20.0f))) * 0.01f;
            this.d1 = true;
            this.a.m.d(Math.random() < 0.5d ? ap2.r : ap2.s);
            this.p1 = false;
            if (!this.X0) {
                this.X0 = true;
            }
        }
        return true;
    }

    @Override // defpackage.uo0
    public void D0(double d) {
        if (this.H1) {
            this.H1 = false;
            km kmVar = this.J1;
            if (kmVar != null) {
                this.G1.e(kmVar);
                this.G1.e(this.M1);
                this.G1.e(this.N1);
                this.G1.e(this.O1);
                this.G1.e(this.P1);
                this.G1.e(this.Q1);
            }
            um umVar = new um();
            umVar.a = vm.STATIC;
            q23 q23Var = umVar.c;
            float f = this.d;
            float f2 = this.F1;
            q23Var.m(f / f2, (-(this.c - (this.f * 10.0f))) / f2);
            this.J1 = this.G1.c(umVar);
            us1 us1Var = new us1();
            float f3 = this.d;
            float f4 = this.F1;
            us1Var.k(f3 / f4, (this.f * 10.0f) / f4);
            wg0 wg0Var = new wg0();
            wg0Var.a = us1Var;
            wg0Var.e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            wg0Var.c = 0.6f;
            this.J1.c(wg0Var);
            this.J1.y = this.I1;
            q23 q23Var2 = umVar.c;
            float f5 = this.b * 0.8f;
            float f6 = this.f;
            float f7 = this.F1;
            q23Var2.m((f5 + (f6 * 2.0f)) / f7, (-(this.c - (f6 * 209.0f))) / f7);
            this.M1 = this.G1.c(umVar);
            float f8 = this.f;
            float f9 = this.F1;
            us1Var.k((f8 * 2.0f) / f9, (f8 * 2.0f) / f9);
            this.M1.c(wg0Var);
            this.M1.y = this.L1;
            umVar.c.a += (this.f * 60.0f) / this.F1;
            km kmVarC = this.G1.c(umVar);
            this.N1 = kmVarC;
            kmVarC.c(wg0Var);
            this.N1.y = this.L1;
            q23 q23Var3 = umVar.c;
            float f10 = q23Var3.a;
            float f11 = this.f;
            float f12 = this.F1;
            q23Var3.a = f10 + ((f11 * 5.0f) / f12);
            q23Var3.b = (-(this.c - (f11 * 244.0f))) / f12;
            this.O1 = this.G1.c(umVar);
            float f13 = this.f;
            float f14 = this.F1;
            us1Var.k((f13 * 2.0f) / f14, (f13 * 46.0f) / f14);
            wg0Var.c = 2.0f;
            this.O1.c(wg0Var);
            this.O1.y = this.L1;
            q23 q23Var4 = umVar.c;
            float f15 = this.b * 0.8f;
            float f16 = this.f;
            float f17 = this.F1;
            q23Var4.m((f15 + (f16 * 32.0f)) / f17, (-(this.c - (f16 * 225.0f))) / f17);
            this.P1 = this.G1.c(umVar);
            float f18 = this.f;
            float f19 = this.F1;
            us1Var.k((32.0f * f18) / f19, (f18 * 2.0f) / f19);
            wg0Var.f = true;
            this.P1.c(wg0Var);
            this.P1.y = this.R1;
            umVar.c.b -= (this.f * 50.0f) / this.F1;
            km kmVarC2 = this.G1.c(umVar);
            this.Q1 = kmVarC2;
            kmVarC2.c(wg0Var);
            this.Q1.y = this.S1;
        }
        boolean z = this.d1;
        ut1 ut1Var = this.c1;
        if (z) {
            ut1Var.i += this.f1;
            ut1Var.u0();
            if (this.r1 && this.c1.e < this.u1) {
                this.r1 = false;
                ho0 ho0Var = new ho0(this.j1, this.G1, this.F1, 0.35f, this.l1, this.m1, this.n1, this.o1, 1.0f, 1.0f, 0.8f);
                ho0Var.R = d + 10.0d;
                this.k1.add(ho0Var);
                this.b1 = ho0Var;
                this.g1 = ho0Var;
            }
            ut1 ut1Var2 = this.c1;
            float f20 = ut1Var2.e;
            float f21 = this.e1;
            if (f20 > f21) {
                ut1Var2.e = f21;
                ut1Var2.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                this.d1 = false;
                N0();
                this.p1 = true;
            }
        } else {
            ut1Var.t0();
        }
        this.G1.t((float) this.o0, 4, 1);
        for (int size = this.k1.size() - 1; size >= 0; size--) {
            ho0 ho0Var2 = (ho0) this.k1.get(size);
            ho0Var2.J();
            float f22 = ho0Var2.k;
            if (f22 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f22 > this.b || d > ho0Var2.R) {
                ho0Var2.I();
                this.k1.remove(size);
                if (ho0Var2 == this.b1) {
                    this.b1 = null;
                }
                if (ho0Var2 == this.g1) {
                    this.g1 = null;
                }
            }
        }
        if (!this.Y0 && this.X0) {
            float f23 = this.U0 - this.V0;
            this.U0 = f23;
            float f24 = this.T0;
            float f25 = f24 + ((f23 - f24) / 5.0f);
            this.T0 = f25;
            float f26 = f25 / this.b;
            double d2 = f26;
            this.O0.setColor(Color.rgb(d2 < 0.5d ? 255 : (int) ((1.0d - ((d2 - 0.5d) * 2.0d)) * 255.0d), d2 <= 0.5d ? (int) (f26 * 510.0f) : 255, 0));
            if (this.T0 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                this.a1 = this.m0 + 3.0d;
                this.Z0 = true;
                this.Y0 = true;
            }
        }
        if (this.Y0 && this.Z0 && d > this.a1 && this.b1 == null) {
            this.Z0 = false;
            a0(false, App.X1(xz1.W1));
        }
        ez2 ez2Var = this.K1;
        if (ez2Var.t != ez2Var.u) {
            ez2Var.E();
            ez2 ez2Var2 = this.K1;
            if (Math.abs(ez2Var2.t - ez2Var2.u) < 0.05d) {
                ez2 ez2Var3 = this.K1;
                float f27 = ez2Var3.u;
                ez2Var3.t = f27;
                if (f27 > 1.0f) {
                    ez2Var3.u = 1.0f;
                }
            }
        }
        ho0 ho0Var3 = this.g1;
        ut1 ut1Var3 = this.c1;
        if (ho0Var3 == null) {
            ut1Var3.z(this.b, this.e);
        } else {
            ut1Var3.z(ho0Var3.i(), this.g1.j());
        }
        ez2 ez2Var4 = this.T1;
        float f28 = ez2Var4.k - this.U1;
        ez2Var4.k = f28;
        if (f28 < this.V1) {
            ez2Var4.k = this.b;
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        float f = this.f;
        float f2 = 45.0f * f;
        float f3 = this.o;
        this.R0 = f3;
        this.S0 = f3 + f2;
        this.Q0.l(15.0f * f, f3 + (f2 / 2.0f) + (f * 11.0f));
        float f4 = this.c - (this.f * 20.0f);
        this.I1.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        bo0 bo0Var = this.I1;
        bo0Var.f = f4;
        float f5 = this.b;
        bo0Var.g = f5;
        this.e1 = f4 - this.c1.q;
        this.K1.x(f5 * 0.8f, f4 - (this.f * 191.0f));
        ez2 ez2Var = this.L1;
        ez2Var.x(this.K1.k + (this.f * 63.0f), f4 - ez2Var.f);
        this.H1 = true;
    }

    @Override // defpackage.uo0, defpackage.g33
    public void K(double d) {
        super.K(d);
        this.c1.o0(d);
    }

    public final void N0() {
        this.t1 = ((((float) Math.random()) * 0.4f) + 0.2f) * this.b;
        float fRandom = ((((float) Math.random()) * 0.3f) + 0.3f) * this.c;
        this.u1 = fRandom;
        ut1 ut1Var = this.c1;
        float f = this.t1;
        ut1Var.f = f - ut1Var.q;
        this.E1.s(f, fRandom);
    }

    public final void O0(ho0 ho0Var) {
        if (this.b1 == ho0Var) {
            this.b1 = null;
        }
    }

    public final void P0(ho0 ho0Var) {
        if (ho0Var.O) {
            return;
        }
        ho0Var.O = true;
    }

    public final void Q0(ho0 ho0Var) {
        if (!ho0Var.P || ho0Var.Q) {
            return;
        }
        ho0Var.Q = true;
        this.v0.a(ho0Var.O ? 2 : 3);
        this.y0.o(this.x0 + ": " + this.v0.d());
        if (!this.Y0) {
            float f = this.U0 + (this.W0 * (ho0Var.O ? 1.0f : 1.5f));
            this.U0 = f;
            float f2 = this.b;
            if (f > f2) {
                this.U0 = f2;
            }
        }
        W(ho0Var.O ? 1 : 3);
        d(ho0Var.i(), ho0Var.j());
        this.a.m.d(ho0Var.O ? ap2.p : ap2.A);
        this.c1.a();
        this.K1.u = 1.2f;
    }

    public final void R0(ho0 ho0Var) {
        if (ho0Var.P) {
            return;
        }
        ho0Var.P = true;
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.N0);
        if (this.b0 == null) {
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.R0, this.T0, this.S0, this.O0);
            canvas.drawRect(this.T0, this.R0, this.b, this.S0, this.P0);
            this.Q0.c(canvas);
            this.T1.f(canvas);
            this.I1.a(canvas);
            this.c1.d(canvas);
            ArrayList arrayList = this.k1;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ho0) obj).g(canvas, f);
            }
            this.K1.f(canvas);
            this.L1.f(canvas);
            if (!this.Y0) {
                if (this.q1) {
                    canvas.drawLine(this.t1, this.u1, this.w1, this.x1, this.A1);
                    this.E1.f(canvas);
                    for (int i2 = 0; i2 < this.B1; i2++) {
                        canvas.drawCircle(this.C1[i2], this.D1[i2], this.v1, this.z1);
                    }
                } else if (this.p1) {
                    canvas.drawCircle(this.t1, this.u1, this.s1, this.y1);
                }
            }
        }
        super.b(canvas, f);
    }

    @Override // defpackage.uo0
    public void k0() {
        super.k0();
        this.y1.setAlpha(255);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        super.l();
        Paint paint = new Paint();
        this.N0 = paint;
        paint.setColor(-12265473);
        zp2 zp2VarK = this.j.K();
        zp2VarK.v = 100.0d;
        zp2VarK.t = false;
        zp2VarK.q = false;
        zp2VarK.z = false;
        zp2VarK.y = false;
        zp2VarK.w = true;
        ut1 ut1Var = new ut1(this.a, zp2VarK);
        this.c1 = ut1Var;
        ut1Var.g0(0.25f);
        float f = this.f;
        this.f1 = 1.5f * f;
        this.F1 = f * 60.0f;
        ua3 ua3Var = new ua3(new q23(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -5.0f));
        this.G1 = ua3Var;
        ua3Var.l(true);
        this.G1.q(true);
        this.G1.p(false);
        this.G1.n(true);
        S0();
        fk fkVarV = this.j.J.d.v();
        this.h1 = fkVarV.r();
        this.i1 = fkVarV.s();
        this.j1 = fkVarV.o();
        this.k1 = new ArrayList();
        this.s1 = this.f * 15.0f;
        Paint paint2 = new Paint(1);
        this.y1 = paint2;
        paint2.setColor(-30720);
        Paint paint3 = new Paint(1);
        this.A1 = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        this.A1.setStrokeWidth(this.f * 10.0f);
        this.A1.setStrokeCap(Paint.Cap.ROUND);
        this.E1 = new ez2(n23.t("games/hoops/arrow.png")).o();
        this.B1 = 11;
        this.C1 = new float[11];
        this.D1 = new float[11];
        Paint paint4 = new Paint(1);
        this.z1 = paint4;
        paint4.setColor(-30720);
        this.v1 = this.f * 5.0f;
        ez2 ez2VarO = new ez2(n23.t("games/hoops/net.png")).o();
        this.K1 = ez2VarO;
        ez2VarO.j = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.L1 = new ez2(n23.t("games/hoops/netstand.png"));
        this.R1 = new Object();
        this.S1 = new Object();
        this.I1 = new bo0(n23.t("games/jetpou/ground.png"), true);
        Paint paint5 = new Paint();
        this.O0 = paint5;
        paint5.setColor(-16711936);
        Paint paint6 = new Paint();
        this.P0 = paint6;
        paint6.setColor(-12303292);
        this.Q0 = new dz2(App.X1(xz1.d6), 30.0f, -1, 6.0f, -16777216, this.a.z);
        float f2 = this.g;
        this.V0 = 0.15f * f2;
        this.W0 = f2 * 30.0f;
        ez2 ez2Var = new ez2(n23.t("games/fall/cloud.png"));
        this.T1 = ez2Var;
        this.U1 = this.g * 0.5f;
        this.V1 = -ez2Var.e;
    }

    @Override // defpackage.uo0
    public void l0() {
        super.l0();
        this.y1.setAlpha(0);
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.y0.o(this.x0 + ": 0");
        this.X0 = false;
        float f = this.b;
        this.U0 = f;
        this.T0 = f;
        this.O0.setColor(-16711936);
        this.Y0 = false;
        this.b1 = null;
        this.c1.b(this.b * 0.2f, this.e1);
        this.d1 = false;
        N0();
        this.p1 = true;
        this.q1 = false;
        for (int size = this.k1.size() - 1; size >= 0; size--) {
            ((ho0) this.k1.get(size)).I();
            this.k1.remove(size);
        }
        this.g1 = null;
        this.T1.s(this.d, this.e * 0.7f);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements q00 {
        public a() {
        }

        public void d(l00 l00Var) {
            Object obj = l00Var.f.c.y;
            if (!(obj instanceof ho0)) {
                if (obj == zv0.this.I1) {
                    zv0.this.O0((ho0) l00Var.g.c.y);
                } else if (l00Var.f.c.y == zv0.this.R1) {
                    zv0.this.R0((ho0) l00Var.g.c.y);
                } else {
                    Object obj2 = l00Var.f.c.y;
                    Object obj3 = zv0.this.S1;
                    zv0 zv0Var = zv0.this;
                    if (obj2 == obj3) {
                        zv0Var.Q0((ho0) l00Var.g.c.y);
                    } else {
                        zv0Var.P0((ho0) l00Var.g.c.y);
                    }
                }
            }
            Object obj4 = l00Var.g.c.y;
            if (!(obj4 instanceof ho0)) {
                if (obj4 == zv0.this.I1) {
                    zv0.this.O0((ho0) l00Var.f.c.y);
                } else if (l00Var.g.c.y == zv0.this.R1) {
                    zv0.this.R0((ho0) l00Var.f.c.y);
                } else {
                    Object obj5 = l00Var.g.c.y;
                    Object obj6 = zv0.this.S1;
                    zv0 zv0Var2 = zv0.this;
                    if (obj5 == obj6) {
                        zv0Var2.Q0((ho0) l00Var.f.c.y);
                    } else {
                        zv0Var2.P0((ho0) l00Var.f.c.y);
                    }
                }
            }
            if (l00Var.f.j || l00Var.g.j) {
                return;
            }
            zv0 zv0Var3 = zv0.this;
            zv0Var3.a.m.f(zv0Var3.h1, zv0.this.i1);
        }

        public void b(l00 l00Var) {
        }

        public void a(l00 l00Var, p00 p00Var) {
        }

        public void c(l00 l00Var, qb1 qb1Var) {
        }
    }

    @Override // defpackage.g33
    public void y(SensorEvent sensorEvent) {
    }
}
