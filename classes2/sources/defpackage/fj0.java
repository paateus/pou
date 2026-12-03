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
public class fj0 extends uo0 {
    public Paint N0;
    public Paint O0;
    public float P0;
    public boolean Q0;
    public String R0;
    public c62 S0;
    public c62 T0;
    public dz2 U0;
    public double V0;
    public double W0;
    public double X0;
    public double Y0;
    public double Z0;
    public ut1 a1;
    public float b1;
    public float c1;
    public float d1;
    public ArrayList e1;
    public int f1;
    public int g1;
    public ez2[] h1;
    public int i1;
    public ArrayList j1;
    public int k1;
    public int l1;
    public ez2[] m1;
    public double n1;
    public double o1;
    public double p1;
    public double q1;
    public int r1;
    public ez2 s1;

    public fj0(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.g33
    public void B(int i, float f, float f2) {
        if (this.b0 == null) {
            if (this.Q0) {
                this.b1 = f;
                this.a1.b(f, this.c1);
            } else if (f2 > this.P0) {
                this.Q0 = true;
            }
        }
    }

    @Override // defpackage.g33
    public boolean C(int i, float f, float f2) {
        if (super.C(i, f, f2) || this.b0 != null) {
            return true;
        }
        this.Q0 = false;
        return true;
    }

    @Override // defpackage.uo0
    public void D0(double d) {
        this.a1.Q();
        ez2 ez2Var = this.s1;
        ut1 ut1Var = this.a1;
        if (ez2Var == null) {
            ut1Var.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else {
            ut1Var.z(ez2Var.i(), this.s1.j());
        }
        if (d > this.V0) {
            this.V0 = this.W0 + d + (Math.random() * this.X0);
            double d2 = this.W0;
            if (d2 > this.Y0) {
                this.W0 = d2 - this.Z0;
            }
            if (d > this.n1) {
                double d3 = this.o1;
                this.n1 = d + d3;
                if (d3 > this.p1) {
                    this.o1 = d3 - this.q1;
                }
                ez2[] ez2VarArr = this.m1;
                int i = this.l1;
                int i2 = i + 1;
                this.l1 = i2;
                ez2 ez2Var2 = ez2VarArr[i];
                if (i2 == this.k1) {
                    this.l1 = 0;
                }
                ez2Var2.q((Bitmap) this.j1.get((int) (Math.random() * this.j1.size())));
                ez2Var2.x((float) (Math.random() * (this.b - ez2Var2.e)), -ez2Var2.f);
            } else {
                ez2[] ez2VarArr2 = this.h1;
                int i3 = this.i1;
                int i4 = i3 + 1;
                this.i1 = i4;
                ez2 ez2Var3 = ez2VarArr2[i3];
                if (i4 == this.g1) {
                    this.i1 = 0;
                }
                ez2Var3.q(((dj0) this.e1.get((int) (this.f1 * Math.random()))).o());
                ez2Var3.x((float) (Math.random() * (this.b - ez2Var3.e)), -ez2Var3.f);
            }
        }
        for (ez2 ez2Var4 : this.h1) {
            if (ez2Var4.l < this.c) {
                boolean z = ez2Var4.j() < this.c1;
                if (z && this.s1 == null) {
                    this.s1 = ez2Var4;
                }
                ez2Var4.C();
                ez2Var4.D();
                if (z && ez2Var4.j() >= this.c1) {
                    float fI = ez2Var4.i();
                    float f = this.b1;
                    float f2 = this.d1;
                    if (fI <= f - f2 || fI >= f + f2) {
                        this.a.m.d(ap2.e);
                        this.S0.e();
                        int iD = this.S0.d();
                        int iD2 = this.T0.d();
                        this.U0.o(this.R0 + ": " + iD + "/" + iD2);
                        if (iD >= iD2) {
                            a0(false, App.X1(xz1.Q1).replace("#", iD2 + ""));
                        }
                    } else {
                        ez2Var4.l = this.c;
                        this.a1.f();
                        this.v0.a(1);
                        this.y0.o(this.x0 + ": " + this.v0.d());
                        int i5 = this.r1 - 1;
                        this.r1 = i5;
                        if (i5 == 0) {
                            this.r1 = this.W0 < 0.30000001192092896d ? 3 : 2;
                            W(1);
                            ut1 ut1Var2 = this.a1;
                            d(ut1Var2.d, ut1Var2.e);
                            this.a.m.d(ap2.p);
                        }
                    }
                    if (ez2Var4 == this.s1) {
                        this.s1 = null;
                    }
                }
            }
        }
        for (ez2 ez2Var5 : this.m1) {
            if (ez2Var5.l < this.c) {
                boolean z2 = ez2Var5.j() < this.c1;
                if (z2 && this.s1 == null) {
                    this.s1 = ez2Var5;
                }
                ez2Var5.C();
                ez2Var5.D();
                if (z2 && ez2Var5.j() >= this.c1) {
                    float fI2 = ez2Var5.i();
                    float f3 = this.b1;
                    float f4 = this.d1;
                    if (fI2 > f3 - f4 && fI2 < f3 + f4) {
                        ez2Var5.l = this.c;
                        this.a.m.d(ap2.e);
                        a0(false, this.a.getResources().getString(xz1.y1));
                    }
                    if (ez2Var5 == this.s1) {
                        this.s1 = null;
                    }
                }
            }
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        this.P0 = this.o;
        dz2 dz2Var = this.U0;
        dz2 dz2Var2 = this.y0;
        dz2Var.l(dz2Var2.b, dz2Var2.c + (this.f * 35.0f));
        ez2 ez2Var = this.A0;
        float f = this.U0.c;
        float f2 = this.f;
        float f3 = f + (9.0f * f2);
        ez2Var.l = f3;
        this.z0.c = f3 + (f2 * 18.0f);
        float f4 = this.c * 0.9f;
        this.c1 = f4;
        this.a1.b(this.d, f4);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void K(double d) {
        super.K(d);
        this.a1.o0(d);
    }

    @Override // defpackage.uo0
    public void a0(boolean z, String str) {
        super.a0(z, str);
        this.s1 = null;
        this.a1.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.a1.c();
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.N0);
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.c1, this.b, this.c, this.O0);
        this.a1.d(canvas);
        if (this.b0 == null) {
            for (ez2 ez2Var : this.h1) {
                if (ez2Var.l < this.c) {
                    ez2Var.g(canvas, f);
                }
            }
            for (ez2 ez2Var2 : this.m1) {
                if (ez2Var2.l < this.c) {
                    ez2Var2.g(canvas, f);
                }
            }
            this.U0.c(canvas);
        }
        super.b(canvas, f);
    }

    @Override // defpackage.g33
    public int g() {
        return 2;
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        super.l();
        zp2 zp2VarK = this.j.K();
        zp2VarK.v = 100.0d;
        zp2VarK.t = false;
        zp2VarK.q = false;
        zp2VarK.z = false;
        zp2VarK.y = false;
        zp2VarK.w = true;
        ut1 ut1Var = new ut1(this.a, zp2VarK);
        this.a1 = ut1Var;
        ut1Var.g0(0.6f);
        Paint paint = new Paint();
        this.N0 = paint;
        paint.setColor(-3342337);
        this.O0 = new Paint();
        Bitmap bitmapT = n23.t("games/food/cloth.png");
        Paint paint2 = this.O0;
        if (bitmapT != null) {
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            paint2.setShader(new BitmapShader(bitmapT, tileMode, tileMode));
        } else {
            paint2.setColor(-1);
        }
        ArrayList arrayListD = new gj0().d();
        this.e1 = arrayListD;
        this.f1 = arrayListD.size();
        this.g1 = 10;
        this.h1 = new ez2[10];
        for (int i = 0; i < this.g1; i++) {
            ez2 ez2Var = new ez2(null);
            ez2Var.q = this.g * 6.0f;
            ez2Var.B = 4.0f;
            this.h1[i] = ez2Var;
        }
        ArrayList arrayList = new ArrayList();
        this.j1 = arrayList;
        arrayList.add(n23.t("games/food/shoe.png"));
        this.j1.add(n23.t("games/food/horseshoe.png"));
        this.j1.add(n23.t("games/food/cd.png"));
        this.j1.add(n23.t("games/food/plane.png"));
        this.k1 = 3;
        this.m1 = new ez2[3];
        for (int i2 = 0; i2 < this.k1; i2++) {
            ez2 ez2Var2 = new ez2(null);
            ez2Var2.q = this.g * 6.0f;
            ez2Var2.B = 4.0f;
            this.m1[i2] = ez2Var2;
        }
        this.d1 = this.f * 50.0f;
        this.R0 = App.X1(xz1.P1);
        this.T0 = new c62(8);
        this.S0 = new c62();
        this.U0 = new dz2("", 25.0f, -1, 6.0f, -16777216, this.a.z);
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.S0.g(0);
        this.y0.o(this.x0 + ": 0");
        this.U0.o(this.R0 + ": 0/" + this.T0.d());
        this.r1 = 2;
        this.V0 = 0.0d;
        this.W0 = 2.0d;
        this.Y0 = 0.2d;
        this.Z0 = 0.05d;
        this.X0 = 0.5d;
        this.n1 = 8.0d;
        this.o1 = 10.0d;
        this.p1 = 2.0d;
        this.q1 = 1.0d;
        for (int i = 0; i < this.g1; i++) {
            this.h1[i].x(this.b, this.c);
        }
        for (int i2 = 0; i2 < this.k1; i2++) {
            this.m1[i2].x(this.b, this.c);
        }
        float f = this.b / 2.0f;
        this.b1 = f;
        this.a1.b(f, this.c1);
        this.s1 = null;
    }

    @Override // defpackage.g33
    public void y(SensorEvent sensorEvent) {
    }
}
