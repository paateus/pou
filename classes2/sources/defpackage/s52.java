package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class s52 extends uo0 {
    public int A1;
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
    public float X0;
    public float Y0;
    public boolean Z0;
    public int a1;
    public pn0 b1;
    public int c1;
    public int d1;
    public int e1;
    public float f1;
    public float g1;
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
    public qn0[] s1;
    public c62 t1;
    public boolean u1;
    public int v1;
    public int w1;
    public int x1;
    public int y1;
    public int z1;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public a() {
        }

        public void q0() {
            for (int i = 0; i < s52.this.e1; i++) {
                qn0 qn0Var = s52.this.s1[i];
                qn0Var.P(qn0Var.X);
            }
        }
    }

    public s52(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.uo0
    public void D0(double d) {
        int i;
        qn0 qn0Var;
        if (this.u1) {
            this.u1 = false;
            int iD = this.b1.a.d();
            for (int i2 = this.v1; i2 <= this.w1; i2++) {
                int i3 = this.d1 * i2;
                for (int i4 = this.x1; i4 <= this.y1; i4++) {
                    qn0 qn0Var2 = this.s1[i3 + i4];
                    qn0Var2.P((int) (Math.random() * iD));
                    double dRandom = Math.random();
                    qn0Var2.z = dRandom < 0.25d ? 90 : dRandom < 0.5d ? 180 : dRandom < 0.75d ? 270 : 0;
                }
            }
            for (int i5 = 0; i5 < this.z1; i5++) {
                do {
                    qn0Var = this.s1[this.v1 + ((int) (Math.random() * ((this.w1 - this.v1) + 0.5d))) + (this.c1 * (this.x1 + ((int) (Math.random() * ((this.y1 - this.x1) + 0.5d)))))];
                } while (qn0Var.h0);
                qn0Var.K();
            }
        }
        for (int i6 = 0; i6 < this.e1; i6++) {
            qn0 qn0Var3 = this.s1[i6];
            int i7 = qn0Var3.V;
            if (i7 >= this.v1 && i7 <= this.w1 && (i = qn0Var3.W) >= this.x1 && i <= this.y1) {
                qn0Var3.Q(d);
                qn0Var3.D();
            }
        }
        float f = this.U0 + this.V0;
        this.U0 = f;
        float f2 = this.R0;
        float f3 = f2 + ((f - f2) / 5.0f);
        this.R0 = f3;
        if (f3 > this.b) {
            a0(false, this.a.getResources().getString(xz1.W1));
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        float f = this.c;
        float f2 = this.f;
        float f3 = f - (75.0f * f2);
        this.i1 = f3;
        float f4 = this.m1;
        float f5 = f3 - f4;
        this.h1 = f5;
        float f6 = this.o;
        if (f5 < f6) {
            this.n1 = (f3 - f6) / (f3 - f5);
            this.h1 = f6;
        } else {
            this.n1 = 1.0f;
        }
        float f7 = this.n1;
        this.o1 = this.j1 * f7;
        this.p1 = this.k1 * f7;
        float f8 = this.l1 * f7;
        this.q1 = f8;
        this.r1 = f7 * f4;
        float f9 = this.d - (f8 / 2.0f);
        this.f1 = f9;
        this.g1 = this.b - f9;
        float f10 = this.h1;
        this.T0 = f10;
        float fMin = Math.min(f6, f10 - (f2 * 5.0f));
        this.S0 = fMin;
        float f11 = this.T0 - fMin;
        float f12 = this.f;
        boolean z = f11 > f12 * 40.0f;
        this.Z0 = z;
        if (z) {
            this.Q0.l(15.0f * f12, fMin + Math.min((f11 / 2.0f) + (10.0f * f12), f12 * 40.0f));
        }
        float f13 = this.k1 * 0.5f;
        for (int i = 0; i < this.c1; i++) {
            float f14 = this.j1 * 0.5f;
            int i2 = this.d1 * i;
            for (int i3 = 0; i3 < this.d1; i3++) {
                this.s1[i2 + i3].s(f14, f13);
                f14 += this.j1;
            }
            f13 += this.k1;
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        int i;
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.N0);
        if (this.b0 == null) {
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.S0, this.R0, this.T0, this.O0);
            canvas.drawRect(this.R0, this.S0, this.b, this.T0, this.P0);
            if (this.Z0) {
                this.Q0.c(canvas);
            }
            canvas.save();
            canvas.translate(this.f1, this.h1);
            float f2 = this.n1;
            if (f2 != 1.0f) {
                canvas.scale(f2, f2);
            }
            for (int i2 = 0; i2 < this.e1; i2++) {
                qn0 qn0Var = this.s1[i2];
                int i3 = qn0Var.V;
                if (i3 >= this.v1 && i3 <= this.w1 && (i = qn0Var.W) >= this.x1 && i <= this.y1) {
                    qn0Var.f(canvas);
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
        this.c1 = 6;
        this.d1 = 6;
        float f = (480 / 6) * this.f;
        this.j1 = f;
        this.k1 = f;
        this.l1 = 6 * f;
        this.m1 = 6 * f;
        this.b1 = new pn0(this.a, this.j, 8, f, false, true, false, false, new a());
        int i = this.c1 * this.d1;
        this.e1 = i;
        this.s1 = new qn0[i];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.e1; i4++) {
            this.s1[i4] = new qn0(this.b1, i2, i3);
            i3++;
            if (i3 == this.d1) {
                i2++;
                i3 = 0;
            }
        }
        Paint paint = new Paint();
        this.N0 = paint;
        paint.setColor(-14540254);
        Paint paint2 = new Paint();
        this.O0 = paint2;
        paint2.setColor(-65536);
        Paint paint3 = new Paint();
        this.P0 = paint3;
        paint3.setColor(-12303292);
        this.Q0 = new dz2(App.X1(xz1.d6), 30.0f, -1, 6.0f, -16777216, this.a.z);
        this.t1 = new c62();
    }

    @Override // defpackage.g33
    public boolean s(int i, float f, float f2) {
        if (!super.s(i, f, f2) && this.b0 == null) {
            float f3 = f2 - this.h1;
            for (int i2 = 0; i2 < this.e1; i2++) {
                this.s1[i2].M(f, f3);
            }
            float f4 = this.f1;
            if (f >= f4 && f < this.g1) {
                float f5 = this.h1;
                if (f2 > f5 && f2 < this.i1) {
                    int i3 = (int) ((f - f4) / this.o1);
                    int i4 = (int) ((f2 - f5) / this.p1);
                    if (i3 >= this.x1 && i3 <= this.y1 && i4 >= this.v1 && i4 <= this.w1) {
                        qn0 qn0Var = this.s1[i3 + (i4 * this.d1)];
                        if (qn0Var.h0) {
                            qn0Var.J();
                            this.a.m.d(ap2.u);
                            this.A1--;
                            this.v0.a(1);
                            this.y0.o(this.x0 + ": " + this.v0.d());
                            if (this.A1 == 0) {
                                W(this.a1);
                                this.a.m.d(ap2.p);
                                d(qn0Var.k, this.h1 + qn0Var.l);
                                this.u1 = true;
                                this.t1.e();
                                int iD = this.t1.d();
                                this.U0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                float f6 = this.V0;
                                if (f6 < this.X0) {
                                    this.V0 = f6 + this.Y0;
                                }
                                if (iD == 15) {
                                    this.x1 = 1;
                                    this.v1 = 1;
                                    this.y1 = 4;
                                    this.w1 = 4;
                                    this.a1 = 2;
                                } else if (iD == 30) {
                                    this.x1 = 0;
                                    this.v1 = 0;
                                    this.y1 = 5;
                                    this.w1 = 5;
                                    this.V0 = this.W0;
                                    this.a1 = 3;
                                }
                                if (iD < 5) {
                                    this.A1 = 1;
                                    this.z1 = 1;
                                } else if (iD < 10) {
                                    this.A1 = 2;
                                    this.z1 = 2;
                                } else if (iD < 15) {
                                    this.A1 = 3;
                                    this.z1 = 3;
                                } else if (iD < 20) {
                                    this.A1 = 1;
                                    this.z1 = 1;
                                } else if (iD < 25) {
                                    this.A1 = 2;
                                    this.z1 = 2;
                                } else if (iD < 30) {
                                    this.A1 = 3;
                                    this.z1 = 3;
                                } else if (iD < 35) {
                                    this.A1 = 1;
                                    this.z1 = 1;
                                } else if (iD < 40) {
                                    this.A1 = 2;
                                    this.z1 = 2;
                                } else if (iD < 45) {
                                    this.A1 = 3;
                                    this.z1 = 3;
                                } else if (iD < 50) {
                                    this.A1 = 4;
                                    this.z1 = 4;
                                } else {
                                    this.A1 = 5;
                                    this.z1 = 5;
                                }
                            }
                        } else {
                            int iD2 = this.t1.d();
                            if (iD2 < 15) {
                                this.U0 += this.b / 2.0f;
                            } else {
                                float f7 = this.U0;
                                if (iD2 < 30) {
                                    this.U0 = f7 + (this.b / 3.0f);
                                } else {
                                    this.U0 = f7 + (this.b / 4.0f);
                                }
                            }
                            this.a.m.d(ap2.f);
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // defpackage.uo0
    public void v0() {
        qn0 qn0Var;
        super.v0();
        this.a1 = 1;
        this.y0.o(this.x0 + ": 0");
        this.U0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.R0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f = this.f;
        float f2 = 0.4f * f;
        this.W0 = f2;
        this.X0 = 0.8f * f;
        this.V0 = f2;
        this.Y0 = f * 0.005f;
        this.t1.g(1);
        this.u1 = false;
        this.v1 = 2;
        this.w1 = 3;
        this.x1 = 2;
        this.y1 = 3;
        this.A1 = 1;
        this.z1 = 1;
        int iD = this.b1.a.d();
        for (int i = 0; i < this.e1; i++) {
            qn0 qn0Var2 = this.s1[i];
            qn0Var2.P((int) (Math.random() * iD));
            double dRandom = Math.random();
            qn0Var2.y(dRandom < 0.25d ? 90 : dRandom < 0.5d ? 180 : dRandom < 0.75d ? 270 : 0);
            qn0Var2.N();
        }
        for (int i2 = 0; i2 < this.z1; i2++) {
            do {
                qn0Var = this.s1[this.x1 + ((int) (Math.random() * ((this.y1 - this.x1) + 0.5d))) + (this.d1 * (this.v1 + ((int) (Math.random() * ((this.w1 - this.v1) + 0.5d)))))];
            } while (qn0Var.h0);
            qn0Var.K();
        }
    }

    @Override // defpackage.g33
    public boolean x(int i, float f, float f2, float f3, float f4, float f5, float f6) {
        if (super.x(i, f, f2, f3, f4, f5, f6) || this.b0 != null) {
            return true;
        }
        float f7 = f4 - this.h1;
        for (int i2 = 0; i2 < this.e1; i2++) {
            this.s1[i2].M(f3, f7);
        }
        return true;
    }
}
