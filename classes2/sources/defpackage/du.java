package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class du extends uo0 {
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
    public float Z0;
    public float a1;
    public int b1;
    public int c1;
    public boolean d1;
    public boolean e1;
    public double f1;
    public int g1;
    public int h1;
    public cu[] i1;
    public int j1;
    public int k1;
    public int[] l1;
    public int[] m1;
    public int[] n1;
    public float o1;
    public float p1;
    public boolean q1;
    public ez2 r1;
    public float s1;
    public ez2[] t1;
    public int u1;
    public int v1;
    public float w1;
    public double x1;
    public ez2 y1;
    public ez2 z1;

    public du(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.g33
    public boolean C(int i, float f, float f2) {
        if (super.C(i, f, f2) || this.b0 != null || !this.d1) {
            return true;
        }
        this.d1 = false;
        return true;
    }

    @Override // defpackage.uo0
    public void D0(double d) {
        if (this.e1) {
            lm2 lm2Var = this.P0;
            float f = lm2Var.q + this.Z0;
            lm2Var.q = f;
            if (this.d1) {
                lm2Var.q = f - this.a1;
                if (d > this.f1 + 1.0d) {
                    this.d1 = false;
                }
            }
            lm2Var.C();
        }
        lm2 lm2Var2 = this.P0;
        float f2 = lm2Var2.q;
        if (f2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            if (lm2Var2.z != 10.0f) {
                lm2Var2.z = 10.0f;
            }
        } else if (f2 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && lm2Var2.z != -10.0f) {
            lm2Var2.z = -10.0f;
        }
        lm2Var2.D();
        this.P0.K(this.W0 * 2.0f);
        this.P0.L(d);
        if (this.V0 > this.o1) {
            int i = this.h1;
            int i2 = i + 1;
            this.h1 = i2;
            if (i2 == this.g1) {
                this.h1 = 0;
            }
            float fRandom = ((int) (Math.random() * (this.q1 ? 3 : 4))) + 1;
            this.q1 = fRandom == 4.0f;
            float fRandom2 = ((int) (Math.random() * 6.0d)) + 1;
            cu cuVar = this.i1[i];
            float f3 = 200.0f * fRandom * this.g;
            cuVar.d = f3;
            float f4 = this.f;
            float f5 = (90.0f * f4) + (fRandom2 * 10.0f * f4);
            cuVar.e = f5;
            float f6 = this.b;
            cuVar.b = f6;
            float f7 = this.c - f5;
            cuVar.c = f7;
            if (this.q1) {
                ez2 ez2Var = this.r1;
                ez2Var.k = (f6 + (f3 / 2.0f)) - (ez2Var.e / 2.0f);
                ez2Var.l = f7 - ez2Var.f;
            }
            int i3 = this.k1 + 1;
            this.k1 = i3;
            if (i3 == this.j1) {
                this.k1 = 0;
            }
            this.o1 = this.V0 + (fRandom * 20.0f) + ((Math.random() > 0.8d ? 2 : 1) * 6 * 0.7f * (this.W0 / this.g));
            if (d > this.x1) {
                this.x1 = d + 1.8d;
                ez2[] ez2VarArr = this.t1;
                int i4 = this.v1;
                int i5 = i4 + 1;
                this.v1 = i5;
                ez2 ez2Var2 = ez2VarArr[i4];
                if (i5 == this.u1) {
                    this.v1 = 0;
                }
                ez2Var2.k = (cuVar.b + (cuVar.d / 2.0f)) - (ez2Var2.e / 2.0f);
                ez2Var2.l = (this.q1 ? this.r1.l : cuVar.c) - (ez2Var2.f * 2.0f);
                if (this.z1 == null) {
                    this.z1 = ez2Var2;
                }
            }
        }
        boolean z = true;
        for (cu cuVar2 : this.i1) {
            float f8 = cuVar2.b;
            float f9 = cuVar2.d;
            if (f8 > (-f9)) {
                float f10 = f8 - this.W0;
                cuVar2.b = f10;
                if (this.R0 > f10 && this.S0 < f10 + f9) {
                    lm2 lm2Var3 = this.P0;
                    float f11 = lm2Var3.l;
                    float f12 = cuVar2.c;
                    if (f11 == f12) {
                        z = false;
                    } else if (f11 <= f12) {
                        continue;
                    } else if (f11 > this.p1 + f12) {
                        a0(false, this.a.getResources().getString(xz1.L1));
                        return;
                    } else if (this.e1) {
                        this.e1 = false;
                        lm2Var3.l = f12;
                        lm2Var3.z = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        lm2Var3.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        this.c1 = 2;
                        z = false;
                    }
                }
            }
        }
        ez2 ez2Var3 = this.r1;
        float f13 = ez2Var3.k;
        if (f13 > this.s1) {
            float f14 = f13 - this.W0;
            ez2Var3.k = f14;
            if (this.R0 > f14 && this.S0 < f14 + ez2Var3.e) {
                lm2 lm2Var4 = this.P0;
                float f15 = lm2Var4.l;
                float f16 = ez2Var3.l;
                if (f15 == f16) {
                    z = false;
                } else if (f15 > f16) {
                    if (f15 > this.p1 + f16) {
                        a0(false, this.a.getResources().getString(xz1.K1));
                        return;
                    } else if (this.e1) {
                        this.e1 = false;
                        lm2Var4.l = f16;
                        lm2Var4.z = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        lm2Var4.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        this.c1 = 2;
                        z = false;
                    }
                }
            }
        }
        if (!this.e1 && z) {
            this.e1 = true;
        }
        if (z && this.P0.l > this.U0) {
            a0(false, this.a.getResources().getString(xz1.B1));
            return;
        }
        for (int i6 = 0; i6 < this.u1; i6++) {
            ez2 ez2Var4 = this.t1[i6];
            float f17 = ez2Var4.k;
            if (f17 > this.w1) {
                float f18 = f17 - this.W0;
                ez2Var4.k = f18;
                float f19 = this.R0;
                if (f19 > f18 && this.S0 < ez2Var4.e + f18) {
                    lm2 lm2Var5 = this.P0;
                    if (lm2Var5.l + lm2Var5.f > ez2Var4.l) {
                        if (ez2Var4 == this.z1) {
                            this.O0.z(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                            this.z1 = null;
                        }
                        W(1);
                        d(ez2Var4.k, ez2Var4.l);
                        ez2Var4.k = this.w1;
                        this.a.m.d(ap2.p);
                        this.O0.a();
                    }
                } else if (ez2Var4 == this.z1 && f18 < f19) {
                    this.O0.z(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    this.z1 = null;
                }
            }
        }
        ez2 ez2Var5 = this.y1;
        float f20 = ez2Var5.k;
        float f21 = this.W0;
        float f22 = f20 - (f21 / 5.0f);
        ez2Var5.k = f22;
        if (f22 < (-ez2Var5.e)) {
            ez2Var5.k = this.b;
        }
        float f23 = this.V0 + (f21 / (this.g * 10.0f));
        this.V0 = f23;
        if (f23 / 10.0f != this.b1) {
            int i7 = (int) (f23 / 10.0f);
            this.b1 = i7;
            this.v0.g(i7);
            this.y0.o(this.x0 + ": " + this.b1);
        }
        float f24 = this.W0;
        if (f24 < this.Y0) {
            this.W0 = f24 + this.X0;
        }
        ez2 ez2Var6 = this.z1;
        ut1 ut1Var = this.O0;
        if (ez2Var6 == null) {
            ut1Var.z(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else {
            ut1Var.z(ez2Var6.i(), (this.z1.l - this.P0.l) - (this.f * 10.0f));
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        float f = this.b * 0.2f;
        this.R0 = f;
        this.S0 = f - this.T0;
        this.U0 = this.c + (this.f * 200.0f);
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
            this.y1.f(canvas);
            canvas.save();
            canvas.translate((-this.W0) * f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            for (cu cuVar : this.i1) {
                if (cuVar.b > (-cuVar.d)) {
                    cuVar.a(canvas);
                }
            }
            ez2 ez2Var = this.r1;
            if (ez2Var.k > this.s1) {
                ez2Var.f(canvas);
            }
            for (ez2 ez2Var2 : this.t1) {
                if (ez2Var2.k > this.w1) {
                    ez2Var2.f(canvas);
                }
            }
            canvas.restore();
            this.P0.g(canvas, f);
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
        this.T0 = this.g * 50.0f;
        Bitmap bitmapT = n23.t("games/cliff/ground.png");
        Paint paint2 = new Paint(1);
        if (bitmapT != null) {
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            paint2.setShader(new BitmapShader(bitmapT, tileMode, tileMode));
        } else {
            paint2.setColor(-11264);
        }
        this.g1 = 3;
        this.i1 = new cu[3];
        for (int i = 0; i < this.g1; i++) {
            this.i1[i] = new cu(paint2);
        }
        this.p1 = this.f * 30.0f;
        this.n1 = new int[]{1, 2, 1, 4, 2, 1, 3, 2, 3, 4, 2, 1, 2, 2, 3, 2, 3, 2, 4, 1, 2, 2, 2, 4, 3, 2, 2, 4, 2, 3, 3};
        int[] iArr = {1, 2, 3, 1, 2, 6, 4, 1, 3, 1, 4, 5, 8, 3, 1, 6, 4, 2, 1, 3, 1, 4, 5, 6, 3, 1, 4, 5, 2, 2, 3};
        this.l1 = iArr;
        this.m1 = new int[]{1, 1, 1, 1, 1, 1, 2, 1, 1, 1, 1, 1, 1, 1, 2, 1, 1, 2, 1, 1, 1, 2, 1, 1, 1, 2, 1, 1, 1, 1, 2};
        this.j1 = iArr.length;
        ez2 ez2Var = new ez2(n23.t("games/cliff/rock.png"));
        this.r1 = ez2Var;
        this.s1 = -ez2Var.e;
        Bitmap bitmapT2 = n23.t("coin/coin_sm.png");
        this.u1 = 3;
        this.t1 = new ez2[3];
        int i2 = 0;
        while (true) {
            int i3 = this.u1;
            ez2[] ez2VarArr = this.t1;
            if (i2 >= i3) {
                this.w1 = -ez2VarArr[0].e;
                this.y1 = new ez2(n23.t("games/fall/cloud.png"));
                return;
            } else {
                ez2VarArr[i2] = new ez2(bitmapT2);
                i2++;
            }
        }
    }

    @Override // defpackage.g33
    public boolean s(int i, float f, float f2) {
        int i2;
        if (!super.s(i, f, f2) && this.b0 == null && f2 > this.o && (i2 = this.c1) > 0) {
            this.c1 = i2 - 1;
            this.P0.q = this.f * (-10.0f);
            this.f1 = this.m0;
            this.d1 = true;
            this.e1 = true;
            this.a.m.d(Math.random() > 0.5d ? ap2.r : ap2.s);
        }
        return true;
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.b1 = 0;
        this.V0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.y0.o(this.x0 + ": 0");
        float f = this.g;
        this.W0 = 5.0f * f;
        this.X0 = 0.003f * f;
        this.Y0 = f * 25.0f;
        float f2 = this.f;
        this.Z0 = 0.6f * f2;
        this.a1 = f2 * 0.3f;
        this.d1 = false;
        this.e1 = true;
        this.c1 = 0;
        this.P0.x(this.S0 + (this.T0 / 2.0f), this.c / 2.0f);
        this.k1 = 0;
        this.o1 = (((int) (Math.random() * 2.0d)) + 1) * 6 * 0.7f * (this.W0 / this.g);
        for (cu cuVar : this.i1) {
            cuVar.b = -1.0f;
            cuVar.d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        this.q1 = false;
        this.h1 = 1;
        cu cuVar2 = this.i1[0];
        cuVar2.d = this.g * 800.0f;
        float f3 = this.f * 80.0f;
        cuVar2.e = f3;
        cuVar2.b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        cuVar2.c = this.c - f3;
        this.r1.k = this.s1;
        this.x1 = 1.0d;
        for (int i = 0; i < this.u1; i++) {
            this.t1[i].k = -this.b;
        }
        this.z1 = null;
        this.O0.z(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.y1.s(this.d, this.e * 0.7f);
    }
}
