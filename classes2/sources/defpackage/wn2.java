package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.hardware.SensorEvent;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class wn2 extends uo0 {
    public float A1;
    public ArrayList B1;
    public ArrayList C1;
    public int D1;
    public int E1;
    public Bitmap F1;
    public ez2 G1;
    public int N0;
    public int O0;
    public float P0;
    public int Q0;
    public boolean R0;
    public float S0;
    public float T0;
    public Paint U0;
    public Paint V0;
    public ez2 W0;
    public Bitmap[] X0;
    public Bitmap Y0;
    public ut1 Z0;
    public float a1;
    public float b1;
    public float c1;
    public ez2 d1;
    public boolean e1;
    public double f1;
    public un2 g1;
    public int h1;
    public int i1;
    public int j1;
    public vn2[] k1;
    public int l1;
    public boolean[] m1;
    public float n1;
    public float o1;
    public float p1;
    public float q1;
    public float r1;
    public float s1;
    public float t1;
    public float u1;
    public float v1;
    public int w1;
    public ez2[] x1;
    public int y1;
    public float z1;

    public wn2(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.uo0
    public void D0(double d) {
        double d2;
        double d3;
        float f = this.P0;
        if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float f2 = f / 2.0f;
            this.Z0.e = this.e;
            int i = (int) (this.N0 + (f / this.g));
            this.N0 = i;
            this.v0.g(i / 100);
            this.y0.o(this.x0 + ": " + this.v0.d());
            int i2 = this.Q0;
            if (i2 < 5 && this.N0 > this.T0) {
                F0(i2 + 1);
            }
            if (this.R0) {
                this.S0 += f2;
                ez2 ez2Var = this.W0;
                float f3 = ez2Var.l + f2;
                ez2Var.l = f3;
                float f4 = this.c;
                if (f3 > f4) {
                    ez2Var.l = -f4;
                    this.R0 = false;
                }
            }
            for (int i3 = 0; i3 < this.h1; i3++) {
                vn2 vn2Var = this.k1[i3];
                float f5 = vn2Var.l;
                float f6 = this.c;
                if (f5 > (-f6)) {
                    float f7 = f5 + this.P0;
                    vn2Var.l = f7;
                    if (f7 > f6) {
                        vn2Var.l = -f6;
                        if (vn2Var == this.G1) {
                            this.G1 = null;
                            E0();
                        }
                    }
                }
            }
            this.n1 += this.P0;
            for (int i4 = 0; i4 < this.w1; i4++) {
                ez2 ez2Var2 = this.x1[i4];
                float f8 = ez2Var2.l;
                float f9 = this.c;
                if (f8 > (-f9)) {
                    float f10 = f8 + f2;
                    ez2Var2.l = f10;
                    if (f10 > f9) {
                        ez2Var2.l = -f9;
                    }
                }
            }
            this.z1 += f2;
        }
        float f11 = this.Z0.e + this.a1;
        for (int i5 = 0; i5 < this.h1; i5++) {
            this.m1[i5] = this.k1[i5].I(f11);
        }
        ut1 ut1Var = this.Z0;
        float f12 = ut1Var.d;
        float f13 = this.b;
        if (f12 > f13) {
            ut1Var.d = f12 - f13;
        } else if (f12 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            ut1Var.d = f12 + f13;
        }
        if (ut1Var.e > this.c) {
            if (this.N0 == 0) {
                ut1Var.i = -this.c1;
            } else {
                a0(false, this.a.getResources().getString(xz1.B1));
            }
        }
        ut1 ut1Var2 = this.Z0;
        float f14 = ut1Var2.i;
        if (f14 < this.c1) {
            ut1Var2.i = f14 + ((!this.e1 || f14 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) ? this.b1 : this.b1 / 2.0f);
        }
        ut1Var2.s0();
        this.Z0.u0();
        float f15 = this.Z0.e;
        float f16 = this.e;
        if (f15 < f16) {
            this.P0 = f16 - f15;
        } else {
            this.P0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f17 = f15 + this.a1;
        int i6 = 0;
        while (true) {
            d2 = 0.5d;
            if (i6 >= this.h1) {
                break;
            }
            vn2 vn2Var2 = this.k1[i6];
            if (!vn2Var2.N && this.m1[i6] && !vn2Var2.I(f17)) {
                ut1 ut1Var3 = this.Z0;
                float f18 = ut1Var3.d;
                float f19 = vn2Var2.k;
                if (f18 > f19 && f18 < f19 + vn2Var2.e) {
                    if (vn2Var2.L == 3) {
                        vn2Var2.N = true;
                        vn2Var2.E = -5;
                    }
                    boolean z = vn2Var2.P;
                    float f20 = this.c1;
                    if (z) {
                        ut1Var3.i = f20 * (-2.0f);
                    } else {
                        ut1Var3.i = -f20;
                    }
                    if (vn2Var2.Q) {
                        vn2Var2.N(false);
                        this.e1 = true;
                        this.f1 = d + 5.0d;
                    }
                    this.a.m.d(Math.random() > 0.5d ? ap2.r : ap2.s);
                    if (vn2Var2.S) {
                        vn2Var2.S = false;
                        W(1);
                        float f21 = vn2Var2.k;
                        ez2 ez2Var3 = vn2Var2.T;
                        d(f21 + ez2Var3.k, vn2Var2.l + ez2Var3.l);
                        this.a.m.d(ap2.p);
                        this.Z0.a();
                        int i7 = this.j1;
                        if (i7 > 3) {
                            this.j1 = i7 - 1;
                        }
                        if (vn2Var2 == this.G1) {
                            this.G1 = null;
                            E0();
                        }
                    }
                }
            }
            if (vn2Var2.l > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                if (vn2Var2.N) {
                    vn2Var2.A();
                }
                if (vn2Var2.O) {
                    vn2Var2.C();
                }
            }
            i6++;
        }
        while (this.n1 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            vn2[] vn2VarArr = this.k1;
            int i8 = this.l1;
            int i9 = i8 + 1;
            this.l1 = i9;
            vn2 vn2Var3 = vn2VarArr[i8];
            if (i9 == this.h1) {
                this.l1 = 0;
            }
            int i10 = this.Q0;
            if (i10 == 1) {
                d3 = d2;
                float f22 = this.s1;
                if (f22 < 0.2d) {
                    this.s1 = (float) (f22 + 0.005d);
                }
                vn2Var3.J(1);
                if (Math.random() < this.s1) {
                    vn2Var3.M(this.t1, Math.random() < d3);
                }
            } else if (i10 == 2) {
                d3 = d2;
                float f23 = this.s1;
                if (f23 < 0.3d) {
                    this.s1 = (float) (f23 + 0.005d);
                }
                float f24 = this.r1;
                if (f24 < 0.3d) {
                    this.r1 = (float) (f24 + 0.005d);
                }
                float f25 = this.u1;
                if (f25 < 0.05d) {
                    this.u1 = (float) (f25 + 0.0025d);
                }
                if (Math.random() < this.s1) {
                    if (Math.random() < d3) {
                        vn2Var3.J(3);
                    } else {
                        vn2Var3.J(2);
                    }
                    vn2Var3.M(this.t1, Math.random() < d3);
                } else if (Math.random() < this.r1) {
                    vn2Var3.J(3);
                } else {
                    vn2Var3.J(2);
                }
                if (Math.random() < this.u1) {
                    vn2Var3.K(true);
                }
            } else if (i10 == 3) {
                d3 = d2;
                float f26 = this.s1;
                if (f26 < d3) {
                    this.s1 = (float) (f26 + 0.01d);
                }
                float f27 = this.r1;
                if (f27 < d3) {
                    this.r1 = (float) (f27 + 0.01d);
                }
                float f28 = this.u1;
                if (f28 < 0.05d) {
                    this.u1 = (float) (f28 + 0.0025d);
                }
                float f29 = this.v1;
                if (f29 < 0.05d) {
                    this.v1 = (float) (f29 + 0.0025d);
                }
                if (Math.random() < this.s1) {
                    vn2Var3.J(4);
                    vn2Var3.M(this.t1, Math.random() < d3);
                } else if (Math.random() < this.r1) {
                    vn2Var3.J(3);
                } else {
                    vn2Var3.J(2);
                }
                if (Math.random() < this.u1) {
                    vn2Var3.K(false);
                }
                if (Math.random() < this.v1) {
                    vn2Var3.N(true);
                }
            } else if (i10 != 4) {
                if (i10 == 5) {
                    float f30 = this.s1;
                    if (f30 < 0.6d) {
                        this.s1 = (float) (f30 + 0.01d);
                    }
                    float f31 = this.u1;
                    if (f31 < 0.05d) {
                        this.u1 = (float) (f31 + 0.0025d);
                    }
                    float f32 = this.v1;
                    if (f32 < 0.05d) {
                        this.v1 = (float) (f32 + 0.0025d);
                    }
                    vn2Var3.J(3);
                    if (Math.random() < this.s1) {
                        vn2Var3.M((float) (this.t1 + (Math.random() * this.f)), Math.random() < d2);
                    }
                    if (Math.random() < this.u1) {
                        vn2Var3.K(true);
                    }
                    if (Math.random() < this.v1) {
                        vn2Var3.N(true);
                    }
                }
                d3 = d2;
            } else {
                float f33 = this.s1;
                d3 = d2;
                if (f33 < 0.55d) {
                    this.s1 = (float) (f33 + 0.01d);
                }
                float f34 = this.r1;
                if (f34 < 0.55d) {
                    this.r1 = (float) (f34 + 0.01d);
                }
                float f35 = this.u1;
                if (f35 < 0.05d) {
                    this.u1 = (float) (f35 + 0.0025d);
                }
                float f36 = this.v1;
                if (f36 < 0.05d) {
                    this.v1 = (float) (f36 + 0.0025d);
                }
                if (Math.random() < this.s1) {
                    vn2Var3.J(5);
                    vn2Var3.M(this.t1, Math.random() < d3);
                } else if (Math.random() < this.r1) {
                    vn2Var3.J(3);
                } else {
                    vn2Var3.J(2);
                }
                if (Math.random() < this.u1) {
                    vn2Var3.K(false);
                }
                if (Math.random() < this.v1) {
                    vn2Var3.N(true);
                }
            }
            vn2Var3.x((float) (Math.random() * (this.b - vn2Var3.e)), this.n1 - vn2Var3.f);
            this.n1 -= this.o1;
            this.o1 = (float) (this.p1 + (Math.random() * this.q1));
            int i11 = this.i1 - 1;
            this.i1 = i11;
            if (i11 <= 0) {
                this.i1 = this.j1;
                vn2Var3.L();
                if (this.G1 == null) {
                    this.G1 = vn2Var3;
                }
            }
            d2 = d3;
        }
        int i12 = this.Q0;
        if (i12 == 1 || i12 == 4 || i12 == 5) {
            while (this.z1 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ez2[] ez2VarArr = this.x1;
                int i13 = this.y1;
                int i14 = i13 + 1;
                this.y1 = i14;
                ez2 ez2Var4 = ez2VarArr[i13];
                if (i14 == this.w1) {
                    this.y1 = 0;
                }
                int i15 = this.Q0;
                if (i15 == 1) {
                    ez2Var4.q((Bitmap) this.B1.get((int) (this.D1 * Math.random())));
                } else if (i15 == 4) {
                    ez2Var4.q((Bitmap) this.C1.get((int) (this.E1 * Math.random())));
                } else {
                    ez2Var4.q(this.F1);
                }
                ez2Var4.k = (float) (Math.random() * (this.b - ez2Var4.e));
                ez2Var4.l = this.z1 - ez2Var4.f;
                if (this.Q0 == 5) {
                    ez2Var4.y = (float) (Math.random() * 360.0d);
                    float fRandom = (((float) Math.random()) * 0.5f) + 0.5f;
                    ez2Var4.t = fRandom;
                    ez2Var4.r = fRandom;
                } else {
                    ez2Var4.y = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    ez2Var4.t = 1.0f;
                    ez2Var4.r = 1.0f;
                }
                this.z1 -= this.A1;
            }
        }
        if (this.e1) {
            ez2 ez2Var5 = this.d1;
            ut1 ut1Var4 = this.Z0;
            ez2Var5.k = ut1Var4.d - ez2Var5.g;
            ez2Var5.l = (ut1Var4.e - ez2Var5.f) - (ut1Var4.r * 0.8f);
            if (d > this.f1) {
                this.e1 = false;
            }
        }
        ez2 ez2Var6 = this.G1;
        ut1 ut1Var5 = this.Z0;
        if (ez2Var6 == null) {
            ut1Var5.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else {
            ut1Var5.z(ez2Var6.i(), this.G1.j());
        }
    }

    public final void E0() {
        for (int i = 0; i < this.h1; i++) {
            vn2 vn2Var = this.k1[i];
            if (vn2Var.S) {
                float f = vn2Var.l;
                if (f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f <= this.c) {
                    this.G1 = vn2Var;
                    return;
                }
            }
        }
    }

    public final void F0(int i) {
        this.v1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.u1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.r1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.s1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.Q0 = i;
        if (i == 1) {
            this.t1 = this.f;
            this.U0.setColor(-1333410);
            this.U0.setShader(null);
            this.V0.setShader(null);
            this.R0 = false;
            this.T0 = 5000.0f;
            return;
        }
        if (i == 2) {
            this.t1 = this.f;
            this.U0.setColor(-8791298);
            this.V0.setColor(-1333410);
            this.S0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.R0 = true;
            this.W0.q(this.X0[0]);
            ez2 ez2Var = this.W0;
            ez2Var.x(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -ez2Var.f);
            this.T0 = 15000.0f;
            return;
        }
        if (i == 3) {
            this.t1 = this.f * 2.0f;
            this.U0.setColor(-13528651);
            this.V0.setColor(-8791298);
            this.S0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.R0 = true;
            this.W0.q(this.X0[1]);
            ez2 ez2Var2 = this.W0;
            ez2Var2.x(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -ez2Var2.f);
            this.T0 = 30000.0f;
            return;
        }
        if (i == 4) {
            this.t1 = this.f * 3.0f;
            this.U0.setColor(-16777216);
            Paint paint = this.U0;
            Bitmap bitmap = this.Y0;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
            this.V0.setColor(-13528651);
            this.S0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.R0 = true;
            this.W0.q(this.X0[2]);
            ez2 ez2Var3 = this.W0;
            ez2Var3.x(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -ez2Var3.f);
            this.z1 = -this.c;
            this.T0 = 50000.0f;
            return;
        }
        if (i != 5) {
            return;
        }
        this.t1 = this.f * 3.0f;
        this.U0.setColor(-16659201);
        this.U0.setShader(null);
        this.V0.setColor(-16777216);
        Paint paint2 = this.V0;
        Bitmap bitmap2 = this.Y0;
        Shader.TileMode tileMode2 = Shader.TileMode.REPEAT;
        paint2.setShader(new BitmapShader(bitmap2, tileMode2, tileMode2));
        this.S0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.R0 = true;
        this.W0.q(this.X0[3]);
        ez2 ez2Var4 = this.W0;
        ez2Var4.x(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -ez2Var4.f);
        this.z1 = -this.c;
    }

    @Override // defpackage.uo0, defpackage.g33
    public void K(double d) {
        super.K(d);
        this.Z0.o0(d);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        Canvas canvas2;
        boolean z = this.R0;
        float f2 = this.b;
        if (z) {
            canvas2 = canvas;
            canvas2.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, this.S0, this.U0);
            canvas2.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.S0, this.b, this.c, this.V0);
        } else {
            canvas2 = canvas;
            canvas2.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, this.c, this.U0);
        }
        if (this.b0 == null) {
            canvas2.save();
            canvas2.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (this.P0 / 2.0f) * f);
            if (this.R0) {
                this.W0.f(canvas2);
            }
            for (int i = 0; i < this.w1; i++) {
                ez2 ez2Var = this.x1[i];
                if (ez2Var.l + ez2Var.f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    ez2Var.g(canvas2, f);
                }
            }
            canvas2.restore();
            canvas2.save();
            canvas2.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.P0 * f);
            for (int i2 = 0; i2 < this.h1; i2++) {
                vn2 vn2Var = this.k1[i2];
                if (vn2Var.l + vn2Var.f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    vn2Var.g(canvas2, f);
                }
            }
            canvas2.restore();
            if (this.e1) {
                canvas2.save();
                float f3 = this.f * f;
                canvas2.translate(f3, f3);
                this.d1.f(canvas2);
                canvas2.restore();
            }
            float f4 = this.P0;
            ut1 ut1Var = this.Z0;
            if (f4 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ut1Var.d(canvas2);
            } else {
                ut1Var.e(canvas2, f);
            }
        }
        super.b(canvas2, f);
    }

    @Override // defpackage.g33
    public String h() {
        return "coin/coin_tiny.png";
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        int i;
        super.l();
        this.O0 = App.H0;
        zp2 zp2VarK = this.j.K();
        zp2VarK.v = 100.0d;
        zp2VarK.t = false;
        zp2VarK.q = false;
        zp2VarK.z = false;
        zp2VarK.y = false;
        zp2VarK.w = true;
        ut1 ut1Var = new ut1(this.a, zp2VarK);
        this.Z0 = ut1Var;
        ut1Var.g0(0.2f);
        this.a1 = this.Z0.r * 0.9f;
        Paint paint = new Paint();
        this.U0 = paint;
        paint.setColor(-1334178);
        this.V0 = new Paint();
        this.W0 = new ez2(null);
        Bitmap[] bitmapArr = new Bitmap[4];
        this.X0 = bitmapArr;
        bitmapArr[0] = n23.t("games/jump/ground_sky.png");
        this.X0[1] = n23.t("games/jump/sky_upper.png");
        this.X0[2] = n23.t("games/jump/upper_space.png");
        this.X0[3] = n23.t("games/jump/space_heaven.png");
        this.Y0 = n23.t("games/jump/stars.png");
        this.g1 = new un2();
        this.h1 = 8;
        this.k1 = new vn2[8];
        int i2 = 0;
        while (true) {
            i = this.h1;
            if (i2 >= i) {
                break;
            }
            this.k1[i2] = new vn2(this.g1, this);
            i2++;
        }
        this.m1 = new boolean[i];
        this.w1 = 3;
        this.x1 = new ez2[3];
        for (int i3 = 0; i3 < this.w1; i3++) {
            this.x1[i3] = new ez2(null).o();
        }
        ArrayList arrayList = new ArrayList();
        this.B1 = arrayList;
        arrayList.add(n23.t("games/jump/fossil1.png"));
        this.B1.add(n23.t("games/jump/fossil2.png"));
        this.B1.add(n23.t("games/jump/fossil3.png"));
        this.D1 = this.B1.size();
        ArrayList arrayList2 = new ArrayList();
        this.C1 = arrayList2;
        arrayList2.add(n23.t("games/jump/planet1.png"));
        this.C1.add(n23.t("games/jump/planet2.png"));
        this.C1.add(n23.t("games/jump/planet3.png"));
        this.E1 = this.C1.size();
        this.F1 = n23.t("games/jump/sparkle.png");
        this.d1 = new ez2(this.g1.i);
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.N0 = 0;
        this.y0.o(this.x0 + ": 0");
        F0(1);
        float f = this.g;
        this.b1 = 0.5f * f;
        this.c1 = 18.0f * f;
        this.e1 = false;
        float f2 = 100.0f * f;
        this.p1 = f2;
        this.q1 = f * 50.0f;
        this.o1 = f2;
        this.n1 = this.c - (f * 10.0f);
        this.j1 = 5;
        this.i1 = 5;
        for (int i = 0; i < this.h1; i++) {
            this.k1[i].x(this.b, -this.c);
        }
        float f3 = this.c;
        float f4 = this.g;
        this.z1 = f3 - (50.0f * f4);
        this.A1 = f4 * 500.0f;
        for (int i2 = 0; i2 < this.w1; i2++) {
            this.x1[i2].x(this.b, -this.c);
        }
        this.Z0.b(this.b / 2.0f, this.c / 2.0f);
        ut1 ut1Var = this.Z0;
        ut1Var.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ut1Var.h = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.G1 = null;
    }

    @Override // defpackage.g33
    public void y(SensorEvent sensorEvent) {
        int i = this.O0;
        if (i == 0) {
            this.Z0.k = (-sensorEvent.values[0]) * 2.0f;
        } else if (i == 1) {
            this.Z0.k = sensorEvent.values[1] * 2.0f;
        } else if (i == 2) {
            this.Z0.k = sensorEvent.values[0] * 2.0f;
        } else if (i == 3) {
            this.Z0.k = (-sensorEvent.values[1]) * 2.0f;
        }
        ut1 ut1Var = this.Z0;
        ut1Var.h = ut1Var.k * this.f;
    }
}
