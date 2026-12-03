package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.hardware.SensorEvent;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class nl0 extends uo0 {
    public String N0;
    public c62 O0;
    public c62 P0;
    public dz2 Q0;
    public Paint R0;
    public int S0;
    public float T0;
    public float U0;
    public float V0;
    public float W0;
    public float X0;
    public float Y0;
    public ut1 Z0;
    public float a1;
    public float b1;
    public ml0[] c1;
    public int d1;
    public int e1;
    public double f1;
    public double g1;
    public double h1;
    public double i1;
    public double j1;
    public ez2[] k1;
    public int l1;
    public int m1;
    public float n1;
    public ez2 o1;

    public nl0(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.uo0
    public void D0(double d) throws Resources.NotFoundException {
        ut1 ut1Var = this.Z0;
        float f = ut1Var.e + this.b1;
        ut1Var.s0();
        ut1 ut1Var2 = this.Z0;
        float f2 = ut1Var2.d;
        float f3 = this.V0;
        if (f2 > f3) {
            ut1Var2.d = f3;
            ut1Var2.h = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        } else {
            float f4 = this.U0;
            if (f2 < f4) {
                ut1Var2.d = f4;
                ut1Var2.h = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
        }
        for (int i = 0; i < this.d1; i++) {
            ml0 ml0Var = this.c1[i];
            if (ml0Var.l > this.T0) {
                boolean z = ml0Var.j() > f;
                if (z && this.o1 == null) {
                    this.o1 = ml0Var;
                }
                ml0Var.l -= this.W0;
                if (ml0Var.K) {
                    ml0Var.A();
                }
                if (z && ml0Var.j() <= f) {
                    float f5 = this.Z0.d;
                    float f6 = ml0Var.k;
                    if (f5 <= f6 || f5 >= f6 + ml0Var.e) {
                        this.v0.a(1);
                        this.y0.o(this.x0 + ": " + this.v0.d());
                        this.a.m.d(Math.random() > 0.5d ? ap2.F : ap2.G);
                    } else {
                        this.O0.e();
                        this.Q0.o(this.N0 + ": " + this.O0.d() + "/" + this.P0.d());
                        if (this.O0.d() >= this.P0.d()) {
                            a0(false, this.a.getResources().getString(xz1.M1).replace("#", this.P0.d() + ""));
                        }
                        ml0Var.K = true;
                        ml0Var.E = -20;
                        this.a.m.d(ap2.e);
                    }
                    if (ml0Var == this.o1) {
                        this.o1 = null;
                    }
                }
            }
        }
        for (int i2 = 0; i2 < this.l1; i2++) {
            ez2 ez2Var = this.k1[i2];
            float f7 = ez2Var.l;
            if (f7 > this.T0) {
                ez2Var.l = f7 - this.W0;
                ut1 ut1Var3 = this.Z0;
                if (ed1.a(ut1Var3.d, ut1Var3.e, ez2Var.i(), ez2Var.j()) < this.n1) {
                    W(1);
                    d(ez2Var.k, ez2Var.l);
                    ez2Var.l = -this.c;
                    this.a.m.d(ap2.p);
                    this.Z0.a();
                }
            }
        }
        float f8 = this.W0;
        if (f8 < this.Y0) {
            this.W0 = f8 + this.X0;
        }
        if (d > this.f1) {
            this.f1 = d + this.g1 + (Math.random() * this.h1);
            double d2 = this.g1;
            if (d2 > this.i1) {
                this.g1 = d2 - this.j1;
            }
            ml0[] ml0VarArr = this.c1;
            int i3 = this.e1;
            int i4 = i3 + 1;
            this.e1 = i4;
            ml0 ml0Var2 = ml0VarArr[i3];
            if (i4 == this.d1) {
                this.e1 = 0;
            }
            ml0Var2.x((float) (Math.random() * (this.b - ml0Var2.e)), this.c);
            ml0Var2.K = false;
            ml0Var2.n(255);
            ml0Var2.r = Math.random() > 0.5d ? 1.0f : -1.0f;
            ez2[] ez2VarArr = this.k1;
            int i5 = this.m1;
            int i6 = i5 + 1;
            this.m1 = i6;
            ez2 ez2Var2 = ez2VarArr[i5];
            if (i6 == this.l1) {
                this.m1 = 0;
            }
            do {
                ez2Var2.k = (float) (Math.random() * (this.b - ez2Var2.e));
            } while (ed1.a(ez2Var2.i(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, ml0Var2.i(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) < ml0Var2.e);
            ez2Var2.l = (ml0Var2.l + ml0Var2.f) - ez2Var2.f;
        }
        ez2 ez2Var3 = this.o1;
        ut1 ut1Var4 = this.Z0;
        if (ez2Var3 == null) {
            ut1Var4.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else {
            ut1Var4.z(ez2Var3.i(), this.o1.j());
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        float f = this.c;
        this.a1 = 0.2f * f;
        this.Q0.l(this.y0.b, f - (this.f * 15.0f));
        ez2 ez2Var = this.u0;
        ez2Var.x((this.b - this.y0.b) - ez2Var.e, (this.c - (this.f * 15.0f)) - ez2Var.f);
        float f2 = this.f;
        this.T0 = (-100.0f) * f2;
        float f3 = f2 * 50.0f;
        this.U0 = f3;
        this.V0 = this.b - f3;
    }

    @Override // defpackage.uo0, defpackage.g33
    public void K(double d) {
        super.K(d);
        this.Z0.o0(d);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.R0);
        if (this.b0 == null) {
            this.Z0.e(canvas, f);
            canvas.save();
            canvas.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (-this.W0) * f);
            for (int i = 0; i < this.d1; i++) {
                ml0 ml0Var = this.c1[i];
                if (ml0Var.l > this.T0) {
                    ml0Var.f(canvas);
                }
            }
            for (int i2 = 0; i2 < this.l1; i2++) {
                ez2 ez2Var = this.k1[i2];
                if (ez2Var.l > this.T0) {
                    ez2Var.f(canvas);
                }
            }
            canvas.restore();
            this.Q0.c(canvas);
        }
        super.b(canvas, f);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        super.l();
        this.S0 = App.H0;
        zp2 zp2VarK = this.j.K();
        zp2VarK.v = 100.0d;
        zp2VarK.t = false;
        zp2VarK.q = false;
        zp2VarK.z = false;
        zp2VarK.y = false;
        zp2VarK.w = true;
        ut1 ut1Var = new ut1(this.a, zp2VarK);
        this.Z0 = ut1Var;
        ut1Var.g0(0.3f);
        this.b1 = this.Z0.r * 0.9f;
        Paint paint = new Paint();
        this.R0 = paint;
        paint.setColor(-8791298);
        Bitmap bitmapT = n23.t("games/fall/cloud.png");
        this.d1 = 3;
        this.c1 = new ml0[3];
        for (int i = 0; i < this.d1; i++) {
            this.c1[i] = new ml0(bitmapT);
        }
        Bitmap bitmapT2 = n23.t("coin/coin_sm.png");
        this.l1 = 6;
        this.k1 = new ez2[6];
        for (int i2 = 0; i2 < this.l1; i2++) {
            this.k1[i2] = new ez2(bitmapT2);
        }
        this.n1 = this.f * 50.0f;
        this.N0 = App.X1(xz1.N1);
        this.P0 = new c62(5);
        this.O0 = new c62();
        this.Q0 = new dz2("", 25.0f, -1, 6.0f, -16777216, this.a.z);
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.y0.o(this.x0 + ": 0");
        this.O0.g(0);
        this.Q0.o(this.N0 + ": 0/" + this.P0.d());
        float f = this.g;
        this.W0 = 6.0f * f;
        this.X0 = 0.0013f * f;
        this.Y0 = f * 12.0f;
        this.f1 = 0.0d;
        this.g1 = 2.0d;
        this.i1 = 0.5d;
        this.j1 = 0.06d;
        this.h1 = 0.5d;
        for (int i = 0; i < this.d1; i++) {
            this.c1[i].x(this.b, -this.c);
        }
        for (int i2 = 0; i2 < this.l1; i2++) {
            this.k1[i2].x(this.b, -this.c);
        }
        this.Z0.b(this.d, this.a1);
        this.Z0.h = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.o1 = null;
    }

    @Override // defpackage.g33
    public void y(SensorEvent sensorEvent) {
        int i = this.S0;
        if (i == 0) {
            this.Z0.k = (-sensorEvent.values[0]) * 3.0f;
        } else if (i == 1) {
            this.Z0.k = sensorEvent.values[1] * 3.0f;
        } else if (i == 2) {
            this.Z0.k = sensorEvent.values[0] * 3.0f;
        } else if (i == 3) {
            this.Z0.k = (-sensorEvent.values[1]) * 3.0f;
        }
        ut1 ut1Var = this.Z0;
        float f = ut1Var.k;
        if ((f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || ut1Var.d <= this.U0) && (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || ut1Var.d >= this.V0)) {
            return;
        }
        ut1Var.h = f * this.f;
    }
}
