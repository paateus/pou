package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ru extends uo0 {
    public double A1;
    public ez2 B1;
    public Paint N0;
    public ut1 O0;
    public float P0;
    public float Q0;
    public float R0;
    public float S0;
    public float T0;
    public float U0;
    public float V0;
    public int W0;
    public boolean X0;
    public int Y0;
    public int Z0;
    public ez2[] a1;
    public ez2[] b1;
    public float c1;
    public float d1;
    public float e1;
    public float f1;
    public ez2 g1;
    public float h1;
    public float i1;
    public float j1;
    public float[] k1;
    public float l1;
    public float m1;
    public float n1;
    public double o1;
    public ez2[] p1;
    public int q1;
    public int r1;
    public float s1;
    public float t1;
    public double u1;
    public ez2 v1;
    public float w1;
    public float x1;
    public double y1;
    public boolean z1;

    public ru(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.g33
    public boolean C(int i, float f, float f2) {
        if (super.C(i, f, f2) || this.b0 != null) {
            return true;
        }
        this.X0 = false;
        return true;
    }

    @Override // defpackage.uo0
    public void D0(double d) {
        ut1 ut1Var = this.O0;
        float f = ut1Var.i + this.U0;
        ut1Var.i = f;
        if (this.X0) {
            ut1Var.i = f - this.V0;
        }
        ut1Var.u0();
        this.e1 -= this.T0;
        while (true) {
            float f2 = this.e1;
            float f3 = this.f1;
            float f4 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            if (f2 > f3) {
                break;
            }
            int i = this.Z0;
            int i2 = i + 1;
            this.Z0 = i2;
            if (i2 == this.Y0) {
                this.Z0 = 0;
            }
            float[] fArr = this.k1;
            float f5 = this.h1;
            fArr[i] = f5;
            ez2 ez2Var = this.a1[i];
            ez2 ez2Var2 = this.g1;
            if (ez2Var2 != null) {
                f4 = ez2Var2.k + this.c1;
            }
            ez2Var.x(f4, this.e + (f5 / 2.0f) + this.l1);
            this.b1[i].x(ez2Var.k, (ez2Var.l - this.h1) - this.d1);
            this.g1 = ez2Var;
            float f6 = ez2Var.k + this.c1;
            this.e1 = f6;
            if (d > this.u1) {
                this.u1 = 2.0d + d;
                ez2[] ez2VarArr = this.p1;
                int i3 = this.r1;
                int i4 = i3 + 1;
                this.r1 = i4;
                ez2 ez2Var3 = ez2VarArr[i3];
                if (i4 == this.q1) {
                    this.r1 = 0;
                }
                float f7 = ez2Var.l;
                float f8 = this.h1;
                ez2Var3.x(f6, ((f7 - (f8 * 0.1f)) - ((f8 * 0.8f) * ((float) Math.random()))) - ez2Var3.h);
                if (this.B1 == null) {
                    this.B1 = ez2Var3;
                }
            }
            if (d > this.y1) {
                this.y1 = 20.0d + d;
                ez2 ez2Var4 = this.v1;
                float f9 = this.e1;
                float f10 = ez2Var.l;
                float f11 = this.h1;
                ez2Var4.x(f9, ((f10 - (0.1f * f11)) - ((f11 * 0.8f) * ((float) Math.random()))) - this.v1.h);
                if (this.B1 == null) {
                    this.B1 = this.v1;
                }
            }
        }
        float f12 = this.h1;
        if (f12 > this.i1) {
            this.h1 = f12 - this.j1;
        }
        float f13 = this.l1 + this.m1;
        this.l1 = f13;
        if (d > this.o1 || Math.abs(f13) > this.n1) {
            float f14 = this.l1;
            float f15 = this.n1;
            if (f14 < (-f15)) {
                this.l1 = -f15;
            } else if (f14 > f15) {
                this.l1 = f15;
            }
            this.m1 = ((((float) Math.random()) * 4.0f) - 2.0f) * this.f;
            this.o1 = 1.0d + d + (Math.random() * 3.0d);
        }
        for (int i5 = 0; i5 < this.Y0; i5++) {
            ez2 ez2Var5 = this.a1[i5];
            float f16 = ez2Var5.k;
            float f17 = this.T0;
            ez2Var5.k = f16 - f17;
            this.b1[i5].k -= f17;
            float f18 = ez2Var5.k;
            float f19 = this.P0;
            if (f18 < f19 && f19 < f18 + this.c1) {
                float f20 = this.O0.e;
                float f21 = this.Q0;
                float f22 = f20 + f21;
                float f23 = ez2Var5.l;
                if (f22 > f23 || f20 - f21 < f23 - this.k1[i5]) {
                    a0(false, this.a.getResources().getString(xz1.J1));
                    this.a.m.d(ap2.e);
                    return;
                }
            }
        }
        for (int i6 = 0; i6 < this.q1; i6++) {
            ez2 ez2Var6 = this.p1[i6];
            float f24 = ez2Var6.k;
            if (f24 > this.t1) {
                ez2Var6.k = f24 - this.T0;
                ut1 ut1Var2 = this.O0;
                if (ed1.a(ut1Var2.d, ut1Var2.e, ez2Var6.i(), ez2Var6.j()) < this.s1) {
                    if (ez2Var6 == this.B1) {
                        this.O0.z(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        this.B1 = null;
                    }
                    W(1);
                    d(ez2Var6.k, ez2Var6.l);
                    ez2Var6.k = -this.b;
                    this.a.m.d(ap2.p);
                    this.O0.a();
                } else if (ez2Var6.k < this.P0 && ez2Var6 == this.B1) {
                    this.O0.z(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    this.B1 = null;
                }
            }
        }
        ez2 ez2Var7 = this.v1;
        float f25 = ez2Var7.k;
        if (f25 > this.x1) {
            ez2Var7.k = f25 - this.T0;
            ut1 ut1Var3 = this.O0;
            double dA = ed1.a(ut1Var3.d, ut1Var3.e, ez2Var7.i(), this.v1.j());
            double d2 = this.w1;
            ez2 ez2Var8 = this.v1;
            if (dA < d2) {
                if (ez2Var8 == this.B1) {
                    this.O0.z(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    this.B1 = null;
                }
                E0(true);
                this.A1 = 4.0d + d;
                this.v1.k = -this.b;
                this.a.m.d(ap2.A);
                this.O0.a();
            } else if (ez2Var8.k < this.P0 && ez2Var8 == this.B1) {
                this.O0.z(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                this.B1 = null;
            }
        }
        float f26 = this.R0 + this.S0;
        this.R0 = f26;
        if (f26 / 10.0f != this.W0) {
            int i7 = (int) (f26 / 10.0f);
            this.W0 = i7;
            this.v0.g(i7);
            this.y0.o(this.x0 + ": " + this.W0);
        }
        if (this.z1 && d > this.A1) {
            E0(false);
        }
        ez2 ez2Var9 = this.B1;
        ut1 ut1Var4 = this.O0;
        if (ez2Var9 == null) {
            ut1Var4.z(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else {
            ut1Var4.z(ez2Var9.i(), this.B1.j());
        }
    }

    public final void E0(boolean z) {
        this.z1 = z;
        this.T0 = (z ? 2.5f : 5.0f) * this.g;
        this.S0 = z ? 0.25f : 0.5f;
        this.N0.setColor(z ? -99853 : -8791298);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        float f = this.b;
        this.P0 = 0.4f * f;
        this.f1 = f + (this.c1 / 2.0f);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void K(double d) {
        super.K(d);
        this.O0.o0(d);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.N0);
        if (this.b0 == null) {
            this.O0.e(canvas, f);
            canvas.save();
            canvas.translate((-this.T0) * f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            for (int i = 0; i < this.Y0; i++) {
                this.a1[i].f(canvas);
                this.b1[i].f(canvas);
            }
            for (int i2 = 0; i2 < this.q1; i2++) {
                ez2 ez2Var = this.p1[i2];
                if (ez2Var.k > this.t1) {
                    ez2Var.f(canvas);
                }
            }
            ez2 ez2Var2 = this.v1;
            if (ez2Var2.k > this.x1) {
                ez2Var2.f(canvas);
            }
            canvas.restore();
        }
        super.b(canvas, f);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        int i;
        int i2;
        super.l();
        Paint paint = new Paint();
        this.N0 = paint;
        paint.setColor(-8791298);
        zp2 zp2VarK = this.j.K();
        zp2VarK.v = 100.0d;
        zp2VarK.t = false;
        zp2VarK.q = false;
        zp2VarK.z = false;
        zp2VarK.y = false;
        zp2VarK.w = true;
        ut1 ut1Var = new ut1(this.a, zp2VarK);
        this.O0 = ut1Var;
        ut1Var.g0(0.2f);
        float f = this.f;
        this.Q0 = 10.0f * f;
        float f2 = this.g * 80.0f;
        this.c1 = f2;
        this.d1 = 250.0f * f;
        float f3 = f * 20.0f;
        int iCeil = (int) Math.ceil(f2);
        int iCeil2 = (int) Math.ceil(this.d1);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Path path = new Path();
        path.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f3);
        float f4 = iCeil;
        path.cubicTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f4, f3);
        float f5 = iCeil2;
        path.lineTo(f4, f5);
        path.lineTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f5);
        path.close();
        Paint paint2 = new Paint(1);
        paint2.setColor(-1);
        paint2.setAlpha(200);
        canvas.drawPath(path, paint2);
        this.Y0 = 12;
        this.a1 = new ez2[12];
        int i3 = 0;
        while (true) {
            i = this.Y0;
            if (i3 >= i) {
                break;
            }
            this.a1[i3] = new ez2(bitmapCreateBitmap);
            i3++;
        }
        this.b1 = new ez2[i];
        int i4 = 0;
        while (true) {
            i2 = this.Y0;
            if (i4 >= i2) {
                break;
            }
            ez2 ez2Var = new ez2(bitmapCreateBitmap);
            ez2Var.t = -1.0f;
            this.b1[i4] = ez2Var;
            i4++;
        }
        this.k1 = new float[i2];
        float f6 = this.f;
        this.i1 = 120.0f * f6;
        this.j1 = 0.1f * f6;
        this.n1 = f6 * 50.0f;
        Bitmap bitmapT = n23.t("coin/coin_sm.png");
        this.q1 = 3;
        this.p1 = new ez2[3];
        for (int i5 = 0; i5 < this.q1; i5++) {
            this.p1[i5] = new ez2(bitmapT);
        }
        this.s1 = this.f * 40.0f;
        this.t1 = -this.p1[0].e;
        ez2 ez2Var2 = new ez2(n23.t("games/fall/clock.png"));
        this.v1 = ez2Var2;
        this.w1 = this.f * 40.0f;
        this.x1 = -ez2Var2.e;
    }

    @Override // defpackage.g33
    public boolean s(int i, float f, float f2) {
        if (!super.s(i, f, f2) && this.b0 == null && f2 > this.o) {
            this.X0 = true;
        }
        return true;
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.W0 = 0;
        this.R0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.y0.o(this.x0 + ": 0");
        float f = this.f;
        this.U0 = 0.15f * f;
        this.V0 = f * 0.3f;
        E0(false);
        this.X0 = false;
        ut1 ut1Var = this.O0;
        ut1Var.i = this.V0 * (-8.0f);
        ut1Var.b(this.P0 - ut1Var.r, this.c / 2.0f);
        this.e1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.h1 = this.f * 400.0f;
        this.l1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.o1 = 0.0d;
        for (int i = 0; i < this.Y0; i++) {
            ez2 ez2Var = this.a1[i];
            ez2 ez2Var2 = this.b1[i];
            float f2 = -this.b;
            ez2Var2.k = f2;
            ez2Var.k = f2;
        }
        this.g1 = null;
        this.u1 = 1.0d;
        for (int i2 = 0; i2 < this.q1; i2++) {
            this.p1[i2].k = -this.b;
        }
        this.y1 = 20.0d;
        ez2 ez2Var3 = this.v1;
        float f3 = this.b;
        ez2Var3.k = -f3;
        this.B1 = null;
        this.O0.z(f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }
}
