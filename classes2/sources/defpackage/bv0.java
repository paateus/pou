package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.SparseBooleanArray;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class bv0 extends uo0 {
    public float A1;
    public float B1;
    public float C1;
    public int D1;
    public int E1;
    public int F1;
    public ArrayList G1;
    public SparseBooleanArray H1;
    public SparseBooleanArray I1;
    public SparseBooleanArray J1;
    public boolean K1;
    public c62 L1;
    public c62 M1;
    public Paint N0;
    public c62 N1;
    public Paint O0;
    public c62 O1;
    public Paint P0;
    public int P1;
    public dz2 Q0;
    public int Q1;
    public float R0;
    public int R1;
    public float S0;
    public av0[] S1;
    public float T0;
    public Bitmap T1;
    public float U0;
    public float U1;
    public float V0;
    public Paint V1;
    public float W0;
    public int W1;
    public boolean X0;
    public zu0[] X1;
    public ut1 Y0;
    public double Y1;
    public c62 Z0;
    public ez2 Z1;
    public boolean a1;
    public float a2;
    public boolean b1;
    public float b2;
    public boolean c1;
    public boolean d1;
    public boolean e1;
    public boolean f1;
    public double g1;
    public zu0 h1;
    public ep1 i1;
    public float j1;
    public ua3 k1;
    public wu0 l1;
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
    public float x1;
    public float y1;
    public float z1;

    public bv0(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    private void I0() {
        this.k1.m(new a());
    }

    @Override // defpackage.g33
    public void B(int i, float f, float f2) {
        if (this.b0 == null && this.a1 && f2 > this.o) {
            if (f > this.d) {
                if (!this.b1) {
                    this.b1 = true;
                    this.c1 = false;
                    this.l1.k();
                }
            } else if (!this.c1) {
                this.c1 = true;
                this.b1 = false;
                this.l1.j();
            }
            if (this.X0) {
                return;
            }
            this.X0 = true;
        }
    }

    @Override // defpackage.g33
    public boolean C(int i, float f, float f2) {
        if (super.C(i, f, f2) || this.b0 != null) {
            return true;
        }
        this.l1.l();
        this.b1 = false;
        this.c1 = false;
        return true;
    }

    @Override // defpackage.uo0, defpackage.g33
    public void D() {
        super.D();
        if (this.q0) {
            J0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0355  */
    @Override // defpackage.uo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D0(double d) {
        int i;
        float fFloatValue;
        boolean z;
        boolean z2;
        int i2;
        int i3;
        zu0 zu0Var;
        Path path;
        boolean z3 = this.C0;
        if (!z3 || this.D0) {
            F0(z3);
        }
        int i4 = 0;
        int iMax = Math.max(0, (int) (((-this.m1) - this.q1) / this.v1));
        int i5 = this.R1 + iMax;
        int i6 = iMax;
        while (i6 < i5) {
            if ((i6 < this.P1 || i6 >= this.Q1) && !this.H1.get(i6)) {
                av0[] av0VarArr = this.S1;
                av0 av0Var = av0VarArr[i4];
                int length = av0VarArr.length;
                for (int i7 = i4; i7 < length; i7++) {
                    av0 av0Var2 = av0VarArr[i7];
                    int i8 = av0Var2.K;
                    if (i8 < iMax || i8 >= i5) {
                        av0Var = av0Var2;
                        break;
                    }
                }
                av0Var.K = i6;
                float f = i6;
                float f2 = this.u1;
                float f3 = f * f2;
                float f4 = f2 + f3;
                float f5 = this.v1 * f;
                float fFloatValue2 = ((Float) this.G1.get(i6)).floatValue();
                float fFloatValue3 = ((Float) this.G1.get(i6 + 1)).floatValue();
                if (i6 == 0) {
                    i = i4;
                    fFloatValue = fFloatValue2;
                } else {
                    i = i4;
                    fFloatValue = ((Float) this.G1.get(i6 - 1)).floatValue();
                }
                float fFloatValue4 = ((Float) this.G1.get(i6 + 2)).floatValue();
                float f6 = this.j1;
                float f7 = (-fFloatValue2) * f6;
                float f8 = (-fFloatValue3) * f6;
                int i9 = i5;
                Path path2 = new Path();
                int i10 = iMax;
                path2.moveTo(this.v1 + this.f, f8);
                path2.lineTo(this.v1 + this.f, Math.max(f8, (-fFloatValue4) * f6) + this.c);
                path2.lineTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.max(f7, (-fFloatValue) * f6) + this.c);
                path2.lineTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f7);
                av0Var.O = new Paint(1);
                Bitmap bitmap = this.T1;
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                Matrix matrix = new Matrix();
                matrix.setTranslate((-f5) % this.T1.getWidth(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                bitmapShader.setLocalMatrix(matrix);
                av0Var.O.setShader(bitmapShader);
                float f9 = this.U1 - this.f;
                Path path3 = new Path();
                path3.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f7 + f9);
                km kmVarC = this.k1.c(new um());
                wa0 wa0Var = new wa0();
                wg0 wg0Var = new wg0();
                wg0Var.a = wa0Var;
                wg0Var.e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                wg0Var.c = this.x1;
                float f10 = this.u1;
                float f11 = f3 - f10;
                float f12 = f10 + f4;
                Path path4 = path2;
                int i11 = i6;
                av0 av0Var3 = av0Var;
                float f13 = fFloatValue2;
                int i12 = 1;
                float f14 = f3;
                while (i12 <= 10) {
                    float f15 = i12 / 10.0f;
                    int i13 = i12;
                    float fB = ed1.b(f15, f11, f3, f4, f12);
                    float fC = ed1.c(f15, fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4);
                    float f16 = f11;
                    wa0Var.h(new q23(f14, f13), new q23(fB, fC));
                    kmVarC.c(wg0Var);
                    float f17 = this.j1;
                    float f18 = (fB - f3) * f17;
                    float f19 = (-fC) * f17;
                    float f20 = fFloatValue;
                    if (i13 < 10) {
                        path = path4;
                        path.lineTo(f18, f19);
                    } else {
                        path = path4;
                    }
                    path3.lineTo(f18, f19 + f9);
                    path4 = path;
                    f14 = fB;
                    f13 = fC;
                    fFloatValue = f20;
                    i12 = i13 + 1;
                    f11 = f16;
                }
                Path path5 = path4;
                av0Var3.J(kmVarC, this.k1);
                path5.close();
                av0Var3.M = path5;
                av0Var3.N = path3;
                av0Var3.x(this.v1 * f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                synchronized (this.I1) {
                    i6 = i11;
                    z = this.I1.get(i6);
                    z2 = this.J1.get(i6);
                }
                if (z || z2) {
                    zu0[] zu0VarArr = this.X1;
                    zu0 zu0Var2 = zu0VarArr[i];
                    int length2 = zu0VarArr.length;
                    int i14 = i;
                    while (i14 < length2) {
                        zu0 zu0Var3 = zu0VarArr[i14];
                        int i15 = zu0Var3.O;
                        i3 = i10;
                        i2 = i9;
                        if (i15 < i3 || i15 >= i2) {
                            zu0Var = zu0Var3;
                            break;
                        } else {
                            i14++;
                            i10 = i3;
                            i9 = i2;
                        }
                    }
                    i2 = i9;
                    i3 = i10;
                    zu0Var = zu0Var2;
                    float f21 = fFloatValue2 + 1.0f;
                    zu0Var.I(z, i6, this.k1, f3, f21);
                    float f22 = this.j1;
                    zu0Var.s(f3 * f22, (-f21) * f22);
                    if (zu0Var == this.h1) {
                        this.h1 = null;
                    }
                    if (this.h1 == null) {
                        this.h1 = zu0Var;
                    }
                } else {
                    i2 = i9;
                    i3 = i10;
                }
            } else {
                i3 = iMax;
                i = i4;
                i2 = i5;
            }
            i6++;
            iMax = i3;
            i5 = i2;
            i4 = i;
        }
        int i16 = i4;
        this.P1 = iMax;
        this.Q1 = i5;
        try {
            this.k1.t((float) this.o0, 4, 1);
        } catch (Exception unused) {
        }
        this.l1.m(this.k1);
        float fE = this.l1.e();
        float fH = this.l1.h();
        this.n1 = -fE;
        this.p1 = -this.l1.d();
        if (!this.d1) {
            this.t1 = Math.max(0.7f, 1.0f / (((fH > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? fH : -fH) * 0.02f) + 1.0f));
        }
        float f23 = this.m1;
        this.m1 = f23 + ((this.n1 - f23) / 5.0f);
        float f24 = this.o1;
        this.o1 = f24 + ((this.p1 - f24) / 5.0f);
        float f25 = this.s1;
        this.s1 = f25 + ((this.t1 - f25) / 5.0f);
        float f26 = this.v1;
        if (((int) (fE / f26)) > this.D1) {
            this.D1 = (int) (fE / f26);
            this.Z0.e();
            this.v0.g((int) (this.Z0.d() * (this.u1 / 5.0f) * this.y1));
            this.y0.o(this.x0 + ": " + this.v0.d());
        }
        zu0[] zu0VarArr2 = this.X1;
        int length3 = zu0VarArr2.length;
        int i17 = i16;
        while (i17 < length3) {
            zu0 zu0Var4 = zu0VarArr2[i17];
            if (zu0Var4.N) {
                zu0Var4.N = i16;
                if (!this.d1 || zu0Var4.M) {
                    if (zu0Var4.M) {
                        this.I1.delete(zu0Var4.O);
                        W(1);
                    } else {
                        this.J1.delete(zu0Var4.O);
                        float f27 = this.U0 + this.W0;
                        this.U0 = f27;
                        float f28 = this.b;
                        if (f27 > f28) {
                            this.U0 = f28;
                        }
                    }
                    if (zu0Var4.M) {
                        float f29 = this.s1;
                        d((this.q1 * f29) + this.m1 + zu0Var4.k, (f29 * this.r1) + this.o1 + zu0Var4.l);
                    }
                    zu0Var4.k = -this.b;
                    this.k1.e(zu0Var4.P);
                    zu0Var4.P = null;
                    this.a.m.d(zu0Var4.M ? ap2.p : ap2.A);
                    this.Y0.a();
                }
                if (zu0Var4 == this.h1) {
                    this.h1 = null;
                }
            }
            i17++;
            i16 = 0;
        }
        if (!this.d1 && this.X0) {
            float f30 = this.U0 - this.V0;
            this.U0 = f30;
            float f31 = this.T0;
            float f32 = f31 + ((f30 - f31) / 5.0f);
            this.T0 = f32;
            float f33 = f32 / this.b;
            double d2 = f33;
            this.O0.setColor(Color.rgb(d2 < 0.5d ? 255 : (int) ((1.0d - ((d2 - 0.5d) * 2.0d)) * 255.0d), d2 <= 0.5d ? (int) (f33 * 510.0f) : 255, 0));
            if (this.T0 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                this.f1 = true;
                H0();
            }
        }
        if (this.d1 && this.e1 && d > this.g1 && (Math.abs(fH) < 2.0f || d - this.g1 > 5.0d)) {
            this.e1 = false;
            a0(false, this.a.getResources().getString(this.f1 ? xz1.W1 : xz1.B1));
        }
        zu0 zu0Var5 = this.h1;
        ut1 ut1Var = this.Y0;
        if (zu0Var5 == null) {
            ut1Var.z((-this.m1) + this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else {
            ut1Var.z(zu0Var5.i(), this.h1.j());
        }
        this.i1.e((-this.m1) + this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (d > this.Y1) {
            this.Y1 = d + 0.05d;
            this.a.m.c(ap2.Q, Math.min(Math.max(0.5f, (this.l1.f() / this.l1.g()) + 0.5f), 2.0f));
        }
        ez2 ez2Var = this.Z1;
        float f34 = ez2Var.k - this.a2;
        ez2Var.k = f34;
        if (f34 < this.b2) {
            ez2Var.k = this.b;
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void F() {
        super.F();
        float f = this.f;
        float f2 = 45.0f * f;
        float f3 = this.o;
        this.R0 = f3;
        this.S0 = f3 + f2;
        this.Q0.l(15.0f * f, f3 + (f2 / 2.0f) + (f * 11.0f));
    }

    public final void F0(boolean z) {
        while (true) {
            int i = this.D1;
            int i2 = this.F1;
            int i3 = i + i2;
            int i4 = this.E1;
            if (i3 <= i4) {
                return;
            }
            int i5 = i2 + i4;
            while (i4 < i5) {
                float fRandom = this.w1;
                if (i4 > 0) {
                    fRandom = (float) (fRandom + ((this.K1 ? -1 : 1) * this.A1 * Math.random()));
                }
                this.G1.add(Float.valueOf(fRandom));
                this.w1 = fRandom;
                this.K1 = !this.K1;
                float f = this.A1;
                if (f < this.C1) {
                    this.A1 = f + this.B1;
                }
                if (i4 * this.u1 > 10.0f) {
                    this.N1.b();
                    this.O1.b();
                    if (this.N1.d() <= 0) {
                        this.N1.g(this.L1.d());
                        this.I1.put(i4, true);
                    } else if (this.O1.d() <= 0) {
                        this.O1.g(this.M1.d());
                        this.J1.put(i4, true);
                    }
                }
                i4++;
            }
            this.E1 = i5;
        }
    }

    public final void G0() {
        if (!this.d1 || this.f1) {
            this.l1.b();
        }
        if (this.d1) {
            return;
        }
        H0();
    }

    public final void H0() {
        this.g1 = this.m0 + 2.0d;
        this.e1 = true;
        this.d1 = true;
        this.a1 = false;
        this.l1.l();
        this.t1 = 1.0f;
        J0();
    }

    @Override // defpackage.uo0, defpackage.g33
    public void I(j60 j60Var) {
        super.I(j60Var);
        if (this.q0) {
            J0();
        }
    }

    public final void J0() {
        this.a.m.j(ap2.Q);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void K(double d) {
        super.K(d);
        this.Y0.o0(d);
        this.i1.s(d);
        if (this.C0) {
            ArrayList arrayList = this.J0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((mf1) obj).f.o0(d);
            }
        }
    }

    @Override // defpackage.uo0, defpackage.g33
    public void b(Canvas canvas, float f) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.N0);
        if (this.b0 == null) {
            this.Z1.f(canvas);
            canvas.save();
            float f2 = this.s1;
            canvas.scale(f2, f2);
            canvas.translate(this.q1 + this.m1, this.r1 + this.o1);
            this.l1.c(canvas);
            for (av0 av0Var : this.S1) {
                av0Var.f(canvas);
            }
            for (zu0 zu0Var : this.X1) {
                if (zu0Var.P != null) {
                    zu0Var.f(canvas);
                }
            }
            canvas.restore();
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.R0, this.T0, this.S0, this.O0);
            canvas.drawRect(this.T0, this.R0, this.b, this.S0, this.P0);
            this.Q0.c(canvas);
        }
        super.b(canvas, f);
    }

    @Override // defpackage.uo0, defpackage.g33
    public void j() {
        super.j();
        if (!this.q0 || this.d1) {
            return;
        }
        this.a.m.i(ap2.Q);
        this.Y1 = 0.0d;
    }

    @Override // defpackage.uo0, defpackage.g33
    public void l() {
        super.l();
        Paint paint = new Paint();
        this.N0 = paint;
        paint.setColor(-12265473);
        this.r1 = this.f * 200.0f;
        zp2 zp2VarK = this.j.K();
        zp2VarK.v = 100.0d;
        zp2VarK.t = false;
        zp2VarK.q = false;
        zp2VarK.z = false;
        zp2VarK.y = false;
        zp2VarK.w = true;
        this.Y0 = new ut1(this.a, zp2VarK);
        ep1 ep1Var = new ep1();
        this.i1 = ep1Var;
        ep1Var.l(this.j.m0.d);
        this.j1 = this.f * 60.0f;
        this.G1 = new ArrayList();
        this.H1 = new SparseBooleanArray();
        this.I1 = new SparseBooleanArray();
        this.J1 = new SparseBooleanArray();
        this.L1 = new c62();
        this.M1 = new c62();
        this.O1 = new c62();
        this.N1 = new c62();
        Bitmap bitmapT = n23.t("coin/coin_sm.png");
        Bitmap bitmapT2 = n23.t("games/fall/clock.png");
        this.W1 = 8;
        this.X1 = new zu0[8];
        for (int i = 0; i < this.W1; i++) {
            this.X1[i] = new zu0(bitmapT, bitmapT2);
        }
        Paint paint2 = new Paint();
        this.O0 = paint2;
        paint2.setColor(-16711936);
        Paint paint3 = new Paint();
        this.P0 = paint3;
        paint3.setColor(-12303292);
        this.Q0 = new dz2(App.X1(xz1.d6), 30.0f, -1, 6.0f, -16777216, this.a.z);
        float f = this.g;
        this.V0 = 0.15f * f;
        this.W0 = f * 30.0f;
        this.Z0 = new c62();
        ez2 ez2Var = new ez2(n23.t("games/fall/cloud.png"));
        this.Z1 = ez2Var;
        this.a2 = this.g * 0.5f;
        this.b2 = -ez2Var.e;
    }

    @Override // defpackage.uo0
    public void v0() {
        int i;
        super.v0();
        oo0 oo0Var = (oo0) ((j2) this.k0.w().d).a;
        this.z1 = oo0Var.p();
        this.C1 = oo0Var.q();
        this.B1 = oo0Var.o();
        float fX = oo0Var.x();
        this.u1 = fX;
        this.v1 = fX * this.j1;
        this.L1.g(oo0Var.t());
        this.M1.g(oo0Var.s());
        this.x1 = oo0Var.n();
        this.y1 = oo0Var.w();
        int i2 = (int) ((((this.f * 1400.0f) / this.j1) / this.u1) + 4.0f);
        this.R1 = i2;
        this.S1 = new av0[i2];
        int i3 = 0;
        while (true) {
            i = this.R1;
            if (i3 >= i) {
                break;
            }
            this.S1[i3] = new av0(null);
            i3++;
        }
        this.F1 = i * 5;
        this.D1 = 0;
        this.E1 = 0;
        this.G1.clear();
        this.H1.clear();
        this.I1.clear();
        this.J1.clear();
        this.N1.g(this.L1.d());
        this.O1.g(this.M1.d());
        this.T1 = oo0Var.v();
        this.U1 = this.f * 4.0f;
        Paint paint = new Paint(1);
        this.V1 = paint;
        paint.setColor(-14042368);
        this.V1.setStyle(Paint.Style.STROKE);
        this.V1.setStrokeWidth(this.U1 * 2.0f);
        this.y0.o(this.x0 + ": 0");
        this.X0 = false;
        float f = this.b;
        this.U0 = f;
        this.T0 = f;
        this.O0.setColor(-16711936);
        this.Z0.g(0);
        this.a1 = !this.C0;
        this.b1 = false;
        this.c1 = false;
        this.f1 = false;
        this.d1 = false;
        this.w1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.A1 = this.z1;
        for (av0 av0Var : this.S1) {
            av0Var.x(-this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            av0Var.I(this.k1);
        }
        for (zu0 zu0Var : this.X1) {
            zu0Var.x(-this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            zu0Var.J();
        }
        ua3 ua3Var = new ua3(new q23(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -5.0f));
        this.k1 = ua3Var;
        ua3Var.l(true);
        this.k1.q(true);
        this.k1.p(false);
        this.k1.n(true);
        km kmVarC = this.k1.c(new um());
        wa0 wa0Var = new wa0();
        wa0Var.h(new q23(5.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), new q23(5.0f, 20.0f));
        wg0 wg0Var = new wg0();
        wg0Var.a = wa0Var;
        wg0Var.e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        wg0Var.c = 0.6f;
        kmVarC.c(wg0Var);
        I0();
        wu0 wu0Var = new wu0(this.a, this.j, this.k1, this.j1, 0.5f, 10.0f, 1.0f, this.Y0, this.i1);
        this.l1 = wu0Var;
        this.P1 = -1;
        this.Q1 = -1;
        this.K1 = false;
        float f2 = -wu0Var.e();
        this.n1 = f2;
        this.m1 = f2;
        float f3 = -this.l1.d();
        this.p1 = f3;
        this.o1 = f3;
        this.q1 = this.b * 0.2f;
        this.r1 = this.c * 0.7f;
        this.t1 = 1.0f;
        this.s1 = 1.0f;
        this.h1 = null;
        this.Y0.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.Y1 = 0.0d;
        this.Z1.s(this.d, this.e * 0.7f);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements q00 {
        public a() {
        }

        public void d(l00 l00Var) {
            Object obj = l00Var.f.c.y;
            if (obj != null) {
                if (obj instanceof zu0) {
                    ((zu0) obj).N = true;
                } else if ((obj instanceof ut1) && !(l00Var.g.c.y instanceof zu0)) {
                    bv0.this.G0();
                }
            }
            Object obj2 = l00Var.g.c.y;
            if (obj2 != null) {
                if (obj2 instanceof zu0) {
                    ((zu0) obj2).N = true;
                } else {
                    if (!(obj2 instanceof ut1) || (l00Var.f.c.y instanceof zu0)) {
                        return;
                    }
                    bv0.this.G0();
                }
            }
        }

        public void b(l00 l00Var) {
        }

        public void a(l00 l00Var, p00 p00Var) {
        }

        public void c(l00 l00Var, qb1 qb1Var) {
        }
    }
}
