package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.hardware.SensorEvent;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class vx2 extends uo0 {
    public int A1;
    public rx2[] B1;
    public rx2 C1;
    public ez2 D1;
    public float E1;
    public float F1;
    public int N0;
    public Paint O0;
    public float P0;
    public float Q0;
    public float R0;
    public float S0;
    public float T0;
    public ut1 U0;
    public km V0;
    public float W0;
    public float X0;
    public float Y0;
    public float Z0;
    public float a1;
    public float b1;
    public ua3 c1;
    public q23 d1;
    public int e1;
    public int f1;
    public tx2[] g1;
    public float h1;
    public float i1;
    public float j1;
    public float k1;
    public float l1;
    public float m1;
    public float n1;
    public float o1;
    public float p1;
    public float q1;
    public float r1;
    public c62 s1;
    public boolean t1;
    public int u1;
    public int v1;
    public ux2[] w1;
    public Bitmap x1;
    public Bitmap y1;
    public int z1;

    public vx2(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    private void L0() {
        this.c1.m(new a());
    }

    @Override // defpackage.uo0
    public void D0(double d) {
        float fRandom;
        float f = this.Q0;
        float f2 = this.R0;
        this.Q0 = f - f2;
        if (f2 < this.T0) {
            this.R0 = f2 + this.S0;
        }
        for (tx2 tx2Var : this.g1) {
            if (tx2Var.n) {
                tx2Var.g();
            }
        }
        while (true) {
            ux2 ux2Var = null;
            if (this.j1 >= ((-this.Q0) - this.P0) + this.k1) {
                break;
            }
            int iD = this.s1.d();
            boolean z = iD > 0 && Math.random() < ((double) this.m1);
            float f3 = this.i1;
            tx2[] tx2VarArr = this.g1;
            int i = this.f1;
            int i2 = i + 1;
            this.f1 = i2;
            tx2 tx2Var2 = tx2VarArr[i];
            if (i2 == this.e1) {
                this.f1 = 0;
            }
            tx2Var2.f(this.j1, f3, z ? this.l1 * (Math.random() < 0.5d ? 1 : -1) : 0.0f);
            float fD = tx2Var2.d();
            if (iD > 0 && !z && Math.random() < this.p1) {
                ux2[] ux2VarArr = this.w1;
                int i3 = this.v1;
                int i4 = i3 + 1;
                this.v1 = i4;
                ux2Var = ux2VarArr[i3];
                if (i4 == this.u1) {
                    this.v1 = 0;
                }
                boolean z2 = Math.random() < 0.5d;
                if ((z2 && fD < f3) || (!z2 && fD + f3 > this.b - f3)) {
                    z2 = !z2;
                }
                if (z2) {
                    f3 = 0.0f;
                }
                ux2Var.J(z2, fD + f3, this.j1);
                if (Math.random() < 0.5d) {
                    ux2Var.r = -ux2Var.r;
                }
            }
            if (iD % 2 == 1) {
                rx2[] rx2VarArr = this.B1;
                int i5 = this.A1;
                int i6 = i5 + 1;
                this.A1 = i6;
                rx2 rx2Var = rx2VarArr[i5];
                if (i6 == this.z1) {
                    this.A1 = 0;
                }
                do {
                    fRandom = (this.f * 20.0f) + (((float) Math.random()) * 440.0f * this.f);
                    if (ux2Var == null) {
                        break;
                    }
                } while (Math.abs(fRandom - ux2Var.i()) < this.f * 40.0f);
                boolean z3 = Math.random() < 0.1d;
                rx2Var.J(z3, z3 ? this.y1 : this.x1, fRandom, this.j1 - (this.f * 30.0f));
                if (this.C1 == null) {
                    this.C1 = rx2Var;
                }
            }
            this.j1 = (float) (this.j1 + this.h1 + (Math.random() * 0.20000000298023224d * this.h1));
            this.s1.e();
        }
        this.c1.o(this.d1);
        this.c1.t((float) this.o0, 4, 1);
        this.U0.d = this.V0.k().a * this.a1;
        this.U0.e = (-this.V0.k().b) * this.a1;
        this.U0.k = (-this.V0.d()) * this.b1;
        float f4 = this.U0.d;
        if (f4 < this.X0) {
            this.V0.w(new q23((this.Y0 + (this.U0.d - this.X0)) / this.a1, this.V0.k().b), this.V0.d());
        } else if (f4 > this.Y0) {
            this.V0.w(new q23(((this.X0 + this.U0.d) - this.Y0) / this.a1, this.V0.k().b), this.V0.d());
        }
        float f5 = this.U0.e;
        float f6 = this.Q0;
        float f7 = this.Z0;
        if (f5 > (-f6) + f7) {
            this.Q0 = f6 - (f5 - ((-f6) + f7));
        }
        for (rx2 rx2Var2 : this.B1) {
            if (rx2Var2.O) {
                rx2Var2.O = false;
                W(rx2Var2.N ? 3 : 1);
                d(rx2Var2.i(), this.P0 + this.Q0 + rx2Var2.j());
                if (rx2Var2 == this.C1) {
                    this.C1 = null;
                }
                this.U0.a();
                this.a.m.d(rx2Var2.N ? ap2.q : ap2.p);
                rx2Var2.I();
                rx2Var2.l = -this.c;
            }
        }
        float f8 = this.m1;
        if (f8 < this.o1) {
            this.m1 = f8 + this.n1;
        }
        float f9 = this.p1;
        if (f9 < this.r1) {
            this.p1 = f9 + this.q1;
        }
        if (this.U0.e < ((-this.Q0) - this.P0) - this.W0) {
            a0(false, App.X1(xz1.R1));
        }
        rx2 rx2Var3 = this.C1;
        ut1 ut1Var = this.U0;
        if (rx2Var3 == null) {
            ut1Var.z(this.d, ((-this.Q0) - this.P0) + this.c);
        } else {
            ut1Var.z(rx2Var3.i(), this.C1.j());
        }
        ez2 ez2Var = this.D1;
        float f10 = ez2Var.l - this.E1;
        ez2Var.l = f10;
        if (f10 < this.F1) {
            float fRandom2 = ((float) Math.random()) * this.b;
            ez2 ez2Var2 = this.D1;
            ez2Var.k = fRandom2 - ez2Var2.g;
            ez2Var2.l = this.c;
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        float f = this.c;
        this.P0 = 0.15f * f;
        float f2 = this.W0;
        this.X0 = -f2;
        this.Y0 = this.b + f2;
        this.Z0 = f * 0.5f;
        for (tx2 tx2Var : this.g1) {
            tx2Var.a(this.b, this.W0);
        }
        this.k1 = this.c + (this.f * 50.0f);
        q23 q23Var = new q23(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, AppView.m * (-13.0f));
        this.d1 = q23Var;
        this.c1.o(q23Var);
    }

    public final void I0(rx2 rx2Var) {
        rx2Var.O = true;
    }

    public final void J0() {
        if (this.t1) {
            this.t1 = false;
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void K(double d) {
        super.K(d);
        this.U0.o0(d);
    }

    public final void K0(tx2 tx2Var) {
        if (tx2Var.o) {
            return;
        }
        tx2Var.o = true;
        if (this.t1) {
            W(1);
            d(tx2Var.d() + (tx2Var.m / 2.0f), this.P0 + this.Q0 + tx2Var.l);
            this.U0.a();
            this.a.m.d(ap2.A);
        }
        this.v0.a(1);
        this.y0.o(this.x0 + ": " + this.v0.d());
        this.t1 = true;
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.O0);
        if (this.b0 == null) {
            this.D1.f(canvas);
            canvas.save();
            canvas.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (this.P0 + this.Q0) - (this.R0 * f));
            for (tx2 tx2Var : this.g1) {
                tx2Var.c(canvas);
            }
            for (ux2 ux2Var : this.w1) {
                ux2Var.f(canvas);
            }
            this.U0.d(canvas);
            for (rx2 rx2Var : this.B1) {
                rx2Var.f(canvas);
            }
            canvas.restore();
        }
        super.b(canvas, f);
    }

    @Override // defpackage.g33
    public String h() {
        return "coin/coin_tiny.png";
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        super.l();
        this.N0 = App.H0;
        Paint paint = new Paint();
        this.O0 = paint;
        paint.setColor(-12265473);
        zp2 zp2VarK = this.j.K();
        zp2VarK.v = 100.0d;
        zp2VarK.t = false;
        zp2VarK.q = false;
        zp2VarK.z = false;
        zp2VarK.y = false;
        zp2VarK.w = true;
        ut1 ut1Var = new ut1(this.a, zp2VarK);
        this.U0 = ut1Var;
        ut1Var.g0(0.17f);
        float f = this.f;
        this.W0 = 25.0f * f;
        this.a1 = f * 60.0f;
        this.b1 = 57.295647f;
        this.d1 = new q23(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        ua3 ua3Var = new ua3(this.d1);
        this.c1 = ua3Var;
        ua3Var.l(true);
        this.c1.q(true);
        this.c1.p(false);
        this.c1.n(true);
        L0();
        this.h1 = this.g * 150.0f;
        this.i1 = this.f * 100.0f;
        Bitmap bitmapT = n23.t("games/jetpou/ground.png");
        int i = ((int) ((this.g * 800.0f) / this.h1)) + 2;
        this.e1 = i;
        this.g1 = new tx2[i];
        for (int i2 = 0; i2 < this.e1; i2++) {
            this.g1[i2] = new tx2(bitmapT, this.c1, this.a1);
        }
        this.l1 = this.f * 2.0f;
        this.s1 = new c62();
        Bitmap bitmapT2 = n23.t("games/cliff/rock.png");
        int i3 = this.e1 + 1;
        this.u1 = i3;
        this.w1 = new ux2[i3];
        for (int i4 = 0; i4 < this.u1; i4++) {
            this.w1[i4] = new ux2(bitmapT2, this.c1, this.a1);
        }
        this.x1 = n23.t("coin/coin_tiny.png");
        this.y1 = n23.t("coin/coins_5_tiny.png");
        int i5 = (this.e1 / 3) + 1;
        this.z1 = i5;
        this.B1 = new rx2[i5];
        for (int i6 = 0; i6 < this.z1; i6++) {
            this.B1[i6] = new rx2(this.c1, this.a1);
        }
        ez2 ez2Var = new ez2(n23.t("games/fall/cloud.png"));
        this.D1 = ez2Var;
        this.E1 = this.g * 0.5f;
        this.F1 = -ez2Var.f;
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.y0.o(this.x0 + ": 0");
        this.Q0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f = this.g;
        this.R0 = 1.5f * f;
        this.S0 = 1.1E-4f * f;
        this.T0 = f * 3.0f;
        this.U0.b(this.d, (this.c * 0.5f) - this.P0);
        this.U0.k = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        km kmVar = this.V0;
        if (kmVar != null) {
            this.c1.e(kmVar);
        }
        um umVar = new um();
        umVar.a = vm.DYNAMIC;
        umVar.i = false;
        q23 q23Var = umVar.c;
        ut1 ut1Var = this.U0;
        float f2 = ut1Var.d;
        float f3 = this.a1;
        q23Var.m(f2 / f3, (-ut1Var.e) / f3);
        this.V0 = this.c1.c(umVar);
        lt ltVar = new lt();
        ((ck2) ltVar).b = this.W0 / this.a1;
        wg0 wg0Var = new wg0();
        wg0Var.a = ltVar;
        wg0Var.e = 1.0f;
        wg0Var.c = 1.0f;
        this.V0.c(wg0Var);
        this.V0.y = this.U0;
        for (tx2 tx2Var : this.g1) {
            tx2Var.e();
            tx2Var.b();
        }
        this.j1 = this.e;
        this.f1 = 0;
        this.m1 = 0.05f;
        this.n1 = 1.0E-5f;
        this.o1 = 0.1f;
        this.p1 = 0.1f;
        this.q1 = 4.0E-5f;
        this.r1 = 0.5f;
        this.s1.g(0);
        this.t1 = false;
        for (ux2 ux2Var : this.w1) {
            ux2Var.k = -this.c;
            ux2Var.I();
        }
        for (rx2 rx2Var : this.B1) {
            rx2Var.k = -this.c;
            rx2Var.I();
        }
        this.C1 = null;
        this.D1.s(((float) Math.random()) * this.b, this.c * 0.7f);
    }

    @Override // defpackage.g33
    public void y(SensorEvent sensorEvent) {
        int i = this.N0;
        if (i == 0) {
            this.d1.a = sensorEvent.values[0] * (-3.0f);
            return;
        }
        if (i == 1) {
            this.d1.a = sensorEvent.values[1] * 3.0f;
        } else if (i == 2) {
            this.d1.a = sensorEvent.values[0] * 3.0f;
        } else {
            if (i != 3) {
                return;
            }
            this.d1.a = sensorEvent.values[1] * (-3.0f);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements q00 {
        public a() {
        }

        public void d(l00 l00Var) {
            if (l00Var.f.c.y != vx2.this.U0) {
                Object obj = l00Var.f.c.y;
                if (obj instanceof rx2) {
                    vx2.this.I0((rx2) obj);
                } else {
                    boolean z = obj instanceof tx2;
                    vx2 vx2Var = vx2.this;
                    if (z) {
                        vx2Var.K0((tx2) obj);
                    } else {
                        vx2Var.J0();
                    }
                }
            }
            if (l00Var.g.c.y != vx2.this.U0) {
                Object obj2 = l00Var.g.c.y;
                if (obj2 instanceof rx2) {
                    vx2.this.I0((rx2) obj2);
                    return;
                }
                boolean z2 = obj2 instanceof tx2;
                vx2 vx2Var2 = vx2.this;
                if (z2) {
                    vx2Var2.K0((tx2) obj2);
                } else {
                    vx2Var2.J0();
                }
            }
        }

        public void b(l00 l00Var) {
        }

        public void a(l00 l00Var, p00 p00Var) {
        }

        public void c(l00 l00Var, qb1 qb1Var) {
        }
    }
}
