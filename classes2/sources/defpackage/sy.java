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
public class sy extends uo0 {
    public ry A1;
    public ry B1;
    public ArrayList C1;
    public boolean D1;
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
    public int Z0;
    public int a1;
    public int b1;
    public pn0 c1;
    public int d1;
    public int e1;
    public int f1;
    public c62 g1;
    public c62 h1;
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
    public float u1;
    public ry[] v1;
    public float w1;
    public float x1;
    public boolean y1;
    public ArrayList z1;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public a() {
        }

        public void q0() {
            int i = 0;
            for (ry ryVar : sy.this.v1) {
                ryVar.P(ryVar.X);
            }
            ArrayList arrayList = sy.this.z1;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qn0 qn0Var = (qn0) obj;
                qn0Var.P(qn0Var.X);
            }
        }
    }

    public sy(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.g33
    public void B(int i, float f, float f2) {
        if (this.b0 == null && this.Z0 == this.a1) {
            float f3 = f2 - this.k1;
            for (int i2 = 0; i2 < this.f1; i2++) {
                this.v1[i2].M(f, f3);
            }
            float f4 = this.i1;
            if (f <= f4 || f >= this.j1) {
                return;
            }
            float f5 = this.k1;
            if (f2 <= f5 || f2 >= this.l1) {
                return;
            }
            ry ryVar = this.v1[((int) ((f - f4) / this.r1)) + (((int) ((f2 - f5) / this.s1)) * this.e1)];
            ry ryVar2 = this.A1;
            if (ryVar2 != null && (!G0(ryVar, ryVar2) || ryVar == this.B1 || !ryVar.a0.c(this.A1.a0))) {
                ry ryVar3 = this.B1;
                if (ryVar == ryVar3) {
                    I0(this.A1, ryVar3);
                    ArrayList arrayList = this.C1;
                    arrayList.remove(arrayList.size() - 1);
                    if (!this.C1.contains(this.A1)) {
                        this.A1.l0 = false;
                    }
                    this.A1 = this.B1;
                    int size = this.C1.size();
                    this.B1 = size > 1 ? (ry) this.C1.get(size - 2) : null;
                    K0();
                    if (this.D1 && !M0()) {
                        this.D1 = false;
                        this.N0.setColor(-1);
                    }
                }
            } else if (!this.D1 || !ryVar.l0) {
                if (ryVar.l0) {
                    this.D1 = true;
                    this.N0.setColor(n23.w(this.c1.b[ryVar.X] - 16777216, 0.4f));
                    this.a.m.d(ap2.X);
                }
                ryVar.l0 = true;
                ry ryVar4 = this.A1;
                if (ryVar4 != null) {
                    H0(ryVar, ryVar4);
                }
                this.C1.add(ryVar);
                this.B1 = this.A1;
                this.A1 = ryVar;
                K0();
            }
            if (this.Y0) {
                return;
            }
            this.Y0 = true;
        }
    }

    @Override // defpackage.g33
    public boolean C(int i, float f, float f2) {
        int size;
        int i2;
        if (!super.C(i, f, f2) && this.b0 == null && this.Z0 == this.a1 && this.C1.size() > 0) {
            if (M0()) {
                c62 c62Var = this.A1.a0;
                int i3 = 0;
                int i4 = 0;
                for (ry ryVar : this.v1) {
                    if (ryVar.a0.c(c62Var)) {
                        i3++;
                        ryVar.f0 = true;
                        if (ryVar.c0) {
                            ryVar.O(false);
                            i4++;
                            d(ryVar.k, this.k1 + ryVar.l);
                        }
                    }
                }
                this.N0.setColor(-1);
                this.a.m.d(ap2.A);
                size = i3;
                i2 = i4;
            } else {
                size = this.C1.size();
                if (size < 2) {
                    size = 0;
                    i2 = 0;
                } else {
                    ArrayList arrayList = this.C1;
                    int size2 = arrayList.size();
                    i2 = 0;
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj = arrayList.get(i5);
                        i5++;
                        ry ryVar2 = (ry) obj;
                        if (!ryVar2.f0) {
                            ryVar2.f0 = true;
                            if (ryVar2.c0) {
                                ryVar2.O(false);
                                i2++;
                                d(ryVar2.k, this.k1 + ryVar2.l);
                            }
                        }
                    }
                }
            }
            if (size > 0) {
                this.v0.a(size);
                this.y0.o(this.x0 + ": " + this.v0.d());
                if (i2 > 0) {
                    W(i2);
                    this.a.m.d(ap2.p);
                }
                float f3 = this.U0 + (this.W0 * size);
                this.U0 = f3;
                float f4 = this.b;
                if (f3 > f4) {
                    this.U0 = f4;
                }
                this.a.m.d(ap2.u);
                this.Z0 = this.b1;
            }
            ArrayList arrayList2 = this.C1;
            int size3 = arrayList2.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj2 = arrayList2.get(i6);
                i6++;
                ((ry) obj2).R();
            }
            this.C1.clear();
            this.B1 = null;
            this.A1 = null;
            this.D1 = false;
        }
        return true;
    }

    @Override // defpackage.uo0
    public void D0(double d) {
        for (ry ryVar : this.v1) {
            ryVar.Q(d);
        }
        if (this.Z0 == this.b1) {
            int iD = this.h1.d();
            for (ry ryVar2 : this.v1) {
                if (ryVar2.f0) {
                    ryVar2.f0 = false;
                    qn0 qn0Var = new qn0(this.c1, 0, 0);
                    qn0Var.P(ryVar2.X);
                    qn0Var.x = -0.05f;
                    qn0Var.w = -0.05f;
                    qn0Var.x(ryVar2.k, ryVar2.l);
                    this.z1.add(qn0Var);
                    for (int i = ryVar2.V; i >= 0; i--) {
                        ry[] ryVarArr = this.v1;
                        int i2 = ryVar2.W;
                        ry ryVar3 = ryVarArr[(i * iD) + i2];
                        if (ryVar3.V > 0) {
                            ry ryVar4 = ryVarArr[((i - 1) * iD) + i2];
                            ryVar3.P(ryVar4.a0.d());
                            ryVar3.O(ryVar4.c0);
                            ryVar3.l = ryVar4.l;
                        } else {
                            ryVar3.P(J0());
                            ryVar3.O(Math.random() < 0.10000000149011612d);
                            ryVar3.l -= this.n1;
                        }
                        ryVar3.q0 = true;
                    }
                }
            }
            if (L0()) {
                this.Z0 = this.a1;
            } else {
                int iJ0 = J0();
                for (ry ryVar5 : this.v1) {
                    if (ryVar5.X == iJ0) {
                        ryVar5.f0 = true;
                    }
                }
            }
            this.y1 = false;
        }
        if (!this.y1) {
            this.y1 = true;
            for (ry ryVar6 : this.v1) {
                if (ryVar6.q0 || ryVar6.r0) {
                    if (this.y1) {
                        this.y1 = false;
                    }
                    float f = ryVar6.q;
                    if (f < this.x1) {
                        float f2 = ryVar6.n;
                        float f3 = ryVar6.l;
                        float f4 = this.w1;
                        if (f2 <= f3) {
                            f4 = -f4;
                        }
                        ryVar6.q = f + f4;
                    }
                    ryVar6.G();
                    float fAbs = Math.abs(ryVar6.l - ryVar6.n);
                    float f5 = ryVar6.q;
                    if (fAbs < f5) {
                        if (ryVar6.q0) {
                            ryVar6.q0 = false;
                            ryVar6.r0 = true;
                            ryVar6.q = f5 * (-0.2f);
                        } else {
                            ryVar6.r0 = false;
                            ryVar6.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            ryVar6.l = ryVar6.n;
                        }
                    }
                }
            }
        }
        int size = this.z1.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            qn0 qn0Var2 = (qn0) this.z1.get(size);
            qn0Var2.E();
            if (qn0Var2.r < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                this.z1.remove(size);
            }
        }
        if (this.Y0) {
            float f6 = this.U0 - this.V0;
            this.U0 = f6;
            float f7 = this.R0;
            float f8 = f7 + ((f6 - f7) / 5.0f);
            this.R0 = f8;
            float f9 = f8 / this.b;
            double d2 = f9;
            this.O0.setColor(Color.rgb(d2 < 0.5d ? 255 : (int) ((1.0d - ((d2 - 0.5d) * 2.0d)) * 255.0d), d2 <= 0.5d ? (int) (f9 * 510.0f) : 255, 0));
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
        this.l1 = f3;
        float f4 = this.p1;
        float f5 = f3 - f4;
        this.k1 = f5;
        float f6 = this.o;
        if (f5 < f6) {
            this.q1 = (f3 - f6) / (f3 - f5);
            this.k1 = f6;
        } else {
            this.q1 = 1.0f;
        }
        float f7 = this.q1;
        this.r1 = this.m1 * f7;
        this.s1 = this.n1 * f7;
        float f8 = this.o1 * f7;
        this.t1 = f8;
        this.u1 = f7 * f4;
        float f9 = this.d - (f8 / 2.0f);
        this.i1 = f9;
        this.j1 = this.b - f9;
        float f10 = this.k1;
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
        float f13 = this.n1 * 0.5f;
        for (int i = 0; i < this.d1; i++) {
            float f14 = this.m1 * 0.5f;
            int i2 = this.e1 * i;
            for (int i3 = 0; i3 < this.e1; i3++) {
                this.v1[i2 + i3].s(f14, f13);
                f14 += this.m1;
            }
            f13 += this.n1;
        }
    }

    public final boolean G0(ry ryVar, ry ryVar2) {
        int iAbs = Math.abs(ryVar.V - ryVar2.V);
        int iAbs2 = Math.abs(ryVar.W - ryVar2.W);
        return (iAbs == 1 && iAbs2 == 0) || (iAbs == 0 && iAbs2 == 1);
    }

    public final void H0(ry ryVar, ry ryVar2) {
        int i = ryVar.V;
        int i2 = ryVar2.V;
        if (i > i2) {
            ryVar2.o0 = true;
            ryVar.m0 = true;
        } else if (i < i2) {
            ryVar.o0 = true;
            ryVar2.m0 = true;
        }
        int i3 = ryVar.W;
        int i4 = ryVar2.W;
        if (i3 > i4) {
            ryVar2.p0 = true;
            ryVar.n0 = true;
        } else if (i3 < i4) {
            ryVar.p0 = true;
            ryVar2.n0 = true;
        }
    }

    public final void I0(ry ryVar, ry ryVar2) {
        int i = ryVar.V;
        int i2 = ryVar2.V;
        if (i > i2) {
            ryVar2.o0 = false;
            ryVar.m0 = false;
        } else if (i < i2) {
            ryVar.o0 = false;
            ryVar2.m0 = false;
        }
        int i3 = ryVar.W;
        int i4 = ryVar2.W;
        if (i3 > i4) {
            ryVar2.p0 = false;
            ryVar.n0 = false;
        } else if (i3 < i4) {
            ryVar.p0 = false;
            ryVar2.n0 = false;
        }
    }

    public final int J0() {
        return (int) (Math.random() * 5.0d);
    }

    public final void K0() {
        if (this.C1.size() > 1) {
            this.a.m.f(ap2.R, ((r0 - 1) * 0.2f) + 1.0f);
        }
    }

    public final boolean L0() {
        int iD = this.g1.d();
        int iD2 = this.h1.d();
        int i = iD * iD2;
        for (int i2 = 0; i2 < i; i2++) {
            ry[] ryVarArr = this.v1;
            ry ryVar = ryVarArr[i2];
            if ((ryVar.V < iD - 1 && ryVar.X == ryVarArr[i2 + iD2].X) || (ryVar.W < iD2 - 1 && ryVar.X == ryVarArr[i2 + 1].X)) {
                return true;
            }
        }
        return false;
    }

    public final boolean M0() {
        int size = this.C1.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < size; i3++) {
                if (this.C1.get(i) == this.C1.get(i3)) {
                    return true;
                }
            }
            i = i2;
        }
        return false;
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
            canvas.clipRect(this.i1, this.k1, this.j1, this.l1);
            canvas.translate(this.i1, this.k1);
            float f2 = this.q1;
            if (f2 != 1.0f) {
                canvas.scale(f2, f2);
            }
            ArrayList arrayList = this.z1;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((qn0) obj).f(canvas);
            }
            for (ry ryVar : this.v1) {
                ryVar.f(canvas);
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
        paint.setColor(-1);
        this.d1 = 6;
        this.g1 = new c62(6);
        this.e1 = 6;
        this.h1 = new c62(6);
        int i = this.e1;
        float f = (480 / i) * this.f;
        this.m1 = f;
        this.n1 = f;
        this.o1 = i * f;
        this.p1 = this.d1 * f;
        this.c1 = new pn0(this.a, this.j, 5, f * 0.7f, true, false, true, true, new a());
        float f2 = this.m1 / 2.0f;
        float f3 = this.n1 / 2.0f;
        int i2 = this.d1 * this.e1;
        this.f1 = i2;
        this.v1 = new ry[i2];
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < this.f1; i5++) {
            this.v1[i5] = new ry(this.c1, i3, i4, f2, f3);
            i4++;
            if (i4 == this.e1) {
                i3++;
                i4 = 0;
            }
        }
        float f4 = this.f;
        this.w1 = 0.4f * f4;
        this.x1 = f4 * 20.0f;
        this.z1 = new ArrayList();
        Paint paint2 = new Paint();
        this.O0 = paint2;
        paint2.setColor(-16711936);
        Paint paint3 = new Paint();
        this.P0 = paint3;
        paint3.setColor(-12303292);
        this.Q0 = new dz2(App.X1(xz1.d6), 30.0f, -1, 6.0f, -16777216, this.a.z);
        this.C1 = new ArrayList();
        this.a1 = 1;
        this.b1 = 2;
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.y0.o(this.x0 + ": 0");
        this.Y0 = false;
        float f = this.f;
        this.V0 = 0.3f * f;
        this.W0 = f * 6.0f;
        float f2 = this.b;
        this.U0 = f2;
        this.R0 = f2;
        this.O0.setColor(-16711936);
        for (ry ryVar : this.v1) {
            ryVar.N();
        }
        this.y1 = true;
        do {
            for (ry ryVar2 : this.v1) {
                ryVar2.P(J0());
            }
        } while (!L0());
        this.C1.clear();
        this.B1 = null;
        this.A1 = null;
        this.D1 = false;
        this.Z0 = this.a1;
    }

    @Override // defpackage.g33
    public void y(SensorEvent sensorEvent) {
    }
}
