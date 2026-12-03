package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.hardware.SensorEvent;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class zt1 extends uo0 {
    public Path A1;
    public qn0 B1;
    public ArrayList C1;
    public ArrayList D1;
    public String E1;
    public dz2 F1;
    public c62 G1;
    public c62 H1;
    public c62 I1;
    public c62 J1;
    public int[] K1;
    public int N0;
    public int O0;
    public int P0;
    public int Q0;
    public int R0;
    public Paint S0;
    public float T0;
    public boolean U0;
    public pn0 V0;
    public int W0;
    public int X0;
    public int Y0;
    public float Z0;
    public float a1;
    public float b1;
    public float c1;
    public float d1;
    public float e1;
    public float f1;
    public float g1;
    public float h1;
    public float i1;
    public float j1;
    public float k1;
    public float l1;
    public float m1;
    public qn0[] n1;
    public qn0 o1;
    public qn0 p1;
    public boolean q1;
    public float r1;
    public float s1;
    public float t1;
    public float u1;
    public float v1;
    public float w1;
    public float x1;
    public float y1;
    public Paint z1;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public a() {
        }

        public void q0() {
            int i = 0;
            while (true) {
                int i2 = zt1.this.Y0;
                zt1 zt1Var = zt1.this;
                if (i >= i2) {
                    zt1Var.o1.P(zt1.this.o1.X);
                    zt1.this.p1.P(zt1.this.p1.X);
                    zt1.this.z1.setColor(zt1.this.V0.b[zt1.this.o1.X] + 1744830464);
                    return;
                } else {
                    qn0 qn0Var = zt1Var.n1[i];
                    qn0Var.P(qn0Var.X);
                    i++;
                }
            }
        }
    }

    public zt1(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.g33
    public void B(int i, float f, float f2) {
        if (this.b0 == null) {
            if (this.N0 == this.O0 && f2 > this.d1 && f2 < this.e1) {
                this.N0 = this.P0;
            }
            if (this.N0 == this.P0) {
                float f3 = f - this.b1;
                float f4 = f2 - this.d1;
                float f5 = this.i1;
                float f6 = f3 / f5;
                float f7 = f4 / f5;
                for (int i2 = 0; i2 < this.Y0; i2++) {
                    this.n1[i2].M(f6, f7);
                }
                this.o1.M(f6, f7);
                this.p1.M(f6, f7);
                R0(f6, Math.min(f7, this.f1));
            }
        }
    }

    @Override // defpackage.g33
    public boolean C(int i, float f, float f2) {
        if (super.C(i, f, f2) || this.b0 != null || this.N0 != this.P0) {
            return false;
        }
        this.a.m.d(ap2.t);
        double dAtan2 = (float) Math.atan2(Math.min((f2 - this.d1) / this.i1, this.g1) - this.s1, ((f - this.b1) / this.i1) - this.r1);
        this.o1.p = this.f * 10.0f * ((float) Math.cos(dAtan2));
        this.o1.q = this.f * 10.0f * ((float) Math.sin(dAtan2));
        this.o1.I();
        this.N0 = this.Q0;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015c  */
    @Override // defpackage.uo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D0(double d) {
        qn0 qn0Var;
        boolean z;
        int i;
        int i2 = 0;
        for (int i3 = 0; i3 < this.Y0; i3++) {
            qn0 qn0Var2 = this.n1[i3];
            if (qn0Var2.b0) {
                qn0Var2.Q(d);
                qn0Var2.C();
                if (this.N0 == this.Q0) {
                    qn0 qn0Var3 = this.o1;
                    qn0Var2.M(qn0Var3.k, qn0Var3.l);
                }
            }
        }
        this.o1.Q(d);
        this.p1.Q(d);
        if (this.N0 == this.Q0) {
            this.o1.C();
            qn0 qn0Var4 = this.o1;
            float f = qn0Var4.k;
            if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                qn0Var4.p = -qn0Var4.p;
                qn0Var4.k = -f;
            } else {
                float f2 = qn0Var4.e;
                float f3 = f + f2;
                float f4 = this.b;
                if (f3 > f4) {
                    qn0Var4.p = -qn0Var4.p;
                    qn0Var4.k = f - ((f2 + f) - f4);
                }
            }
            float f5 = qn0Var4.l;
            if (f5 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                Q0(this.n1[(int) (qn0Var4.i() / this.Z0)]);
            } else if (f5 < this.g1) {
                int i4 = (int) (f5 / this.a1);
                int i5 = (int) (qn0Var4.i() / this.Z0);
                int iMin = Math.min(i5 + 1, this.X0 - 1);
                int iMax = Math.max(0, i5 - 1);
                while (true) {
                    if (iMax > iMin) {
                        qn0Var = null;
                        break;
                    }
                    qn0Var = this.n1[(this.X0 * i4) + iMax];
                    if (qn0Var.b0 && qn0Var.d(this.o1.i(), this.o1.j()) < this.h1) {
                        break;
                    } else {
                        iMax++;
                    }
                }
                if (qn0Var != null) {
                    qn0 qn0Var5 = this.o1;
                    if (qn0Var5.l - qn0Var.l <= Math.abs(qn0Var5.i() - qn0Var.i()) || (i = qn0Var.V + 1) > this.W0 - 1) {
                        z = false;
                        if (!z) {
                            float f6 = this.o1.k;
                            float f7 = qn0Var.k;
                            int i6 = qn0Var.W;
                            if (f6 < f7) {
                                int i7 = i6 - 1;
                                if (i7 >= 0) {
                                    qn0[] qn0VarArr = this.n1;
                                    int i8 = qn0Var.V;
                                    int i9 = this.X0;
                                    qn0 qn0Var6 = qn0VarArr[(i8 * i9) + i7];
                                    if (qn0Var6.b0) {
                                        int i10 = i8 + 1;
                                        if (i10 <= this.W0 - 1) {
                                            qn0 qn0Var7 = qn0VarArr[(i10 * i9) + i7];
                                            if (!qn0Var7.b0) {
                                                Q0(qn0Var7);
                                            }
                                        }
                                    } else {
                                        Q0(qn0Var6);
                                    }
                                    z = true;
                                }
                            } else {
                                int i11 = i6 + 1;
                                int i12 = this.X0;
                                if (i11 <= i12 - 1) {
                                    qn0[] qn0VarArr2 = this.n1;
                                    int i13 = qn0Var.V;
                                    qn0 qn0Var8 = qn0VarArr2[(i13 * i12) + i11];
                                    if (qn0Var8.b0) {
                                        int i14 = i13 + 1;
                                        if (i14 <= this.W0 - 1) {
                                            qn0 qn0Var9 = qn0VarArr2[(i14 * i12) + i11];
                                            if (!qn0Var9.b0) {
                                                Q0(qn0Var9);
                                            }
                                        }
                                    } else {
                                        Q0(qn0Var8);
                                    }
                                    z = true;
                                }
                            }
                        }
                        if (!z) {
                            a0(false, this.a.getResources().getString(xz1.R1));
                        }
                    } else {
                        qn0 qn0Var10 = this.n1[(i * this.X0) + qn0Var.W];
                        if (!qn0Var10.b0) {
                            Q0(qn0Var10);
                            z = true;
                        }
                        if (!z) {
                        }
                        if (!z) {
                        }
                    }
                }
            }
        }
        if (this.N0 == this.R0) {
            this.U0 = false;
            for (int i15 = 0; i15 < this.Y0; i15++) {
                qn0 qn0Var11 = this.n1[i15];
                qn0Var11.e0 = false;
                qn0Var11.d0 = false;
            }
            ArrayList arrayList = new ArrayList();
            qn0 qn0Var12 = this.B1;
            L0(qn0Var12, qn0Var12.X, arrayList);
            int size = arrayList.size();
            if (size >= 3) {
                for (int i16 = 0; i16 < size; i16++) {
                    qn0 qn0Var13 = (qn0) arrayList.get(i16);
                    qn0Var13.b0 = false;
                    int[] iArr = this.K1;
                    int i17 = qn0Var13.X;
                    iArr[i17] = iArr[i17] - 1;
                    qn0 qn0Var14 = new qn0(this.V0, 0, 0);
                    qn0Var14.x(qn0Var13.k, qn0Var13.l);
                    qn0Var14.P(qn0Var13.X);
                    qn0Var14.I();
                    qn0Var14.E = -10;
                    qn0Var14.x = 0.01f;
                    qn0Var14.w = 0.01f;
                    synchronized (this.C1) {
                        this.C1.add(qn0Var14);
                    }
                    P0(qn0Var13);
                }
                this.a.m.d(ap2.u);
                for (int i18 = 0; i18 < this.X0; i18++) {
                    K0(this.n1[i18]);
                }
                for (int i19 = 0; i19 < this.Y0; i19++) {
                    qn0 qn0Var15 = this.n1[i19];
                    if (qn0Var15.b0 && !qn0Var15.e0) {
                        qn0Var15.b0 = false;
                        int[] iArr2 = this.K1;
                        int i20 = qn0Var15.X;
                        iArr2[i20] = iArr2[i20] - 1;
                        qn0 qn0Var16 = new qn0(this.V0, 0, 0);
                        qn0Var16.x(qn0Var15.k, qn0Var15.l);
                        qn0Var16.P(qn0Var15.X);
                        qn0Var16.I();
                        qn0Var16.q = this.f * 20.0f;
                        qn0Var16.s = 1.1f;
                        synchronized (this.D1) {
                            this.D1.add(qn0Var16);
                        }
                        P0(qn0Var15);
                    }
                }
                this.J1.b();
                if (this.J1.d() <= 0) {
                    this.J1.g(this.I1.d());
                    int i21 = (this.W0 - 1) * this.X0;
                    for (int i22 = 0; i22 < this.X0; i22++) {
                        if (this.n1[i21 + i22].b0) {
                            a0(false, this.a.getResources().getString(xz1.R1));
                        }
                    }
                    for (int i23 = this.W0 - 1; i23 > 0; i23--) {
                        int i24 = this.X0 * i23;
                        int i25 = 0;
                        while (true) {
                            int i26 = this.X0;
                            if (i25 < i26) {
                                qn0[] qn0VarArr3 = this.n1;
                                qn0 qn0Var17 = qn0VarArr3[i24 + i25];
                                qn0 qn0Var18 = qn0VarArr3[((i23 - 1) * i26) + i25];
                                boolean z2 = qn0Var18.b0;
                                qn0Var17.b0 = z2;
                                if (z2) {
                                    qn0Var17.L(qn0Var18);
                                }
                                i25++;
                            }
                        }
                    }
                    int iD = this.H1.d();
                    for (int i27 = 0; i27 < this.X0; i27++) {
                        qn0 qn0Var19 = this.n1[i27];
                        qn0Var19.b0 = true;
                        int iRandom = (int) (Math.random() * iD);
                        qn0Var19.P(iRandom);
                        qn0Var19.O(Math.random() < ((double) this.T0));
                        int[] iArr3 = this.K1;
                        iArr3[iRandom] = iArr3[iRandom] + 1;
                    }
                }
            }
            if (this.U0) {
                this.a.m.d(ap2.p);
            }
            while (true) {
                if (i2 >= this.X0) {
                    O0(this.G1.d() + 1);
                    break;
                } else if (this.n1[i2].b0) {
                    break;
                } else {
                    i2++;
                }
            }
            N0();
            this.N0 = this.O0;
        }
        synchronized (this.C1) {
            try {
                if (this.C1.size() > 0) {
                    Iterator it = this.C1.iterator();
                    while (it.hasNext()) {
                        qn0 qn0Var20 = (qn0) it.next();
                        qn0Var20.E();
                        qn0Var20.A();
                        if (qn0Var20.C == 0) {
                            it.remove();
                        }
                    }
                }
            } finally {
            }
        }
        synchronized (this.D1) {
            try {
                if (this.D1.size() > 0) {
                    Iterator it2 = this.D1.iterator();
                    while (it2.hasNext()) {
                        qn0 qn0Var21 = (qn0) it2.next();
                        qn0Var21.E();
                        qn0Var21.C();
                        if (qn0Var21.l > this.c) {
                            it2.remove();
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        this.F1.l(this.y0.b, this.c - (this.f * 15.0f));
        float f = this.c - (this.f * 75.0f);
        float f2 = this.a1;
        float f3 = f - f2;
        this.e1 = f3;
        float f4 = this.g1;
        float f5 = f3 - f4;
        this.d1 = f5;
        float f6 = this.o;
        if (f5 < f6) {
            this.i1 = (f3 - f6) / (f3 - f5);
            this.d1 = f6;
        } else {
            this.i1 = 1.0f;
        }
        float f7 = this.i1;
        this.j1 = this.Z0 * f7;
        this.k1 = f7 * f2;
        float f8 = this.f1 * f7;
        this.l1 = f8;
        this.m1 = f7 * f4;
        float f9 = this.d - (f8 / 2.0f);
        this.b1 = f9;
        this.c1 = this.b - f9;
        float f10 = f2 / 2.0f;
        for (int i = 0; i < this.W0; i++) {
            float f11 = this.Z0 / 2.0f;
            int i2 = this.X0 * i;
            for (int i3 = 0; i3 < this.X0; i3++) {
                this.n1[i2 + i3].s(f11, f10);
                f11 += this.Z0;
            }
            f10 += this.a1;
        }
        float f12 = this.f1 / 2.0f;
        this.r1 = f12;
        float f13 = this.g1 + (this.a1 / 2.0f);
        this.s1 = f13;
        this.p1.s(f12 + (this.Z0 * 1.1f), f13 + (this.f * 7.0f));
        this.y1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f14 = this.Z0 / 2.0f;
        this.t1 = f14;
        this.u1 = this.f1 - f14;
    }

    public final void K0(qn0 qn0Var) {
        if (qn0Var.e0) {
            return;
        }
        qn0Var.e0 = true;
        if (qn0Var.b0) {
            int i = qn0Var.V;
            if (i > 0) {
                K0(this.n1[((i - 1) * this.X0) + qn0Var.W]);
            }
            int i2 = qn0Var.W;
            if (i2 > 0) {
                K0(this.n1[(qn0Var.V * this.X0) + (i2 - 1)]);
            }
            int i3 = qn0Var.W;
            int i4 = this.X0;
            if (i3 < i4 - 1) {
                K0(this.n1[(qn0Var.V * i4) + i3 + 1]);
            }
            int i5 = qn0Var.V;
            if (i5 < this.W0 - 1) {
                K0(this.n1[((i5 + 1) * this.X0) + qn0Var.W]);
            }
        }
    }

    public final void L0(qn0 qn0Var, int i, ArrayList arrayList) {
        if (qn0Var.d0) {
            return;
        }
        qn0Var.d0 = true;
        if (qn0Var.b0 && qn0Var.X == i) {
            arrayList.add(qn0Var);
            int i2 = qn0Var.V;
            if (i2 > 0) {
                L0(this.n1[((i2 - 1) * this.X0) + qn0Var.W], i, arrayList);
            }
            int i3 = qn0Var.W;
            if (i3 > 0) {
                L0(this.n1[(qn0Var.V * this.X0) + (i3 - 1)], i, arrayList);
            }
            int i4 = qn0Var.W;
            int i5 = this.X0;
            if (i4 < i5 - 1) {
                L0(this.n1[(qn0Var.V * i5) + i4 + 1], i, arrayList);
            }
            int i6 = qn0Var.V;
            if (i6 < this.W0 - 1) {
                L0(this.n1[((i6 + 1) * this.X0) + qn0Var.W], i, arrayList);
            }
        }
    }

    public final int M0() {
        int iRandom;
        int iD = this.H1.d();
        int i = 0;
        do {
            iRandom = (int) (Math.random() * iD);
            if (this.K1[iRandom] != 0) {
                break;
            }
            i++;
        } while (i < 100);
        return iRandom;
    }

    public final void N0() {
        int iM0 = this.p1.X;
        if (this.K1[iM0] == 0) {
            iM0 = M0();
        }
        this.o1.P(iM0);
        this.p1.P(M0());
        this.o1.O(Math.random() < ((double) this.T0));
        this.o1.s(this.r1, this.s1);
        this.o1.J();
        this.z1.setColor(this.V0.b[iM0] + 1744830464);
    }

    public final void O0(int i) {
        this.N0 = this.O0;
        this.G1.g(i);
        this.F1.o(this.E1 + " " + i);
        int iMin = Math.min(i + 1, this.V0.a.d());
        this.H1.g(iMin);
        this.K1 = new int[iMin];
        double d = (double) iMin;
        this.p1.P((int) (Math.random() * d));
        this.I1.g((int) Math.ceil(this.X0 * 1.25d));
        this.J1.g(this.I1.d());
        this.T0 = Math.min((i * 0.05f) + 0.05f, 0.5f);
        int iMin2 = Math.min((i / 3) + 5, this.W0 - 3);
        for (int i2 = 0; i2 < this.Y0; i2++) {
            qn0 qn0Var = this.n1[i2];
            boolean z = true;
            qn0Var.b0 = qn0Var.V < iMin2;
            int iRandom = (int) (Math.random() * d);
            if (qn0Var.b0) {
                int[] iArr = this.K1;
                iArr[iRandom] = iArr[iRandom] + 1;
            }
            qn0Var.P(iRandom);
            if (Math.random() >= this.T0) {
                z = false;
            }
            qn0Var.O(z);
            qn0Var.N();
        }
    }

    public final void P0(qn0 qn0Var) {
        this.v0.a(3);
        this.y0.o(this.x0 + ": " + this.v0.d());
        if (qn0Var.c0) {
            W(1);
            d(qn0Var.k, this.d1 + qn0Var.l);
            this.U0 = true;
        }
    }

    public final void Q0(qn0 qn0Var) {
        qn0Var.L(this.o1);
        qn0Var.b0 = true;
        this.B1 = qn0Var;
        int[] iArr = this.K1;
        int i = this.o1.X;
        iArr[i] = iArr[i] + 1;
        this.N0 = this.R0;
    }

    public final void R0(float f, float f2) {
        float fS0 = S0(this.r1, this.s1, f, f2, this.y1);
        this.x1 = fS0;
        float f3 = this.t1;
        if (fS0 < f3) {
            this.q1 = true;
            this.v1 = f3;
            this.w1 = T0(this.r1, this.s1, f, f2, f3);
            float f4 = this.t1;
            this.x1 = f4 + (f4 - this.x1);
            return;
        }
        float f5 = this.u1;
        if (fS0 <= f5) {
            this.q1 = false;
            return;
        }
        this.q1 = true;
        this.v1 = f5;
        this.w1 = T0(this.r1, this.s1, f, f2, f5);
        float f6 = this.u1;
        this.x1 = f6 - (this.x1 - f6);
    }

    public final float S0(float f, float f2, float f3, float f4, float f5) {
        return f + ((Math.abs(f5 - f2) / Math.abs(f4 - f2)) * (f3 - f));
    }

    public final float T0(float f, float f2, float f3, float f4, float f5) {
        return f2 + (((f5 - f) / (f3 - f)) * (f4 - f2));
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.S0);
        if (this.b0 == null) {
            canvas.save();
            canvas.translate(this.b1, this.d1);
            float f2 = this.i1;
            if (f2 != 1.0f) {
                canvas.scale(f2, f2);
            }
            if (this.N0 == this.P0) {
                if (this.q1) {
                    this.A1.reset();
                    this.A1.moveTo(this.r1, this.s1);
                    this.A1.lineTo(this.v1, this.w1);
                    this.A1.lineTo(this.x1, this.y1);
                    canvas.drawPath(this.A1, this.z1);
                } else {
                    canvas.drawLine(this.r1, this.s1, this.x1, this.y1, this.z1);
                }
            }
            for (int i = 0; i < this.Y0; i++) {
                qn0 qn0Var = this.n1[i];
                if (qn0Var.b0) {
                    qn0Var.f(canvas);
                }
            }
            this.o1.f(canvas);
            this.p1.f(canvas);
            synchronized (this.C1) {
                try {
                    int size = this.C1.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ((qn0) this.C1.get(i2)).g(canvas, f);
                    }
                } finally {
                }
            }
            synchronized (this.D1) {
                try {
                    int size2 = this.D1.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ((qn0) this.D1.get(i3)).g(canvas, f);
                    }
                } finally {
                }
            }
            canvas.restore();
            this.F1.c(canvas);
        }
        super.b(canvas, f);
    }

    @Override // defpackage.g33
    public int g() {
        return 5;
    }

    @Override // defpackage.g33
    public String h() {
        return "coin/coin_tiny.png";
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        super.l();
        this.W0 = 9;
        this.X0 = 8;
        float f = (480 / 8) * this.f;
        this.Z0 = f;
        float f2 = 0.9f * f;
        this.a1 = f2;
        this.h1 = f2;
        this.f1 = 8 * f;
        this.g1 = f2 * 9;
        this.V0 = new pn0(this.a, this.j, 8, f, true, false, true, true, new a());
        int i = this.W0 * this.X0;
        this.Y0 = i;
        this.n1 = new qn0[i];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.Y0; i4++) {
            this.n1[i4] = new qn0(this.V0, i2, i3);
            i3++;
            if (i3 == this.X0) {
                i2++;
                i3 = 0;
            }
        }
        this.o1 = new qn0(this.V0, 0, 0);
        qn0 qn0Var = new qn0(this.V0, 0, 0);
        this.p1 = qn0Var;
        qn0Var.z(0.7f, 0.7f);
        this.C1 = new ArrayList();
        this.D1 = new ArrayList();
        Paint paint = new Paint();
        this.S0 = paint;
        paint.setColor(-14540254);
        this.E1 = App.X1(xz1.V1);
        this.G1 = new c62();
        this.H1 = new c62();
        this.I1 = new c62();
        this.J1 = new c62();
        this.F1 = new dz2("", 25.0f, -1, 6.0f, -16777216, this.a.z);
        Paint paint2 = new Paint(1);
        this.z1 = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.z1.setStrokeWidth(this.Z0);
        this.z1.setStrokeCap(Paint.Cap.ROUND);
        this.A1 = new Path();
        this.O0 = 0;
        this.P0 = 1;
        this.Q0 = 2;
        this.R0 = 3;
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.y0.o(this.x0 + ": 0");
        O0(1);
        this.o1.N();
        this.p1.N();
        N0();
        synchronized (this.C1) {
            this.C1.clear();
        }
        synchronized (this.D1) {
            this.D1.clear();
        }
    }

    @Override // defpackage.g33
    public void y(SensorEvent sensorEvent) {
    }
}
