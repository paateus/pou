package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class qd1 extends uo0 {
    public boolean A1;
    public double B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public double F1;
    public double G1;
    public boolean H1;
    public boolean I1;
    public double J1;
    public double K1;
    public Paint N0;
    public Paint O0;
    public Paint P0;
    public dz2 Q0;
    public float R0;
    public float S0;
    public float T0;
    public float U0;
    public float V0;
    public float W0;
    public boolean X0;
    public boolean Y0;
    public c62 Z0;
    public int a1;
    public int b1;
    public int c1;
    public int d1;
    public int e1;
    public int f1;
    public int g1;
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
    public float s1;
    public float t1;
    public pd1[] u1;
    public ArrayList v1;
    public int w1;
    public ArrayList x1;
    public pd1 y1;
    public pd1 z1;

    public qd1(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.uo0
    public void D0(double d) {
        pd1 pd1Var;
        char c;
        char c2;
        char c3;
        jl2 jl2Var;
        pd1 pd1Var2;
        if (this.Y0) {
            this.Y0 = false;
            this.Z0.e();
            int iD = this.Z0.d();
            char c4 = 6;
            if (iD > 5) {
                if (iD <= 10) {
                    c = 4;
                } else if (iD > 15) {
                    c = 6;
                } else if (iD % 2 == 1) {
                    c2 = 4;
                    c = 6;
                } else {
                    c = 4;
                    c2 = 6;
                }
                c2 = c;
            } else if (iD % 2 == 1) {
                c = 6;
                c2 = 2;
            } else {
                c2 = 6;
                c = 2;
            }
            if (c2 == 2) {
                this.d1 = 2;
                this.f1 = 3;
            } else if (c2 == 4) {
                this.d1 = 1;
                this.f1 = 4;
            } else if (c2 == 6) {
                this.d1 = 0;
                this.f1 = 5;
            }
            if (c == 2) {
                this.e1 = 2;
                this.g1 = 3;
            } else if (c == 4) {
                this.e1 = 1;
                this.g1 = 4;
            } else if (c == 6) {
                this.e1 = 0;
                this.g1 = 5;
            }
            for (int i = 0; i < this.c1; i++) {
                this.u1[i].K();
            }
            this.z1 = null;
            this.y1 = null;
            this.x1.clear();
            for (int i2 = this.d1; i2 <= this.f1; i2++) {
                int i3 = this.b1 * i2;
                int i4 = this.e1;
                while (i4 <= this.g1) {
                    pd1 pd1Var3 = this.u1[i3 + i4];
                    if (pd1Var3.R == null) {
                        do {
                            jl2Var = (jl2) this.v1.get((int) (this.w1 * Math.random()));
                        } while (this.x1.contains(jl2Var));
                        this.x1.add(jl2Var);
                        pd1Var3.L(jl2Var);
                        while (true) {
                            double d2 = i2;
                            c3 = c4;
                            pd1 pd1Var4 = pd1Var3;
                            pd1Var2 = this.u1[(((int) (d2 + (Math.random() * ((this.f1 + 0.5d) - d2)))) * this.b1) + ((int) (this.e1 + (Math.random() * ((this.g1 + 0.5d) - this.e1))))];
                            if (pd1Var2 != pd1Var4 && pd1Var2.R == null) {
                                break;
                            }
                            pd1Var3 = pd1Var4;
                            c4 = c3;
                        }
                        pd1Var2.L(jl2Var);
                    } else {
                        c3 = c4;
                    }
                    i4++;
                    c4 = c3;
                }
            }
            float f = this.b;
            this.U0 = f;
            this.R0 = f;
            if (iD <= 5) {
                float f2 = this.f;
                this.V0 = ((iD * 0.05f) + 0.5f) * f2;
                this.W0 = f2 * 10.0f;
            } else if (iD <= 10) {
                float f3 = this.f;
                this.V0 = (((iD - 6) * 0.05f) + 0.4f) * f3;
                this.W0 = f3 * 10.0f;
            } else {
                float f4 = this.f;
                if (iD <= 15) {
                    this.V0 = (((iD - 11) * 0.025f) + 0.3f) * f4;
                    this.W0 = f4 * 15.0f;
                } else {
                    this.V0 = (((iD - 16) * 0.02f) + 0.2f) * f4;
                    this.W0 = f4 * 15.0f;
                }
            }
            this.D1 = true;
            this.E1 = false;
            this.F1 = d + 0.5d;
            this.H1 = false;
            this.A1 = false;
            this.C1 = false;
        } else if (this.D1) {
            if (d > this.F1) {
                this.F1 = 0.1d + d;
                int i5 = 0;
                do {
                    pd1Var = this.u1[(((int) (this.d1 + (Math.random() * ((this.f1 + 0.5d) - this.d1)))) * this.b1) + ((int) (this.e1 + (Math.random() * ((this.g1 + 0.5d) - this.e1))))];
                    if (!pd1Var.S) {
                        break;
                    } else {
                        i5++;
                    }
                } while (i5 < 100);
                if (i5 == 100) {
                    this.D1 = false;
                    this.E1 = true;
                    this.G1 = d + 0.5d;
                } else {
                    pd1Var.J(d + 0.5d);
                    pd1Var.S = true;
                }
            }
        } else if (this.E1) {
            if (d > this.G1) {
                this.E1 = false;
                this.C1 = true;
            }
        } else if (!this.A1) {
            boolean z = this.H1;
            float f5 = this.U0;
            if (z) {
                double d3 = f5;
                double d4 = this.J1;
                if (d3 > d4) {
                    this.U0 = (float) (f5 - d4);
                    this.v0.a(1);
                    this.y0.o(this.x0 + ": " + this.v0.d());
                    this.I1 = false;
                    this.K1 = d + 0.5d;
                } else {
                    if (!this.I1) {
                        this.I1 = true;
                        for (int i6 = 0; i6 < this.c1; i6++) {
                            this.u1[i6].I();
                        }
                    }
                    if (d > this.K1) {
                        this.Y0 = true;
                    }
                }
                float f6 = this.R0;
                this.R0 = f6 + ((this.U0 - f6) / 5.0f);
            } else {
                float f7 = f5 - this.V0;
                this.U0 = f7;
                float f8 = this.R0;
                float f9 = f8 + ((f7 - f8) / 5.0f);
                this.R0 = f9;
                if (f9 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    a0(false, this.a.getResources().getString(xz1.W1));
                }
            }
        } else if (d > this.B1) {
            this.y1.I();
            this.z1.I();
            this.z1 = null;
            this.y1 = null;
            this.A1 = false;
            this.C1 = true;
        }
        for (int i7 = this.d1; i7 <= this.f1; i7++) {
            int i8 = this.b1 * i7;
            for (int i9 = this.e1; i9 <= this.g1; i9++) {
                this.u1[i8 + i9].M(d);
            }
        }
    }

    public final boolean E0() {
        for (int i = this.d1; i <= this.f1; i++) {
            int i2 = this.b1 * i;
            for (int i3 = this.e1; i3 <= this.g1; i3++) {
                if (!this.u1[i2 + i3].T) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        float f = this.c;
        float f2 = this.f;
        float f3 = f - (75.0f * f2);
        this.k1 = f3;
        float f4 = this.o1;
        float f5 = f3 - f4;
        this.j1 = f5;
        float f6 = this.o;
        if (f5 < f6) {
            this.p1 = (f3 - f6) / (f3 - f5);
            this.j1 = f6;
        } else {
            this.p1 = 1.0f;
        }
        float f7 = this.p1;
        this.s1 = this.l1 * f7;
        this.t1 = this.m1 * f7;
        float f8 = this.n1 * f7;
        this.q1 = f8;
        this.r1 = f7 * f4;
        float f9 = this.d - (f8 / 2.0f);
        this.h1 = f9;
        this.i1 = this.b - f9;
        float f10 = this.j1;
        this.T0 = f10;
        float fMin = Math.min(f6, f10 - (f2 * 5.0f));
        this.S0 = fMin;
        float f11 = this.T0 - fMin;
        float f12 = this.f;
        boolean z = f11 > f12 * 40.0f;
        this.X0 = z;
        if (z) {
            this.Q0.l(15.0f * f12, fMin + Math.min((f11 / 2.0f) + (10.0f * f12), f12 * 40.0f));
        }
        float f13 = this.m1 * 0.5f;
        for (int i = 0; i < this.a1; i++) {
            float f14 = this.l1 * 0.5f;
            int i2 = this.b1 * i;
            for (int i3 = 0; i3 < this.b1; i3++) {
                this.u1[i2 + i3].s(f14, f13);
                f14 += this.l1;
            }
            f13 += this.m1;
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.N0);
        if (this.b0 == null) {
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.S0, this.R0, this.T0, this.O0);
            canvas.drawRect(this.R0, this.S0, this.b, this.T0, this.P0);
            if (this.X0) {
                this.Q0.c(canvas);
            }
            canvas.save();
            canvas.translate(this.h1, this.j1);
            float f2 = this.p1;
            if (f2 != 1.0f) {
                canvas.scale(f2, f2);
            }
            for (int i = this.d1; i <= this.f1; i++) {
                int i2 = this.b1 * i;
                for (int i3 = this.e1; i3 <= this.g1; i3++) {
                    this.u1[i2 + i3].f(canvas);
                }
            }
            canvas.restore();
        }
        super.b(canvas, f);
    }

    @Override // defpackage.g33
    public int g() {
        return 4;
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        super.l();
        this.a1 = 6;
        this.b1 = 6;
        float f = (480 / 6) * this.f;
        this.l1 = f;
        this.m1 = f;
        this.n1 = 6 * f;
        this.o1 = f * 6;
        Bitmap bitmapT = n23.t("games/memory/card_back.png");
        Bitmap bitmapT2 = n23.t("games/memory/card_front.png");
        float width = this.l1 / bitmapT.getWidth();
        int i = this.a1 * this.b1;
        this.c1 = i;
        this.u1 = new pd1[i];
        for (int i2 = 0; i2 < this.c1; i2++) {
            this.u1[i2] = new pd1(bitmapT, bitmapT2, width);
        }
        ArrayList arrayListD = new gj0().d();
        this.v1 = arrayListD;
        this.w1 = arrayListD.size();
        this.x1 = new ArrayList();
        Paint paint = new Paint();
        this.N0 = paint;
        paint.setColor(-1);
        Paint paint2 = new Paint();
        this.O0 = paint2;
        paint2.setColor(-16711936);
        Paint paint3 = new Paint();
        this.P0 = paint3;
        paint3.setColor(-12303292);
        this.Q0 = new dz2(App.X1(xz1.d6), 30.0f, -1, 6.0f, -16777216, this.a.z);
        this.Z0 = new c62();
        this.J1 = this.f * 4.0f;
    }

    @Override // defpackage.g33
    public boolean s(int i, float f, float f2) {
        if (!super.s(i, f, f2) && this.b0 == null && this.C1) {
            float f3 = this.h1;
            if (f > f3 && f < this.i1) {
                float f4 = this.j1;
                if (f2 > f4 && f2 < this.k1) {
                    int i2 = (int) ((f - f3) / this.s1);
                    int i3 = (int) ((f2 - f4) / this.t1);
                    if (i2 >= this.e1 && i2 <= this.g1 && i3 >= this.d1 && i3 <= this.f1) {
                        pd1 pd1Var = this.u1[i2 + (i3 * this.b1)];
                        if (!pd1Var.T) {
                            this.a.m.d(ap2.B);
                            if (pd1Var == this.y1) {
                                pd1Var.I();
                                this.y1 = null;
                            } else {
                                pd1Var.J(0.0d);
                                pd1 pd1Var2 = this.y1;
                                if (pd1Var2 != null) {
                                    this.z1 = pd1Var;
                                    if (pd1Var2.R == pd1Var.R) {
                                        pd1Var.T = true;
                                        pd1Var2.T = true;
                                        this.v0.a(20);
                                        this.y0.o(this.x0 + ": " + this.v0.d());
                                        W(1);
                                        this.a.m.d(ap2.p);
                                        d(this.z1.i(), this.j1 + this.z1.j());
                                        float f5 = this.U0 + (this.W0 * 2.0f);
                                        this.U0 = f5;
                                        float f6 = this.b;
                                        if (f5 > f6) {
                                            this.U0 = f6;
                                        }
                                        this.z1 = null;
                                        this.y1 = null;
                                        if (E0()) {
                                            this.C1 = false;
                                            this.H1 = true;
                                            this.I1 = false;
                                            this.K1 = this.m0 + 0.5d;
                                            this.a.m.d(ap2.y);
                                        }
                                    } else {
                                        this.C1 = false;
                                        this.A1 = true;
                                        this.B1 = this.m0 + 0.5d;
                                    }
                                } else {
                                    this.y1 = pd1Var;
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.y0.o(this.x0 + ": 0");
        this.g1 = -1;
        this.f1 = -1;
        this.Z0.g(0);
        this.Y0 = true;
    }
}
