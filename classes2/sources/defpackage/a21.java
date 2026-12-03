package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class a21 extends uo0 {
    public bo0 A1;
    public float B1;
    public float C1;
    public ez2 D1;
    public float E1;
    public float F1;
    public ez2 G1;
    public Paint N0;
    public ut1 O0;
    public float P0;
    public float Q0;
    public z11 R0;
    public boolean S0;
    public boolean T0;
    public boolean U0;
    public double V0;
    public c62 W0;
    public float X0;
    public float Y0;
    public float Z0;
    public float a1;
    public float b1;
    public boolean c1;
    public int d1;
    public int e1;
    public ez2[] f1;
    public ez2[] g1;
    public float h1;
    public float i1;
    public float j1;
    public float k1;
    public c62 l1;
    public float m1;
    public int n1;
    public int o1;
    public int p1;
    public ArrayList q1;
    public ez2[] r1;
    public int s1;
    public int t1;
    public float u1;
    public float v1;
    public ez2 w1;
    public Bitmap x1;
    public bo0 y1;
    public bo0 z1;

    public a21(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.uo0
    public void D0(double d) {
        boolean z = this.C0;
        if (!z || this.D0) {
            E0(z);
        }
        if (this.S0) {
            float f = this.Y0 - this.Z0;
            this.Y0 = f;
            bo0 bo0Var = this.z1;
            float f2 = bo0Var.e;
            float f3 = this.X0;
            float f4 = (-f) - f3;
            bo0 bo0Var2 = this.y1;
            if (f2 < f4) {
                bo0Var2.d(f2);
                this.z1.d(this.y1.e + this.b);
            } else {
                float f5 = bo0Var2.e;
                if (f5 > (-f) - f3) {
                    bo0Var.d(f5);
                    this.y1.d(this.z1.e - this.b);
                }
            }
            if (!this.T0) {
                ez2 ez2Var = null;
                for (ez2 ez2Var2 : this.f1) {
                    if (this.O0.d < ez2Var2.i() && (ez2Var == null || ez2Var2.k < ez2Var.k)) {
                        ez2Var = ez2Var2;
                    }
                }
                ut1 ut1Var = this.O0;
                float f6 = ut1Var.d + this.Z0;
                ut1Var.d = f6;
                if (ez2Var != null && f6 >= ez2Var.i()) {
                    this.W0.e();
                    int iD = this.W0.d();
                    this.v0.g(iD);
                    this.y0.o(this.x0 + ": " + iD);
                    if (iD > this.n1) {
                        this.n1 = iD;
                    }
                    this.a.m.f(ap2.R, ((iD % 20) * 0.1f) + 0.9f);
                }
                if (this.c1) {
                    this.c1 = false;
                    this.O0.i = -this.b1;
                }
            }
            ut1 ut1Var2 = this.O0;
            float f7 = ut1Var2.e;
            float f8 = this.B1;
            if (f7 < f8) {
                ut1Var2.u0();
            } else if (f7 > f8) {
                ut1Var2.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ut1Var2.e = f8;
            }
            ut1 ut1Var3 = this.O0;
            if (ut1Var3.e < this.B1) {
                ut1Var3.i += this.a1;
            }
            this.R0.K(d);
            while (((-this.Y0) - this.X0) + this.b > this.k1) {
                int i = this.e1;
                int i2 = i + 1;
                this.e1 = i2;
                if (i2 == this.d1) {
                    this.e1 = 0;
                }
                int iD2 = this.l1.d();
                if (iD2 >= this.q1.size()) {
                    break;
                }
                ez2 ez2Var3 = this.f1[i];
                ez2Var3.x(this.k1, (((Integer) this.q1.get(iD2)).intValue() * this.f) + (this.m1 / 2.0f));
                this.g1[i].x(ez2Var3.k, (ez2Var3.l - this.m1) - this.i1);
                this.k1 += this.j1;
                this.l1.e();
                if (iD2 % 2 == 0) {
                    ez2[] ez2VarArr = this.r1;
                    int i3 = this.t1;
                    int i4 = i3 + 1;
                    this.t1 = i4;
                    ez2 ez2Var4 = ez2VarArr[i3];
                    if (i4 == this.s1) {
                        this.t1 = 0;
                    }
                    ez2Var4.x(ez2Var3.i() - ez2Var4.g, (ez2Var3.l - (this.m1 * 0.5f)) - ez2Var4.h);
                    if (this.G1 == null) {
                        this.G1 = ez2Var4;
                    }
                }
                if ((iD2 + 1) % 20 == 0) {
                    ez2 ez2Var5 = this.w1;
                    float fI = ez2Var3.i();
                    ez2 ez2Var6 = this.w1;
                    ez2Var5.x(fI - ez2Var6.g, (ez2Var3.l - (this.m1 * 0.5f)) - ez2Var6.h);
                }
            }
            if (!this.T0) {
                for (ez2 ez2Var7 : this.f1) {
                    float f9 = ez2Var7.k;
                    ut1 ut1Var4 = this.O0;
                    float f10 = ut1Var4.d;
                    float f11 = this.P0;
                    if (f9 < f10 + f11 && f10 - f11 < f9 + this.h1) {
                        float f12 = ut1Var4.e;
                        float f13 = this.Q0;
                        float f14 = f12 + f13;
                        float f15 = ez2Var7.l;
                        if (f14 > f15 || f12 - f13 < f15 - this.m1) {
                            F0();
                            return;
                        }
                    }
                }
                for (int i5 = 0; i5 < this.s1; i5++) {
                    ez2 ez2Var8 = this.r1[i5];
                    if (ez2Var8.k > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        ut1 ut1Var5 = this.O0;
                        if (ed1.a(ut1Var5.d, ut1Var5.e, ez2Var8.i(), ez2Var8.j()) < this.u1) {
                            if (ez2Var8 == this.G1) {
                                this.G1 = null;
                            }
                            W(1);
                            d(this.X0 + this.Y0 + ez2Var8.k, ez2Var8.l);
                            ez2Var8.k = -this.b;
                            this.a.m.d(ap2.p);
                            this.O0.a();
                        } else {
                            float f16 = ez2Var8.k;
                            ut1 ut1Var6 = this.O0;
                            if (f16 < ut1Var6.d && ez2Var8 == this.G1) {
                                ut1Var6.z(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                                this.G1 = null;
                            }
                        }
                    }
                }
                ez2 ez2Var9 = this.w1;
                if (ez2Var9.k > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    ut1 ut1Var7 = this.O0;
                    if (ed1.a(ut1Var7.d, ut1Var7.e, ez2Var9.i(), this.w1.j()) < this.v1) {
                        W(5);
                        this.w1.k = -this.b;
                        this.a.m.d(ap2.q);
                    }
                }
                if (this.O0.e > this.B1) {
                    F0();
                }
            }
            if (this.T0 && this.U0 && d > this.V0 && this.O0.e == this.B1) {
                this.U0 = false;
                if (!this.C0) {
                    a0(false, this.a.getResources().getString(xz1.B1));
                }
            }
            ez2 ez2Var10 = this.D1;
            float f17 = ez2Var10.k - this.E1;
            ez2Var10.k = f17;
            if (f17 < this.F1) {
                ez2Var10.k = this.b;
            }
        }
        ez2 ez2Var11 = this.G1;
        ut1 ut1Var8 = this.O0;
        if (ez2Var11 == null) {
            ut1Var8.z((-this.Y0) + this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else {
            ut1Var8.z(ez2Var11.i(), this.G1.j());
        }
    }

    public final void E0(boolean z) {
        while (true) {
            int i = this.n1;
            int i2 = this.p1;
            int i3 = i + i2;
            int i4 = this.o1;
            if (i3 <= i4) {
                return;
            }
            int i5 = i2 + i4;
            while (i4 < i5) {
                this.q1.add(Integer.valueOf(((int) (Math.random() * 310.0d)) + 75));
                i4++;
            }
            this.o1 = i5;
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        float f = this.b;
        float f2 = 0.3f * f;
        this.X0 = f2;
        this.y1.g = f;
        this.z1.g = f;
        float f3 = this.c;
        this.B1 = f3 - (this.f * 20.0f);
        bo0 bo0Var = this.A1;
        bo0Var.f = f3 / 2.0f;
        float f4 = f2 + (this.g * 20.0f);
        bo0Var.g = f4;
        this.C1 = -f4;
    }

    public final void F0() {
        this.V0 = this.m0 + 0.8d;
        this.U0 = true;
        this.T0 = true;
        this.a.m.d(ap2.f);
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
            this.D1.f(canvas);
            canvas.save();
            boolean z = this.S0;
            float f2 = this.X0;
            if (z) {
                canvas.translate((f2 + this.Y0) - (this.Z0 * f), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            } else {
                canvas.translate(f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
            for (int i = 0; i < this.d1; i++) {
                this.f1[i].f(canvas);
                this.g1[i].f(canvas);
            }
            if (this.Y0 > this.C1) {
                this.A1.a(canvas);
            }
            this.y1.a(canvas);
            this.z1.a(canvas);
            if (!this.S0 || this.T0) {
                this.O0.d(canvas);
            } else {
                canvas.save();
                canvas.translate(this.Z0 * f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                this.O0.e(canvas, f);
                canvas.restore();
            }
            for (ez2 ez2Var : this.r1) {
                if (ez2Var.k > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    ez2Var.f(canvas);
                }
            }
            ez2 ez2Var2 = this.w1;
            if (ez2Var2.k > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ez2Var2.f(canvas);
            }
            canvas.restore();
        }
        super.b(canvas, f);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        int i;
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
        this.P0 = this.g * 10.0f;
        this.Q0 = this.f * 10.0f;
        z11 z11Var = new z11(n23.t("games/jetpou/jetpack.png"), n23.t("games/jetpou/fire.png"));
        this.R0 = z11Var;
        float f = this.j.j;
        float f2 = this.f;
        z11Var.x((-((f * 80.0f) + 100.0f)) * f2, (-((f * 50.0f) + 100.0f)) * f2);
        z11 z11Var2 = this.R0;
        z11Var2.y = 33.0f;
        this.O0.Y(z11Var2);
        float f3 = this.g * 80.0f;
        this.h1 = f3;
        float f4 = this.f;
        this.i1 = 350.0f * f4;
        float f5 = f4 * 10.0f;
        int iCeil = (int) Math.ceil(f3);
        int iCeil2 = (int) Math.ceil(this.i1);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Path path = new Path();
        path.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f5);
        float f6 = iCeil;
        path.cubicTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f6, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f6, f5);
        float f7 = iCeil2;
        path.lineTo(f6, f7);
        path.lineTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f7);
        path.close();
        Paint paint2 = new Paint(1);
        Bitmap bitmapT = n23.t("games/jetpou/trunk.png");
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        paint2.setShader(new BitmapShader(bitmapT, tileMode, tileMode));
        canvas.drawPath(path, paint2);
        ez2 ez2Var = new ez2(n23.t("games/jetpou/wood.png"));
        ez2Var.s(this.h1 / 2.0f, f5);
        ez2Var.z(this.h1 / ez2Var.e, 1.0f);
        ez2Var.f(canvas);
        this.d1 = 4;
        this.f1 = new ez2[4];
        int i2 = 0;
        while (true) {
            i = this.d1;
            if (i2 >= i) {
                break;
            }
            this.f1[i2] = new ez2(bitmapCreateBitmap);
            i2++;
        }
        this.g1 = new ez2[i];
        for (int i3 = 0; i3 < this.d1; i3++) {
            ez2 ez2Var2 = new ez2(bitmapCreateBitmap);
            ez2Var2.t = -1.0f;
            this.g1[i3] = ez2Var2;
        }
        this.l1 = new c62();
        this.j1 = this.g * 260.0f;
        this.m1 = this.f * 130.0f;
        this.W0 = new c62();
        this.q1 = new ArrayList();
        this.p1 = 15;
        Bitmap bitmapT2 = n23.t("coin/coin_sm.png");
        this.s1 = 2;
        this.r1 = new ez2[2];
        for (int i4 = 0; i4 < this.s1; i4++) {
            this.r1[i4] = new ez2(bitmapT2);
        }
        this.w1 = new ez2(n23.t("coin/coins_5_sm.png"));
        float f8 = this.f;
        this.u1 = 40.0f * f8;
        this.v1 = f8 * 60.0f;
        Bitmap bitmapT3 = n23.t("games/jetpou/ground.png");
        this.x1 = bitmapT3;
        this.y1 = new bo0(bitmapT3, true);
        this.z1 = new bo0(this.x1, true);
        this.A1 = new bo0(n23.t("games/cliff/ground.png"), true);
        ez2 ez2Var3 = new ez2(n23.t("games/fall/cloud.png"));
        this.D1 = ez2Var3;
        this.E1 = this.g * 0.5f;
        this.F1 = -ez2Var3.e;
    }

    @Override // defpackage.g33
    public boolean s(int i, float f, float f2) {
        if (!super.s(i, f, f2) && this.b0 == null && f2 > this.o && !this.T0) {
            if (this.O0.e > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                this.c1 = true;
                this.a.m.d(ap2.S);
                this.R0.J(this.m0 + 0.15d);
            }
            if (!this.S0) {
                this.S0 = true;
            }
        }
        return true;
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.y0.o(this.x0 + ": 0");
        this.T0 = false;
        this.S0 = false;
        this.Y0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.Z0 = this.g * 3.0f;
        float f = this.f;
        this.a1 = 0.4f * f;
        this.b1 = f * 7.0f;
        this.c1 = false;
        ut1 ut1Var = this.O0;
        ut1Var.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ut1Var.b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.A1.f - (ut1Var.o(ut1Var.q()) * 0.9f));
        this.R0.I();
        for (int i = 0; i < this.d1; i++) {
            ez2 ez2Var = this.f1[i];
            ez2 ez2Var2 = this.g1[i];
            float f2 = -this.b;
            ez2Var2.k = f2;
            ez2Var.k = f2;
        }
        this.l1.g(0);
        this.k1 = this.b - this.X0;
        this.W0.g(0);
        this.q1.clear();
        this.n1 = 0;
        this.o1 = 0;
        for (int i2 = 0; i2 < this.s1; i2++) {
            this.r1[i2].k = -this.b;
        }
        this.w1.k = -this.b;
        this.z1.d(-this.X0);
        this.y1.d(this.z1.e - this.b);
        bo0 bo0Var = this.y1;
        bo0 bo0Var2 = this.z1;
        float f3 = this.B1;
        bo0Var2.f = f3;
        bo0Var.f = f3;
        this.A1.d(-this.X0);
        this.D1.s(this.b * 0.7f, this.e * 0.7f);
        this.G1 = null;
        this.O0.z(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }
}
