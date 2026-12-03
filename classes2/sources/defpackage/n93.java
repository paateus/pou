package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.hardware.SensorEvent;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class n93 extends uo0 {
    public dz2[] A1;
    public String[] B1;
    public int C1;
    public float D1;
    public boolean E1;
    public m93 F1;
    public ArrayList G1;
    public int H1;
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
    public boolean Z0;
    public c62 a1;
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
    public float s1;
    public m93[] t1;
    public int u1;
    public int v1;
    public int w1;
    public String x1;
    public ArrayList y1;
    public float z1;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public a() {
        }

        public void q0() {
            for (m93 m93Var : n93.this.t1) {
                m93Var.P(m93Var.X);
            }
        }
    }

    public n93(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    private void G0(boolean z) {
        int i = this.u1;
        int i2 = this.c1;
        if (i == i2) {
            return;
        }
        this.u1 = i2;
        int i3 = this.d1;
        float f = (480 / i3) * this.f;
        this.k1 = f;
        float f2 = 0.9f * f;
        this.l1 = f2;
        this.m1 = i3 * f;
        this.n1 = (f2 * i2) + this.z1;
        this.b1 = new pn0(this.a, this.j, 8, f, false, false, false, false, new a());
        int i4 = this.c1 * this.d1;
        this.e1 = i4;
        this.t1 = new m93[i4];
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < this.e1; i7++) {
            this.t1[i7] = new m93(this.b1, i5, i6);
            i6++;
            if (i6 == this.d1) {
                i5++;
                i6 = 0;
            }
        }
        if (z) {
            F();
        }
    }

    private void I0() {
        float f = this.z1 + (this.l1 * 0.5f);
        for (int i = 0; i < this.c1; i++) {
            float f2 = this.k1 * 0.5f;
            int i2 = this.d1 * i;
            for (int i3 = 0; i3 < this.d1; i3++) {
                this.t1[i2 + i3].s(f2, f);
                f2 += this.k1;
            }
            f += this.l1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014a  */
    @Override // defpackage.g33
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void B(int i, float f, float f2) {
        float f3;
        float f4;
        if (this.b0 == null && i == 1) {
            float f5 = f2 - this.h1;
            int i2 = 0;
            for (int i3 = 0; i3 < this.e1; i3++) {
                this.t1[i3].M(f, f5);
            }
            if (this.E1) {
                return;
            }
            float f6 = this.f1;
            if (f <= f6 || f >= this.g1) {
                return;
            }
            float f7 = this.i1;
            if (f2 <= f7 || f2 >= this.j1) {
                return;
            }
            m93 m93Var = this.t1[((int) ((f - f6) / this.p1)) + (((int) ((f2 - f7) / this.q1)) * this.d1)];
            if (this.F1 == null) {
                this.G1.clear();
            }
            m93 m93Var2 = this.F1;
            if (m93Var2 == null || (!m93Var.l0 && F0(m93Var, m93Var2))) {
                m93Var.l0 = true;
                m93Var.P(this.w1);
                this.G1.add(m93Var);
                int size = this.G1.size();
                this.F1 = m93Var;
                int iMin = Math.min(size, this.C1);
                while (i2 < iMin && ((m93) this.G1.get(i2)).j0.equals(this.B1[i2])) {
                    this.A1[i2].j(-16711936);
                    int i4 = i2 + 1;
                    if (i4 > this.H1) {
                        this.H1 = i4;
                        this.a.m.f(ap2.R, (i4 / this.C1) + 1.0f);
                    }
                    if (i2 == this.C1 - 1) {
                        this.v0.a(1);
                        int i5 = this.c1;
                        int i6 = 5;
                        if (i5 != 5) {
                            int i7 = 6;
                            if (i5 == 6) {
                                i6 = n23.C(0.1f) ? 2 : 3;
                            } else if (i5 != 7) {
                                if (i5 != 8) {
                                    i7 = 1;
                                } else if (!n23.C(0.1f)) {
                                    i7 = 7;
                                }
                                W(i7);
                                this.a.m.d(ap2.p);
                                d(m93Var.k, this.h1 + m93Var.l);
                                f3 = this.U0 + (i5 * this.W0);
                                this.U0 = f3;
                                f4 = this.b;
                                if (f3 > f4) {
                                    this.U0 = f4;
                                }
                                this.Y0 = true;
                                this.E1 = true;
                                this.a.m.d(ap2.u);
                            } else if (n23.C(0.1f)) {
                                i6 = 4;
                            }
                            i7 = i6;
                            W(i7);
                            this.a.m.d(ap2.p);
                            d(m93Var.k, this.h1 + m93Var.l);
                            f3 = this.U0 + (i5 * this.W0);
                            this.U0 = f3;
                            f4 = this.b;
                            if (f3 > f4) {
                            }
                            this.Y0 = true;
                            this.E1 = true;
                            this.a.m.d(ap2.u);
                        }
                    }
                    i2 = i4;
                }
                while (i2 < this.C1) {
                    this.A1[i2].j(-1);
                    i2++;
                }
            } else if (m93Var.l0 && m93Var != this.F1) {
                int iIndexOf = this.G1.indexOf(m93Var);
                for (int size2 = this.G1.size() - 1; size2 > iIndexOf; size2--) {
                    m93 m93Var3 = (m93) this.G1.get(size2);
                    m93Var3.l0 = false;
                    m93Var3.P(this.v1);
                    this.G1.remove(size2);
                }
                this.F1 = m93Var;
                this.H1 = iIndexOf + 1;
            }
            if (this.Z0) {
                return;
            }
            this.Z0 = true;
        }
    }

    @Override // defpackage.g33
    public boolean C(int i, float f, float f2) {
        if (!super.C(i, f, f2) && this.b0 == null && i == 1) {
            if (!this.E1) {
                for (m93 m93Var : this.t1) {
                    m93Var.l0 = false;
                    m93Var.P(this.v1);
                }
                for (int i2 = 0; i2 < this.C1; i2++) {
                    this.A1[i2].j(-1);
                }
                this.H1 = 0;
            }
            if (this.E1) {
                this.E1 = false;
            }
            this.F1 = null;
        }
        return true;
    }

    @Override // defpackage.uo0
    public void D0(double d) {
        double d2;
        int iRandom;
        int iRandom2;
        if (this.Y0) {
            this.Y0 = false;
            this.a1.e();
            int iD = this.a1.d();
            this.y0.o(this.x1 + " " + iD);
            if (iD <= 20) {
                this.d1 = 5;
                this.c1 = 5;
            } else if (iD <= 40) {
                this.d1 = 6;
                this.c1 = 6;
            } else if (iD <= 60) {
                this.d1 = 7;
                this.c1 = 7;
            } else {
                this.d1 = 8;
                this.c1 = 8;
            }
            G0(true);
            I0();
            for (int i = 0; i < this.e1; i++) {
                this.t1[i].N();
            }
            String[] strArrSplit = ((String) this.y1.get((int) (Math.random() * this.y1.size()))).split("(?!^)");
            this.B1 = strArrSplit;
            int length = strArrSplit.length;
            this.C1 = length;
            float f = this.d;
            float f2 = this.D1;
            float f3 = (f - ((length * f2) / 2.0f)) + (f2 / 2.0f);
            int i2 = 0;
            while (true) {
                dz2[] dz2VarArr = this.A1;
                if (i2 >= dz2VarArr.length) {
                    break;
                }
                if (i2 < length) {
                    dz2 dz2Var = dz2VarArr[i2];
                    dz2Var.o(this.B1[i2]);
                    dz2Var.j(-1);
                    dz2Var.b = (i2 * this.D1) + f3;
                } else {
                    dz2VarArr[i2].b = -this.b;
                }
                i2++;
            }
            m93[] m93VarArr = new m93[length];
            int i3 = 0;
            for (int i4 = 0; i4 < this.c1; i4++) {
                int i5 = i4 * this.d1;
                if (i4 % 2 == 0) {
                    for (int i6 = 0; i6 < this.d1; i6++) {
                        m93[] m93VarArr2 = this.t1;
                        if (i3 < length) {
                            m93 m93Var = m93VarArr2[i5 + i6];
                            m93Var.k0 = true;
                            m93VarArr[i3] = m93Var;
                            i3++;
                        } else {
                            m93VarArr2[i5 + i6].k0 = false;
                        }
                    }
                } else {
                    for (int i7 = r13 - 1; i7 >= 0; i7--) {
                        m93[] m93VarArr3 = this.t1;
                        if (i3 < length) {
                            m93 m93Var2 = m93VarArr3[i5 + i7];
                            m93Var2.k0 = true;
                            m93VarArr[i3] = m93Var2;
                            i3++;
                        } else {
                            m93VarArr3[i5 + i7].k0 = false;
                        }
                    }
                }
            }
            for (int i8 = 0; i8 < 100; i8++) {
                if (Math.random() < 0.5d) {
                    m93 m93VarH0 = H0(m93VarArr[0]);
                    if (m93VarH0 != null) {
                        int i9 = length - 1;
                        m93VarArr[i9].k0 = false;
                        while (i9 > 0) {
                            m93VarArr[i9] = m93VarArr[i9 - 1];
                            i9--;
                        }
                        m93VarArr[0] = m93VarH0;
                        m93VarH0.k0 = true;
                    }
                } else {
                    int i10 = length - 1;
                    m93 m93VarH02 = H0(m93VarArr[i10]);
                    if (m93VarH02 != null) {
                        m93VarArr[0].k0 = false;
                        int i11 = 0;
                        while (i11 < i10) {
                            int i12 = i11 + 1;
                            m93VarArr[i11] = m93VarArr[i12];
                            i11 = i12;
                        }
                        m93VarArr[i10] = m93VarH02;
                        m93VarH02.k0 = true;
                    }
                }
            }
            for (int i13 = 0; i13 < length; i13++) {
                m93VarArr[i13].j0 = this.B1[i13];
            }
            for (m93 m93Var3 : this.t1) {
                if (!m93Var3.k0) {
                    m93Var3.j0 = String.valueOf((char) ((Math.random() * 26.0d) + 65.0d));
                }
            }
            for (m93 m93Var4 : this.t1) {
                m93Var4.R();
            }
            int iD2 = this.b1.a.d();
            int i14 = this.v1;
            do {
                d2 = iD2;
                iRandom = (int) (Math.random() * d2);
                this.v1 = iRandom;
            } while (iRandom == i14);
            do {
                iRandom2 = (int) (Math.random() * d2);
                this.w1 = iRandom2;
            } while (this.v1 == iRandom2);
            for (m93 m93Var5 : this.t1) {
                m93Var5.P(this.v1);
            }
            this.F1 = null;
            this.H1 = 0;
            int i15 = this.c1;
            if (i15 == 5 || i15 == 6) {
                this.V0 = this.f * 0.05f;
            } else {
                float f4 = this.f;
                if (i15 != 7) {
                    this.V0 = f4 * 0.04f;
                } else {
                    this.V0 = f4 * 0.04f;
                }
            }
            this.W0 = this.V0 * 5.0f * this.C1;
        }
        for (m93 m93Var6 : this.t1) {
            m93Var6.Q(d);
        }
        if (this.Z0) {
            float f5 = this.U0 - this.V0;
            this.U0 = f5;
            float f6 = this.R0;
            float f7 = f6 + ((f5 - f6) / 5.0f);
            this.R0 = f7;
            float f8 = f7 / this.b;
            double d3 = f8;
            this.O0.setColor(Color.rgb(d3 < 0.5d ? 255 : (int) ((1.0d - ((d3 - 0.5d) * 2.0d)) * 255.0d), d3 <= 0.5d ? (int) (f8 * 510.0f) : 255, 0));
            if (this.R0 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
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
        this.h1 = f5;
        float f6 = this.o;
        if (f5 < f6) {
            this.o1 = (f3 - f6) / (f3 - f5);
            this.h1 = f6;
        } else {
            this.o1 = 1.0f;
        }
        float f7 = this.o1;
        this.p1 = this.k1 * f7;
        this.q1 = this.l1 * f7;
        float f8 = this.m1 * f7;
        this.r1 = f8;
        this.s1 = f4 * f7;
        float f9 = this.d - (f8 / 2.0f);
        this.f1 = f9;
        this.g1 = this.b - f9;
        float f10 = this.h1;
        float f11 = this.z1;
        this.i1 = f10 + (f7 * f11);
        float f12 = f11 - (f2 * 20.0f);
        for (dz2 dz2Var : this.A1) {
            dz2Var.c = f12;
        }
        float f13 = this.h1;
        this.T0 = f13;
        float fMin = Math.min(this.o, f13 - (this.f * 5.0f));
        this.S0 = fMin;
        float f14 = this.T0 - fMin;
        float f15 = this.f;
        boolean z = f14 > f15 * 40.0f;
        this.X0 = z;
        if (z) {
            this.Q0.l(15.0f * f15, fMin + Math.min((f14 / 2.0f) + (10.0f * f15), f15 * 40.0f));
        }
        I0();
    }

    public final boolean F0(m93 m93Var, m93 m93Var2) {
        int iAbs = Math.abs(m93Var.V - m93Var2.V);
        int iAbs2 = Math.abs(m93Var.W - m93Var2.W);
        return (iAbs == 1 && iAbs2 == 0) || (iAbs == 0 && iAbs2 == 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m93 H0(m93 m93Var) {
        m93 m93Var2;
        int i;
        int i2;
        int i3;
        if (Math.random() >= 0.5d || (i3 = m93Var.V) <= 0) {
            m93Var2 = null;
        } else {
            m93Var2 = this.t1[((i3 - 1) * this.d1) + m93Var.W];
            if (m93Var2.k0) {
            }
        }
        if (m93Var2 == null && Math.random() < 0.5d && (i2 = m93Var.V) < this.c1 - 1) {
            m93Var2 = this.t1[((i2 + 1) * this.d1) + m93Var.W];
            if (m93Var2.k0) {
                m93Var2 = null;
            }
        }
        if (m93Var2 == null && Math.random() < 0.5d && (i = m93Var.W) > 0) {
            m93Var2 = this.t1[((m93Var.V * this.d1) + i) - 1];
            if (m93Var2.k0) {
                m93Var2 = null;
            }
        }
        if (m93Var2 == null && Math.random() < 0.5d) {
            int i4 = m93Var.W;
            int i5 = this.d1;
            if (i4 < i5 - 1) {
                m93 m93Var3 = this.t1[(m93Var.V * i5) + i4 + 1];
                if (m93Var3.k0) {
                    return null;
                }
                return m93Var3;
            }
        }
        return m93Var2;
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
            canvas.translate(this.f1, this.h1);
            float f2 = this.o1;
            if (f2 != 1.0f) {
                canvas.scale(f2, f2);
            }
            for (int i = 0; i < this.C1; i++) {
                this.A1[i].c(canvas);
            }
            for (m93 m93Var : this.t1) {
                m93Var.f(canvas);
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
        Paint paint = new Paint();
        this.N0 = paint;
        paint.setColor(-14540254);
        this.x1 = App.X1(xz1.S6);
        this.y1 = n23.E(this.a, vz1.k0);
        this.z1 = this.f * 70.0f;
        this.A1 = new dz2[10];
        for (int i = 0; i < 10; i++) {
            dz2 dz2Var = new dz2("", 36.0f, -1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, this.a.z);
            dz2Var.h(Paint.Align.CENTER);
            this.A1[i] = dz2Var;
        }
        this.D1 = this.f * 40.0f;
        this.c1 = 5;
        this.d1 = 5;
        G0(false);
        Paint paint2 = new Paint();
        this.O0 = paint2;
        paint2.setColor(-16711936);
        Paint paint3 = new Paint();
        this.P0 = paint3;
        paint3.setColor(-12303292);
        this.Q0 = new dz2(App.X1(xz1.d6), 30.0f, -1, 6.0f, -16777216, this.a.z);
        this.a1 = new c62();
        this.G1 = new ArrayList(2);
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.Z0 = false;
        float f = this.b;
        this.U0 = f;
        this.R0 = f;
        this.O0.setColor(-16711936);
        this.d1 = 0;
        this.c1 = 0;
        this.a1.g(0);
        this.Y0 = true;
        this.E1 = false;
    }

    @Override // defpackage.g33
    public void y(SensorEvent sensorEvent) {
    }
}
