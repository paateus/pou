package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class kw extends uo0 {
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
    public pn0 Y0;
    public int Z0;
    public int a1;
    public int b1;
    public int c1;
    public int d1;
    public int e1;
    public int f1;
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
    public float s1;
    public qn0[] t1;
    public boolean u1;
    public boolean v1;
    public c62 w1;
    public int x1;
    public int y1;
    public c62 z1;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public a() {
        }

        public void q0() {
            for (int i = 0; i < kw.this.b1; i++) {
                qn0 qn0Var = kw.this.t1[i];
                qn0Var.P(qn0Var.X);
            }
        }
    }

    public kw(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.uo0
    public void D0(double d) {
        int i;
        int iMax;
        int iMax2;
        int iRandom;
        int i2;
        int i3;
        if (this.u1) {
            this.u1 = false;
            this.w1.e();
            do {
                iMax = (int) Math.max(2.0d, this.Z0 * Math.random());
                iMax2 = (int) Math.max(2.0d, this.a1 * Math.random());
                if (iMax % 2 == 1) {
                    iMax++;
                }
                if (iMax2 % 2 == 1) {
                    iMax2++;
                }
            } while (iMax * iMax2 > 16);
            if (iMax == 2) {
                this.c1 = 2;
                this.e1 = 3;
            } else if (iMax == 4) {
                this.c1 = 1;
                this.e1 = 4;
            } else if (iMax == 6) {
                this.c1 = 0;
                this.e1 = 5;
            }
            if (iMax2 == 2) {
                this.d1 = 2;
                this.f1 = 3;
            } else if (iMax2 == 4) {
                this.d1 = 1;
                this.f1 = 4;
            } else if (iMax2 == 6) {
                this.d1 = 0;
                this.f1 = 5;
            }
            double d2 = this.Y0.a.d();
            this.x1 = (int) (Math.random() * d2);
            do {
                iRandom = (int) (Math.random() * d2);
                this.y1 = iRandom;
            } while (this.x1 == iRandom);
            while (true) {
                i2 = 0;
                i3 = 0;
                for (int i4 = this.c1; i4 <= this.e1; i4++) {
                    int i5 = this.a1 * i4;
                    for (int i6 = this.d1; i6 <= this.f1; i6++) {
                        int i7 = Math.random() < 0.5d ? this.x1 : this.y1;
                        this.t1[i5 + i6].P(i7);
                        if (i7 == this.x1) {
                            i2++;
                        } else {
                            i3++;
                        }
                    }
                }
                if (i2 != 0 && i3 != 0) {
                    break;
                }
            }
            c62 c62Var = this.z1;
            if (i2 >= i3) {
                i2 = i3;
            }
            c62Var.g(i2);
        }
        for (int i8 = 0; i8 < this.b1; i8++) {
            qn0 qn0Var = this.t1[i8];
            int i9 = qn0Var.V;
            if (i9 >= this.c1 && i9 <= this.e1 && (i = qn0Var.W) >= this.d1 && i <= this.f1) {
                qn0Var.Q(d);
            }
        }
        if (this.v1) {
            float f = this.U0 + this.V0;
            this.U0 = f;
            float f2 = this.R0;
            float f3 = f2 + ((f - f2) / 5.0f);
            this.R0 = f3;
            if (f3 > this.b) {
                a0(false, this.a.getResources().getString(xz1.W1));
            }
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        float f = this.c;
        float f2 = this.f;
        float f3 = f - (75.0f * f2);
        this.j1 = f3;
        float f4 = this.n1;
        float f5 = f3 - f4;
        this.i1 = f5;
        float f6 = this.o;
        if (f5 < f6) {
            this.o1 = (f3 - f6) / (f3 - f5);
            this.i1 = f6;
        } else {
            this.o1 = 1.0f;
        }
        float f7 = this.o1;
        this.p1 = this.k1 * f7;
        this.q1 = this.l1 * f7;
        float f8 = this.m1 * f7;
        this.r1 = f8;
        this.s1 = f7 * f4;
        float f9 = this.d - (f8 / 2.0f);
        this.g1 = f9;
        this.h1 = this.b - f9;
        float f10 = this.i1;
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
        float f13 = this.l1 * 0.5f;
        for (int i = 0; i < this.Z0; i++) {
            float f14 = this.k1 * 0.5f;
            int i2 = this.a1 * i;
            for (int i3 = 0; i3 < this.a1; i3++) {
                this.t1[i2 + i3].s(f14, f13);
                f14 += this.k1;
            }
            f13 += this.l1;
        }
    }

    public final boolean G0() {
        qn0[] qn0VarArr = this.t1;
        int i = this.c1;
        int i2 = qn0VarArr[(this.a1 * i) + this.d1].X;
        while (i <= this.e1) {
            int i3 = this.a1 * i;
            for (int i4 = this.d1; i4 <= this.f1; i4++) {
                if (this.t1[i3 + i4].X != i2) {
                    return false;
                }
            }
            i++;
        }
        return true;
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        int i;
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.N0);
        if (this.b0 == null) {
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.S0, this.R0, this.T0, this.O0);
            canvas.drawRect(this.R0, this.S0, this.b, this.T0, this.P0);
            if (this.X0) {
                this.Q0.c(canvas);
            }
            canvas.save();
            canvas.translate(this.g1, this.i1);
            float f2 = this.o1;
            if (f2 != 1.0f) {
                canvas.scale(f2, f2);
            }
            for (int i2 = 0; i2 < this.b1; i2++) {
                qn0 qn0Var = this.t1[i2];
                int i3 = qn0Var.V;
                if (i3 >= this.c1 && i3 <= this.e1 && (i = qn0Var.W) >= this.d1 && i <= this.f1) {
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
        this.Z0 = 6;
        this.a1 = 6;
        float f = (480 / 6) * this.f;
        this.k1 = f;
        this.l1 = f;
        this.m1 = 6 * f;
        this.n1 = 6 * f;
        this.Y0 = new pn0(this.a, this.j, 8, f, false, false, false, false, new a());
        int i = this.Z0 * this.a1;
        this.b1 = i;
        this.t1 = new qn0[i];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.b1; i4++) {
            this.t1[i4] = new qn0(this.Y0, i2, i3);
            i3++;
            if (i3 == this.a1) {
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
        this.w1 = new c62();
        this.z1 = new c62();
    }

    @Override // defpackage.g33
    public boolean s(int i, float f, float f2) {
        if (!super.s(i, f, f2) && this.b0 == null) {
            float f3 = f2 - this.i1;
            for (int i2 = 0; i2 < this.b1; i2++) {
                this.t1[i2].M(f, f3);
            }
            float f4 = this.g1;
            if (f > f4 && f < this.h1) {
                float f5 = this.i1;
                if (f2 > f5 && f2 < this.j1) {
                    int i3 = (int) ((f - f4) / this.p1);
                    int i4 = (int) ((f2 - f5) / this.q1);
                    if (i3 >= this.d1 && i3 <= this.f1 && i4 >= this.c1 && i4 <= this.e1) {
                        qn0 qn0Var = this.t1[i3 + (i4 * this.a1)];
                        if (!this.v1) {
                            this.v1 = true;
                        }
                        this.a.m.d(ap2.B);
                        int i5 = qn0Var.X;
                        int i6 = this.x1;
                        if (i5 == i6) {
                            i6 = this.y1;
                        }
                        qn0Var.P(i6);
                        if (G0()) {
                            int iD = this.z1.d();
                            this.v0.a(iD);
                            this.y0.o(this.x0 + ": " + this.v0.d());
                            if (n23.C(0.65f)) {
                                W(1);
                                this.a.m.d(ap2.p);
                                d(qn0Var.k, this.i1 + qn0Var.l);
                            }
                            float f6 = this.U0 - (iD * this.W0);
                            this.U0 = f6;
                            if (f6 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                this.U0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            }
                            this.u1 = true;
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
        this.v1 = false;
        this.w1.g(0);
        this.u1 = true;
        this.y0.o(this.x0 + ": 0");
        this.U0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.R0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f = this.f;
        this.V0 = 0.6f * f;
        this.W0 = f * 10.0f;
        for (int i = 0; i < this.b1; i++) {
            this.t1[i].N();
        }
    }

    @Override // defpackage.g33
    public boolean x(int i, float f, float f2, float f3, float f4, float f5, float f6) {
        if (super.x(i, f, f2, f3, f4, f5, f6) || this.b0 != null) {
            return true;
        }
        float f7 = f4 - this.i1;
        for (int i2 = 0; i2 < this.b1; i2++) {
            this.t1[i2].M(f3, f7);
        }
        return true;
    }
}
