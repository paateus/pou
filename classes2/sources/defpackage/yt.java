package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class yt extends uo0 {
    public int A1;
    public int B1;
    public double C1;
    public float D1;
    public float E1;
    public float F1;
    public float G1;
    public ez2[] H1;
    public int I1;
    public int J1;
    public double K1;
    public float L1;
    public ez2 M1;
    public Paint N0;
    public ut1 O0;
    public no0 P0;
    public float Q0;
    public float R0;
    public float S0;
    public float T0;
    public float U0;
    public float V0;
    public float W0;
    public float X0;
    public float Y0;
    public int Z0;
    public float a1;
    public float b1;
    public boolean c1;
    public boolean d1;
    public boolean e1;
    public boolean f1;
    public boolean g1;
    public float h1;
    public int i1;
    public int j1;
    public int k1;
    public bo0[] l1;
    public float m1;
    public Bitmap n1;
    public int o1;
    public int p1;
    public xt[] q1;
    public double r1;
    public int s1;
    public int t1;
    public float[] u1;
    public float v1;
    public float w1;
    public Bitmap x1;
    public Bitmap y1;
    public ez2[] z1;

    public yt(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.uo0
    public void D0(double d) {
        int i;
        xt xtVarE0;
        float f;
        int i2;
        int iRandom;
        int iRandom2;
        float f2 = this.U0;
        float f3 = this.V0;
        float f4 = f2 - f3;
        this.U0 = f4;
        lm2 lm2Var = this.P0;
        lm2Var.k = (-f4) - this.R0;
        float f5 = 2.0f;
        lm2Var.K(f3 * 2.0f);
        this.P0.L(d);
        int iFloor = (int) Math.floor(((-this.U0) - this.T0) / this.m1);
        int i3 = this.i1 + iFloor;
        while (true) {
            boolean z = false;
            if (iFloor >= i3) {
                break;
            }
            if (iFloor >= this.k1) {
                double d2 = this.r1;
                if (d > d2) {
                    this.r1 = d2 + (Math.random() * 2.0d) + 3.0d;
                    xt[] xtVarArr = this.q1;
                    int i4 = this.p1;
                    int i5 = i4 + 1;
                    this.p1 = i5;
                    xt xtVar = xtVarArr[i4];
                    if (i5 == this.o1) {
                        this.p1 = 0;
                    }
                    xtVar.b = iFloor * this.m1;
                    int iRandom3 = (int) (Math.random() * this.s1);
                    xtVar.c = this.u1[iRandom3];
                    xtVar.f = iRandom3;
                } else {
                    bo0[] bo0VarArr = this.l1;
                    int i6 = this.j1;
                    int i7 = i6 + 1;
                    this.j1 = i7;
                    bo0 bo0Var = bo0VarArr[i6];
                    if (i7 == this.i1) {
                        this.j1 = 0;
                    }
                    bo0Var.d(iFloor * this.m1);
                    if (d > this.K1) {
                        this.K1 = 1.1d + d;
                        ez2[] ez2VarArr = this.H1;
                        int i8 = this.J1;
                        int i9 = i8 + 1;
                        this.J1 = i9;
                        ez2 ez2Var = ez2VarArr[i8];
                        if (i9 == this.I1) {
                            this.J1 = 0;
                        }
                        ez2Var.k = (bo0Var.e + (bo0Var.g / f5)) - ez2Var.g;
                        iRandom = (int) (Math.random() * this.s1);
                        ez2Var.l = this.u1[iRandom] - (ez2Var.f * f5);
                        ez2 ez2Var2 = this.M1;
                        if (ez2Var2 == null || ez2Var2.k < this.P0.k) {
                            this.M1 = ez2Var;
                        }
                    } else {
                        iRandom = -1;
                    }
                    if (d > this.C1) {
                        this.C1 = 0.5d + d;
                        ez2[] ez2VarArr2 = this.z1;
                        int i10 = this.B1;
                        int i11 = i10 + 1;
                        this.B1 = i11;
                        ez2 ez2Var3 = ez2VarArr2[i10];
                        if (i11 == this.A1) {
                            this.B1 = 0;
                        }
                        double dRandom = Math.random();
                        float f6 = this.E1;
                        f = f5;
                        i2 = iFloor;
                        if (dRandom < f6 && this.r1 - d < 1.0d) {
                            z = true;
                        }
                        if (z && f6 < this.G1) {
                            this.E1 = f6 + this.F1;
                        }
                        ez2Var3.q(z ? this.y1 : this.x1);
                        ez2Var3.k = bo0Var.e + (bo0Var.g / f);
                        do {
                            iRandom2 = (int) (Math.random() * this.s1);
                        } while (iRandom2 == iRandom);
                        ez2Var3.l = this.u1[iRandom2] - ez2Var3.f;
                        if (z) {
                            ez2Var3.p = this.f * (-5.0f);
                            ez2Var3.B = -5.0f;
                        } else {
                            ez2Var3.y = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            ez2Var3.B = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            ez2Var3.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        }
                    }
                }
                f = f5;
                i2 = iFloor;
            } else {
                f = f5;
                i2 = iFloor;
            }
            iFloor = i2 + 1;
            f5 = f;
        }
        this.k1 = i3;
        bo0 bo0VarG0 = G0();
        boolean z2 = this.c1;
        if (bo0VarG0 == null) {
            if (!z2) {
                lm2 lm2Var2 = this.P0;
                if (Math.abs(lm2Var2.l - lm2Var2.n) < this.w1 && H0() == null && ((xtVarE0 = E0()) == null || xtVarE0.c > this.P0.l)) {
                    this.c1 = true;
                    lm2 lm2Var3 = this.P0;
                    lm2Var3.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    this.f1 = false;
                    if (xtVarE0 != null) {
                        int i12 = xtVarE0.f;
                        this.t1 = i12;
                        float f7 = this.u1[i12];
                        this.v1 = f7;
                        lm2Var3.n = f7;
                    }
                }
            }
        } else if (z2 && !this.e1) {
            int i13 = 0;
            while (true) {
                i = this.s1;
                if (i13 >= i) {
                    break;
                }
                lm2 lm2Var4 = this.P0;
                float f8 = lm2Var4.l;
                float f9 = this.u1[i13];
                if (f8 < f9) {
                    this.t1 = i13;
                    this.v1 = f9;
                    lm2Var4.n = f9;
                    break;
                }
                i13++;
            }
            if (i13 == i) {
                this.d1 = true;
            }
        }
        boolean z3 = this.c1;
        lm2 lm2Var5 = this.P0;
        if (z3) {
            boolean z4 = lm2Var5.l < this.v1;
            lm2Var5.q += this.a1;
            lm2Var5.G();
            if (!this.e1 && z4) {
                lm2 lm2Var6 = this.P0;
                float f10 = lm2Var6.l;
                float f11 = this.v1;
                if (f10 >= f11) {
                    lm2Var6.l = f11;
                    this.c1 = false;
                    this.f1 = true;
                }
            }
            if (this.P0.l > this.b1) {
                a0(false, this.a.getString(xz1.B1));
            }
        } else {
            if (lm2Var5.l != lm2Var5.n) {
                lm2Var5.H();
                lm2 lm2Var7 = this.P0;
                if (Math.abs(lm2Var7.l - lm2Var7.n) < this.f) {
                    lm2 lm2Var8 = this.P0;
                    lm2Var8.l = lm2Var8.n;
                    lm2Var8.z = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
            }
            lm2 lm2Var9 = this.P0;
            lm2Var9.z = ((lm2Var9.n - lm2Var9.l) * 0.5f) / this.f;
        }
        this.P0.D();
        for (ez2 ez2Var4 : this.H1) {
            if (ez2Var4.d(this.P0.i(), this.P0.j()) < this.L1) {
                W(1);
                d(this.T0 + this.U0 + ez2Var4.k, ez2Var4.l);
                if (ez2Var4 == this.M1) {
                    this.M1 = null;
                }
                ez2Var4.k = -this.b;
                this.a.m.d(ap2.p);
                this.O0.a();
            }
        }
        lm2 lm2Var10 = this.P0;
        float f12 = lm2Var10.k + this.R0;
        float f13 = lm2Var10.l - this.S0;
        for (ez2 ez2Var5 : this.z1) {
            if (ez2Var5.p != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ez2Var5.F();
                ez2Var5.D();
            }
            if (!this.e1) {
                float f14 = ez2Var5.k;
                if (f14 < f12 && f12 < f14 + this.D1) {
                    float f15 = ez2Var5.l;
                    if (f15 < f13 && f13 < f15 + ez2Var5.f) {
                        this.c1 = true;
                        this.f1 = false;
                        lm2 lm2Var11 = this.P0;
                        lm2Var11.q = this.f * 10.0f;
                        lm2Var11.z = 20.0f;
                        this.e1 = true;
                        this.a.m.d(ap2.f);
                    }
                }
            }
        }
        float f16 = this.Y0 + (this.V0 / (this.g * 10.0f));
        this.Y0 = f16;
        if (f16 / 10.0f != this.Z0) {
            int i14 = (int) (f16 / 10.0f);
            this.Z0 = i14;
            this.v0.g(i14);
            this.y0.o(this.x0 + ": " + this.Z0);
        }
        float f17 = this.V0;
        if (f17 < this.X0) {
            this.V0 = f17 + this.W0;
        }
        ez2 ez2Var6 = this.M1;
        ut1 ut1Var = this.O0;
        if (ez2Var6 == null) {
            ut1Var.z(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else {
            ut1Var.z((-this.P0.k) + ez2Var6.i(), (-this.P0.l) + this.M1.j());
        }
    }

    public final xt E0() {
        xt xtVar = null;
        for (xt xtVar2 : this.q1) {
            float f = xtVar2.b;
            float f2 = this.U0;
            if (f < (-f2) && (-f2) < f + xtVar2.d) {
                float f3 = xtVar2.c;
                if (f3 >= this.P0.l && (xtVar == null || f3 < xtVar.c)) {
                    xtVar = xtVar2;
                }
            }
        }
        return xtVar;
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        this.T0 = this.b * 0.15f;
        float f = this.c;
        float f2 = this.f;
        this.b1 = (200.0f * f2) + f;
        float[] fArr = this.u1;
        fArr[0] = f - (320.0f * f2);
        fArr[1] = f - (170.0f * f2);
        fArr[2] = f - (f2 * 20.0f);
        for (bo0 bo0Var : this.l1) {
            bo0Var.f = this.u1[0];
        }
    }

    public final int F0() {
        for (int i = 0; i < this.s1; i++) {
            float f = this.u1[i];
            float f2 = this.P0.l;
            if (f2 < f || f2 - f < this.w1) {
                return i;
            }
        }
        return -1;
    }

    public final bo0 G0() {
        for (bo0 bo0Var : this.l1) {
            float f = bo0Var.e;
            float f2 = this.U0;
            if (f < (-f2) && (-f2) < f + bo0Var.g) {
                return bo0Var;
            }
        }
        return null;
    }

    public final xt H0() {
        for (xt xtVar : this.q1) {
            float f = xtVar.b;
            float f2 = this.U0;
            if (f < (-f2) && (-f2) < f + xtVar.d && xtVar.c == this.v1) {
                return xtVar;
            }
        }
        return null;
    }

    public final void I0() {
        int iF0 = F0();
        if (iF0 < this.s1 - 1) {
            int i = iF0 + 1;
            this.t1 = i;
            float f = this.u1[i];
            this.v1 = f;
            this.P0.n = f;
            this.a.m.d(Math.random() > 0.5d ? ap2.r : ap2.s);
            this.c1 = false;
            this.f1 = true;
        }
    }

    public final void J0() {
        int iF0 = F0();
        if (iF0 > 0) {
            int i = iF0 - 1;
            this.t1 = i;
            float f = this.u1[i];
            this.v1 = f;
            this.P0.n = f;
            this.a.m.d(Math.random() > 0.5d ? ap2.r : ap2.s);
            this.c1 = false;
            this.f1 = true;
        }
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
            canvas.save();
            canvas.translate((this.T0 + this.U0) - (this.V0 * f), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            for (bo0 bo0Var : this.l1) {
                bo0Var.a(canvas);
            }
            for (xt xtVar : this.q1) {
                xtVar.a(canvas);
            }
            for (ez2 ez2Var : this.z1) {
                ez2Var.f(canvas);
            }
            for (ez2 ez2Var2 : this.H1) {
                ez2Var2.f(canvas);
            }
            canvas.save();
            canvas.translate(this.V0 * f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            this.P0.f(canvas);
            canvas.restore();
            canvas.restore();
        }
        super.b(canvas, f);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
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
        this.Q0 = 0.42f;
        zp2 zp2Var = this.j;
        this.P0 = new no0(0.42f, zp2Var.p0.d, zp2Var.q0.d, this.O0);
        float fU = pm2.u();
        float f = this.f;
        this.R0 = fU * f * this.Q0;
        this.S0 = f * 10.0f;
        this.P0.o = 5.0f;
        this.s1 = 3;
        this.u1 = new float[3];
        this.w1 = f * 10.0f;
        this.n1 = n23.t("games/cliffdash/ground.png");
        this.m1 = 200.0f * this.g;
        int iCeil = (int) Math.ceil(((r0 * 800.0f) / r3) + 2.0f);
        this.i1 = iCeil;
        this.l1 = new bo0[iCeil];
        for (int i = 0; i < this.i1; i++) {
            bo0 bo0Var = new bo0(this.n1, true);
            bo0Var.g = (float) Math.ceil(this.m1);
            this.l1[i] = bo0Var;
        }
        this.o1 = 2;
        this.q1 = new xt[2];
        for (int i2 = 0; i2 < this.o1; i2++) {
            xt xtVar = new xt();
            xtVar.d = (float) Math.ceil(this.m1);
            this.q1[i2] = xtVar;
        }
        this.x1 = n23.t("games/cliff/rock.png");
        this.y1 = n23.t("games/cliffdash/hayroll.png");
        this.A1 = 5;
        this.z1 = new ez2[5];
        for (int i3 = 0; i3 < this.A1; i3++) {
            this.z1[i3] = new ez2(null);
        }
        this.D1 = this.f * 30.0f;
        this.F1 = 0.05f;
        this.G1 = 1.0f;
        Bitmap bitmapT = n23.t("coin/coin_sm.png");
        this.I1 = 3;
        this.H1 = new ez2[3];
        for (int i4 = 0; i4 < this.I1; i4++) {
            this.H1[i4] = new ez2(bitmapT);
        }
        float f2 = this.f;
        this.L1 = f2 * 50.0f;
        this.a1 = 0.6f * f2;
        this.h1 = f2 * 50.0f;
    }

    @Override // defpackage.g33
    public boolean s(int i, float f, float f2) {
        if (!super.s(i, f, f2) && this.b0 == null && this.f1) {
            this.g1 = true;
        }
        return true;
    }

    @Override // defpackage.g33
    public boolean t(int i, float f, float f2, float f3, float f4) {
        if (super.t(i, f, f2, f3, f4) || this.b0 != null || !this.g1 || this.e1) {
            return true;
        }
        if (f4 > f2) {
            I0();
            this.g1 = false;
            return true;
        }
        J0();
        this.g1 = false;
        return true;
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.y0.o(this.x0 + ": 0");
        this.Z0 = 0;
        this.Y0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.U0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f = this.g;
        this.V0 = 10.0f * f;
        this.W0 = 3.0E-4f * f;
        this.X0 = f * 20.0f;
        this.c1 = false;
        this.f1 = true;
        this.g1 = false;
        this.e1 = false;
        this.d1 = false;
        int i = this.s1 / 2;
        this.t1 = i;
        float f2 = this.u1[i];
        this.v1 = f2;
        this.P0.x(-this.R0, f2);
        for (bo0 bo0Var : this.l1) {
            bo0Var.e = -this.b;
        }
        this.k1 = -1;
        for (xt xtVar : this.q1) {
            xtVar.b = -this.b;
        }
        this.r1 = (Math.random() * 2.0d) + 3.0d;
        for (ez2 ez2Var : this.z1) {
            ez2Var.k = -this.b;
        }
        this.C1 = 0.5d;
        this.E1 = 0.1f;
        for (ez2 ez2Var2 : this.H1) {
            ez2Var2.k = -this.b;
        }
        this.K1 = 0.1d;
        this.M1 = null;
    }

    @Override // defpackage.g33
    public boolean x(int i, float f, float f2, float f3, float f4, float f5, float f6) {
        if (super.x(i, f, f2, f3, f4, f5, f6) || this.b0 != null || !this.g1 || this.e1) {
            return true;
        }
        float f7 = f4 - f2;
        float f8 = this.h1;
        if (f7 > f8) {
            I0();
            this.g1 = false;
            return true;
        }
        if (f2 - f4 <= f8) {
            return true;
        }
        J0();
        this.g1 = false;
        return true;
    }
}
