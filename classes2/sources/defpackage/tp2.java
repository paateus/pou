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
public class tp2 extends uo0 {
    public float A1;
    public float B1;
    public float C1;
    public float D1;
    public Paint E1;
    public Path F1;
    public ArrayList G1;
    public ArrayList H1;
    public ArrayList I1;
    public qn0 J1;
    public String K1;
    public dz2 L1;
    public c62 M1;
    public int N0;
    public c62 N1;
    public int O0;
    public c62 O1;
    public int P0;
    public c62 P1;
    public int Q0;
    public int[] Q1;
    public int R0;
    public Paint S0;
    public float T0;
    public boolean U0;
    public pn0 V0;
    public qn0[] W0;
    public int X0;
    public int Y0;
    public int Z0;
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
    public float n1;
    public float o1;
    public float p1;
    public float q1;
    public float r1;
    public float s1;
    public qn0 t1;
    public qn0 u1;
    public boolean v1;
    public float w1;
    public float x1;
    public float y1;
    public float z1;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public a() {
        }

        public void q0() {
            int i = 0;
            while (true) {
                int i2 = tp2.this.X0;
                tp2 tp2Var = tp2.this;
                if (i >= i2) {
                    tp2Var.t1.P(tp2.this.t1.X);
                    tp2.this.u1.P(tp2.this.u1.X);
                    tp2.this.E1.setColor(tp2.this.V0.b[tp2.this.t1.X] + 1744830464);
                    tp2.this.V0.o.z(0.5f, 0.5f);
                    tp2.this.V0.o.l -= tp2.this.f * 7.0f;
                    return;
                }
                int i3 = tp2Var.Y0 * i;
                for (int iQ0 = tp2.this.Q0(i); iQ0 < tp2.this.Y0; iQ0 += 2) {
                    qn0 qn0Var = tp2.this.W0[i3 + iQ0];
                    qn0Var.P(qn0Var.X);
                }
                i++;
            }
        }
    }

    public tp2(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    private void N0(qn0 qn0Var) {
        if (qn0Var.e0) {
            return;
        }
        qn0Var.e0 = true;
        if (qn0Var.b0) {
            int i = qn0Var.V;
            if (i > 0) {
                int i2 = (i - 1) * this.Y0;
                int i3 = qn0Var.W;
                int i4 = i2 + i3;
                if (i3 > Q0(i)) {
                    N0(this.W0[i4 - 1]);
                }
                if (qn0Var.W < this.Y0 - 1) {
                    N0(this.W0[i4 + 1]);
                }
            }
            if (qn0Var.W > Q0(qn0Var.V) + 1) {
                N0(this.W0[(qn0Var.V * this.Y0) + (qn0Var.W - 2)]);
            }
            int i5 = qn0Var.W;
            int i6 = this.Y0;
            if (i5 < i6 - 2) {
                N0(this.W0[(qn0Var.V * i6) + i5 + 2]);
            }
            int i7 = qn0Var.V;
            if (i7 < this.X0 - 1) {
                int i8 = (i7 + 1) * this.Y0;
                int i9 = qn0Var.W;
                int i10 = i8 + i9;
                if (i9 > Q0(i7)) {
                    N0(this.W0[i10 - 1]);
                }
                if (qn0Var.W < this.Y0 - 1) {
                    N0(this.W0[i10 + 1]);
                }
            }
        }
    }

    private void O0(qn0 qn0Var, int i, ArrayList arrayList) {
        if (qn0Var.d0) {
            return;
        }
        qn0Var.d0 = true;
        if (qn0Var.b0 && qn0Var.X == i) {
            arrayList.add(qn0Var);
            int i2 = qn0Var.V;
            if (i2 > 0) {
                int i3 = (i2 - 1) * this.Y0;
                int i4 = qn0Var.W;
                int i5 = i3 + i4;
                if (i4 > Q0(i2)) {
                    O0(this.W0[i5 - 1], i, arrayList);
                }
                if (qn0Var.W < this.Y0 - 1) {
                    O0(this.W0[i5 + 1], i, arrayList);
                }
            }
            if (qn0Var.W > Q0(qn0Var.V) + 1) {
                O0(this.W0[(qn0Var.V * this.Y0) + (qn0Var.W - 2)], i, arrayList);
            }
            int i6 = qn0Var.W;
            int i7 = this.Y0;
            if (i6 < i7 - 2) {
                O0(this.W0[(qn0Var.V * i7) + i6 + 2], i, arrayList);
            }
            int i8 = qn0Var.V;
            if (i8 < this.X0 - 1) {
                int i9 = (i8 + 1) * this.Y0;
                int i10 = qn0Var.W;
                int i11 = i9 + i10;
                if (i10 > Q0(i8)) {
                    O0(this.W0[i11 - 1], i, arrayList);
                }
                if (qn0Var.W < this.Y0 - 1) {
                    O0(this.W0[i11 + 1], i, arrayList);
                }
            }
        }
    }

    private int P0() {
        int iRandom;
        int iD = this.N1.d();
        int i = 0;
        do {
            iRandom = (int) (Math.random() * iD);
            if (this.Q1[iRandom] != 0) {
                break;
            }
            i++;
        } while (i < 100);
        return iRandom;
    }

    private void R0() {
        int iP0 = this.u1.X;
        if (this.Q1[iP0] == 0) {
            iP0 = P0();
        }
        this.t1.P(iP0);
        this.u1.P(P0());
        this.t1.O(Math.random() < ((double) this.T0));
        this.t1.s(this.y1, this.z1);
        this.t1.J();
        this.E1.setColor(this.V0.b[iP0] + 1744830464);
    }

    private void S0(int i) {
        int i2;
        this.N0 = this.O0;
        this.M1.g(i);
        this.L1.o(this.K1 + " " + i);
        int i3 = 8;
        int iMin = Math.min(i + 1, 8);
        this.N1.g(iMin);
        this.Q1 = new int[iMin];
        double d = iMin;
        this.u1.P((int) (Math.random() * d));
        this.O1.g(10);
        this.P1.g(this.O1.d());
        this.T0 = Math.min((i * 0.045f) + 0.05f, 0.5f);
        int iMin2 = Math.min(i + 7, 12);
        int i4 = this.X0 / 2;
        int i5 = this.Y0 / 2;
        int i6 = 0;
        while (i6 < this.X0) {
            int i7 = this.Y0 * i6;
            int iQ0 = Q0(i6);
            while (iQ0 < this.Y0) {
                qn0 qn0Var = this.W0[i7 + iQ0];
                qn0Var.b0 = ed1.a((float) (qn0Var.V * 2), (float) qn0Var.W, (float) (i4 * 2), (float) i5) < ((double) iMin2);
                if (qn0Var.V == i4 && qn0Var.W == i5) {
                    qn0Var.P(i3);
                    i2 = i5;
                } else {
                    int iRandom = (int) (Math.random() * d);
                    if (qn0Var.b0) {
                        int[] iArr = this.Q1;
                        iArr[iRandom] = iArr[iRandom] + 1;
                    }
                    qn0Var.P(iRandom);
                    i2 = i5;
                    qn0Var.O(Math.random() < ((double) this.T0));
                }
                qn0Var.N();
                iQ0 += 2;
                i5 = i2;
                i3 = 8;
            }
            i6++;
            i3 = 8;
        }
    }

    private void T0(qn0 qn0Var) {
        this.v0.a(3);
        this.y0.o(this.x0 + ": " + this.v0.d());
        if (qn0Var.c0) {
            W(1);
            double radians = Math.toRadians(this.i1);
            double dI = qn0Var.i();
            double dJ = qn0Var.j();
            d(this.g1 + ((float) ((Math.cos(radians) * dI) - (Math.sin(radians) * dJ))), this.r1 + this.h1 + ((float) ((dI * Math.sin(radians)) + (dJ * Math.cos(radians)))));
            this.U0 = true;
        }
    }

    private void U0(float f, float f2) {
        float fV0 = V0(this.y1, this.z1, f, f2, this.D1);
        this.C1 = fV0;
        float f3 = this.w1;
        if (fV0 < f3) {
            this.v1 = true;
            this.A1 = f3;
            this.B1 = W0(this.y1, this.z1, f, f2, f3);
            float f4 = this.w1;
            this.C1 = f4 + (f4 - this.C1);
            return;
        }
        float f5 = this.x1;
        if (fV0 <= f5) {
            this.v1 = false;
            return;
        }
        this.v1 = true;
        this.A1 = f5;
        this.B1 = W0(this.y1, this.z1, f, f2, f5);
        float f6 = this.x1;
        this.C1 = f6 - (this.C1 - f6);
    }

    private float V0(float f, float f2, float f3, float f4, float f5) {
        return f + ((Math.abs(f5 - f2) / Math.abs(f4 - f2)) * (f3 - f));
    }

    private float W0(float f, float f2, float f3, float f4, float f5) {
        return f2 + (((f5 - f) / (f3 - f)) * (f4 - f2));
    }

    @Override // defpackage.g33
    public void B(int i, float f, float f2) {
        if (this.b0 == null) {
            if (this.N0 == this.O0 && f2 > this.r1 && f2 < this.s1) {
                this.N0 = this.P0;
            }
            if (this.N0 == this.P0) {
                float f3 = f - this.p1;
                float f4 = f2 - this.r1;
                float f5 = this.k1;
                float f6 = f3 / f5;
                float f7 = f4 / f5;
                for (int i2 = 0; i2 < this.X0; i2++) {
                    int i3 = this.Y0 * i2;
                    for (int iQ0 = Q0(i2); iQ0 < this.Y0; iQ0 += 2) {
                        qn0 qn0Var = this.W0[i3 + iQ0];
                        if (qn0Var.b0) {
                            qn0Var.M(f6, f7);
                        }
                    }
                }
                this.t1.M(f6, f7);
                this.u1.M(f6, f7);
                U0(f6, Math.min(f7, this.d1));
            }
        }
    }

    @Override // defpackage.g33
    public boolean C(int i, float f, float f2) {
        if (super.C(i, f, f2) || this.b0 != null || this.N0 != this.P0) {
            return false;
        }
        this.a.m.d(ap2.t);
        double dAtan2 = (float) Math.atan2(Math.min((f2 - this.r1) / this.k1, this.e1) - this.z1, ((f - this.p1) / this.k1) - this.y1);
        this.t1.p = this.f * 10.0f * ((float) Math.cos(dAtan2));
        this.t1.q = this.f * 10.0f * ((float) Math.sin(dAtan2));
        this.t1.I();
        this.N0 = this.Q0;
        this.G1.add(this.t1);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04f8  */
    @Override // defpackage.uo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D0(double d) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        for (int i7 = 0; i7 < this.X0; i7++) {
            int i8 = this.Y0 * i7;
            for (int iQ0 = Q0(i7); iQ0 < this.Y0; iQ0 += 2) {
                qn0 qn0Var = this.W0[i8 + iQ0];
                if (qn0Var.b0) {
                    qn0Var.Q(d);
                    qn0Var.C();
                    if (this.N0 == this.Q0) {
                        qn0 qn0Var2 = this.t1;
                        qn0Var.M(qn0Var2.k, qn0Var2.l);
                    }
                }
            }
        }
        float f = this.j1;
        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (f != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.i1 += f;
            this.j1 = f * 0.99f;
        }
        double radians = Math.toRadians(this.i1);
        this.t1.Q(d);
        this.u1.Q(d);
        float f3 = 2.0f;
        int i9 = 1;
        if (this.N0 == this.O0) {
            double d2 = -radians;
            double d3 = this.y1 - this.g1;
            double d4 = this.z1 - this.h1;
            float fCos = (float) ((Math.cos(d2) * d3) - (Math.sin(d2) * d4));
            float fSin = (float) ((d3 * Math.sin(d2)) + (d4 * Math.cos(d2)));
            int iCeil = (this.X0 / 2) + ((int) Math.ceil(fSin / this.b1));
            int i10 = (this.Y0 / 2) + ((int) (fCos / (this.a1 / 2.0f)));
            int iMin = Math.min(iCeil + 2, this.X0 - 1);
            int iMax = Math.max(Q0(iCeil), i10 - 4);
            int iMin2 = Math.min(i10 + 4, this.Y0 - 1);
            for (int iMax2 = Math.max(0, iCeil - 2); iMax2 <= iMin; iMax2++) {
                int i11 = this.Y0 * iMax2;
                int i12 = iMax;
                while (i12 <= iMin2) {
                    qn0 qn0Var3 = this.W0[i11 + i12];
                    float f4 = f3;
                    if (qn0Var3 == null || !qn0Var3.b0) {
                        i4 = i9;
                        i5 = iMin2;
                    } else {
                        i4 = i9;
                        i5 = iMin2;
                        if (qn0Var3.d(fCos, fSin) < this.f1) {
                            a0(false, App.X1(xz1.R1));
                            return;
                        }
                    }
                    i12++;
                    f3 = f4;
                    i9 = i4;
                    iMin2 = i5;
                }
            }
        }
        float f5 = f3;
        int i13 = i9;
        if (this.G1.size() > 0) {
            Iterator it = this.G1.iterator();
            while (it.hasNext()) {
                qn0 qn0Var4 = (qn0) it.next();
                qn0Var4.C();
                qn0 qn0Var5 = this.t1;
                if (qn0Var4 == qn0Var5) {
                    float f6 = qn0Var4.k;
                    if (f6 < f2) {
                        qn0Var4.p = -qn0Var4.p;
                        qn0Var4.k = -f6;
                    } else {
                        float f7 = qn0Var4.e;
                        float f8 = f6 + f7;
                        float f9 = this.d1;
                        if (f8 > f9) {
                            qn0Var4.p = -qn0Var4.p;
                            qn0Var4.k = f6 - ((f7 + f6) - f9);
                        }
                    }
                }
                float f10 = qn0Var4.l;
                if (f10 < (-(qn0Var4 == qn0Var5 ? this.a1 : this.c)) || f10 > this.c * f5) {
                    it.remove();
                    if (qn0Var4 == this.t1) {
                        R0();
                        this.v0.f(50);
                        int iD = this.v0.d();
                        if (iD < 0) {
                            this.v0.g(i6);
                            iD = i6;
                        }
                        this.y0.o(this.x0 + ": " + iD);
                        this.P1.b();
                        this.a.m.d(ap2.f);
                        this.N0 = this.O0;
                    }
                    i3 = i13;
                } else {
                    i3 = i6;
                }
                float fI = qn0Var4.i() - this.g1;
                float fJ = qn0Var4.j() - this.h1;
                double d5 = -radians;
                double d6 = fI;
                double d7 = radians;
                double d8 = fJ;
                float fCos2 = (float) ((Math.cos(d5) * d6) - (Math.sin(d5) * d8));
                float fSin2 = (float) ((Math.sin(d5) * d6) + (Math.cos(d5) * d8));
                int iCeil2 = (this.X0 / 2) + ((int) Math.ceil(fSin2 / this.b1));
                int i14 = (this.Y0 / 2) + ((int) (fCos2 / (this.a1 / f5)));
                int iMax3 = Math.max(i6, iCeil2 - 2);
                Iterator it2 = it;
                int iMin3 = Math.min(iCeil2 + 2, this.X0 - 1);
                int iMax4 = Math.max(Q0(iCeil2), i14 - 4);
                int iMin4 = Math.min(i14 + 4, this.Y0 - 1);
                qn0 qn0Var6 = null;
                int i15 = iMax3;
                float f11 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                float f12 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                qn0 qn0Var7 = null;
                while (i15 <= iMin3) {
                    int i16 = iMin3;
                    int i17 = this.Y0 * i15;
                    int i18 = iMax4;
                    while (i18 <= iMin4) {
                        int i19 = i18;
                        qn0 qn0Var8 = this.W0[i17 + i19];
                        int i20 = i15;
                        int i21 = i3;
                        if (qn0Var8 != null) {
                            float fD = (float) qn0Var8.d(fCos2, fSin2);
                            if (fD < this.f1) {
                                int i22 = qn0Var6 == null ? i13 : 0;
                                if (qn0Var6 != null) {
                                    boolean z = qn0Var6.b0;
                                    boolean z2 = qn0Var8.b0;
                                    if (!z ? z2 || fD < f11 : z2 && fD < f11) {
                                        i22 = i13;
                                    }
                                }
                                if (i22 != 0) {
                                    qn0Var6 = qn0Var8;
                                    f11 = fD;
                                }
                                if (!qn0Var8.b0 && (qn0Var7 == null || fD < f12)) {
                                    qn0Var7 = qn0Var8;
                                    f12 = fD;
                                }
                            }
                        }
                        i18 = i19 + 1;
                        i3 = i21;
                        i15 = i20;
                    }
                    i15++;
                    iMin3 = i16;
                }
                int i23 = i3;
                if (qn0Var6 != null && qn0Var6.b0) {
                    if (qn0Var7 != null) {
                        qn0Var7.L(qn0Var4);
                        boolean z3 = i13;
                        qn0Var7.b0 = z3;
                        int[] iArr = this.Q1;
                        int i24 = qn0Var4.X;
                        iArr[i24] = iArr[i24] + (z3 ? 1 : 0);
                        if (qn0Var4 == this.t1) {
                            this.j1 = (float) (this.j1 + (((ed1.d(fI, fJ) * 0.019999999552965164d) / this.f) * Math.sin((Math.atan2(d8, d6) + 3.141592653589793d) - Math.atan2(qn0Var4.q, qn0Var4.p))));
                            this.J1 = qn0Var7;
                            this.N0 = this.R0;
                        }
                    }
                    if (i23 == 0) {
                        it2.remove();
                    }
                }
                it = it2;
                radians = d7;
                i13 = 1;
                i6 = 0;
                f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
        }
        double d9 = radians;
        if (this.N0 == this.R0) {
            this.U0 = false;
            for (int i25 = 0; i25 < this.X0; i25++) {
                int i26 = this.Y0 * i25;
                for (int iQ02 = Q0(i25); iQ02 < this.Y0; iQ02 += 2) {
                    qn0 qn0Var9 = this.W0[i26 + iQ02];
                    qn0Var9.e0 = false;
                    qn0Var9.d0 = false;
                }
            }
            ArrayList arrayList = new ArrayList();
            qn0 qn0Var10 = this.J1;
            O0(qn0Var10, qn0Var10.X, arrayList);
            int size = arrayList.size();
            if (size >= 3) {
                for (int i27 = 0; i27 < size; i27++) {
                    qn0 qn0Var11 = (qn0) arrayList.get(i27);
                    qn0Var11.b0 = false;
                    int[] iArr2 = this.Q1;
                    int i28 = qn0Var11.X;
                    iArr2[i28] = iArr2[i28] - 1;
                    qn0 qn0Var12 = new qn0(this.V0, 0, 0);
                    double dI = qn0Var11.i();
                    double dJ = qn0Var11.j();
                    qn0Var12.s(this.g1 + ((float) ((Math.cos(d9) * dI) - (Math.sin(d9) * dJ))), this.h1 + ((float) ((dI * Math.sin(d9)) + (dJ * Math.cos(d9)))));
                    qn0Var12.y(qn0Var11.y + this.i1);
                    qn0Var12.P(qn0Var11.X);
                    qn0Var12.I();
                    qn0Var12.E = -10;
                    qn0Var12.x = 0.01f;
                    qn0Var12.w = 0.01f;
                    this.H1.add(qn0Var12);
                    T0(qn0Var11);
                }
                this.a.m.d(ap2.u);
                qn0[] qn0VarArr = this.W0;
                int i29 = this.X0 / 2;
                int i30 = this.Y0;
                N0(qn0VarArr[(i29 * i30) + (i30 / 2)]);
                for (int i31 = 0; i31 < this.X0; i31++) {
                    int i32 = this.Y0 * i31;
                    for (int iQ03 = Q0(i31); iQ03 < this.Y0; iQ03 += 2) {
                        qn0 qn0Var13 = this.W0[i32 + iQ03];
                        if (qn0Var13.b0 && !qn0Var13.e0) {
                            qn0Var13.b0 = false;
                            int[] iArr3 = this.Q1;
                            int i33 = qn0Var13.X;
                            iArr3[i33] = iArr3[i33] - 1;
                            qn0 qn0Var14 = new qn0(this.V0, 0, 0);
                            double dI2 = qn0Var13.i();
                            double dJ2 = qn0Var13.j();
                            qn0Var14.s(this.g1 + ((float) ((Math.cos(d9) * dI2) - (Math.sin(d9) * dJ2))), this.h1 + ((float) ((Math.sin(d9) * dI2) + (Math.cos(d9) * dJ2))));
                            qn0Var14.y(qn0Var13.y + this.i1);
                            qn0Var14.P(qn0Var13.X);
                            qn0Var14.I();
                            qn0Var14.s = 1.1f;
                            double dAtan2 = Math.atan2(dJ2, dI2) + Math.toRadians(this.i1);
                            qn0Var14.p = this.f * 15.0f * ((float) Math.cos(dAtan2));
                            qn0Var14.q = this.f * 15.0f * ((float) Math.sin(dAtan2));
                            this.I1.add(qn0Var14);
                            T0(qn0Var13);
                        }
                    }
                }
                this.P1.b();
                if (this.P1.d() <= 0) {
                    this.P1.g(this.O1.d());
                    float f13 = this.b;
                    int iD2 = this.N1.d();
                    double dRandom = Math.random() * 2.0d * 3.141592653589793d;
                    for (int i34 = 0; i34 < 5; i34++) {
                        qn0 qn0Var15 = new qn0(this.V0, 0, 0);
                        qn0Var15.P((int) (Math.random() * iD2));
                        qn0Var15.O(Math.random() < ((double) this.T0));
                        double d10 = (i34 * 1.256d) + dRandom;
                        float fCos3 = (float) Math.cos(d10);
                        float fSin3 = (float) Math.sin(d10);
                        float f14 = this.f;
                        qn0Var15.p = f14 * (-10.0f) * fCos3;
                        qn0Var15.q = f14 * (-10.0f) * fSin3;
                        qn0Var15.s(this.g1 + (fCos3 * f13), this.h1 + (fSin3 * f13));
                        this.G1.add(qn0Var15);
                    }
                    i = 0;
                    i2 = 0;
                } else {
                    i = 0;
                    i2 = 1;
                }
                if (this.U0) {
                    this.a.m.d(ap2.p);
                }
                if (i2 != 0) {
                    int i35 = i2;
                    for (int i36 = i; i36 < this.X0; i36++) {
                        int i37 = this.Y0 * i36;
                        int iQ04 = Q0(i36);
                        while (true) {
                            int i38 = this.Y0;
                            if (iQ04 >= i38) {
                                break;
                            }
                            if (!(i36 == this.X0 / 2 && iQ04 == i38 / 2) && this.W0[i37 + iQ04].b0) {
                                i35 = i;
                                break;
                            }
                            iQ04 += 2;
                        }
                    }
                    i2 = i35;
                }
                if (i2 != 0) {
                    S0(this.M1.d() + 1);
                }
                R0();
                this.N0 = this.O0;
            }
        }
        if (this.H1.size() > 0) {
            Iterator it3 = this.H1.iterator();
            while (it3.hasNext()) {
                qn0 qn0Var16 = (qn0) it3.next();
                qn0Var16.E();
                qn0Var16.A();
                if (qn0Var16.C == 0) {
                    it3.remove();
                }
            }
        }
        if (this.I1.size() > 0) {
            Iterator it4 = this.I1.iterator();
            while (it4.hasNext()) {
                qn0 qn0Var17 = (qn0) it4.next();
                qn0Var17.E();
                qn0Var17.C();
                float f15 = qn0Var17.l;
                float f16 = this.c;
                if (f15 < (-f16) || f15 > f16) {
                    it4.remove();
                }
            }
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        this.L1.l(this.y0.b, this.c - (this.f * 15.0f));
        float f = this.c - (this.f * 75.0f);
        float f2 = this.a1;
        float f3 = f - (0.9f * f2);
        this.s1 = f3;
        float f4 = this.e1;
        float f5 = f3 - f4;
        this.r1 = f5;
        float f6 = this.o;
        if (f5 < f6) {
            this.k1 = (f3 - f6) / (f3 - f5);
            this.r1 = f6;
        } else {
            this.k1 = 1.0f;
        }
        float f7 = this.k1;
        this.l1 = f7 * f2;
        float f8 = this.b1;
        this.m1 = f7 * f8;
        float f9 = this.d1 * f7;
        this.n1 = f9;
        this.o1 = f7 * f4;
        float f10 = this.d;
        float f11 = f10 - (f9 / 2.0f);
        this.p1 = f11;
        this.q1 = this.b - f11;
        this.g1 = f10;
        this.h1 = f4 / 2.0f;
        float f12 = ((f2 * this.Y0) / 2.0f) / 2.0f;
        float f13 = (-((this.X0 * f8) / 2.0f)) + (f8 / 2.0f);
        for (int i = 0; i < this.X0; i++) {
            boolean z = i % 2 == 1;
            float f14 = -f12;
            float f15 = this.a1;
            if (!z) {
                f15 /= 2.0f;
            }
            float f16 = f14 + f15;
            int i2 = this.Y0 * i;
            for (int iQ0 = Q0(i); iQ0 < this.Y0; iQ0 += 2) {
                this.W0[i2 + iQ0].s(f16, f13);
                f16 += this.a1;
            }
            float f17 = this.b1;
            float f18 = this.c1;
            if (z) {
                f18 = -f18;
            }
            f13 += f17 + f18;
        }
        float f19 = this.d1 / 2.0f;
        this.y1 = f19;
        float f20 = this.e1 + (this.b1 / 2.0f);
        this.z1 = f20;
        this.u1.s(f19 + (this.a1 * 1.1f), f20 + (this.f * 4.0f));
        this.D1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f21 = this.a1 / 2.0f;
        this.w1 = f21;
        this.x1 = this.d1 - f21;
    }

    public final int Q0(int i) {
        return i % 2 == 1 ? 2 : 1;
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.S0);
        if (this.b0 == null) {
            canvas.save();
            canvas.translate(this.p1, this.r1);
            float f2 = this.k1;
            if (f2 != 1.0f) {
                canvas.scale(f2, f2);
            }
            if (this.N0 == this.P0) {
                if (this.v1) {
                    this.F1.reset();
                    this.F1.moveTo(this.y1, this.z1);
                    this.F1.lineTo(this.A1, this.B1);
                    this.F1.lineTo(this.C1, this.D1);
                    canvas.drawPath(this.F1, this.E1);
                } else {
                    canvas.drawLine(this.y1, this.z1, this.C1, this.D1, this.E1);
                }
            }
            canvas.save();
            canvas.translate(this.g1, this.h1);
            canvas.rotate(this.i1 + (this.j1 * f));
            int i = 0;
            for (int i2 = 0; i2 < this.X0; i2++) {
                int i3 = this.Y0 * i2;
                for (int iQ0 = Q0(i2); iQ0 < this.Y0; iQ0 += 2) {
                    qn0 qn0Var = this.W0[i3 + iQ0];
                    if (qn0Var.b0) {
                        qn0Var.f(canvas);
                    }
                }
            }
            canvas.restore();
            if (this.N0 != this.Q0) {
                this.t1.f(canvas);
            }
            this.u1.f(canvas);
            ArrayList arrayList = this.H1;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                ((qn0) obj).g(canvas, f);
            }
            ArrayList arrayList2 = this.I1;
            int size2 = arrayList2.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                ((qn0) obj2).g(canvas, f);
            }
            ArrayList arrayList3 = this.G1;
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                ((qn0) obj3).g(canvas, f);
            }
            canvas.restore();
            this.L1.c(canvas);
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
        this.X0 = 25;
        this.Y0 = 38;
        float f = this.f;
        float f2 = f * 30.0f;
        this.a1 = f2;
        float f3 = 0.73f * f2;
        this.b1 = f3;
        this.c1 = f3 * 0.15f;
        this.f1 = 0.9f * f2;
        float f4 = f * 480.0f;
        this.e1 = f4;
        this.d1 = f4;
        pn0 pn0Var = new pn0(this.a, this.j, 9, f2, true, false, true, true, new a());
        this.V0 = pn0Var;
        pn0Var.o.z(0.5f, 0.5f);
        this.V0.o.l -= this.f * 7.0f;
        int i = this.X0 * this.Y0;
        this.Z0 = i;
        this.W0 = new qn0[i];
        int i2 = 0;
        while (true) {
            if (i2 >= this.X0) {
                this.t1 = new qn0(this.V0, 0, 0);
                qn0 qn0Var = new qn0(this.V0, 0, 0);
                this.u1 = qn0Var;
                qn0Var.z(0.7f, 0.7f);
                this.G1 = new ArrayList();
                this.H1 = new ArrayList();
                this.I1 = new ArrayList();
                Paint paint = new Paint();
                this.S0 = paint;
                paint.setColor(-14540254);
                this.K1 = App.X1(xz1.V1);
                this.M1 = new c62();
                this.N1 = new c62();
                this.O1 = new c62();
                this.P1 = new c62();
                this.L1 = new dz2("", 25.0f, -1, 6.0f, -16777216, this.a.z);
                Paint paint2 = new Paint(1);
                this.E1 = paint2;
                paint2.setStyle(Paint.Style.STROKE);
                this.E1.setStrokeWidth(this.a1);
                this.E1.setStrokeCap(Paint.Cap.ROUND);
                this.F1 = new Path();
                this.O0 = 0;
                this.P0 = 1;
                this.Q0 = 2;
                this.R0 = 3;
                return;
            }
            int i3 = this.Y0 * i2;
            boolean z = i2 % 2 == 1;
            for (int iQ0 = Q0(i2); iQ0 < this.Y0; iQ0 += 2) {
                qn0 qn0Var2 = new qn0(this.V0, i2, iQ0);
                if (z) {
                    qn0Var2.y(180.0f);
                }
                this.W0[i3 + iQ0] = qn0Var2;
            }
            i2++;
        }
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.y0.o(this.x0 + ": 0");
        S0(1);
        this.t1.N();
        this.u1.N();
        R0();
        this.j1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.i1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.G1.clear();
        this.H1.clear();
        this.I1.clear();
    }

    @Override // defpackage.g33
    public void y(SensorEvent sensorEvent) {
    }
}
