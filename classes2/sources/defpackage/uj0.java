package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class uj0 extends uo0 {
    public ArrayList A1;
    public ArrayList B1;
    public ArrayList C1;
    public int D1;
    public int E1;
    public int F1;
    public int G1;
    public ArrayList H1;
    public double I1;
    public qj0 J1;
    public qj0 K1;
    public boolean L1;
    public int M1;
    public Paint N0;
    public int N1;
    public Paint O0;
    public int O1;
    public Paint P0;
    public int P1;
    public dz2 Q0;
    public int Q1;
    public float R0;
    public int R1;
    public float S0;
    public int S1;
    public float T0;
    public boolean T1;
    public float U0;
    public boolean U1;
    public float V0;
    public qj0 V1;
    public float W0;
    public qj0 W1;
    public float X0;
    public c62 X1;
    public boolean Y0;
    public c62 Y1;
    public boolean Z0;
    public c62 Z1;
    public pj0 a1;
    public float a2;
    public int b1;
    public float b2;
    public int c1;
    public float c2;
    public int d1;
    public float d2;
    public int e1;
    public float e2;
    public float f1;
    public dz2 f2;
    public float g1;
    public dz2 g2;
    public float h1;
    public ez2 h2;
    public float i1;
    public String i2;
    public float j1;
    public boolean j2;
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
    public float v1;
    public float w1;
    public qj0[] x1;
    public boolean y1;
    public ArrayList z1;

    public uj0(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.uo0, defpackage.g33
    public boolean A(int i, float f, float f2) {
        if (!super.A(i, f, f2) && this.b0 == null && this.M1 == this.N1) {
            float f3 = this.f1;
            if (f > f3 && f < this.g1) {
                float f4 = this.h1;
                if (f2 > f4 && f2 < this.i1) {
                    qj0 qj0Var = this.x1[((int) ((f - f3) / this.t1)) + (((int) ((f2 - f4) / this.u1)) * this.c1)];
                    qj0 qj0Var2 = this.K1;
                    if (qj0Var2 != null && (qj0Var2 == qj0Var || H0(qj0Var2, qj0Var))) {
                        qj0 qj0Var3 = this.K1;
                        if (qj0Var != qj0Var3 && H0(qj0Var3, qj0Var) && qj0Var.K()) {
                            o1(this.K1, qj0Var);
                        }
                        this.K1.R(false);
                        this.K1 = null;
                    } else if (qj0Var.K()) {
                        qj0 qj0Var4 = this.K1;
                        if (qj0Var4 != null) {
                            qj0Var4.R(false);
                        }
                        qj0Var.R(true);
                        this.K1 = qj0Var;
                    }
                }
            }
        }
        return true;
    }

    @Override // defpackage.g33
    public boolean C(int i, float f, float f2) {
        if (super.C(i, f, f2) || this.b0 != null) {
            return true;
        }
        qj0 qj0Var = this.J1;
        if (qj0Var != null && this.K1 != qj0Var) {
            qj0Var.R(false);
            this.J1 = null;
        }
        this.L1 = false;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0562  */
    @Override // defpackage.uo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D0(double d) {
        qj0 qj0Var;
        qj0 qj0Var2;
        int i;
        double d2;
        qj0 qj0Var3;
        int i2;
        boolean z;
        int i3 = this.M1;
        if (i3 == this.P1) {
            boolean z2 = this.y1;
            int i4 = this.e1;
            if (z2) {
                int i5 = i4 - 20;
                this.e1 = i5;
                if (i5 <= 0) {
                    this.e1 = 0;
                    this.y1 = false;
                    this.M1 = this.O1;
                }
            } else {
                int i6 = i4 + 20;
                this.e1 = i6;
                if (i6 >= 255) {
                    this.e1 = 255;
                    this.M1 = this.T1 ? this.N1 : this.R1;
                }
            }
        } else if (i3 == this.O1) {
            if (this.T1) {
                this.X1.e();
                int iD = this.X1.d();
                this.f2.o(this.i2 + ": " + iD);
                this.j2 = this.j2 ^ true;
                float f = (float) iD;
                this.a2 = Math.min(0.005f * f, 0.1f);
                this.b2 = Math.min(0.0025f * f, 0.1f);
                this.c2 = Math.min(0.003f * f, 0.1f);
                this.d2 = Math.min(0.002f * f, 0.1f);
                this.e2 = Math.min(f * 0.03f, 0.25f);
                int iMin = 0;
                do {
                    for (qj0 qj0Var4 : this.x1) {
                        qj0Var4.N();
                        if (Math.random() < this.d2) {
                            qj0Var4.P(true);
                        }
                        if (Math.random() < this.c2) {
                            qj0Var4.Q(true);
                        }
                        if (this.j2) {
                            if (Math.random() < this.a2) {
                                qj0Var4.S(true);
                                iMin++;
                            } else if (Math.random() < this.b2) {
                                qj0Var4.S(false);
                                iMin += 2;
                            }
                        }
                    }
                    i = 7;
                    d2 = 6.0d;
                    z = this.j2;
                    if (!z) {
                        break;
                    }
                } while (iMin == 0);
                if (!z) {
                    iMin = (int) Math.min(Math.ceil(iD / 3.0d), 5.0d);
                }
                this.Y1.g(iMin);
                this.Z1.g(0);
                this.g2.o("0 / " + iMin);
                ez2 ez2Var = this.h2;
                boolean z3 = this.j2;
                pj0 pj0Var = this.a1;
                ez2Var.q(z3 ? pj0Var.g : pj0Var.c[7]);
                ez2 ez2Var2 = this.h2;
                float f2 = this.b;
                float f3 = this.f;
                ez2Var2.s(f2 - (f3 * 25.0f), this.j1 - (f3 * 25.0f));
                ez2 ez2Var3 = this.h2;
                float f4 = this.f;
                ez2Var3.m(f4 * 40.0f, f4 * 40.0f);
            } else {
                i = 7;
                d2 = 6.0d;
            }
            while (true) {
                for (qj0 qj0Var5 : this.x1) {
                    qj0Var5.Q.g(R0());
                }
                if (!this.j2) {
                    int iD2 = this.Y1.d() - this.Z1.d();
                    while (true) {
                        int i7 = iD2 - 1;
                        if (iD2 <= 0) {
                            break;
                        }
                        while (true) {
                            qj0Var3 = this.x1[(int) (Math.random() * this.d1)];
                            int i8 = qj0Var3.P;
                            if (i8 == 0 || i8 == this.c1 - 1 || qj0Var3.O == this.b1 - 1) {
                                i = 7;
                            } else {
                                i2 = i;
                                if (qj0Var3.Q.d() != i2) {
                                    break;
                                } else {
                                    i = i2;
                                }
                            }
                        }
                        qj0Var3.Q.g(i2);
                        qj0Var3.Q(false);
                        iD2 = i7;
                        i = 7;
                    }
                }
                if (this.T1) {
                    while (true) {
                        ArrayList arrayListW0 = W0();
                        if (arrayListW0.size() == 0) {
                            break;
                        }
                        int size = arrayListW0.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj = arrayListW0.get(i9);
                            i9++;
                            ArrayList arrayList = ((tj0) obj).b;
                            int size2 = arrayList.size();
                            int i10 = 0;
                            while (i10 < size2) {
                                Object obj2 = arrayList.get(i10);
                                i10++;
                                ((qj0) obj2).Q.g(R0());
                            }
                        }
                    }
                }
                ArrayList arrayListS0 = S0();
                this.H1 = arrayListS0;
                boolean z4 = this.T1;
                if ((!z4 || arrayListS0 != null) && (z4 || arrayListS0 != null || W0().size() != 0)) {
                    break;
                } else {
                    i = 7;
                }
            }
            this.I1 = d + d2;
            this.z1.clear();
            for (qj0 qj0Var6 : this.x1) {
                int iD3 = qj0Var6.Q.d();
                sj0 sj0Var = new sj0(this.a1, iD3);
                if (Math.random() < this.e2) {
                    sj0Var.N(true);
                }
                sj0Var.s(qj0Var6.k + (this.k1 / 2.0f), qj0Var6.l + (this.l1 / 2.0f));
                qj0Var6.O(sj0Var);
                this.z1.add(sj0Var);
                if (iD3 == 7) {
                    sj0Var.V = true;
                }
            }
            this.M1 = this.e1 == 0 ? this.P1 : this.N1;
        } else {
            float f5 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            if (i3 == this.Q1) {
                sj0 sj0Var2 = this.V1.R;
                sj0 sj0Var3 = this.W1.R;
                if (sj0Var2.k != sj0Var2.m) {
                    sj0Var2.F();
                    sj0Var3.F();
                    if (sj0Var2.b()) {
                        sj0Var3.b();
                        this.M1 = this.U1 ? this.R1 : this.N1;
                    }
                } else if (sj0Var2.l != sj0Var2.n) {
                    sj0Var2.G();
                    sj0Var3.G();
                    if (sj0Var2.c()) {
                        sj0Var3.c();
                        this.M1 = this.U1 ? this.R1 : this.N1;
                    }
                }
            } else if (i3 == this.R1) {
                if (this.U1 && K0(this.V1, this.W1, true)) {
                    this.U1 = false;
                    this.M1 = this.S1;
                } else {
                    ArrayList arrayListW02 = W0();
                    int size3 = arrayListW02.size();
                    boolean z5 = this.U1;
                    if (size3 != 0) {
                        if (z5) {
                            this.U1 = false;
                            if (!this.j2) {
                                qj0 qj0Var7 = this.V1;
                                sj0 sj0Var4 = qj0Var7.R;
                                if (!sj0Var4.V) {
                                    qj0 qj0Var8 = this.W1;
                                    sj0 sj0Var5 = qj0Var8.R;
                                    if (sj0Var5.V && qj0Var8.O == this.b1 - 1) {
                                        h1(sj0Var5);
                                    }
                                } else if (qj0Var7.O == this.b1 - 1) {
                                    h1(sj0Var4);
                                }
                            }
                        }
                        for (qj0 qj0Var9 : this.x1) {
                            qj0Var9.d0 = false;
                            qj0Var9.c0 = false;
                            qj0Var9.b0 = false;
                            qj0Var9.a0 = false;
                            qj0Var9.Z = false;
                        }
                        int size4 = arrayListW02.size();
                        int i11 = 0;
                        while (i11 < size4) {
                            Object obj3 = arrayListW02.get(i11);
                            i11++;
                            tj0 tj0Var = (tj0) obj3;
                            int size5 = tj0Var.b.size();
                            if (size5 == 4) {
                                qj0Var2 = tj0Var.b.contains(this.V1) ? this.V1 : tj0Var.b.contains(this.W1) ? this.W1 : (qj0) tj0Var.b.get((int) (4.0d * Math.random()));
                                if (qj0Var2.R.K()) {
                                    qj0Var2 = null;
                                } else if (tj0Var.c) {
                                    qj0Var2.a0 = true;
                                } else {
                                    qj0Var2.b0 = true;
                                }
                            } else if (size5 >= 5) {
                                qj0Var2 = tj0Var.b.contains(this.V1) ? this.V1 : tj0Var.b.contains(this.W1) ? this.W1 : (qj0) tj0Var.b.get(size5 / 2);
                                if (!qj0Var2.R.K()) {
                                    qj0Var2.d0 = true;
                                }
                            }
                            ArrayList arrayList2 = tj0Var.b;
                            int size6 = arrayList2.size();
                            int i12 = 0;
                            while (i12 < size6) {
                                Object obj4 = arrayList2.get(i12);
                                i12++;
                                qj0 qj0Var10 = (qj0) obj4;
                                if (qj0Var10 != qj0Var2) {
                                    if ((qj0Var10.Z || qj0Var10.b0 || qj0Var10.a0) && !qj0Var10.R.K()) {
                                        qj0Var10.a0 = false;
                                        qj0Var10.b0 = false;
                                        qj0Var10.Z = false;
                                        qj0Var10.c0 = true;
                                    } else {
                                        qj0Var10.Z = true;
                                    }
                                }
                            }
                        }
                        for (qj0 qj0Var11 : this.x1) {
                            if (qj0Var11.Z && !qj0Var11.a0 && !qj0Var11.b0 && !qj0Var11.c0 && !qj0Var11.d0) {
                                f1(qj0Var11);
                            }
                        }
                        for (qj0 qj0Var12 : this.x1) {
                            sj0 sj0Var6 = qj0Var12.R;
                            if (sj0Var6 != null) {
                                if (qj0Var12.b0) {
                                    sj0Var6.O();
                                    this.a.m.d(ap2.W);
                                    d1(qj0Var12);
                                } else if (qj0Var12.a0) {
                                    sj0Var6.Q();
                                    this.a.m.d(ap2.W);
                                    d1(qj0Var12);
                                } else if (qj0Var12.c0) {
                                    sj0Var6.M();
                                    this.a.m.d(ap2.U);
                                    d1(qj0Var12);
                                } else if (qj0Var12.d0) {
                                    sj0Var6.P();
                                    this.a.m.d(ap2.V);
                                    d1(qj0Var12);
                                    qj0Var12.Q(false);
                                }
                            }
                        }
                        L0();
                        this.a.m.f(ap2.u, 1.5f);
                        this.M1 = this.S1;
                    } else if (z5) {
                        this.U1 = false;
                        qj0 qj0Var13 = this.V1;
                        c62 c62Var = qj0Var13.Q;
                        qj0 qj0Var14 = this.W1;
                        qj0Var13.Q = qj0Var14.Q;
                        qj0Var14.Q = c62Var;
                        sj0 sj0Var7 = qj0Var13.R;
                        qj0Var13.O(qj0Var14.R);
                        this.W1.O(sj0Var7);
                        qj0 qj0Var15 = this.V1;
                        sj0 sj0Var8 = qj0Var15.R;
                        float f6 = qj0Var15.k;
                        float f7 = this.o1;
                        j1(sj0Var8, f6 + f7, qj0Var15.l + f7);
                        qj0 qj0Var16 = this.W1;
                        sj0 sj0Var9 = qj0Var16.R;
                        float f8 = qj0Var16.k;
                        float f9 = this.o1;
                        j1(sj0Var9, f8 + f9, qj0Var16.l + f9);
                        this.a.m.d(ap2.F);
                        this.M1 = this.Q1;
                    } else if (this.Z1.c(this.Y1)) {
                        this.T1 = true;
                        this.M1 = this.P1;
                        this.y1 = true;
                        this.e1 = 255;
                        float f10 = this.U0 + this.X0;
                        this.U0 = f10;
                        float f11 = this.b;
                        if (f10 > f11) {
                            this.U0 = f11;
                        }
                        this.a.m.d(ap2.y);
                    } else {
                        ArrayList arrayListS02 = S0();
                        this.H1 = arrayListS02;
                        if (arrayListS02 == null) {
                            this.T1 = false;
                            this.M1 = this.P1;
                            this.y1 = true;
                            this.e1 = 255;
                        } else {
                            this.M1 = this.N1;
                            this.I1 = d + 6.0d;
                        }
                    }
                }
            } else if (i3 == this.S1) {
                int size7 = this.z1.size();
                boolean z6 = false;
                boolean z7 = true;
                while (true) {
                    size7--;
                    if (size7 < 0) {
                        break;
                    }
                    sj0 sj0Var10 = (sj0) this.z1.get(size7);
                    if (sj0Var10.Z) {
                        sj0Var10.E();
                        if (sj0Var10.r < f5) {
                            sj0Var10.O.O(null);
                            sj0Var10.O = null;
                            this.z1.remove(size7);
                            if (!z6) {
                                z6 = true;
                            }
                        } else if (z7) {
                            z7 = false;
                        }
                    } else if (sj0Var10.W || sj0Var10.Y) {
                        float f12 = sj0Var10.q;
                        if (f12 < this.r1) {
                            float f13 = sj0Var10.n;
                            float f14 = sj0Var10.l;
                            float f15 = this.q1;
                            if (f13 <= f14) {
                                f15 = -f15;
                            }
                            sj0Var10.q = f12 + f15;
                        }
                        sj0Var10.G();
                        float f16 = sj0Var10.k;
                        float f17 = sj0Var10.m;
                        if (f16 != f17) {
                            float f18 = sj0Var10.q;
                            if (f17 <= f16) {
                                f18 = -f18;
                            }
                            sj0Var10.p = f18;
                            sj0Var10.F();
                            if (Math.abs(sj0Var10.k - sj0Var10.m) < sj0Var10.p) {
                                sj0Var10.k = sj0Var10.m;
                                sj0Var10.p = f5;
                            }
                        }
                        if (Math.abs(sj0Var10.l - sj0Var10.n) < sj0Var10.q) {
                            if (sj0Var10.W) {
                                sj0Var10.W = false;
                                if (!z6) {
                                    z6 = true;
                                }
                                if (sj0Var10.V && sj0Var10.O.O == this.b1 - 1) {
                                    h1(sj0Var10);
                                }
                            } else {
                                sj0Var10.Y = false;
                                sj0Var10.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                sj0Var10.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                sj0Var10.l = sj0Var10.n;
                                sj0Var10.k = sj0Var10.m;
                            }
                        } else if (z7) {
                        }
                    }
                    f5 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
                int size8 = this.C1.size();
                while (true) {
                    size8--;
                    if (size8 < 0) {
                        break;
                    }
                    rj0 rj0Var = (rj0) this.C1.get(size8);
                    if (d >= rj0Var.j) {
                        int i13 = rj0Var.a;
                        if (i13 == this.E1) {
                            qj0 qj0Var17 = rj0Var.c;
                            f1(U0(qj0Var17.O, qj0Var17.P - (rj0Var.b - 1)));
                            qj0 qj0Var18 = rj0Var.c;
                            f1(U0(qj0Var18.O, qj0Var18.P + (rj0Var.b - 1)));
                            int i14 = rj0Var.b;
                            rj0Var.b = i14 + 1;
                            if (i14 == this.c1) {
                                this.C1.remove(size8);
                            } else {
                                rj0Var.j = d + 0.1d;
                            }
                        } else if (i13 == this.D1) {
                            qj0 qj0Var19 = rj0Var.c;
                            f1(U0(qj0Var19.O + (rj0Var.b - 1), qj0Var19.P));
                            int i15 = rj0Var.b;
                            rj0Var.b = i15 + 1;
                            if (i15 == this.b1) {
                                this.C1.remove(size8);
                            } else {
                                rj0Var.j = d + 0.1d;
                            }
                        } else if (i13 == this.F1) {
                            sj0 sj0Var11 = rj0Var.d;
                            sj0Var11.T = false;
                            f1(sj0Var11.O);
                            g1(rj0Var.d.O, false);
                            this.C1.remove(size8);
                        } else if (i13 == this.G1) {
                            if (rj0Var.b <= rj0Var.f.size()) {
                                sj0 sj0Var12 = (sj0) rj0Var.f.get(rj0Var.b - 1);
                                if (sj0Var12 != null && (qj0Var = sj0Var12.O) != null) {
                                    if (rj0Var.h) {
                                        G0(qj0Var, true);
                                    } else if (rj0Var.i) {
                                        G0(qj0Var, false);
                                    } else {
                                        f1(qj0Var);
                                    }
                                    k1(rj0Var.d, sj0Var12);
                                }
                                rj0Var.b++;
                                rj0Var.j = d + (rj0Var.g ? 0.05d : 0.1d);
                            } else {
                                sj0 sj0Var13 = rj0Var.d;
                                qj0 qj0Var20 = sj0Var13.O;
                                if (qj0Var20 != null) {
                                    qj0Var20.S = true;
                                }
                                n1(sj0Var13);
                                l1(rj0Var.d);
                                sj0 sj0Var14 = rj0Var.e;
                                if (sj0Var14 != null) {
                                    qj0 qj0Var21 = sj0Var14.O;
                                    if (qj0Var21 != null) {
                                        qj0Var21.S = true;
                                    }
                                    n1(sj0Var14);
                                    l1(rj0Var.e);
                                }
                                this.C1.remove(size8);
                            }
                        }
                        if (!z6) {
                            z6 = true;
                        }
                    }
                }
                if (z6) {
                    L0();
                    ArrayList arrayList3 = this.z1;
                    int size9 = arrayList3.size();
                    boolean z8 = false;
                    int i16 = 0;
                    while (i16 < size9) {
                        Object obj5 = arrayList3.get(i16);
                        i16++;
                        sj0 sj0Var15 = (sj0) obj5;
                        if (sj0Var15.X && !sj0Var15.W) {
                            sj0Var15.Y = true;
                            sj0Var15.X = false;
                            sj0Var15.q *= -0.2f;
                            if (!z8) {
                                z8 = true;
                            }
                        }
                    }
                    if (z8) {
                        this.a.m.f(ap2.R, 1.5f);
                    }
                } else if (z7 && this.C1.size() == 0) {
                    this.M1 = this.R1;
                }
            } else if (i3 == this.N1 && d > this.I1) {
                this.I1 = d + 6.0d;
                ArrayList arrayList4 = this.H1;
                int size10 = arrayList4.size();
                int i17 = 0;
                while (i17 < size10) {
                    Object obj6 = arrayList4.get(i17);
                    i17++;
                    sj0 sj0Var16 = ((qj0) obj6).R;
                    if (sj0Var16 != null) {
                        sj0Var16.p(Boolean.TRUE);
                    }
                }
            }
        }
        int size11 = this.A1.size();
        while (true) {
            size11--;
            if (size11 < 0) {
                break;
            } else if (t1((oj0) this.A1.get(size11))) {
                this.A1.remove(size11);
            }
        }
        int size12 = this.B1.size();
        while (true) {
            size12--;
            if (size12 < 0) {
                break;
            } else if (t1((oj0) this.B1.get(size12))) {
                this.B1.remove(size12);
            }
        }
        ArrayList arrayList5 = this.z1;
        int size13 = arrayList5.size();
        int i18 = 0;
        while (i18 < size13) {
            Object obj7 = arrayList5.get(i18);
            i18++;
            sj0 sj0Var17 = (sj0) obj7;
            if (sj0Var17.H) {
                sj0Var17.B(d);
            }
        }
        if (this.Y0) {
            int i19 = this.M1;
            if (i19 == this.N1 || i19 == this.Q1) {
                this.U0 -= this.V0;
            }
            float f19 = this.R0;
            float f20 = f19 + ((this.U0 - f19) / 5.0f);
            this.R0 = f20;
            float f21 = f20 / this.b;
            double d3 = f21;
            this.O0.setColor(Color.rgb(d3 < 0.5d ? 255 : (int) ((1.0d - ((d3 - 0.5d) * 2.0d)) * 255.0d), d3 > 0.5d ? 255 : (int) (f21 * 510.0f), 0));
            if (this.R0 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                a0(false, App.X1(xz1.W1));
            }
        }
    }

    public final void E0(qj0 qj0Var) {
        ez2 ez2Var = new ez2(this.a1.b[qj0Var.Q.d()]);
        float f = qj0Var.k;
        float f2 = this.o1;
        ez2Var.s(f + f2, qj0Var.l + f2);
        ez2Var.t = 0.5f;
        ez2Var.r = 0.5f;
        oj0 oj0Var = new oj0(ez2Var);
        oj0Var.f = true;
        this.B1.add(oj0Var);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        float f = this.c;
        float f2 = this.f;
        float f3 = f - (75.0f * f2);
        this.i1 = f3;
        float f4 = this.k1;
        this.j1 = (0.9f * f4) + f3;
        float f5 = this.n1;
        float f6 = f3 - f5;
        this.h1 = f6;
        float f7 = this.o;
        if (f6 < f7) {
            this.s1 = (f3 - f7) / (f3 - f6);
            this.h1 = f7;
        } else {
            this.s1 = 1.0f;
        }
        float f8 = this.s1;
        this.t1 = f4 * f8;
        this.u1 = this.l1 * f8;
        float f9 = this.m1 * f8;
        this.v1 = f9;
        this.w1 = f8 * f5;
        float f10 = this.d - (f9 / 2.0f);
        this.f1 = f10;
        this.g1 = this.b - f10;
        float f11 = this.h1;
        this.T0 = f11;
        float fMin = Math.min(f7, f11 - (f2 * 5.0f));
        this.S0 = fMin;
        float f12 = this.T0 - fMin;
        float f13 = this.f;
        boolean z = f12 > f13 * 40.0f;
        this.Z0 = z;
        if (z) {
            this.Q0.l(f13 * 15.0f, fMin + Math.min((f12 / 2.0f) + (10.0f * f13), f13 * 40.0f));
        }
        float f14 = 0.0f;
        for (int i = 0; i < this.b1; i++) {
            int i2 = this.c1 * i;
            float f15 = 0.0f;
            for (int i3 = 0; i3 < this.c1; i3++) {
                this.x1[i2 + i3].x(f15, f14);
                f15 += this.k1;
            }
            f14 += this.l1;
        }
        this.f2.l(this.y0.b, this.j1 - (this.f * 15.0f));
        this.g2.l(this.b - (this.f * 50.0f), this.f2.c);
    }

    public final void F0(qj0 qj0Var, qj0 qj0Var2, c62 c62Var, boolean z, boolean z2, boolean z3) {
        sj0 sj0Var;
        ArrayList arrayList = new ArrayList();
        if (z) {
            boolean z4 = true;
            for (int i = 0; i < this.b1; i++) {
                int i2 = this.c1;
                int i3 = i * i2;
                int i4 = z4 ? 0 : i2 - 1;
                while (true) {
                    if ((!z4 || i4 >= this.c1) && (z4 || i4 < 0)) {
                        break;
                    }
                    qj0 qj0Var3 = this.x1[i3 + i4];
                    if (qj0Var3.J() && qj0Var3 != qj0Var && qj0Var3 != qj0Var2 && (sj0Var = qj0Var3.R) != null) {
                        arrayList.add(sj0Var);
                    }
                    i4 += z4 ? 1 : -1;
                }
                z4 = !z4;
            }
        } else {
            for (qj0 qj0Var4 : this.x1) {
                if (qj0Var4.J() && qj0Var4.Q.c(c62Var)) {
                    arrayList.add(qj0Var4.R);
                }
            }
        }
        rj0 rj0Var = new rj0(this.G1, qj0Var);
        rj0Var.e = qj0Var2 != null ? qj0Var2.R : null;
        rj0Var.f = arrayList;
        rj0Var.g = z;
        rj0Var.h = z2;
        rj0Var.i = z3;
        this.C1.add(rj0Var);
    }

    public final void G0(qj0 qj0Var, boolean z) {
        if (qj0Var == null) {
            return;
        }
        this.C1.add(new rj0(z ? this.E1 : this.D1, qj0Var));
        if (!z) {
            for (int i = 0; i < qj0Var.O; i++) {
                f1(U0(i, qj0Var.P));
            }
        }
        ez2 ez2Var = new ez2(this.a1.a(qj0Var.Q.d()));
        float f = qj0Var.k;
        float f2 = this.o1;
        ez2Var.s(f + f2, qj0Var.l + f2);
        if (!z) {
            ez2Var.y = 90.0f;
        }
        ez2Var.r = this.k1 / ez2Var.e;
        ez2Var.w = 0.02f;
        oj0 oj0Var = new oj0(ez2Var);
        oj0Var.e = true;
        this.B1.add(oj0Var);
        this.a.m.d(ap2.X);
    }

    public final boolean H0(qj0 qj0Var, qj0 qj0Var2) {
        int iAbs = Math.abs(qj0Var.O - qj0Var2.O);
        int iAbs2 = Math.abs(qj0Var.P - qj0Var2.P);
        return (iAbs == 1 && iAbs2 == 0) || (iAbs == 0 && iAbs2 == 1);
    }

    public final void I0(qj0 qj0Var, tj0 tj0Var) {
        if (qj0Var == null || qj0Var.X || !qj0Var.I() || qj0Var.Q.d() != tj0Var.a) {
            return;
        }
        qj0Var.X = true;
        tj0Var.a(qj0Var);
        I0(Y0(qj0Var), tj0Var);
    }

    public final void J0(qj0 qj0Var, tj0 tj0Var) {
        if (qj0Var == null || qj0Var.Y || !qj0Var.I() || qj0Var.Q.d() != tj0Var.a) {
            return;
        }
        qj0Var.Y = true;
        tj0Var.a(qj0Var);
        J0(T0(qj0Var), tj0Var);
    }

    public final boolean K0(qj0 qj0Var, qj0 qj0Var2, boolean z) {
        sj0 sj0Var = qj0Var.R;
        sj0 sj0Var2 = qj0Var2.R;
        if (sj0Var == null || sj0Var2 == null || sj0Var.V || sj0Var2.V) {
            return false;
        }
        boolean z2 = sj0Var.P;
        if ((z2 || sj0Var.Q) && (sj0Var2.P || sj0Var2.Q)) {
            if (z) {
                G0(qj0Var2, true);
                G0(qj0Var2, false);
            }
            return true;
        }
        boolean z3 = sj0Var.R;
        if (z3) {
            if (sj0Var2.P) {
                if (z) {
                    sj0Var2.P = false;
                    sj0Var.R = false;
                    G0(a1(qj0Var), true);
                    G0(qj0Var, true);
                    G0(T0(qj0Var), true);
                    E0(qj0Var);
                }
                return true;
            }
            if (sj0Var2.Q) {
                if (z) {
                    sj0Var2.Q = false;
                    sj0Var.R = false;
                    G0(V0(qj0Var), false);
                    G0(qj0Var, false);
                    G0(Y0(qj0Var), false);
                    E0(qj0Var);
                }
                return true;
            }
        } else if (sj0Var2.R) {
            if (z2) {
                if (z) {
                    sj0Var.P = false;
                    sj0Var2.R = false;
                    G0(a1(qj0Var2), true);
                    G0(qj0Var2, true);
                    G0(T0(qj0Var2), true);
                    E0(qj0Var2);
                }
                return true;
            }
            if (sj0Var.Q) {
                if (z) {
                    sj0Var.Q = false;
                    sj0Var2.R = false;
                    G0(V0(qj0Var2), false);
                    G0(qj0Var2, false);
                    G0(Y0(qj0Var2), false);
                    E0(qj0Var2);
                }
                return true;
            }
        }
        if (z3 && sj0Var2.R) {
            if (z) {
                sj0Var2.S = true;
                sj0Var.S = true;
                f1(qj0Var);
            }
            return true;
        }
        boolean z4 = sj0Var.U;
        if (z4 && sj0Var2.U) {
            if (z) {
                F0(qj0Var, qj0Var2, null, true, false, false);
            }
            return true;
        }
        if (z4) {
            boolean z5 = sj0Var2.P;
            if (z5 || sj0Var2.Q) {
                if (z) {
                    F0(qj0Var, null, qj0Var2.Q, false, z5, sj0Var2.Q);
                }
                return true;
            }
            if (z) {
                F0(qj0Var, null, qj0Var2.Q, false, false, false);
            }
            return true;
        }
        if (!sj0Var2.U) {
            return false;
        }
        if (z2 || sj0Var.Q) {
            if (z) {
                F0(qj0Var2, null, qj0Var.Q, false, z2, sj0Var.Q);
            }
            return true;
        }
        if (z) {
            F0(qj0Var2, null, qj0Var.Q, false, false, false);
        }
        return true;
    }

    public final void L0() {
        sj0 sj0Var;
        int i = this.d1;
        while (true) {
            i--;
            if (i < 0) {
                return;
            }
            qj0 qj0Var = this.x1[i];
            if (qj0Var.S && qj0Var.R == null) {
                if (qj0Var.O == 0) {
                    int iR0 = R0();
                    qj0Var.Q.g(iR0);
                    sj0 sj0Var2 = new sj0(this.a1, iR0);
                    if (Math.random() < this.e2) {
                        sj0Var2.N(true);
                    }
                    qj0Var.O(sj0Var2);
                    this.z1.add(sj0Var2);
                    float f = qj0Var.k;
                    float f2 = this.o1;
                    float f3 = f + f2;
                    float f4 = qj0Var.l + f2;
                    qj0 qj0VarT0 = T0(qj0Var);
                    if (qj0VarT0.S || (sj0Var = qj0VarT0.R) == null || !sj0Var.W) {
                        sj0Var2.s(f3, f4 - this.l1);
                        sj0Var2.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    } else {
                        sj0Var2.s(f3, sj0Var.j() - this.l1);
                        sj0Var2.q = qj0VarT0.R.q;
                    }
                    sj0Var2.t(f3, f4);
                    sj0Var2.X = true;
                    sj0Var2.W = true;
                    sj0Var2.Y = false;
                    qj0Var.S = false;
                } else {
                    qj0 qj0VarA1 = a1(qj0Var);
                    if (!p1(qj0VarA1, qj0Var) && !qj0VarA1.S && (qj0VarA1.W || qj0VarA1.V)) {
                        q1(qj0Var);
                    }
                }
            }
        }
    }

    public final void M0(sj0 sj0Var) {
        if (sj0Var == null || !sj0Var.a0) {
            return;
        }
        sj0Var.N(false);
        W(1);
        this.a.m.d(ap2.p);
        d(sj0Var.i(), this.h1 + sj0Var.j());
    }

    public final int N0(c62 c62Var, int i, int i2) {
        int i3 = 0;
        for (int i4 = i + 1; i4 < this.b1; i4++) {
            qj0 qj0Var = this.x1[(this.c1 * i4) + i2];
            if (!qj0Var.I() || !qj0Var.Q.c(c62Var)) {
                break;
            }
            i3++;
        }
        return i3;
    }

    public final int O0(c62 c62Var, int i, int i2) {
        int i3 = i * this.c1;
        int i4 = 0;
        for (int i5 = i2 - 1; i5 >= 0; i5--) {
            qj0 qj0Var = this.x1[i3 + i5];
            if (!qj0Var.I() || !qj0Var.Q.c(c62Var)) {
                break;
            }
            i4++;
        }
        return i4;
    }

    public final int P0(c62 c62Var, int i, int i2) {
        int i3 = i * this.c1;
        int i4 = 0;
        for (int i5 = i2 + 1; i5 < this.c1; i5++) {
            qj0 qj0Var = this.x1[i3 + i5];
            if (!qj0Var.I() || !qj0Var.Q.c(c62Var)) {
                break;
            }
            i4++;
        }
        return i4;
    }

    public final int Q0(c62 c62Var, int i, int i2) {
        int i3 = 0;
        for (int i4 = i - 1; i4 >= 0; i4--) {
            qj0 qj0Var = this.x1[(this.c1 * i4) + i2];
            if (!qj0Var.I() || !qj0Var.Q.c(c62Var)) {
                break;
            }
            i3++;
        }
        return i3;
    }

    public final int R0() {
        return (int) (Math.random() * 5.0d);
    }

    public final ArrayList S0() {
        for (qj0 qj0Var : this.x1) {
            if (qj0Var.K()) {
                ArrayList arrayListX0 = X0(qj0Var, a1(qj0Var));
                if (arrayListX0 != null) {
                    return arrayListX0;
                }
                ArrayList arrayListX02 = X0(qj0Var, T0(qj0Var));
                if (arrayListX02 != null) {
                    return arrayListX02;
                }
                ArrayList arrayListX03 = X0(qj0Var, V0(qj0Var));
                if (arrayListX03 != null) {
                    return arrayListX03;
                }
                ArrayList arrayListX04 = X0(qj0Var, Y0(qj0Var));
                if (arrayListX04 != null) {
                    return arrayListX04;
                }
            }
        }
        return null;
    }

    public final qj0 T0(qj0 qj0Var) {
        int i = qj0Var.O;
        if (i < this.b1 - 1) {
            return this.x1[((i + 1) * this.c1) + qj0Var.P];
        }
        return null;
    }

    public final qj0 U0(int i, int i2) {
        int i3;
        if (i < 0 || i >= this.b1 || i2 < 0 || i2 >= (i3 = this.c1)) {
            return null;
        }
        return this.x1[(i * i3) + i2];
    }

    public final qj0 V0(qj0 qj0Var) {
        if (qj0Var.P > 0) {
            return this.x1[((qj0Var.O * this.c1) + r0) - 1];
        }
        return null;
    }

    public final ArrayList W0() {
        ArrayList arrayList = new ArrayList();
        for (qj0 qj0Var : this.x1) {
            qj0Var.Y = false;
            qj0Var.X = false;
        }
        for (qj0 qj0Var2 : this.x1) {
            if (!qj0Var2.X) {
                tj0 tj0Var = new tj0(qj0Var2.Q.d(), true);
                I0(qj0Var2, tj0Var);
                ArrayList arrayList2 = tj0Var.b;
                if (arrayList2 != null && arrayList2.size() >= 3) {
                    arrayList.add(tj0Var);
                }
            }
            if (!qj0Var2.Y) {
                tj0 tj0Var2 = new tj0(qj0Var2.Q.d(), false);
                J0(qj0Var2, tj0Var2);
                ArrayList arrayList3 = tj0Var2.b;
                if (arrayList3 != null && arrayList3.size() >= 3) {
                    arrayList.add(tj0Var2);
                }
            }
        }
        return arrayList;
    }

    public final ArrayList X0(qj0 qj0Var, qj0 qj0Var2) {
        if (qj0Var2 == null || !qj0Var2.K()) {
            return null;
        }
        if ((!qj0Var2.I() || !c1(qj0Var, qj0Var2)) && !K0(qj0Var, qj0Var2, false)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(qj0Var);
        arrayList.add(qj0Var2);
        return arrayList;
    }

    public final qj0 Y0(qj0 qj0Var) {
        int i = qj0Var.P;
        int i2 = this.c1;
        if (i < i2 - 1) {
            return this.x1[(qj0Var.O * i2) + i + 1];
        }
        return null;
    }

    public final qj0 Z0(qj0 qj0Var) {
        int i;
        if (qj0Var.O <= 0 || (i = qj0Var.P) <= 0) {
            return null;
        }
        return this.x1[(((r0 - 1) * this.c1) + i) - 1];
    }

    public final qj0 a1(qj0 qj0Var) {
        int i = qj0Var.O;
        if (i > 0) {
            return this.x1[((i - 1) * this.c1) + qj0Var.P];
        }
        return null;
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.N0);
        if (this.b0 == null) {
            this.f2.c(canvas);
            this.h2.f(canvas);
            this.g2.c(canvas);
            int i = this.e1;
            if (i != 255) {
                float f2 = this.h1;
                canvas.saveLayerAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, this.m1, f2 + this.n1, i, 31);
            } else {
                canvas.save();
            }
            canvas.clipRect(this.f1, this.h1, this.g1, this.c);
            canvas.translate(this.f1, this.h1);
            float f3 = this.s1;
            if (f3 != 1.0f) {
                canvas.scale(f3, f3);
            }
            int i2 = 0;
            for (qj0 qj0Var : this.x1) {
                qj0Var.f(canvas);
            }
            ArrayList arrayList = this.A1;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((oj0) obj).a.f(canvas);
            }
            ArrayList arrayList2 = this.z1;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                ((sj0) obj2).f(canvas);
            }
            for (qj0 qj0Var2 : this.x1) {
                qj0Var2.L(canvas);
            }
            ArrayList arrayList3 = this.B1;
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                ((oj0) obj3).a.f(canvas);
            }
            canvas.restore();
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.S0, this.R0, this.T0, this.O0);
            canvas.drawRect(this.R0, this.S0, this.b, this.T0, this.P0);
            if (this.Z0) {
                this.Q0.c(canvas);
            }
        }
        super.b(canvas, f);
    }

    public final qj0 b1(qj0 qj0Var) {
        int i = qj0Var.O;
        if (i <= 0) {
            return null;
        }
        int i2 = qj0Var.P;
        int i3 = this.c1;
        if (i2 < i3 - 1) {
            return this.x1[((i - 1) * i3) + i2 + 1];
        }
        return null;
    }

    public final boolean c1(qj0 qj0Var, qj0 qj0Var2) {
        int i = qj0Var2.O;
        int i2 = qj0Var.O;
        int iQ0 = i < i2 ? 0 : Q0(qj0Var2.Q, i2, qj0Var.P);
        int i3 = qj0Var2.O;
        int i4 = qj0Var.O;
        if (iQ0 + (i3 > i4 ? 0 : N0(qj0Var2.Q, i4, qj0Var.P)) >= 2) {
            return true;
        }
        int i5 = qj0Var2.P;
        int i6 = qj0Var.P;
        int iO0 = i5 < i6 ? 0 : O0(qj0Var2.Q, qj0Var.O, i6);
        int i7 = qj0Var2.P;
        int i8 = qj0Var.P;
        return iO0 + (i7 > i8 ? 0 : P0(qj0Var2.Q, qj0Var.O, i8)) >= 2;
    }

    public final void d1(qj0 qj0Var) {
        s1(qj0Var);
        i1(qj0Var);
        M0(qj0Var.R);
    }

    public final void e1() {
        this.Z1.e();
        this.g2.o(this.Z1.d() + " / " + this.Y1.d());
        this.v0.e();
        this.y0.o(this.x0 + ": " + this.v0.d());
        float f = this.U0 + this.W0;
        this.U0 = f;
        float f2 = this.b;
        if (f > f2) {
            this.U0 = f2;
        }
        this.a.m.d(ap2.A);
    }

    public final void f1(qj0 qj0Var) {
        if (qj0Var == null || !qj0Var.J()) {
            return;
        }
        if (qj0Var.Z) {
            qj0Var.Z = false;
        }
        if (qj0Var.W) {
            r1(qj0Var);
            return;
        }
        if (qj0Var.V) {
            qj0Var.Q(false);
            ez2 ez2Var = new ez2(this.a1.i);
            float f = qj0Var.k;
            float f2 = this.o1;
            ez2Var.s(f + f2, qj0Var.l + f2);
            ez2Var.D = 0;
            ez2Var.E = -10;
            ez2Var.t = 0.5f;
            ez2Var.r = 0.5f;
            ez2Var.v = 10.0f;
            oj0 oj0Var = new oj0(ez2Var);
            oj0Var.c = true;
            this.B1.add(oj0Var);
            this.a.m.d(ap2.Z);
            return;
        }
        sj0 sj0Var = qj0Var.R;
        if (sj0Var.R) {
            sj0Var.T = true;
            sj0Var.R = false;
            sj0Var.L();
            g1(qj0Var, sj0Var.S);
            rj0 rj0Var = new rj0(this.F1, qj0Var);
            rj0Var.j = this.m0 + 1.7999999523162842d;
            this.C1.add(rj0Var);
            sj0Var.p(Boolean.TRUE);
        } else {
            qj0Var.S = true;
            n1(sj0Var);
            s1(qj0Var);
            l1(sj0Var);
            boolean z = sj0Var.P;
            if (z || sj0Var.Q) {
                G0(qj0Var, z);
            }
        }
        i1(qj0Var);
        M0(sj0Var);
    }

    @Override // defpackage.g33
    public int g() {
        return 4;
    }

    public final void g1(qj0 qj0Var, boolean z) {
        int iMin = Math.min(qj0Var.O + (z ? 2 : 1), this.b1 - 1);
        int iMax = Math.max(0, qj0Var.P - (z ? 2 : 1));
        int iMin2 = Math.min(qj0Var.P + (z ? 2 : 1), this.c1 - 1);
        for (int iMax2 = Math.max(0, qj0Var.O - (z ? 2 : 1)); iMax2 <= iMin; iMax2++) {
            int i = this.c1 * iMax2;
            for (int i2 = iMax; i2 <= iMin2; i2++) {
                if (iMax2 != qj0Var.O || i2 != qj0Var.P) {
                    f1(this.x1[i + i2]);
                }
            }
        }
        sj0 sj0Var = qj0Var.R;
        if (sj0Var != null) {
            ez2 ez2Var = new ez2(sj0Var.J());
            ez2Var.s(qj0Var.R.i(), qj0Var.R.j());
            ez2Var.t = 0.33f;
            ez2Var.r = 0.33f;
            oj0 oj0Var = new oj0(ez2Var);
            oj0Var.f = true;
            this.B1.add(oj0Var);
            this.a.m.d(ap2.T);
        }
    }

    public final void h1(sj0 sj0Var) {
        sj0Var.O.S = true;
        n1(sj0Var);
        e1();
        M0(sj0Var);
        m1(sj0Var);
    }

    public final void i1(qj0 qj0Var) {
        if (this.j2) {
            if (qj0Var.T || qj0Var.U) {
                e1();
                if (qj0Var.U) {
                    qj0Var.S(true);
                } else {
                    qj0Var.M();
                }
                m1(qj0Var.R);
            }
        }
    }

    public final void j1(sj0 sj0Var, float f, float f2) {
        sj0Var.t(f, f2);
        sj0Var.r(f, f2, this.p1, false);
    }

    public final void k1(sj0 sj0Var, sj0 sj0Var2) {
        float fI = sj0Var.i();
        float fJ = sj0Var.j();
        float fI2 = sj0Var2.i();
        float fJ2 = sj0Var2.j();
        ez2 ez2Var = new ez2(this.a1.t);
        ez2Var.x(fI - (this.f * 4.0f), fJ - ez2Var.h);
        ez2Var.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float fA = ((float) ed1.a(fI, fJ, fI2, fJ2)) / ez2Var.e;
        ez2Var.s = fA;
        ez2Var.r = fA;
        ez2Var.y = (((float) Math.atan2(fJ2 - fJ, fI2 - fI)) * 180.0f) / 3.14f;
        ez2Var.D = 0;
        ez2Var.E = -15;
        oj0 oj0Var = new oj0(ez2Var);
        oj0Var.b = true;
        this.B1.add(oj0Var);
        this.a.m.d(ap2.a0);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        super.l();
        this.b1 = 9;
        this.c1 = 9;
        float f = (480 / 9) * this.f;
        this.k1 = f;
        this.l1 = f;
        this.m1 = 9 * f;
        this.n1 = 9 * f;
        float f2 = f / 2.0f;
        this.o1 = f2;
        this.a1 = new pj0(f2);
        int i = this.b1 * this.c1;
        this.d1 = i;
        this.x1 = new qj0[i];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.d1; i4++) {
            this.x1[i4] = new qj0(this.a1, i2, i3);
            i3++;
            if (i3 == this.c1) {
                i2++;
                i3 = 0;
            }
        }
        float f3 = this.f;
        this.q1 = 0.2f * f3;
        this.r1 = 10.0f * f3;
        this.p1 = f3 * 5.0f;
        this.z1 = new ArrayList();
        this.A1 = new ArrayList();
        this.B1 = new ArrayList();
        this.C1 = new ArrayList();
        this.E1 = 1;
        this.D1 = 2;
        this.F1 = 3;
        this.G1 = 4;
        Paint paint = new Paint();
        this.N0 = paint;
        paint.setColor(-14540254);
        Paint paint2 = new Paint();
        this.O0 = paint2;
        paint2.setColor(-16711936);
        Paint paint3 = new Paint();
        this.P0 = paint3;
        paint3.setColor(-12303292);
        this.Q0 = new dz2(App.X1(xz1.d6), 30.0f, -1, 6.0f, -16777216, this.a.z);
        float f4 = this.f;
        this.V0 = 0.04f * f4;
        this.W0 = 4.0f * f4;
        this.X0 = f4 * UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.X1 = new c62();
        this.i2 = App.X1(xz1.V1);
        this.f2 = new dz2("", 25.0f, -1, 6.0f, -16777216, this.a.z);
        dz2 dz2Var = new dz2("", 25.0f, -1, 6.0f, -16777216, this.a.z);
        this.g2 = dz2Var;
        dz2Var.h(Paint.Align.RIGHT);
        this.h2 = new ez2(null);
        this.Z1 = new c62();
        this.Y1 = new c62();
        this.N1 = 1;
        this.O1 = 2;
        this.R1 = 3;
        this.S1 = 4;
        this.P1 = 5;
    }

    public final void l1(sj0 sj0Var) {
        ez2 ez2Var = new ez2(this.a1.u);
        ez2Var.s(sj0Var.i(), sj0Var.j());
        ez2Var.t = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ez2Var.r = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        oj0 oj0Var = new oj0(ez2Var);
        oj0Var.f = true;
        this.A1.add(oj0Var);
    }

    public final void m1(sj0 sj0Var) {
        ez2 ez2Var = new ez2(this.a1.v);
        ez2Var.s(sj0Var.i(), sj0Var.j());
        ez2Var.t = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ez2Var.r = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        oj0 oj0Var = new oj0(ez2Var);
        oj0Var.f = true;
        this.B1.add(oj0Var);
    }

    public final void n1(sj0 sj0Var) {
        sj0Var.Z = true;
        sj0Var.L();
        sj0Var.z(1.0f, 1.0f);
        sj0Var.x = -0.09f;
        sj0Var.w = -0.09f;
    }

    public final void o1(qj0 qj0Var, qj0 qj0Var2) {
        ArrayList arrayList = this.H1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sj0 sj0Var = ((qj0) obj).R;
            if (sj0Var != null) {
                sj0Var.p(Boolean.FALSE);
            }
        }
        this.I1 = this.m0 + 6.0d;
        c62 c62Var = qj0Var.Q;
        qj0Var.Q = qj0Var2.Q;
        qj0Var2.Q = c62Var;
        sj0 sj0Var2 = qj0Var.R;
        qj0Var.O(qj0Var2.R);
        qj0Var2.O(sj0Var2);
        sj0 sj0Var3 = qj0Var.R;
        float f = qj0Var.k;
        float f2 = this.o1;
        j1(sj0Var3, f + f2, qj0Var.l + f2);
        sj0 sj0Var4 = qj0Var2.R;
        float f3 = qj0Var2.k;
        float f4 = this.o1;
        j1(sj0Var4, f3 + f4, qj0Var2.l + f4);
        this.V1 = qj0Var;
        this.W1 = qj0Var2;
        this.U1 = true;
        this.M1 = this.Q1;
        this.a.m.d(ap2.B);
    }

    public final boolean p1(qj0 qj0Var, qj0 qj0Var2) {
        sj0 sj0Var;
        if (qj0Var == null || qj0Var.S || qj0Var.W || qj0Var.V || (sj0Var = qj0Var.R) == null || sj0Var.W) {
            return false;
        }
        qj0Var2.Q.g(qj0Var.Q.d());
        sj0 sj0Var2 = qj0Var.R;
        qj0Var2.O(sj0Var2);
        qj0Var2.S = false;
        qj0Var.O(null);
        qj0Var.S = true;
        float f = qj0Var2.k;
        float f2 = this.o1;
        sj0Var2.t(f + f2, qj0Var2.l + f2);
        sj0Var2.X = true;
        sj0Var2.W = true;
        sj0Var2.Y = false;
        return true;
    }

    public final void q1(qj0 qj0Var) {
        qj0 qj0VarT0;
        qj0 qj0VarT02;
        if (Math.random() < 0.5d) {
            if (p1(Z0(qj0Var), qj0Var) || p1(b1(qj0Var), qj0Var) || (qj0VarT02 = T0(qj0Var)) == null || !qj0VarT02.S || qj0VarT02.R != null) {
                return;
            }
            q1(qj0VarT02);
            return;
        }
        if (p1(b1(qj0Var), qj0Var) || p1(Z0(qj0Var), qj0Var) || (qj0VarT0 = T0(qj0Var)) == null || !qj0VarT0.S || qj0VarT0.R != null) {
            return;
        }
        q1(qj0VarT0);
    }

    public final void r1(qj0 qj0Var) {
        if (qj0Var == null || !qj0Var.W) {
            return;
        }
        qj0Var.P(false);
        ez2 ez2Var = new ez2(this.a1.k);
        float f = qj0Var.k;
        float f2 = this.o1;
        ez2Var.s(f + f2, qj0Var.l + f2);
        ez2Var.t = 0.5f;
        ez2Var.r = 0.5f;
        oj0 oj0Var = new oj0(ez2Var);
        oj0Var.f = true;
        this.B1.add(oj0Var);
        this.a.m.d(ap2.Y);
    }

    @Override // defpackage.g33
    public boolean s(int i, float f, float f2) {
        if (!super.s(i, f, f2) && this.b0 == null && this.M1 == this.N1 && !this.L1) {
            float f3 = this.f1;
            if (f > f3 && f < this.g1) {
                float f4 = this.h1;
                if (f2 > f4 && f2 < this.i1) {
                    qj0 qj0Var = this.x1[((int) ((f - f3) / this.t1)) + (((int) ((f2 - f4) / this.u1)) * this.c1)];
                    if (!qj0Var.S && !qj0Var.W && !qj0Var.V) {
                        qj0Var.R(true);
                        this.J1 = qj0Var;
                    }
                    if (!this.Y0) {
                        this.Y0 = true;
                    }
                }
            }
        }
        return true;
    }

    public final void s1(qj0 qj0Var) {
        r1(a1(qj0Var));
        r1(T0(qj0Var));
        r1(V0(qj0Var));
        r1(Y0(qj0Var));
    }

    public final boolean t1(oj0 oj0Var) {
        ez2 ez2Var = oj0Var.a;
        ez2Var.A();
        ez2Var.E();
        if (oj0Var.f && ez2Var.r > 0.99f) {
            ez2Var.D = 0;
            ez2Var.E = -10;
            oj0Var.b = true;
        }
        return (oj0Var.b && ez2Var.C == 0) || (oj0Var.c && ez2Var.C == 255) || ((oj0Var.d && ez2Var.r < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) || (oj0Var.e && ez2Var.r >= 1.0f));
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.M1 = this.O1;
        this.j2 = false;
        this.U1 = false;
        this.T1 = true;
        this.X1.g(0);
        this.e1 = 255;
        this.y0.o(this.x0 + ": 0");
        this.Y0 = false;
        float f = this.b;
        this.U0 = f;
        this.R0 = f;
        this.O0.setColor(-16711936);
        this.L1 = false;
        this.A1.clear();
        this.B1.clear();
        this.C1.clear();
    }

    @Override // defpackage.g33
    public boolean x(int i, float f, float f2, float f3, float f4, float f5, float f6) {
        if (!super.x(i, f, f2, f3, f4, f5, f6) && this.b0 == null && this.M1 == this.N1 && !this.L1) {
            float f7 = this.f1;
            if (f3 > f7 && f3 < this.g1) {
                float f8 = this.h1;
                if (f4 > f8 && f4 < this.i1) {
                    qj0 qj0VarT0 = this.x1[((int) ((f3 - f7) / this.t1)) + (((int) ((f4 - f8) / this.u1)) * this.c1)];
                    qj0 qj0Var = this.J1;
                    if (qj0Var == null) {
                        if (qj0VarT0.K()) {
                            qj0 qj0Var2 = this.J1;
                            if (qj0Var2 != null) {
                                qj0Var2.R(false);
                            }
                            qj0VarT0.R(true);
                            this.J1 = qj0VarT0;
                        } else {
                            this.L1 = true;
                        }
                    } else if (qj0VarT0 != qj0Var) {
                        if (!H0(qj0Var, qj0VarT0)) {
                            float f9 = qj0VarT0.k;
                            qj0 qj0Var3 = this.J1;
                            float f10 = f9 - qj0Var3.k;
                            float f11 = qj0VarT0.l - qj0Var3.l;
                            if (Math.abs(f10) > Math.abs(f11)) {
                                qj0 qj0Var4 = this.J1;
                                qj0VarT0 = f10 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Y0(qj0Var4) : V0(qj0Var4);
                            } else {
                                qj0 qj0Var5 = this.J1;
                                qj0VarT0 = f11 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? T0(qj0Var5) : a1(qj0Var5);
                            }
                        }
                        if (qj0VarT0.K()) {
                            o1(this.J1, qj0VarT0);
                        }
                        this.J1.R(false);
                        this.J1 = null;
                        this.L1 = true;
                        qj0 qj0Var6 = this.K1;
                        if (qj0Var6 != null) {
                            qj0Var6.R(false);
                            this.K1 = null;
                        }
                    }
                }
            }
        }
        return true;
    }
}
