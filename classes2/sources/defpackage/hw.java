package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class hw extends uo0 {
    public boolean A1;
    public boolean B1;
    public boolean C1;
    public double D1;
    public int E1;
    public float F1;
    public float G1;
    public float H1;
    public ez2 I1;
    public boolean J1;
    public int K1;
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
    public pn0 a1;
    public int b1;
    public int c1;
    public int d1;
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
    public qn0[] r1;
    public qn0[] s1;
    public float t1;
    public float u1;
    public float v1;
    public int w1;
    public int x1;
    public int y1;
    public boolean z1;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public a() {
        }

        public void q0() {
            for (int i = 0; i < hw.this.d1; i++) {
                qn0 qn0Var = hw.this.r1[i];
                qn0Var.P(qn0Var.X);
            }
        }
    }

    public hw(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.uo0, defpackage.g33
    public boolean A(int i, float f, float f2) {
        if (!super.A(i, f, f2) && this.b0 == null && !this.C1 && this.K1 > 0 && this.I1.k(f, f2, false)) {
            this.J1 = true;
        }
        return false;
    }

    @Override // defpackage.g33
    public boolean C(int i, float f, float f2) {
        int iMax;
        if (super.C(i, f, f2) || this.b0 != null || !this.z1) {
            return false;
        }
        int i2 = this.y1;
        if (i2 == 1) {
            float f3 = this.v1;
            float f4 = this.i1;
            iMax = (int) (f3 / f4);
            float f5 = f3 % f4;
            if (f3 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                if (f5 > f4 / 2.0f) {
                    iMax = Math.min(iMax + 1, this.c1);
                }
            } else if (f5 < (-f4) / 2.0f) {
                iMax = Math.max(iMax - 1, -this.c1);
            }
        } else if (i2 == 2) {
            float f6 = this.v1;
            float f7 = this.j1;
            iMax = (int) (f6 / f7);
            float f8 = f6 % f7;
            if (f6 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                if (f8 > f7 / 2.0f) {
                    iMax = Math.min(iMax + 1, this.b1);
                }
            } else if (f8 < (-f7) / 2.0f) {
                iMax = Math.max(iMax - 1, -this.b1);
            }
        } else {
            iMax = 0;
        }
        int i3 = this.y1;
        if (i3 == 1) {
            int i4 = this.w1;
            int i5 = this.c1;
            int i6 = i4 * i5;
            if (iMax > 0) {
                int i7 = i5 - iMax;
                for (int i8 = 0; i8 < iMax; i8++) {
                    qn0[] qn0VarArr = this.r1;
                    int i9 = i6 + i8;
                    qn0VarArr[i9].L(qn0VarArr[i9 + i7]);
                }
                for (int i10 = iMax; i10 < this.c1; i10++) {
                    this.r1[i6 + i10].L(this.s1[i10 - iMax]);
                }
            } else {
                int i11 = i5 + iMax;
                for (int i12 = 0; i12 < i11; i12++) {
                    qn0[] qn0VarArr2 = this.r1;
                    int i13 = i6 + i12;
                    qn0VarArr2[i13].L(qn0VarArr2[i13 - iMax]);
                }
                for (int i14 = i11; i14 < this.c1; i14++) {
                    this.r1[i6 + i14].L(this.s1[i14 - i11]);
                }
            }
        } else if (i3 == 2) {
            int i15 = this.x1;
            int i16 = this.b1;
            if (iMax > 0) {
                int i17 = i16 - iMax;
                for (int i18 = 0; i18 < iMax; i18++) {
                    qn0[] qn0VarArr3 = this.r1;
                    int i19 = this.c1;
                    qn0VarArr3[(i18 * i19) + i15].L(qn0VarArr3[((i18 + i17) * i19) + i15]);
                }
                for (int i20 = iMax; i20 < this.b1; i20++) {
                    this.r1[(this.c1 * i20) + i15].L(this.s1[i20 - iMax]);
                }
            } else {
                int i21 = i16 + iMax;
                for (int i22 = 0; i22 < i21; i22++) {
                    qn0[] qn0VarArr4 = this.r1;
                    int i23 = this.c1;
                    qn0VarArr4[(i22 * i23) + i15].L(qn0VarArr4[((i22 - iMax) * i23) + i15]);
                }
                for (int i24 = i21; i24 < this.b1; i24++) {
                    this.r1[(this.c1 * i24) + i15].L(this.s1[i24 - i21]);
                }
            }
        }
        ArrayList arrayListH0 = H0();
        int size = arrayListH0.size();
        this.E1 = size;
        int i25 = this.y1;
        if (size > 0) {
            if (i25 == 1) {
                float f9 = iMax * this.i1;
                int i26 = this.w1 * this.c1;
                for (int i27 = 0; i27 < this.c1; i27++) {
                    qn0 qn0Var = this.r1[i26 + i27];
                    qn0Var.k -= f9;
                    float f10 = i27;
                    qn0Var.m = this.i1 * f10;
                    qn0Var.J();
                    qn0 qn0Var2 = this.s1[i27];
                    qn0Var2.k -= f9;
                    boolean z = this.A1;
                    float f11 = this.k1;
                    if (z) {
                        qn0Var2.m = (-f11) + (f10 * this.i1);
                    } else {
                        qn0Var2.m = f11 + (f10 * this.i1);
                    }
                    qn0Var2.J();
                }
            } else if (i25 == 2) {
                float f12 = iMax * this.j1;
                int i28 = this.x1;
                for (int i29 = 0; i29 < this.b1; i29++) {
                    qn0 qn0Var3 = this.r1[(this.c1 * i29) + i28];
                    qn0Var3.l -= f12;
                    float f13 = i29;
                    qn0Var3.n = this.j1 * f13;
                    qn0Var3.J();
                    qn0 qn0Var4 = this.s1[i29];
                    qn0Var4.l -= f12;
                    boolean z2 = this.A1;
                    float f14 = this.l1;
                    if (z2) {
                        qn0Var4.n = (-f14) + (f13 * this.j1);
                    } else {
                        qn0Var4.n = f14 + (f13 * this.j1);
                    }
                    qn0Var4.J();
                }
            }
            I0(arrayListH0, true);
        } else if (i25 == 1) {
            int i30 = this.w1 * this.c1;
            for (int i31 = 0; i31 < this.c1; i31++) {
                this.r1[i30 + i31].L(this.s1[i31]);
            }
            for (int i32 = 0; i32 < this.c1; i32++) {
                qn0 qn0Var5 = this.r1[i30 + i32];
                qn0Var5.m = qn0Var5.k - this.v1;
                qn0Var5.J();
                qn0 qn0Var6 = this.s1[i32];
                qn0Var6.m = qn0Var6.k - this.v1;
                qn0Var6.J();
            }
        } else if (i25 == 2) {
            int i33 = this.x1;
            for (int i34 = 0; i34 < this.b1; i34++) {
                this.r1[(this.c1 * i34) + i33].L(this.s1[i34]);
            }
            for (int i35 = 0; i35 < this.b1; i35++) {
                qn0 qn0Var7 = this.r1[(this.c1 * i35) + i33];
                qn0Var7.n = qn0Var7.l - this.v1;
                qn0Var7.J();
                qn0 qn0Var8 = this.s1[i35];
                qn0Var8.n = qn0Var8.l - this.v1;
                qn0Var8.J();
            }
        }
        this.D1 = this.m0 + 0.4d;
        this.C1 = true;
        this.z1 = false;
        this.B1 = false;
        this.A1 = false;
        return true;
    }

    @Override // defpackage.uo0
    public void D0(double d) {
        if (this.J1) {
            this.J1 = false;
            int i = this.K1 - 1;
            this.K1 = i;
            if (i == 0) {
                this.I1.n(0);
            }
            this.a.m.d(ap2.E);
            int iD = this.a1.a.d();
            for (int i2 = 0; i2 < this.d1; i2++) {
                qn0 qn0Var = this.r1[i2];
                qn0Var.P((int) (Math.random() * iD));
                qn0Var.O(false);
            }
            ArrayList arrayListH0 = H0();
            while (arrayListH0.size() > 0) {
                I0(arrayListH0, false);
                arrayListH0 = H0();
            }
            for (int i3 = 0; i3 < this.d1; i3++) {
                this.r1[i3].l();
            }
        }
        for (int i4 = 0; i4 < this.d1; i4++) {
            qn0 qn0Var2 = this.r1[i4];
            qn0Var2.Q(d);
            if (!this.z1) {
                qn0Var2.C();
            }
        }
        int i5 = this.y1 == 1 ? this.c1 : this.b1;
        for (int i6 = 0; i6 < i5; i6++) {
            qn0 qn0Var3 = this.s1[i6];
            qn0Var3.Q(d);
            if (!this.z1) {
                qn0Var3.C();
            }
        }
        if (this.C1 && d > this.D1) {
            ArrayList arrayListH02 = H0();
            if (arrayListH02.size() > 0) {
                I0(arrayListH02, true);
                this.D1 = d + 0.4d;
            } else {
                this.C1 = false;
            }
        }
        if (!this.C1 || this.E1 == 0) {
            this.U0 += this.V0;
        }
        float f = this.R0;
        float f2 = f + ((this.U0 - f) / 5.0f);
        this.R0 = f2;
        if (f2 > this.b) {
            a0(false, this.a.getResources().getString(xz1.W1));
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        float f = this.c;
        float f2 = this.f;
        float f3 = f - (75.0f * f2);
        this.h1 = f3;
        float f4 = this.l1;
        float f5 = f3 - f4;
        this.g1 = f5;
        float f6 = this.o;
        if (f5 < f6) {
            this.m1 = (f3 - f6) / (f3 - f5);
            this.g1 = f6;
        } else {
            this.m1 = 1.0f;
        }
        float f7 = this.m1;
        this.n1 = this.i1 * f7;
        this.o1 = this.j1 * f7;
        float f8 = this.k1 * f7;
        this.p1 = f8;
        this.q1 = f7 * f4;
        float f9 = this.d - (f8 / 2.0f);
        this.e1 = f9;
        this.f1 = this.b - f9;
        float f10 = this.g1;
        this.T0 = f10;
        float fMin = Math.min(f6, f10 - (f2 * 5.0f));
        this.S0 = fMin;
        float f11 = this.T0 - fMin;
        float f12 = this.f;
        boolean z = f11 > f12 * 40.0f;
        this.Z0 = z;
        if (z) {
            this.Q0.l(15.0f * f12, fMin + Math.min((f11 / 2.0f) + (f12 * 10.0f), f12 * 40.0f));
        }
        ez2 ez2Var = this.I1;
        ez2 ez2Var2 = this.r0;
        ez2Var.x((ez2Var2.k - (this.f * 10.0f)) - ez2Var.e, ez2Var2.l);
        float f13 = 0.0f;
        for (int i = 0; i < this.b1; i++) {
            int i2 = this.c1 * i;
            float f14 = 0.0f;
            for (int i3 = 0; i3 < this.c1; i3++) {
                this.r1[i2 + i3].x(f14, f13);
                f14 += this.i1;
            }
            f13 += this.j1;
        }
    }

    public void G0(qn0 qn0Var, gw gwVar) {
        if (qn0Var.d0 || qn0Var.X != gwVar.a) {
            return;
        }
        gwVar.b.add(qn0Var);
        qn0Var.d0 = true;
        int i = qn0Var.V;
        if (i > 0) {
            G0(this.r1[((i - 1) * this.c1) + qn0Var.W], gwVar);
        }
        int i2 = qn0Var.W;
        if (i2 > 0) {
            G0(this.r1[(qn0Var.V * this.c1) + (i2 - 1)], gwVar);
        }
        int i3 = qn0Var.W;
        int i4 = this.c1;
        if (i3 < i4 - 1) {
            G0(this.r1[(qn0Var.V * i4) + i3 + 1], gwVar);
        }
        int i5 = qn0Var.V;
        if (i5 < this.b1 - 1) {
            G0(this.r1[((i5 + 1) * this.c1) + qn0Var.W], gwVar);
        }
    }

    public final ArrayList H0() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.d1; i++) {
            qn0 qn0Var = this.r1[i];
            qn0Var.f0 = false;
            qn0Var.d0 = false;
        }
        for (int i2 = 0; i2 < this.b1; i2++) {
            int i3 = this.c1 * i2;
            for (int i4 = 0; i4 < this.c1; i4++) {
                qn0 qn0Var2 = this.r1[i3 + i4];
                if (!qn0Var2.d0) {
                    gw gwVar = new gw();
                    gwVar.a = qn0Var2.X;
                    G0(qn0Var2, gwVar);
                    if (gwVar.b.size() > 2) {
                        arrayList.add(gwVar);
                        ArrayList arrayList2 = gwVar.b;
                        int size = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList2.get(i5);
                            i5++;
                            qn0 qn0Var3 = (qn0) obj;
                            qn0Var3.f0 = true;
                            qn0Var3.Y = 1;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final void I0(ArrayList arrayList, boolean z) {
        qn0[] qn0VarArr;
        if (arrayList.size() > 0) {
            if (z) {
                for (int i = 0; i < this.d1; i++) {
                    this.r1[i].Z = 0;
                }
            }
            boolean z2 = false;
            for (int i2 = 0; i2 < this.d1; i2++) {
                qn0 qn0Var = this.r1[i2];
                if (qn0Var.f0) {
                    if (z) {
                        float f = this.U0;
                        int i3 = qn0Var.Y;
                        float f2 = f - (i3 * this.Y0);
                        this.U0 = f2;
                        if (f2 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            this.U0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        }
                        this.v0.a(i3);
                        this.y0.o(this.x0 + ": " + this.v0.d());
                        if (qn0Var.c0) {
                            W(1);
                            d(qn0Var.k, this.g1 + qn0Var.l);
                            z2 = true;
                        }
                    }
                    int i4 = qn0Var.V;
                    while (true) {
                        qn0VarArr = this.r1;
                        if (i4 <= 0) {
                            break;
                        }
                        int i5 = this.c1;
                        int i6 = qn0Var.W;
                        qn0 qn0Var2 = qn0VarArr[(i4 * i5) + i6];
                        qn0 qn0Var3 = qn0VarArr[((i4 - 1) * i5) + i6];
                        qn0Var2.L(qn0Var3);
                        qn0Var2.Z = qn0Var3.Z + 1;
                        i4--;
                    }
                    qn0 qn0Var4 = qn0VarArr[qn0Var.W];
                    qn0Var4.P((int) (Math.random() * this.a1.a.d()));
                    qn0Var4.O(Math.random() < ((double) this.F1));
                    if (z) {
                        qn0Var4.Z = this.r1[this.c1 + qn0Var.W].Z + 1;
                    }
                }
            }
            for (int i7 = 0; i7 < this.d1; i7++) {
                qn0 qn0Var5 = this.r1[i7];
                int i8 = qn0Var5.Z;
                if (i8 > 0) {
                    qn0Var5.l -= i8 * this.j1;
                }
            }
            if (z) {
                float f3 = this.V0;
                if (f3 < this.W0) {
                    this.V0 = f3 + this.X0;
                }
                if (z) {
                    float f4 = this.F1;
                    if (f4 < this.G1) {
                        this.F1 = f4 + this.H1;
                    }
                }
                this.a.m.d(ap2.u);
                if (z2) {
                    this.a.m.d(ap2.p);
                }
            }
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.N0);
        if (this.b0 == null) {
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.S0, this.R0, this.T0, this.O0);
            canvas.drawRect(this.R0, this.S0, this.b, this.T0, this.P0);
            if (this.Z0) {
                this.Q0.c(canvas);
            }
            if (this.K1 > 0) {
                this.I1.f(canvas);
            }
            canvas.save();
            canvas.clipRect(this.e1, this.g1, this.f1, this.h1);
            canvas.translate(this.e1, this.g1);
            float f2 = this.m1;
            if (f2 != 1.0f) {
                canvas.scale(f2, f2);
            }
            for (int i = 0; i < this.d1; i++) {
                this.r1[i].f(canvas);
            }
            int i2 = this.y1;
            if (i2 != 0) {
                int i3 = i2 == 1 ? this.c1 : this.b1;
                for (int i4 = 0; i4 < i3; i4++) {
                    this.s1[i4].f(canvas);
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

    @Override // defpackage.g33
    public String h() {
        return "coin/coin_tiny.png";
    }

    @Override // defpackage.uo0
    public void k0() {
        if (this.K1 > 0) {
            this.I1.n(255);
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        super.l();
        this.b1 = 7;
        this.c1 = 6;
        float f = (480 / 6) * this.f;
        this.i1 = f;
        float f2 = 0.9f * f;
        this.j1 = f2;
        this.k1 = 6 * f;
        this.l1 = f2 * 7;
        this.a1 = new pn0(this.a, this.j, 8, f, true, false, true, false, new a());
        int i = this.b1 * this.c1;
        this.d1 = i;
        this.r1 = new qn0[i];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.d1; i4++) {
            this.r1[i4] = new qn0(this.a1, i2, i3);
            i3++;
            if (i3 == this.c1) {
                i2++;
                i3 = 0;
            }
        }
        int iMax = Math.max(this.b1, this.c1);
        this.s1 = new qn0[iMax];
        for (int i5 = 0; i5 < iMax; i5++) {
            this.s1[i5] = new qn0(this.a1, 0, 0);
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
        this.I1 = new ez2(n23.t("icons/refresh.png"));
    }

    @Override // defpackage.uo0
    public void l0() {
        this.I1.n(0);
    }

    @Override // defpackage.g33
    public boolean s(int i, float f, float f2) {
        if (!super.s(i, f, f2) && this.b0 == null && !this.z1 && !this.C1) {
            float f3 = this.e1;
            if (f > f3 && f < this.f1) {
                float f4 = this.g1;
                if (f2 > f4 && f2 < this.h1) {
                    float f5 = f - f3;
                    this.t1 = f5;
                    float f6 = f2 - f4;
                    this.u1 = f6;
                    this.x1 = (int) (f5 / this.n1);
                    this.w1 = (int) (f6 / this.o1);
                    this.y1 = 0;
                    this.z1 = true;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.uo0
    public void v0() {
        super.v0();
        this.y0.o(this.x0 + ": 0");
        this.U0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.R0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f = this.f;
        this.V0 = 0.25f * f;
        this.X0 = 0.005f * f;
        this.W0 = 0.5f * f;
        this.Y0 = f * 10.0f;
        this.z1 = false;
        this.C1 = false;
        this.y1 = 0;
        this.B1 = false;
        this.A1 = false;
        this.F1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.G1 = 0.15f;
        this.H1 = 0.025f;
        int iD = this.a1.a.d();
        for (int i = 0; i < this.d1; i++) {
            qn0 qn0Var = this.r1[i];
            qn0Var.P((int) (Math.random() * iD));
            qn0Var.O(false);
            qn0Var.N();
        }
        ArrayList arrayListH0 = H0();
        while (arrayListH0.size() > 0) {
            I0(arrayListH0, false);
            arrayListH0 = H0();
        }
        for (int i2 = 0; i2 < this.d1; i2++) {
            this.r1[i2].l();
        }
        this.K1 = 3;
        this.J1 = false;
        this.I1.n(255);
    }

    @Override // defpackage.g33
    public boolean x(int i, float f, float f2, float f3, float f4, float f5, float f6) {
        int i2;
        boolean zX = super.x(i, f, f2, f3, f4, f5, f6);
        int i3 = 0;
        if (!zX && this.b0 == null) {
            float f7 = f4 - this.g1;
            for (int i4 = 0; i4 < this.d1; i4++) {
                this.r1[i4].M(f3, f7);
            }
            if (this.z1) {
                int i5 = this.y1;
                if (i5 == 0) {
                    if (Math.abs((f3 - this.e1) - this.t1) > Math.abs((f4 - this.g1) - this.u1)) {
                        int i6 = this.w1 * this.c1;
                        for (int i7 = 0; i7 < this.c1; i7++) {
                            this.r1[i6 + i7].I();
                        }
                        i5 = 1;
                    } else {
                        for (int i8 = 0; i8 < this.b1; i8++) {
                            this.r1[(this.c1 * i8) + this.x1].I();
                        }
                        i5 = 2;
                    }
                }
                if (i5 == 1) {
                    float f8 = this.k1;
                    float fMax = Math.max(-f8, Math.min(((f3 - this.e1) - this.t1) / this.m1, f8));
                    this.v1 = fMax;
                    if (fMax > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        if (!this.A1) {
                            this.A1 = true;
                            this.B1 = false;
                            int i9 = this.w1;
                            int i10 = this.c1;
                            int i11 = i9 * i10;
                            qn0 qn0Var = this.r1[i11];
                            float f9 = qn0Var.m - this.i1;
                            float f10 = qn0Var.n;
                            for (int i12 = i10 - 1; i12 >= 0; i12--) {
                                qn0 qn0Var2 = this.s1[i12];
                                qn0Var2.L(this.r1[i11 + i12]);
                                qn0Var2.x(f9, f10);
                                qn0Var2.M(f3, f7);
                                qn0Var2.I();
                                f9 -= this.i1;
                            }
                        }
                        float f11 = this.v1 - this.k1;
                        int i13 = 0;
                        while (true) {
                            i2 = this.c1;
                            if (i13 >= i2) {
                                break;
                            }
                            this.s1[i13].k = f11;
                            f11 += this.i1;
                            i13++;
                        }
                        int i14 = this.w1 * i2;
                        while (i3 < this.c1) {
                            this.r1[i14 + i3].k = f11;
                            f11 += this.i1;
                            i3++;
                        }
                    } else {
                        if (!this.B1) {
                            this.B1 = true;
                            this.A1 = false;
                            int i15 = this.w1;
                            int i16 = this.c1;
                            int i17 = i15 * i16;
                            qn0 qn0Var3 = this.r1[(i16 + i17) - 1];
                            float f12 = qn0Var3.m + this.i1;
                            float f13 = qn0Var3.n;
                            for (int i18 = 0; i18 < this.c1; i18++) {
                                qn0 qn0Var4 = this.s1[i18];
                                qn0Var4.L(this.r1[i17 + i18]);
                                qn0Var4.x(f12, f13);
                                qn0Var4.M(f3, f7);
                                qn0Var4.I();
                                f12 += this.i1;
                            }
                        }
                        int i19 = this.w1 * this.c1;
                        float f14 = this.v1;
                        for (int i20 = 0; i20 < this.c1; i20++) {
                            this.r1[i19 + i20].k = f14;
                            f14 += this.i1;
                        }
                        while (i3 < this.c1) {
                            this.s1[i3].k = f14;
                            f14 += this.i1;
                            i3++;
                        }
                    }
                } else {
                    float f15 = this.l1;
                    float fMax2 = Math.max(-f15, Math.min(((f4 - this.g1) - this.u1) / this.m1, f15));
                    this.v1 = fMax2;
                    if (fMax2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        if (!this.A1) {
                            this.A1 = true;
                            this.B1 = false;
                            int i21 = this.x1;
                            qn0 qn0Var5 = this.r1[i21];
                            float f16 = qn0Var5.m;
                            float f17 = qn0Var5.n - this.j1;
                            for (int i22 = this.b1 - 1; i22 >= 0; i22--) {
                                qn0 qn0Var6 = this.s1[i22];
                                qn0Var6.L(this.r1[(this.c1 * i22) + i21]);
                                qn0Var6.x(f16, f17);
                                qn0Var6.M(f3, f7);
                                qn0Var6.I();
                                f17 -= this.j1;
                            }
                        }
                        float f18 = (-this.l1) + this.v1;
                        for (int i23 = 0; i23 < this.b1; i23++) {
                            this.s1[i23].l = f18;
                            f18 += this.j1;
                        }
                        int i24 = this.x1;
                        while (i3 < this.b1) {
                            this.r1[(this.c1 * i3) + i24].l = f18;
                            f18 += this.j1;
                            i3++;
                        }
                    } else {
                        if (!this.B1) {
                            this.B1 = true;
                            this.A1 = false;
                            int i25 = this.x1;
                            qn0 qn0Var7 = this.r1[(this.c1 * (this.b1 - 1)) + i25];
                            float f19 = qn0Var7.m;
                            float f20 = qn0Var7.n + this.j1;
                            for (int i26 = 0; i26 < this.b1; i26++) {
                                qn0 qn0Var8 = this.s1[i26];
                                qn0Var8.L(this.r1[(this.c1 * i26) + i25]);
                                qn0Var8.x(f19, f20);
                                qn0Var8.M(f3, f7);
                                qn0Var8.I();
                                f20 += this.j1;
                            }
                        }
                        int i27 = this.x1;
                        float f21 = this.v1;
                        for (int i28 = 0; i28 < this.b1; i28++) {
                            this.r1[(this.c1 * i28) + i27].l = f21;
                            f21 += this.j1;
                        }
                        while (i3 < this.b1) {
                            this.s1[i3].l = f21;
                            f21 += this.j1;
                            i3++;
                        }
                    }
                }
                this.y1 = i5;
                return true;
            }
        }
        return false;
    }
}
