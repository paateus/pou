package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class wy extends uo0 {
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
    public String Y0;
    public boolean Z0;
    public boolean a1;
    public c62 b1;
    public pn0 c1;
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
    public uy[] t1;
    public int u1;
    public ArrayList v1;
    public uy[] w1;
    public uy x1;
    public int y1;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public a() {
        }

        public void q0() {
            for (int i = 0; i < wy.this.f1; i++) {
                uy uyVar = wy.this.t1[i];
                int i2 = uyVar.X;
                if (i2 > -1) {
                    uyVar.P(i2);
                }
            }
        }
    }

    public wy(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0079 A[Catch: Exception -> 0x00d9, TryCatch #0 {Exception -> 0x00d9, blocks: (B:4:0x0004, B:5:0x000a, B:7:0x000e, B:8:0x0018, B:10:0x001e, B:12:0x0024, B:14:0x002a, B:16:0x0030, B:19:0x004e, B:21:0x0054, B:25:0x0062, B:27:0x0067, B:28:0x0071, B:30:0x0079, B:64:0x00d3, B:66:0x00d7, B:33:0x0081, B:35:0x0087, B:37:0x008b, B:39:0x008f, B:43:0x0096, B:45:0x009c, B:50:0x00a7, B:55:0x00b2, B:56:0x00b6, B:60:0x00bd, B:62:0x00c7, B:63:0x00d1), top: B:69:0x0004 }] */
    @Override // defpackage.g33
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void B(int i, float f, float f2) {
        boolean z;
        uy uyVar;
        if (this.b0 == null) {
            try {
                float f3 = f2 - this.i1;
                for (int i2 = 0; i2 < this.f1; i2++) {
                    this.t1[i2].M(f, f3);
                }
                float f4 = this.g1;
                if (f <= f4 || f >= this.h1) {
                    return;
                }
                float f5 = this.i1;
                if (f2 <= f5 || f2 >= this.j1) {
                    return;
                }
                uy uyVar2 = this.t1[((int) ((f - f4) / this.p1)) + (((int) ((f2 - f5) / this.q1)) * this.e1)];
                int i3 = uyVar2.X;
                uy uyVar3 = this.x1;
                if (uyVar3 == null) {
                    if (i3 > -1) {
                        uy uyVar4 = this.w1[i3];
                        if (uyVar4 != null) {
                            boolean z2 = uyVar2.b0;
                            int i4 = uyVar4.X;
                            if (z2) {
                                J0(i4, uyVar4, 0, null, true, false, false, false);
                                uyVar = uyVar2;
                                this.x1 = uyVar;
                                this.y1 = i3;
                                if (uyVar.b0) {
                                    this.w1[i3] = uyVar;
                                }
                            } else {
                                uyVar = uyVar2;
                                J0(i4, uyVar4, 0, uyVar, false, true, false, false);
                                this.x1 = uyVar;
                                this.y1 = i3;
                                if (uyVar.b0) {
                                }
                            }
                        } else {
                            uyVar = uyVar2;
                            this.x1 = uyVar;
                            this.y1 = i3;
                            if (uyVar.b0) {
                            }
                        }
                    }
                } else if (uyVar2 != uyVar3 && G0(uyVar2, uyVar3) && (!(z = uyVar2.b0) || i3 == this.y1)) {
                    int i5 = this.y1;
                    boolean z3 = i3 == i5;
                    uy uyVar5 = this.x1;
                    if (uyVar5.b0 && uyVar5 != this.w1[i5] && !z3) {
                        return;
                    }
                    if (i3 > -1) {
                        uy uyVar6 = this.w1[i3];
                        if (z3 && z && uyVar2 != uyVar6) {
                            H0(uyVar5, uyVar2, true);
                        } else {
                            J0(uyVar6.X, uyVar6, 0, uyVar2, uyVar2 == uyVar6, z3, z3, !z3);
                        }
                    }
                    if (!z3) {
                        uyVar2.P(this.y1);
                        H0(this.x1, uyVar2, true);
                    }
                    this.x1 = uyVar2;
                }
                if (this.a1) {
                    return;
                }
                this.a1 = true;
            } catch (Exception unused) {
            }
        }
    }

    @Override // defpackage.g33
    public boolean C(int i, float f, float f2) {
        uy uyVar;
        uy uyVar2;
        if (super.C(i, f, f2) || this.b0 != null || (uyVar = this.x1) == null) {
            return true;
        }
        if (uyVar.b0 && (uyVar2 = this.w1[this.y1]) != null && uyVar != uyVar2) {
            uyVar.I();
            uyVar2.I();
            this.a.m.d(ap2.u);
        }
        for (int i2 = 0; i2 < this.f1; i2++) {
            uy uyVar3 = this.t1[i2];
            uyVar3.T();
            if (!uyVar3.b0 && !uyVar3.S()) {
                uyVar3.X = -1;
            }
            if (uyVar3.X <= -1 || !uyVar3.S()) {
                uyVar3.U();
                if (uyVar3.b0 && uyVar3.g0) {
                    uyVar3.J();
                }
            } else {
                uyVar3.R();
            }
        }
        boolean z = true;
        for (int i3 = 0; i3 < this.f1; i3++) {
            if (!this.t1[i3].S()) {
                z = false;
            }
        }
        if (z) {
            this.v0.a(1);
            W(2);
            this.a.m.d(ap2.p);
            uy uyVar4 = this.x1;
            d(uyVar4.k, this.i1 + uyVar4.l);
            float f3 = this.U0 + (this.d1 * this.W0);
            this.U0 = f3;
            float f4 = this.b;
            if (f3 > f4) {
                this.U0 = f4;
            }
            this.Z0 = true;
        }
        this.x1 = null;
        this.y1 = -1;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0107  */
    @Override // defpackage.uo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D0(double d) {
        int i;
        uy uyVar;
        int i2;
        int iRandom;
        if (this.Z0) {
            this.Z0 = false;
            this.b1.e();
            int iD = this.b1.d();
            this.y0.o(this.Y0 + " " + iD);
            if (iD <= 20) {
                this.e1 = 5;
                this.d1 = 5;
            } else if (iD <= 40) {
                this.e1 = 6;
                this.d1 = 6;
            } else if (iD <= 60) {
                this.e1 = 7;
                this.d1 = 7;
            } else {
                this.e1 = 8;
                this.d1 = 8;
            }
            K0(true);
            L0();
            for (int i3 = 0; i3 < this.f1; i3++) {
                this.t1[i3].N();
            }
            int iD2 = this.c1.a.d();
            this.v1 = new ArrayList(this.d1 * 2);
            this.w1 = new uy[iD2];
            ArrayList arrayList = new ArrayList(this.d1);
            int i4 = 0;
            while (true) {
                i = this.d1;
                if (i4 >= i) {
                    break;
                }
                do {
                    iRandom = (int) (iD2 * Math.random());
                } while (arrayList.contains(Integer.valueOf(iRandom)));
                arrayList.add(Integer.valueOf(iRandom));
                int i5 = this.e1 * i4;
                for (int i6 = 0; i6 < this.e1; i6++) {
                    uy uyVar2 = this.t1[i5 + i6];
                    uyVar2.P(iRandom);
                    if (i6 == 0 || i6 == this.e1 - 1) {
                        this.v1.add(uyVar2);
                        uyVar2.b0 = true;
                    } else {
                        uyVar2.b0 = false;
                    }
                    if (i6 > 0) {
                        uyVar2.r0 = true;
                    }
                    if (i6 < this.e1 - 1) {
                        uyVar2.t0 = true;
                    }
                }
                i4++;
            }
            int i7 = i * 100;
            for (int i8 = 0; i8 < i7; i8++) {
                uy uyVar3 = (uy) this.v1.get((int) (Math.random() * this.v1.size()));
                int i9 = uyVar3.V;
                if (i9 > 0) {
                    uyVar = this.t1[((i9 - 1) * this.e1) + uyVar3.W];
                    if (!uyVar.b0) {
                        uyVar = null;
                    }
                }
                if (uyVar == null && i9 < this.d1 - 1) {
                    uyVar = this.t1[((i9 + 1) * this.e1) + uyVar3.W];
                    if (!uyVar.b0) {
                        uyVar = null;
                    }
                }
                if (uyVar == null && (i2 = uyVar3.W) > 0) {
                    uyVar = this.t1[((this.e1 * i9) + i2) - 1];
                    if (!uyVar.b0) {
                        uyVar = null;
                    }
                }
                if (uyVar == null) {
                    int i10 = uyVar3.W;
                    int i11 = this.e1;
                    if (i10 < i11 - 1) {
                        uyVar = this.t1[(i9 * i11) + i10 + 1];
                        if (!uyVar.b0) {
                            uyVar = null;
                        }
                    }
                }
                if (uyVar != null) {
                    int i12 = 1;
                    char c = 0;
                    uy uyVar4 = null;
                    uy uyVar5 = uyVar3;
                    while (uyVar5 != null) {
                        if (uyVar5.q0 && c != 1) {
                            c = 3;
                            uyVar5 = this.t1[((uyVar5.V - 1) * this.e1) + uyVar5.W];
                        } else if (uyVar5.s0 && c != 3) {
                            c = 1;
                            uyVar5 = this.t1[((uyVar5.V + 1) * this.e1) + uyVar5.W];
                        } else if (uyVar5.t0 && c != 2) {
                            uyVar5 = this.t1[(uyVar5.V * this.e1) + uyVar5.W + 1];
                            c = 4;
                        } else if (!uyVar5.r0 || c == 4) {
                            uyVar5 = null;
                        } else {
                            uyVar5 = this.t1[((uyVar5.V * this.e1) + uyVar5.W) - 1];
                            c = 2;
                        }
                        if (uyVar5 != null) {
                            if (uyVar4 == null) {
                                uyVar4 = uyVar5;
                            }
                            i12++;
                        }
                    }
                    if (i12 > 3 && uyVar4 != null) {
                        I0(uyVar3, uyVar4, false);
                        H0(uyVar, uyVar3, false);
                        uyVar3.P(uyVar.X);
                        uyVar4.b0 = true;
                        this.v1.add(uyVar4);
                        uyVar.b0 = false;
                        this.v1.remove(uyVar);
                    }
                }
            }
            for (int i13 = 0; i13 < this.f1; i13++) {
                this.t1[i13].N();
            }
            this.x1 = null;
            this.y1 = -1;
            for (int i14 = 0; i14 < this.f1; i14++) {
                uy uyVar6 = this.t1[i14];
                if (!uyVar6.b0) {
                    uyVar6.X = -1;
                }
            }
            int i15 = this.d1;
            if (i15 == 5) {
                float f = this.f;
                this.V0 = 0.05f * f;
                this.W0 = f * 2.4f;
            } else if (i15 != 6) {
                float f2 = this.f;
                if (i15 != 7) {
                    this.V0 = 0.02f * f2;
                    this.W0 = f2 * 2.7f;
                } else {
                    this.V0 = 0.03f * f2;
                    this.W0 = f2 * 2.57f;
                }
            } else {
                float f3 = this.f;
                this.V0 = 0.04f * f3;
                this.W0 = f3 * 2.4f;
            }
        }
        for (int i16 = 0; i16 < this.f1; i16++) {
            this.t1[i16].Q(d);
        }
        if (this.a1) {
            float f4 = this.U0 - this.V0;
            this.U0 = f4;
            float f5 = this.R0;
            float f6 = f5 + ((f4 - f5) / 5.0f);
            this.R0 = f6;
            if (f6 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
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
        L0();
    }

    public final boolean G0(uy uyVar, uy uyVar2) {
        int iAbs = Math.abs(uyVar.V - uyVar2.V);
        int iAbs2 = Math.abs(uyVar.W - uyVar2.W);
        return (iAbs == 1 && iAbs2 == 0) || (iAbs == 0 && iAbs2 == 1);
    }

    public final void H0(uy uyVar, uy uyVar2, boolean z) {
        int i = uyVar.V;
        int i2 = uyVar2.V;
        if (i > i2) {
            uyVar2.w0 = true;
            uyVar.u0 = true;
            if (!z) {
                uyVar2.s0 = true;
                uyVar.q0 = true;
            }
        } else if (i < i2) {
            uyVar.w0 = true;
            uyVar2.u0 = true;
            if (!z) {
                uyVar.s0 = true;
                uyVar2.q0 = true;
            }
        }
        int i3 = uyVar.W;
        int i4 = uyVar2.W;
        if (i3 > i4) {
            uyVar2.x0 = true;
            uyVar.v0 = true;
            if (z) {
                return;
            }
            uyVar2.t0 = true;
            uyVar.r0 = true;
            return;
        }
        if (i3 < i4) {
            uyVar.x0 = true;
            uyVar2.v0 = true;
            if (z) {
                return;
            }
            uyVar.t0 = true;
            uyVar2.r0 = true;
        }
    }

    public final void I0(uy uyVar, uy uyVar2, boolean z) {
        int i = uyVar.V;
        int i2 = uyVar2.V;
        if (i > i2) {
            uyVar2.w0 = false;
            uyVar.u0 = false;
            if (!z) {
                uyVar2.s0 = false;
                uyVar.q0 = false;
            }
        } else if (i < i2) {
            uyVar.w0 = false;
            uyVar2.u0 = false;
            if (!z) {
                uyVar.s0 = false;
                uyVar2.q0 = false;
            }
        }
        int i3 = uyVar.W;
        int i4 = uyVar2.W;
        if (i3 > i4) {
            uyVar2.x0 = false;
            uyVar.v0 = false;
            if (z) {
                return;
            }
            uyVar2.t0 = false;
            uyVar.r0 = false;
            return;
        }
        if (i3 < i4) {
            uyVar.x0 = false;
            uyVar2.v0 = false;
            if (z) {
                return;
            }
            uyVar.t0 = false;
            uyVar2.r0 = false;
        }
    }

    public final void J0(int i, uy uyVar, int i2, uy uyVar2, boolean z, boolean z2, boolean z3, boolean z4) {
        int i3;
        uy uyVar3;
        boolean z5;
        wy wyVar;
        int i4;
        uy uyVar4;
        uy uyVar5;
        boolean z6;
        boolean z7;
        int i5 = 3;
        if (!uyVar.u0 || i2 == 1) {
            i3 = 4;
            if (uyVar.x0 && i2 != 2) {
                uyVar3 = this.t1[(uyVar.V * this.e1) + uyVar.W + 1];
            } else if (uyVar.w0 && i2 != 3) {
                uyVar3 = this.t1[((uyVar.V + 1) * this.e1) + uyVar.W];
                i3 = 1;
            } else if (!uyVar.v0 || i2 == 4) {
                uyVar3 = null;
                i5 = 0;
            } else {
                uyVar3 = this.t1[((uyVar.V * this.e1) + uyVar.W) - 1];
                i3 = 2;
            }
            if (uyVar3 == null && uyVar3.X == i) {
                if (uyVar3 == uyVar2) {
                    if (!z2) {
                        I0(uyVar, uyVar3, z4);
                        if (!z4 && !uyVar3.b0) {
                            uyVar3.X = -1;
                        }
                    }
                    z5 = true;
                    wyVar = this;
                    i4 = i;
                    uyVar5 = uyVar2;
                    z6 = z2;
                    z7 = z3;
                    uyVar4 = uyVar3;
                } else {
                    if (z) {
                        I0(uyVar, uyVar3, z4);
                        if (!z4 && !uyVar3.b0) {
                            uyVar3.X = -1;
                        }
                    }
                    z5 = z;
                    wyVar = this;
                    i4 = i;
                    uyVar4 = uyVar3;
                    uyVar5 = uyVar2;
                    z6 = z2;
                    z7 = z3;
                }
                try {
                    wyVar.J0(i4, uyVar4, i3, uyVar5, z5, z6, z7, z4);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
        }
        uyVar3 = this.t1[((uyVar.V - 1) * this.e1) + uyVar.W];
        i3 = i5;
        if (uyVar3 == null) {
        }
    }

    public final void K0(boolean z) {
        int i = this.u1;
        int i2 = this.d1;
        if (i == i2) {
            return;
        }
        this.u1 = i2;
        int i3 = this.e1;
        float f = (480 / i3) * this.f;
        this.k1 = f;
        this.l1 = f;
        this.m1 = i3 * f;
        this.n1 = i2 * f;
        this.c1 = new pn0(this.a, this.j, 8, f, true, false, false, false, new a());
        int i4 = this.d1 * this.e1;
        this.f1 = i4;
        this.t1 = new uy[i4];
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < this.f1; i7++) {
            this.t1[i7] = new uy(this.c1, i5, i6);
            i6++;
            if (i6 == this.e1) {
                i5++;
                i6 = 0;
            }
        }
        if (z) {
            F();
        }
    }

    public final void L0() {
        float f = this.l1 * 0.5f;
        for (int i = 0; i < this.d1; i++) {
            float f2 = this.k1 * 0.5f;
            int i2 = this.e1 * i;
            for (int i3 = 0; i3 < this.e1; i3++) {
                this.t1[i2 + i3].s(f2, f);
                f2 += this.k1;
            }
            f += this.l1;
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
            canvas.translate(this.g1, this.i1);
            float f2 = this.o1;
            if (f2 != 1.0f) {
                canvas.scale(f2, f2);
            }
            for (int i = 0; i < this.f1; i++) {
                this.t1[i].f(canvas);
            }
            canvas.restore();
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.j1, this.b, this.c, this.P0);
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
        this.d1 = 5;
        this.e1 = 5;
        K0(false);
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
        this.Y0 = App.X1(xz1.V1);
        this.b1 = new c62();
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.y0.o(this.Y0 + " 1");
        float f = this.b;
        this.U0 = f;
        this.R0 = f;
        this.e1 = 0;
        this.d1 = 0;
        this.a1 = false;
        this.b1.g(0);
        this.Z0 = true;
    }
}
