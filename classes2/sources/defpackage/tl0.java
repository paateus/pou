package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Calendar;
import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class tl0 extends g33 {
    public float A0;
    public float A1;
    public float A2;
    public dz2 B0;
    public float B1;
    public float B2;
    public ez2 C0;
    public float C1;
    public float C2;
    public ez2 D0;
    public float D1;
    public float D2;
    public ez2 E0;
    public double E1;
    public float E2;
    public ez2 F0;
    public double F1;
    public boolean F2;
    public ez2 G0;
    public double G1;
    public ez2 G2;
    public ut1 H0;
    public double H1;
    public float H2;
    public ut1 I0;
    public boolean I1;
    public float I2;
    public float J0;
    public boolean J1;
    public float J2;
    public double K0;
    public boolean K1;
    public float K2;
    public ep1 L0;
    public boolean L1;
    public dz2 L2;
    public ep1 M0;
    public do0 M1;
    public fq M2;
    public p62 N0;
    public ez2 N1;
    public lm2 N2;
    public Paint O0;
    public float O1;
    public ez2 O2;
    public Paint P0;
    public float P1;
    public float Q0;
    public float Q1;
    public Bitmap R0;
    public float R1;
    public ez2 S0;
    public float S1;
    public double T0;
    public float T1;
    public RectF U0;
    public float U1;
    public Paint V0;
    public dz2 V1;
    public ez2 W0;
    public Paint W1;
    public dz2 X0;
    public float X1;
    public ez2 Y0;
    public float Y1;
    public bw0 Z0;
    public float Z1;
    public ez2 a1;
    public float a2;
    public ez2 b1;
    public ut1 b2;
    public int c1;
    public ez2 c2;
    public ArrayList d1;
    public float d2;
    public boolean e1;
    public float e2;
    public ez2 f1;
    public float f2;
    public float g1;
    public float g2;
    public float h1;
    public float h2;
    public int i1;
    public float i2;
    public ez2[] j1;
    public float j2;
    public y13 k0;
    public int k1;
    public double k2;
    public zp2 l0;
    public float l1;
    public int l2;
    public int m0;
    public float m1;
    public do0 m2;
    public int n0;
    public float n1;
    public ez2 n2;
    public int o0;
    public boolean o1;
    public ez2 o2;
    public int p0;
    public dz2 p1;
    public ez2 p2;
    public boolean q0;
    public boolean q1;
    public ez2 q2;
    public boolean r0;
    public boolean r1;
    public float r2;
    public float s0;
    public boolean s1;
    public float s2;
    public boolean t0;
    public boolean t1;
    public float t2;
    public int u0;
    public boolean u1;
    public float u2;
    public int v0;
    public boolean v1;
    public float v2;
    public int w0;
    public boolean w1;
    public float w2;
    public int x0;
    public boolean x1;
    public float x2;
    public boolean y0;
    public boolean y1;
    public float y2;
    public boolean z0;
    public float z1;
    public float z2;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            tl0.this.M2.h(tl0.this.j.l0.d);
            tl0.this.M0.l(tl0.this.j.m0.d);
            tl0.this.L0.l(tl0.this.l0.m0.d);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements m32 {
        public b() {
        }

        public void q0() {
            ez2 ez2Var = tl0.this.W0;
            StringBuilder sb = new StringBuilder("star/star");
            sb.append(tl0.this.k0.g ? "L" : "");
            sb.append(tl0.this.k0.h ? "R" : "");
            sb.append(".png");
            ez2Var.q(n23.t(sb.toString()));
            tl0.this.X0.o("x" + tl0.this.k0.d);
            if (tl0.this.k0.g) {
                tl0.this.H0.N(SystemClock.elapsedRealtime() / 1000.0d);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements qq0 {
        public final /* synthetic */ g33 a;
        public final /* synthetic */ tl0 b;

        public c(tl0 tl0Var, g33 g33Var) {
            this.a = g33Var;
            this.b = tl0Var;
        }

        public void a(ArrayList arrayList, int i) {
            tl0 tl0Var = this.b;
            tl0Var.I(new rq0(tl0Var.a, tl0Var.j, this.a, (j60) null, this.b.k0, arrayList, i, (a23) null));
        }
    }

    public tl0(App app, zp2 zp2Var, int i, int i2) {
        super(app, zp2Var);
        this.k0 = zp2Var.b;
        this.l0 = app.j;
        this.m0 = i;
        this.u0 = i2;
    }

    @Override // defpackage.g33
    public boolean A(int i, float f, float f2) {
        if (!super.A(i, f, f2) && this.b0 == null) {
            if (this.D0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                A0();
            } else if (this.E0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                C0();
            } else if (this.t0 && this.F0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                B0();
            } else if (this.t0 && this.G0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                D0();
            } else if (this.W0.k(f, f2, false)) {
                this.a.m.d(this.k0.g ? ap2.B : ap2.A);
                this.a.h.a0(this.k0, !r5.g, new b());
            } else if (this.Y0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                this.a.h.P(this.k0, 0, new c(this, this));
            } else if (this.C0.k(f, f2, false)) {
                this.a.m.d(ap2.x);
                int i2 = this.n0;
                if (i2 == 5) {
                    o0();
                    this.H0.R();
                    this.I0.R();
                } else if (i2 != 4 || !this.s1) {
                    ut1 ut1Var = this.H0;
                    ut1 ut1Var2 = this.I0;
                    ut1Var.z(ut1Var2.d, ut1Var2.e - ut1Var2.p(ut1Var2.q()));
                    ut1 ut1Var3 = this.I0;
                    ut1 ut1Var4 = this.H0;
                    ut1Var3.z(ut1Var4.d, ut1Var4.e - ut1Var4.p(ut1Var4.q()));
                    this.H0.R();
                    this.I0.R();
                }
                if (this.n0 == 2) {
                    l0();
                    this.M0.f();
                    this.L0.f();
                }
                I(new r80(this.a, this.j, this));
                E();
                this.Y.l(this.f * 15.0f, this.B0.c);
                dz2 dz2Var = this.Z;
                float f3 = dz2Var.c;
                float f4 = this.b;
                dz2 dz2Var2 = this.Y;
                dz2Var.l(f4 - dz2Var2.b, dz2Var2.c);
                this.Z.h(Paint.Align.RIGHT);
                dz2 dz2Var3 = this.B0;
                float f5 = dz2Var3.b;
                dz2Var3.l(this.d, f3);
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) this.b, (int) this.c, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    b(canvas, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    this.Y.c(canvas);
                    this.B0.c(canvas);
                    I(new ik1(this.a, this.j, this, bitmapCreateBitmap));
                } catch (OutOfMemoryError unused) {
                    this.a.e4("Oups, not enough memory! Try again");
                }
                this.Z.l(this.d, this.B0.c);
                this.Z.h(Paint.Align.CENTER);
                this.B0.l(f5, this.Y.c);
            } else if (this.n0 == 1 && this.a1.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                AppView.m(1, this.j);
            }
        }
        return true;
    }

    public void A0() {
        int i = this.n0;
        this.o0 = i;
        if (i == 1) {
            E0(2, 0);
        } else if (i == 2) {
            E0(3, 0);
        } else if (i == 3) {
            E0(4, this.a.w);
        } else if (i == 4) {
            E0(5, this.a.x);
        } else if (i == 5) {
            E0(1, 0);
        }
        this.p0 = this.n0;
        float f = this.b;
        this.s0 = f;
        this.r0 = true;
        this.q0 = true;
        if (this.y0) {
            this.y0 = false;
            if (this.z0) {
                f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            this.A0 = f;
        }
    }

    @Override // defpackage.g33
    public void B(int i, float f, float f2) {
        ez2 ez2Var;
        if (this.n0 != 4 || !this.o1 || !this.s1) {
            this.H0.z(f, f2);
            this.I0.z(f, f2);
            if (this.n0 == 2) {
                this.M0.e(f, f2);
                this.L0.e(f, f2);
            }
        }
        if (this.b0 != null || (ez2Var = this.O2) == null || ez2Var != this.f1 || f2 >= this.n1 || f <= this.l1 || f >= this.m1 || !this.l0.C) {
            return;
        }
        i0();
        boolean z = this.e1;
        this.e1 = !z;
        if (z) {
            return;
        }
        ArrayList arrayList = this.d1;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((bp0) obj).J();
        }
        if (((bp0) this.d1.get(0)).T) {
            return;
        }
        this.l0.D(this, true);
        d(((bp0) this.d1.get(2)).i(), ((bp0) this.d1.get(2)).j());
        this.H0.a();
        this.I0.a();
        this.a.m.d(ap2.A);
    }

    public final void B0() {
        int i = this.v0;
        this.w0 = i;
        int i2 = this.n0;
        if (i2 == 4) {
            F0(i == 1 ? 2 : 1);
            r0(true);
        } else if (i2 == 5) {
            F0(i != 3 ? 3 : 4);
            q0();
        }
        this.x0 = this.v0;
        float f = this.b;
        this.A0 = f;
        this.z0 = true;
        this.y0 = true;
        if (this.q0) {
            this.q0 = false;
            if (this.r0) {
                f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            this.s0 = f;
        }
    }

    @Override // defpackage.g33
    public boolean C(int i, float f, float f2) {
        ez2 ez2Var;
        if (!super.C(i, f, f2) && (ez2Var = this.O2) != null) {
            ez2 ez2Var2 = this.f1;
            if (ez2Var == ez2Var2) {
                ez2Var2.m = this.g1;
                ez2Var2.n = this.h1;
            }
            this.O2 = null;
        }
        int i2 = this.n0;
        if (i2 == 5) {
            if (this.v0 == 3) {
                o0();
            } else {
                n0();
            }
        } else if (i2 != 4 || !this.o1) {
            n0();
        } else if (!this.s1 && this.v0 != 2) {
            o0();
        }
        if (this.n0 != 2) {
            return true;
        }
        l0();
        return true;
    }

    public void C0() {
        int i = this.n0;
        this.p0 = i;
        if (i == 1) {
            E0(5, this.a.x);
        } else if (i == 2) {
            E0(1, 0);
        } else if (i == 3) {
            E0(2, 0);
        } else if (i == 4) {
            E0(3, 0);
        } else if (i == 5) {
            E0(4, this.a.w);
        }
        this.o0 = this.n0;
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.s0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.r0 = false;
        this.q0 = true;
        if (this.y0) {
            this.y0 = false;
            if (!this.z0) {
                f = this.b;
            }
            this.A0 = f;
        }
    }

    public final void D0() {
        int i = this.v0;
        this.x0 = i;
        int i2 = this.n0;
        if (i2 == 4) {
            F0(i == 1 ? 2 : 1);
            r0(true);
        } else if (i2 == 5) {
            F0(i != 3 ? 3 : 4);
            q0();
        }
        this.w0 = this.v0;
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.A0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.z0 = false;
        this.y0 = true;
        if (this.q0) {
            this.q0 = false;
            if (!this.r0) {
                f = this.b;
            }
            this.s0 = f;
        }
    }

    public void E0(int i, int i2) {
        if (i == this.n0 && i2 == this.v0) {
            return;
        }
        this.n0 = i;
        o0();
        F0(i2);
        if (i == 1) {
            t0();
            this.t0 = false;
        } else {
            if (i == 2) {
                l0();
            } else if (i != 3) {
                if (i == 4) {
                    r0(true);
                    this.t0 = true;
                } else if (i == 5) {
                    q0();
                    this.t0 = true;
                }
            }
            t0();
            this.t0 = false;
        }
        this.B0.o(zn1.j0(i));
    }

    @Override // defpackage.g33
    public void F() {
        super.F();
        this.Q0 = this.e + (this.N0.s() * this.f);
        this.S0.s(this.d, this.e);
        this.Z0.c(this.d, this.c * 0.75f);
        RectF rectF = this.U0;
        rectF.right = this.b;
        float f = this.Z0.q;
        float f2 = this.f;
        float f3 = f - (45.0f * f2);
        rectF.top = f3;
        rectF.bottom = f3 + (100.0f * f2);
        this.b1.x(f2 * 98.0f, this.c * 0.73f);
        float fJ = this.b1.j();
        ArrayList arrayList = this.d1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bp0) obj).M(this.b1.k, fJ);
        }
        float f4 = this.f;
        float f5 = 85.0f * f4;
        float f6 = f4 * 15.0f;
        this.C0.x(f6, f5);
        ez2 ez2Var = this.E0;
        ez2 ez2Var2 = this.C0;
        ez2Var.x(ez2Var2.k + ez2Var2.e + f6, f5);
        ez2 ez2Var3 = this.D0;
        ez2Var3.x((this.b - this.C0.k) - ez2Var3.e, f5);
        dz2 dz2Var = this.B0;
        ez2 ez2Var4 = this.E0;
        float f7 = ez2Var4.k;
        float f8 = ez2Var4.e;
        dz2Var.l(f7 + f8 + ((this.D0.k - (f7 + f8)) / 2.0f), this.f * 124.0f);
        this.G0.x(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.e);
        ez2 ez2Var5 = this.F0;
        ez2Var5.x(this.b - ez2Var5.e, this.G0.l);
        float f9 = this.c;
        float f10 = this.f;
        float f11 = f9 - (65.0f * f10);
        this.W0.s(f10 * 64.0f, f11);
        this.X0.l(this.W0.i(), this.c - (this.f * 12.0f));
        ez2 ez2Var6 = this.Y0;
        float f12 = this.b;
        float f13 = this.f;
        ez2Var6.s((f12 - (15.0f * f13)) - (ez2Var6.e / 2.0f), (f13 * 10.0f) + f11);
        ez2 ez2Var7 = this.a1;
        ez2Var7.x(this.d - ez2Var7.g, (f11 - ez2Var7.h) + (this.f * 5.0f));
        float f14 = this.d;
        ez2 ez2Var8 = this.f1;
        float f15 = f14 - ez2Var8.g;
        float f16 = this.f;
        float f17 = f15 + (f16 * 10.0f);
        this.g1 = f17;
        float f18 = (f11 - ez2Var8.h) + (f16 * 10.0f);
        this.h1 = f18;
        ez2Var8.x(f17, f18);
        ez2 ez2Var9 = this.b1;
        float f19 = ez2Var9.k;
        this.l1 = f19;
        this.m1 = f19 + ez2Var9.e;
        this.n1 = this.c * 0.6f;
        for (int i2 = 0; i2 < this.i1; i2++) {
            this.j1[i2].l = this.c;
        }
        this.p1.l(this.d, this.c - (this.f * 10.0f));
        float f20 = this.c;
        this.z1 = f20 - (this.f * 80.0f);
        ez2 ez2Var10 = this.N1;
        ez2Var10.x(this.d - ez2Var10.g, (f20 * 0.7f) - ez2Var10.f);
        ez2 ez2Var11 = this.N1;
        float f21 = ez2Var11.l + ez2Var11.f;
        this.U1 = f21;
        this.Y1 = (f21 + (this.f * 10.0f)) - this.H0.o(this.X1);
        this.Z1 = (this.U1 + (this.f * 10.0f)) - this.I0.o(this.X1);
        float f22 = this.f;
        float f23 = 16.0f * f22;
        ez2 ez2Var12 = this.N1;
        float f24 = ez2Var12.k;
        this.O1 = f24 + f23;
        this.Q1 = (f24 + ez2Var12.e) - f23;
        float f25 = ez2Var12.l;
        this.P1 = f23 + f25;
        this.V1.l(this.d, f25 - (f22 * 10.0f));
        float f26 = this.z1;
        this.d2 = f26;
        this.c2.s(this.d, f26);
        this.n2.s(this.d, this.c * 0.7f);
        ez2 ez2Var13 = this.n2;
        float f27 = ez2Var13.l;
        float f28 = ez2Var13.f + f27;
        this.v2 = f28;
        this.w2 = f28 - this.r2;
        float f29 = ez2Var13.k;
        float f30 = (this.t2 * 2.0f) + f29;
        this.x2 = f30;
        this.y2 = this.b - f30;
        ez2 ez2Var14 = this.o2;
        ez2Var14.k = f29;
        ez2Var14.l = f27;
        float f31 = this.z1;
        this.I2 = f31;
        this.G2.s(this.d, f31);
        this.L2.l(this.d, this.c - (this.f * 30.0f));
        this.M2.i(this.d, this.c * 0.76f);
        this.N2.x(this.d, this.M2.h);
        this.M0.n(this.b * 0.6f, this.c * 0.76f);
        this.L0.n(this.b * 0.4f, this.M0.f);
        int i3 = this.n0;
        if (i3 == 4) {
            r0(true);
        } else if (i3 == 5) {
            q0();
        } else {
            t0();
        }
    }

    public final void F0(int i) {
        int i2 = this.n0;
        if (i2 == 4) {
            if (i == 0) {
                i = 1;
            }
            if (i == 1) {
                this.C1 = this.f * 50.0f;
            } else {
                if (i != 2) {
                    i = 2;
                }
                this.C1 = this.f * 80.0f;
            }
            this.a.w = i;
        } else if (i2 == 5) {
            if (i == 0) {
                i = 3;
            }
            if (i != 3 && i != 4) {
                i = 4;
            }
            this.a.x = i;
        }
        this.v0 = i;
    }

    @Override // defpackage.g33
    public void K(double d) {
        super.K(d);
        if (d > this.T0) {
            this.T0 = 60.0d + d;
            p0();
        }
        if (this.q0) {
            boolean z = this.r0;
            float f = this.s0;
            if (z) {
                float f2 = f - (f / 5.0f);
                this.s0 = f2;
                if (((int) f2) == 0) {
                    this.q0 = false;
                }
            } else {
                float f3 = this.b;
                this.s0 = f + ((f3 - f) / 5.0f);
                if (((int) (r7 + 1.0f)) == f3) {
                    this.q0 = false;
                }
            }
        } else if (this.y0) {
            boolean z2 = this.z0;
            float f4 = this.A0;
            if (z2) {
                float f5 = f4 - (f4 / 5.0f);
                this.A0 = f5;
                if (((int) f5) == 0) {
                    this.y0 = false;
                }
            } else {
                float f6 = this.b;
                this.A0 = f4 + ((f6 - f4) / 5.0f);
                if (((int) (r7 + 1.0f)) == f6) {
                    this.y0 = false;
                }
            }
        }
        this.H0.o0(d);
        this.H0.q0();
        this.H0.p0();
        this.I0.o0(d);
        this.I0.q0();
        this.I0.p0();
        int i = this.n0;
        if (i == 1) {
            this.H0.t0();
            this.H0.v0();
            this.I0.t0();
            this.I0.v0();
            return;
        }
        if (i == 2) {
            this.H0.t0();
            this.H0.v0();
            this.I0.t0();
            this.I0.v0();
            this.M0.s(d);
            this.L0.s(d);
            return;
        }
        if (i == 3) {
            this.H0.t0();
            this.H0.v0();
            this.I0.t0();
            this.I0.v0();
            ArrayList arrayList = this.d1;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((bp0) obj).O(d);
            }
            this.f1.p(Boolean.valueOf(this.l0.C));
            this.f1.B(d);
            this.f1.C();
            for (int i3 = 0; i3 < this.i1; i3++) {
                ez2 ez2Var = this.j1[i3];
                if (ez2Var.l < this.c) {
                    ez2Var.C();
                }
            }
            return;
        }
        if (i != 4) {
            if (i != 5) {
                return;
            }
            this.H0.t0();
            this.H0.v0();
            this.I0.t0();
            this.I0.v0();
            return;
        }
        int i4 = this.v0;
        boolean z3 = this.q1;
        if (i4 == 1) {
            if (z3 || this.y1) {
                this.H0.t0();
                this.H0.v0();
                this.I0.t0();
                this.I0.v0();
                this.c2.C();
                this.c2.D();
                this.c2.E();
                if (this.o1) {
                    float f7 = this.T1;
                    if (f7 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        float f8 = this.R1 + f7;
                        this.R1 = f8;
                        float f9 = this.S1 + f7;
                        this.S1 = f9;
                        if (f8 <= this.O1) {
                            this.T1 = Math.abs(f7);
                        } else if (f9 >= this.Q1) {
                            this.T1 = -Math.abs(f7);
                        }
                    }
                }
                if (!this.y1 || d <= this.E1) {
                    return;
                }
                this.q1 = true;
                this.y1 = false;
                return;
            }
            if (this.s1) {
                this.l0.x();
                this.H0.t0();
                ut1 ut1Var = this.H0;
                if (ut1Var.i == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    ut1Var.v0();
                } else {
                    ut1Var.u0();
                }
                this.I0.t0();
                ut1 ut1Var2 = this.I0;
                if (ut1Var2.i == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    ut1Var2.v0();
                } else {
                    ut1Var2.u0();
                }
                ez2 ez2Var2 = this.c2;
                if (ez2Var2.p != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || ez2Var2.q != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    ez2Var2.C();
                }
                float fI = this.c2.i();
                float fJ = this.c2.j();
                ez2 ez2Var3 = this.c2;
                if (ez2Var3.B != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    ez2Var3.D();
                }
                ut1 ut1Var3 = this.H0;
                if (ut1Var3.e < this.Y1) {
                    ut1Var3.i += this.a2;
                } else if (ut1Var3.i != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    ut1Var3.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
                ut1 ut1Var4 = this.I0;
                if (ut1Var4.e < this.Z1) {
                    ut1Var4.i += this.a2;
                } else if (ut1Var4.i != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    ut1Var4.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
                if (this.t1) {
                    this.c2.E();
                    ez2 ez2Var4 = this.c2;
                    ez2Var4.q += this.i2;
                    ez2Var4.a(0.99f);
                    ez2 ez2Var5 = this.c2;
                    if (ez2Var5.l > this.h2) {
                        float f10 = ez2Var5.q;
                        if (f10 > this.i2) {
                            ez2Var5.q = -Math.abs(f10);
                            m0(d);
                        }
                    }
                    if (this.u1) {
                        float f11 = this.g2;
                        if (fI + f11 > this.Q1) {
                            ez2 ez2Var6 = this.c2;
                            ez2Var6.p = -Math.abs(ez2Var6.p);
                            m0(d);
                        } else if (fI - f11 < this.O1) {
                            ez2 ez2Var7 = this.c2;
                            ez2Var7.p = Math.abs(ez2Var7.p);
                            m0(d);
                        }
                        if (fJ - this.g2 < this.P1) {
                            ez2 ez2Var8 = this.c2;
                            ez2Var8.q = Math.abs(ez2Var8.q);
                            m0(d);
                        }
                    }
                    if (d > this.H1) {
                        r0(false);
                        this.E1 = d + 0.3d;
                        this.t0 = true;
                        return;
                    }
                    return;
                }
                ut1Var3.z(fI, fJ);
                this.I0.z(fI, fJ);
                float f12 = this.e2;
                if (fJ > f12) {
                    float f13 = (((fJ - f12) * 0.5f) / (this.d2 - f12)) + 0.5f;
                    this.c2.z(f13, f13);
                }
                if (d > this.G1) {
                    this.G1 = d + 999.0d;
                    c0(true, fI, fJ);
                }
                float f14 = this.T1;
                if (f14 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    float f15 = this.R1 + f14;
                    this.R1 = f15;
                    float f16 = this.S1 + f14;
                    this.S1 = f16;
                    if (f15 <= this.O1) {
                        this.T1 = Math.abs(f14);
                    } else if (f16 >= this.Q1) {
                        this.T1 = -Math.abs(f14);
                    }
                }
                if (fJ < this.e2 || d > this.H1) {
                    ez2 ez2Var9 = this.c2;
                    ez2Var9.x = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    ez2Var9.w = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    ez2 ez2Var10 = this.N1;
                    float f17 = ez2Var10.k;
                    if (fI > ez2Var10.e + f17) {
                        this.x1 = true;
                    } else if (fI > this.Q1) {
                        this.w1 = true;
                    } else if (fI > this.O1) {
                        if (fJ > this.U1) {
                            this.x1 = true;
                        } else if (fJ > this.P1) {
                            if (fI < this.R1 || fI > this.S1) {
                                this.w1 = true;
                                ut1 ut1Var5 = this.b2;
                                if (ez2Var9.d(ut1Var5.d, ut1Var5.e) > this.b2.o(this.X1)) {
                                    c0(false, fI, fJ);
                                    ez2 ez2Var11 = this.c2;
                                    ez2Var11.p = (this.b2.d > fI ? -1 : 1) * 2.0f * Math.abs(ez2Var11.p);
                                }
                            } else {
                                this.u1 = true;
                                this.M1.k.e();
                                this.M1.n.e();
                                this.l0.D.l.e();
                                d(fI, fJ);
                                P();
                                int iD = this.M1.k.d();
                                if (iD > this.M1.l.d()) {
                                    this.M1.l.g(iD);
                                    this.M1.m.g(285);
                                    this.l0.v0.c(630, this);
                                    this.l0.c = true;
                                }
                                this.p1.o(App.X1(xz1.q2) + ": " + iD);
                                this.H0.a();
                                this.I0.a();
                                this.a.m.d(ap2.p);
                                this.a.h.h.a(this.M1, iD);
                            }
                        } else if (fJ > ez2Var10.l) {
                            this.w1 = true;
                        } else {
                            this.x1 = true;
                        }
                    } else if (fI > f17) {
                        this.w1 = true;
                    } else {
                        this.x1 = true;
                    }
                    boolean z4 = this.u1;
                    if (z4) {
                        ez2 ez2Var12 = this.c2;
                        ez2Var12.u = 0.5f;
                        ez2Var12.s = 0.5f;
                        float f18 = this.U1;
                        float f19 = this.g;
                        this.h2 = f18 - (25.0f * f19);
                        ez2Var12.q *= this.f / f19;
                    } else if (this.w1) {
                        ez2 ez2Var13 = this.c2;
                        ez2Var13.u = 0.6f;
                        ez2Var13.s = 0.6f;
                        this.h2 = this.U1 + (this.g * 50.0f);
                        ez2Var13.q = -ez2Var13.q;
                    } else if (this.x1) {
                        ez2 ez2Var14 = this.c2;
                        ez2Var14.u = 0.4f;
                        ez2Var14.s = 0.4f;
                        ez2 ez2Var15 = this.N1;
                        this.h2 = ez2Var15.l + ez2Var15.h;
                    }
                    this.h2 -= this.c2.f * this.f2;
                    if (!z4) {
                        this.M1.k.g(0);
                    }
                    this.t1 = true;
                    this.H1 = d + 1.0d;
                    return;
                }
                return;
            }
            return;
        }
        if (z3 || this.y1) {
            this.H0.t0();
            this.H0.v0();
            this.I0.t0();
            this.I0.v0();
            this.G2.C();
            this.G2.D();
            this.G2.E();
            if (this.o1) {
                float f20 = this.A2;
                if (f20 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    ez2 ez2Var16 = this.p2;
                    float f21 = ez2Var16.k + f20;
                    ez2Var16.k = f21;
                    this.q2.k = f21;
                    float f22 = ez2Var16.k;
                    if (f22 <= this.x2) {
                        this.A2 = Math.abs(f20);
                    } else if (f22 + this.z2 >= this.y2) {
                        this.A2 = -Math.abs(f20);
                    }
                }
                this.H0.z(this.p2.i(), this.p2.j());
                this.I0.z(this.p2.i(), this.p2.j());
            }
            if (!this.y1 || d <= this.E1) {
                return;
            }
            this.q1 = true;
            this.y1 = false;
            return;
        }
        if (this.s1) {
            this.l0.x();
            this.H0.t0();
            ut1 ut1Var6 = this.H0;
            if (ut1Var6.i == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ut1Var6.v0();
            } else {
                ut1Var6.u0();
            }
            this.I0.t0();
            ut1 ut1Var7 = this.I0;
            if (ut1Var7.i == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ut1Var7.v0();
            } else {
                ut1Var7.u0();
            }
            ez2 ez2Var17 = this.G2;
            if (ez2Var17.p != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || ez2Var17.q != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ez2Var17.C();
            }
            float fI2 = this.G2.i();
            float fJ2 = this.G2.j();
            if (this.t1) {
                this.G2.E();
                if (this.v1 || this.u1) {
                    float f23 = this.J2;
                    ez2 ez2Var18 = this.G2;
                    if (fJ2 < f23) {
                        ez2Var18.q += this.u2;
                    } else {
                        ez2Var18.q -= this.u2;
                    }
                }
                this.G2.C();
                if (d > this.H1) {
                    r0(false);
                    this.E1 = d + 0.3d;
                    this.t0 = true;
                }
            } else {
                float f24 = this.J2;
                if (fJ2 > f24) {
                    float f25 = (((fJ2 - f24) * 0.5f) / (this.I2 - f24)) + 0.5f;
                    this.G2.z(f25, f25);
                }
                if (d > this.G1) {
                    this.G1 = d + 999.0d;
                    j0(fI2, fJ2);
                }
                float f26 = this.A2;
                if (f26 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    ez2 ez2Var19 = this.p2;
                    float f27 = ez2Var19.k + f26;
                    ez2Var19.k = f27;
                    this.q2.k = f27;
                    float f28 = ez2Var19.k;
                    if (f28 <= this.x2) {
                        this.A2 = Math.abs(f26);
                    } else if (f28 + this.z2 >= this.y2) {
                        this.A2 = -Math.abs(f26);
                    }
                }
                if (fJ2 < this.J2 || d > this.H1) {
                    ez2 ez2Var20 = this.G2;
                    ez2Var20.x = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    ez2Var20.w = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    if (fI2 > this.y2 || fI2 <= this.x2) {
                        this.x1 = true;
                    } else if (this.F2) {
                        this.v1 = true;
                        this.m2.k.e();
                        this.m2.n.e();
                        this.l0.D.l.e();
                        d(fI2, fJ2);
                        P();
                        int iD2 = this.m2.k.d();
                        if (iD2 > this.m2.l.d()) {
                            this.m2.l.g(iD2);
                            this.m2.m.g(285);
                            this.l0.v0.c(660, this);
                            this.l0.c = true;
                        }
                        this.p1.o(App.X1(xz1.h5) + ": " + iD2);
                        this.a.m.d(ap2.p);
                        this.a.h.h.a(this.m2, iD2);
                    } else {
                        this.u1 = true;
                    }
                    if (this.v1) {
                        ez2 ez2Var21 = this.G2;
                        float f29 = this.K2;
                        ez2Var21.u = f29;
                        ez2Var21.s = f29;
                        ez2Var21.s(fI2, this.w2 + (this.f * 2.0f));
                        ez2 ez2Var22 = this.G2;
                        ez2Var22.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        ez2Var22.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    } else if (this.u1) {
                        ez2 ez2Var23 = this.G2;
                        float f30 = this.K2;
                        ez2Var23.u = f30;
                        ez2Var23.s = f30;
                        ez2Var23.s(fI2, this.w2 + (this.f * 2.0f));
                        ez2 ez2Var24 = this.G2;
                        ez2Var24.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        ez2Var24.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    } else if (this.x1) {
                        ez2 ez2Var25 = this.G2;
                        float f31 = this.K2 - 0.05f;
                        ez2Var25.u = f31;
                        ez2Var25.s = f31;
                        ez2Var25.m = ez2Var25.k + (ez2Var25.p * 5.0f);
                        ez2Var25.n = ez2Var25.l + (ez2Var25.q * 3.0f);
                        ez2Var25.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        ez2Var25.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    }
                    if (!this.v1) {
                        this.m2.k.g(0);
                    }
                    this.t1 = true;
                    this.H1 = d + 1.2d;
                }
            }
            if (this.I1) {
                ut1 ut1Var8 = this.H0;
                float f32 = ut1Var8.e;
                float f33 = this.C2;
                if (f32 < f33) {
                    ut1Var8.i += this.E2;
                    ut1Var8.z(this.p2.i(), this.p2.j());
                } else {
                    if (this.F2) {
                        boolean z5 = this.t1;
                        ut1Var8.e = f33 + (z5 ? fJ2 - this.J2 : this.f * 2.0f);
                        ut1Var8.i = z5 ? this.G2.q : 0.0f;
                        ut1Var8.a();
                    } else {
                        ut1Var8.e = f33 + (this.f * 2.0f);
                        ut1Var8.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        this.a.m.d(Math.random() < 0.5d ? ap2.M : ap2.N);
                    }
                    ut1 ut1Var9 = this.H0;
                    ut1Var9.l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    ut1Var9.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    this.I1 = false;
                    this.J1 = true;
                }
            } else if (this.J1) {
                ut1 ut1Var10 = this.H0;
                if (ut1Var10.e < this.C2) {
                    ut1Var10.i += this.u2;
                } else {
                    ut1Var10.i -= this.u2;
                }
            }
            if (!this.K1) {
                if (this.L1) {
                    ut1 ut1Var11 = this.I0;
                    if (ut1Var11.e < this.D2) {
                        ut1Var11.i += this.u2;
                        return;
                    } else {
                        ut1Var11.i -= this.u2;
                        return;
                    }
                }
                return;
            }
            ut1 ut1Var12 = this.I0;
            float f34 = ut1Var12.e;
            float f35 = this.D2;
            if (f34 < f35) {
                ut1Var12.i += this.E2;
                ut1Var12.z(this.p2.i(), this.p2.j());
                return;
            }
            if (this.F2) {
                boolean z6 = this.t1;
                ut1Var12.e = f35 + (z6 ? fJ2 - this.J2 : this.f * 2.0f);
                ut1Var12.i = z6 ? this.G2.q : 0.0f;
                ut1Var12.a();
            } else {
                ut1Var12.e = f35 + (this.f * 2.0f);
                ut1Var12.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                this.a.m.d(Math.random() < 0.5d ? ap2.M : ap2.N);
            }
            ut1 ut1Var13 = this.I0;
            ut1Var13.l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            ut1Var13.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            this.K1 = false;
            this.L1 = true;
        }
    }

    @Override // defpackage.g33
    public void b(Canvas canvas, float f) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.Q0, this.O0);
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.Q0, this.b, this.c, this.P0);
        this.S0.f(canvas);
        canvas.drawOval(this.U0, this.V0);
        int i = this.n0;
        boolean z = true;
        if (i == 1) {
            f0(canvas);
            this.I0.d(canvas);
            this.H0.d(canvas);
            d0(canvas);
            this.a1.f(canvas);
        } else if (i != 2) {
            if (i == 3) {
                f0(canvas);
                this.I0.d(canvas);
                this.H0.d(canvas);
                d0(canvas);
                for (int i2 = 0; i2 < this.i1; i2++) {
                    ez2 ez2Var = this.j1[i2];
                    if (ez2Var.l < this.c) {
                        ez2Var.g(canvas, f);
                    }
                }
                this.f1.f(canvas);
            } else if (i == 4) {
                if (this.v0 != 1) {
                    if (!this.q0 && !this.y0) {
                        z = false;
                    }
                    if (this.q1 || this.y1) {
                        f0(canvas);
                        if (!z) {
                            this.o2.f(canvas);
                        }
                        if (this.o1) {
                            if (!z) {
                                this.p2.f(canvas);
                                this.q2.f(canvas);
                            }
                            this.G2.g(canvas, f);
                            this.p1.c(canvas);
                        } else {
                            this.L2.c(canvas);
                        }
                        this.I0.d(canvas);
                        this.H0.d(canvas);
                    } else if (this.v1) {
                        f0(canvas);
                        if (!z) {
                            this.o2.f(canvas);
                        }
                        this.G2.g(canvas, f);
                        this.p1.c(canvas);
                        this.I0.d(canvas);
                        this.H0.d(canvas);
                    } else {
                        f0(canvas);
                        if (this.J1) {
                            this.I0.d(canvas);
                            this.H0.d(canvas);
                            if (!z) {
                                this.o2.f(canvas);
                            }
                        } else {
                            if (!z) {
                                this.p2.f(canvas);
                            }
                            this.I0.d(canvas);
                            this.H0.d(canvas);
                            if (!z) {
                                this.o2.f(canvas);
                                this.q2.f(canvas);
                            }
                        }
                        this.G2.g(canvas, f);
                        this.p1.c(canvas);
                    }
                } else if (this.q1 || this.y1) {
                    f0(canvas);
                    this.I0.d(canvas);
                    this.H0.d(canvas);
                    if (this.o1) {
                        this.c2.g(canvas, f);
                        this.p1.c(canvas);
                    } else {
                        this.L2.c(canvas);
                    }
                } else if (!this.t1 || this.w1) {
                    f0(canvas);
                    this.I0.d(canvas);
                    this.H0.d(canvas);
                    this.c2.g(canvas, f);
                    this.p1.c(canvas);
                } else if (this.u1) {
                    f0(canvas);
                    this.V1.c(canvas);
                    this.c2.g(canvas, f);
                    this.p1.c(canvas);
                    this.I0.d(canvas);
                    this.H0.d(canvas);
                } else {
                    this.c2.g(canvas, f);
                    this.p1.c(canvas);
                    f0(canvas);
                    this.I0.d(canvas);
                    this.H0.d(canvas);
                }
                d0(canvas);
            } else if (i == 5) {
                if (this.v0 == 3) {
                    this.I0.d(canvas);
                    this.H0.d(canvas);
                    f0(canvas);
                } else {
                    f0(canvas);
                    this.I0.d(canvas);
                    this.H0.d(canvas);
                }
                d0(canvas);
            }
        } else {
            f0(canvas);
            this.I0.d(canvas);
            this.H0.d(canvas);
            d0(canvas);
        }
        if (this.b0 == null) {
            this.B0.c(canvas);
            this.E0.f(canvas);
            this.D0.f(canvas);
            if (this.t0) {
                this.G0.f(canvas);
                this.F0.f(canvas);
            }
            this.C0.f(canvas);
        }
        super.b(canvas, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0(boolean z, float f, float f2) {
        float f3;
        float fRandom;
        float f4;
        float fRandom2;
        double dAbs = Math.abs((f2 - this.e2) / this.c2.q);
        float fRandom3 = (float) (f + (this.c2.p * dAbs));
        float f5 = this.R1;
        if (fRandom3 >= f5) {
            float f6 = this.S1;
            if (fRandom3 <= f6) {
                fRandom3 = this.H0.d < f6 ? f6 + ((((float) Math.random()) * this.N1.e) / 3.0f) : f5 - (((float) Math.random()) * this.N1.e);
                float f7 = this.I0.d;
                float f8 = this.S1;
                if (f7 < f8) {
                    fRandom2 = ((((float) Math.random()) * this.N1.e) / 3.0f) + f8;
                } else {
                    f3 = this.R1;
                    fRandom = (float) Math.random();
                    f4 = this.N1.e;
                    fRandom2 = f3 - (fRandom * f4);
                }
            } else if (Math.random() < 0.5d) {
                this.b2 = this.I0;
                float f9 = this.H0.d;
                float f10 = this.S1;
                if (f9 < f10) {
                    fRandom2 = fRandom3;
                    fRandom3 = f10 + ((((float) Math.random()) * this.N1.e) / 3.0f);
                } else {
                    fRandom2 = fRandom3;
                    fRandom3 = this.R1 - (((float) Math.random()) * this.N1.e);
                }
            } else {
                this.b2 = this.H0;
                float f11 = this.I0.d;
                float f12 = this.S1;
                if (f11 < f12) {
                    fRandom2 = f12 + ((((float) Math.random()) * this.N1.e) / 3.0f);
                } else {
                    f3 = this.R1;
                    fRandom = (float) Math.random();
                    f4 = this.N1.e;
                    fRandom2 = f3 - (fRandom * f4);
                }
            }
        }
        ut1 ut1Var = this.H0;
        ez2 ez2Var = this.N1;
        float f13 = ez2Var.k;
        ut1Var.f = Math.max(f13, Math.min(fRandom3, ez2Var.e + f13));
        ut1 ut1Var2 = this.I0;
        ez2 ez2Var2 = this.N1;
        float f14 = ez2Var2.k;
        ut1Var2.f = Math.max(f14, Math.min(fRandom2, ez2Var2.e + f14));
        ut1 ut1Var3 = this.H0;
        float f15 = (ut1Var3.f - ut1Var3.d) * 0.6f;
        float f16 = this.f;
        ut1Var3.l = f15 / f16;
        ut1 ut1Var4 = this.I0;
        ut1Var4.l = ((ut1Var4.f - ut1Var4.d) * 0.6f) / f16;
        if (z) {
            ut1Var3.i = (float) (((Math.max(this.e2, this.P1) - this.Y1) * 2.0f) / dAbs);
            this.I0.i = (float) (((Math.max(this.e2, this.P1) - this.Z1) * 2.0f) / dAbs);
        }
        this.a.m.d(Math.random() < 0.5d ? ap2.r : ap2.s);
    }

    public final void d0(Canvas canvas) {
        this.W0.f(canvas);
        this.X0.c(canvas);
        this.Y0.f(canvas);
    }

    public final void e0(int i, Canvas canvas) {
        if (i == 1) {
            this.Z0.a(canvas);
            return;
        }
        if (i == 2) {
            this.M0.b(canvas);
            this.L0.b(canvas);
            return;
        }
        if (i != 3) {
            if (i == 4) {
                h0(canvas);
                return;
            } else {
                if (i != 5) {
                    return;
                }
                h0(canvas);
                return;
            }
        }
        ArrayList arrayList = this.d1;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((bp0) obj).f(canvas);
        }
        this.b1.f(canvas);
    }

    public final void f0(Canvas canvas) {
        if (!this.q0) {
            e0(this.n0, canvas);
            return;
        }
        canvas.save();
        canvas.translate(this.s0 - this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        e0(this.o0, canvas);
        canvas.translate(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        e0(this.p0, canvas);
        canvas.restore();
    }

    @Override // defpackage.g33
    public int g() {
        return 5;
    }

    public final void g0(int i, Canvas canvas) {
        if (i == 1) {
            this.N1.f(canvas);
            if (!this.o1 || this.t1) {
                return;
            }
            canvas.drawRect(this.R1, this.P1, this.S1, this.U1, this.W1);
            return;
        }
        if (i != 2) {
            if (i == 3) {
                this.M2.a(canvas);
                return;
            } else {
                if (i != 4) {
                    return;
                }
                this.N2.f(canvas);
                return;
            }
        }
        this.n2.f(canvas);
        if (this.q0 || this.y0) {
            this.o2.f(canvas);
            if (this.o1) {
                this.p2.f(canvas);
                this.q2.f(canvas);
            }
        }
    }

    public final void h0(Canvas canvas) {
        if (!this.y0) {
            g0(this.v0, canvas);
            return;
        }
        canvas.save();
        canvas.translate(this.A0 - this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        g0(this.w0, canvas);
        canvas.translate(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        g0(this.x0, canvas);
        canvas.restore();
    }

    public final void i0() {
        ez2[] ez2VarArr = this.j1;
        int i = this.k1;
        int i2 = i + 1;
        this.k1 = i2;
        ez2 ez2Var = ez2VarArr[i];
        if (i2 == this.i1) {
            this.k1 = 0;
        }
        ez2Var.s((float) (this.f1.k + (Math.random() * r7.e)), this.f1.j());
    }

    public final void j0(float f, float f2) {
        double dAbs = Math.abs((f2 - this.J2) / this.G2.q);
        float f3 = (float) (this.p2.k + (this.A2 * dAbs));
        float f4 = this.x2;
        if (f3 < f4) {
            f3 = (f4 - f3) + f4;
        } else {
            float f5 = this.z2;
            float f6 = f3 + f5;
            float f7 = this.y2;
            if (f6 > f7) {
                f3 = (f7 - f5) - ((f3 + f5) - f7);
            }
        }
        float f8 = (float) (f + (dAbs * this.G2.p));
        if (f8 < f3 || f8 > this.z2 + f3) {
            this.F2 = false;
            float f9 = this.w2;
            this.D2 = f9;
            this.C2 = f9;
        } else {
            this.F2 = true;
            this.C2 = this.w2 - this.H0.o(this.B2);
            this.D2 = (this.w2 - this.I0.o(this.B2)) - (this.f * 10.0f);
        }
        if (Math.random() < 0.5d) {
            ut1 ut1Var = this.H0;
            float f10 = f3 + (this.z2 / 2.0f);
            float f11 = this.f;
            float f12 = f10 - (20.0f * f11);
            ut1Var.f = f12;
            this.I0.f = f12 + (f11 * 40.0f);
        } else {
            ut1 ut1Var2 = this.I0;
            float f13 = f3 + (this.z2 / 2.0f);
            float f14 = this.f;
            float f15 = f13 - (20.0f * f14);
            ut1Var2.f = f15;
            this.H0.f = f15 + (f14 * 40.0f);
        }
        ut1 ut1Var3 = this.H0;
        ut1Var3.i = (Math.abs(ut1Var3.f - ut1Var3.d) * (-0.7f)) / 10.0f;
        ut1 ut1Var4 = this.I0;
        ut1Var4.i = (Math.abs(ut1Var4.f - ut1Var4.d) * (-0.7f)) / 10.0f;
        if (!this.F2) {
            ut1 ut1Var5 = this.H0;
            float f16 = (ut1Var5.f - ut1Var5.d) * 0.6f;
            float f17 = this.f;
            ut1Var5.l = f16 / f17;
            ut1 ut1Var6 = this.I0;
            ut1Var6.l = ((ut1Var6.f - ut1Var6.d) * 0.6f) / f17;
        }
        this.I1 = true;
        this.K1 = true;
        this.a.m.d(Math.random() < 0.5d ? ap2.r : ap2.s);
    }

    public void k0() {
        ArrayList arrayList = this.d1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bp0) obj).K();
        }
    }

    @Override // defpackage.g33
    public void l() {
        this.O0 = new Paint(1);
        this.P0 = new Paint(1);
        Paint paint = new Paint(1);
        this.V0 = paint;
        paint.setColor(-256);
        this.U0 = new RectF(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.S0 = new ez2(null);
        this.R0 = n23.t("scenes/stars.png");
        z0(this.j.c0.b);
        dz2 dz2Var = new dz2("", 28.0f, -1, 7.0f, -16777216, this.a.z, this.f * 170.0f);
        this.B0 = dz2Var;
        Paint.Align align = Paint.Align.CENTER;
        dz2Var.h(align);
        this.C0 = new ez2(n23.t("icons/camera.png"));
        this.D0 = new ez2(n23.t("icons/next.png"));
        this.E0 = new ez2(n23.t("icons/prev.png"));
        this.F0 = new ez2(n23.t("icons/next_naked.png"));
        this.G0 = new ez2(n23.t("icons/prev_naked.png"));
        this.J0 = 0.5f;
        ut1 ut1Var = new ut1(this.a, this.j);
        this.H0 = ut1Var;
        ut1Var.g0(this.J0);
        ut1 ut1Var2 = new ut1(this.a, this.l0);
        this.b2 = ut1Var2;
        this.I0 = ut1Var2;
        this.m = ut1Var2;
        ut1Var2.g0(this.J0);
        StringBuilder sb = new StringBuilder("star/star");
        sb.append(this.k0.g ? "L" : "");
        sb.append(this.k0.h ? "R" : "");
        sb.append(".png");
        ez2 ez2Var = new ez2(n23.t(sb.toString()));
        this.W0 = ez2Var;
        ez2Var.o();
        dz2 dz2Var2 = new dz2("x" + this.k0.d, 20.0f, -16777216, 4.0f, -1, this.a.z, this.f * 150.0f);
        this.X0 = dz2Var2;
        dz2Var2.h(align);
        this.Y0 = new ez2(n23.t("guestbook/guestbook.png"));
        this.Z0 = new bw0(this.a, this.j);
        ez2 ez2Var2 = new ez2(n23.t("room/door.png"));
        this.a1 = ez2Var2;
        ez2Var2.o();
        this.b1 = new ez2(n23.t("flowers/dirt.png"));
        this.c1 = 5;
        this.d1 = new ArrayList(this.c1);
        for (int i = 0; i < this.c1; i++) {
            this.d1.add(new bp0(this.a, this.j, i, this.l0.C));
        }
        ez2 ez2Var3 = new ez2(null);
        this.f1 = ez2Var3;
        ez2Var3.o();
        v0(this.j.i0.b);
        this.i1 = (int) ((AppView.m * 60.0f) / 1.667f);
        Bitmap bitmapT = n23.t("clouds/raindrop.png");
        this.j1 = new ez2[this.i1];
        for (int i2 = 0; i2 < this.i1; i2++) {
            ez2 ez2Var4 = new ez2(bitmapT);
            ez2Var4.q = this.f * 7.0f;
            this.j1[i2] = ez2Var4;
        }
        dz2 dz2Var3 = new dz2("", 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 180.0f);
        this.p1 = dz2Var3;
        Paint.Align align2 = Paint.Align.CENTER;
        dz2Var3.h(align2);
        this.M1 = this.l0.K.g(15);
        this.N1 = new ez2(null);
        dz2 dz2Var4 = new dz2(App.X1(xz1.p2), 75.0f, -16711936, 10.0f, -16777216, this.a.z);
        this.V1 = dz2Var4;
        dz2Var4.h(align2);
        x0(this.j.h0.b);
        Paint paint2 = new Paint(1);
        this.W1 = paint2;
        paint2.setColor(1711341312);
        this.X1 = 0.3f;
        this.a2 = this.f * 0.25f;
        ez2 ez2Var5 = new ez2(null);
        this.c2 = ez2Var5;
        ez2Var5.o();
        u0(this.j.J.d);
        this.f2 = 0.5f;
        this.g2 = this.f * 25.0f;
        this.i2 = this.g * 0.5f;
        this.m2 = this.l0.K.g(18);
        this.n2 = new ez2(null);
        this.o2 = new ez2(null);
        y0(this.j.j0.b);
        this.u2 = this.f * 0.1f;
        this.p2 = new ez2(n23.t("pools/score back.png"));
        this.q2 = new ez2(n23.t("pools/score front.png"));
        float f = this.f;
        this.z2 = 100.0f * f;
        this.B2 = 0.27f;
        this.E2 = f * 2.5f;
        ez2 ez2Var6 = new ez2(null);
        this.G2 = ez2Var6;
        ez2Var6.o();
        w0(this.j.k0.b);
        this.K2 = 0.6f;
        this.D1 = this.f * 50.0f;
        dz2 dz2Var5 = new dz2(this.a.getString(xz1.g6), 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 180.0f);
        this.L2 = dz2Var5;
        dz2Var5.h(align2);
        this.M2 = new fq(this.a, this.j);
        zp2 zp2Var = this.j;
        this.N2 = new lm2(0.85f, zp2Var.p0.d, zp2Var.q0.d);
        ep1 ep1Var = new ep1();
        this.M0 = ep1Var;
        ep1Var.p(0.7f);
        ep1 ep1Var2 = new ep1();
        this.L0 = ep1Var2;
        ep1Var2.p(0.7f);
        new Thread(new a()).start();
        E0(this.m0, this.u0);
    }

    public final void l0() {
        ep1 ep1Var = this.M0;
        ep1 ep1Var2 = this.L0;
        ep1Var.e(ep1Var2.e, ep1Var2.f - ep1Var2.u);
        ep1 ep1Var3 = this.L0;
        ep1 ep1Var4 = this.M0;
        ep1Var3.e(ep1Var4.e, ep1Var4.f - ep1Var4.u);
    }

    public final void m0(double d) {
        if (d > this.k2) {
            this.k2 = d + 0.4d;
            this.a.m.f(this.l2, this.j2);
        }
    }

    public final void n0() {
        ut1 ut1Var = this.H0;
        ut1 ut1Var2 = this.I0;
        ut1Var.A(ut1Var2.f, ut1Var2.g - ut1Var2.r());
        ut1 ut1Var3 = this.I0;
        ut1 ut1Var4 = this.H0;
        ut1Var3.A(ut1Var4.f, ut1Var4.g - ut1Var4.r());
    }

    public final void o0() {
        this.I0.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.H0.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public final void p0() {
        float f;
        float f2;
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(12) + (calendar.get(11) * 60);
        if (i <= 300 || i >= 1320) {
            f = 0.6f;
        } else {
            if (i < 480) {
                f2 = 0.39999998f * (1.0f - ((480.0f - i) / 180.0f));
            } else if (i > 1140) {
                f2 = (0.39999998f * (1320.0f - i)) / 180.0f;
            } else {
                f = 1.0f;
            }
            f = f2 + 0.6f;
        }
        int iN = this.N0.n();
        if (iN >= 0) {
            int iN2 = iN - 16777216;
            Paint paint = this.O0;
            if (f != 1.0f) {
                iN2 = n23.n(iN2, f);
            }
            paint.setColor(iN2);
            this.O0.setShader(null);
        } else if (f != 0.6f) {
            int i2 = (int) (f * 255.0f);
            float f3 = i2;
            this.O0.setColor(Color.argb(255, 0, (int) (((0.66f * f3) / 255.0f) * f3), i2));
            this.O0.setShader(null);
        } else if (this.R0 != null) {
            Paint paint2 = this.O0;
            Bitmap bitmap = this.R0;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            paint2.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        }
        int iO = this.N0.o() - 16777216;
        Paint paint3 = this.P0;
        if (f != 1.0f) {
            iO = n23.n(iO, f);
        }
        paint3.setColor(iO);
        Bitmap bitmapK = this.N0.k(this.a);
        ez2 ez2Var = this.S0;
        if (f != 1.0f) {
            ez2Var.q(n23.c(bitmapK, f));
        } else {
            ez2Var.q(bitmapK);
        }
        this.Q0 = this.e + (this.N0.s() * this.f);
        this.S0.s(this.d, this.e);
        this.V0.setAlpha((int) ((1.0f - f) * 255.0f));
    }

    public final void q0() {
        if (this.v0 == 3) {
            s0();
        } else {
            t0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r0(boolean z) {
        if (this.l0.z) {
            this.o1 = false;
            t0();
        } else {
            this.o1 = true;
            int i = this.v0;
            ut1 ut1Var = this.H0;
            if (i == 1) {
                ut1 ut1Var2 = this.I0;
                float f = this.X1;
                ut1Var2.n = f;
                ut1Var.n = f;
                ut1Var2.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ut1Var.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                float f2 = this.b;
                ut1Var2.f = f2 / 3.0f;
                ut1Var.f = (f2 * 2.0f) / 3.0f;
                ut1Var.g = this.Y1;
                ut1Var2.g = this.Z1;
                ut1Var2.l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ut1Var.l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2 ez2Var = this.c2;
                ez2Var.m = this.d - ez2Var.g;
                ez2Var.n = this.d2 - ez2Var.h;
                ez2Var.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var.B = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var.y = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var.x = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var.w = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var.u = 1.0f;
                ez2Var.s = 1.0f;
                int iD = this.M1.k.d();
                this.p1.o(App.X1(xz1.q2) + ": " + iD);
                float f3 = 100.0f;
                if (iD >= 10) {
                    if (iD >= 20) {
                        if (iD < 30) {
                            f3 = 80.0f;
                        } else if (iD >= 40) {
                            f3 = 90.0f;
                        }
                    }
                }
                float f4 = f3 * this.f;
                float fRandom = (float) (this.O1 + (Math.random() * ((this.Q1 - this.O1) - f4)));
                this.R1 = fRandom;
                this.S1 = fRandom + f4;
                if (iD < 5) {
                    this.T1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                } else if (iD < 10) {
                    this.T1 = 1.0f;
                } else if (iD < 15) {
                    this.T1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                } else if (iD < 20) {
                    this.T1 = 1.0f;
                } else if (iD < 25) {
                    this.T1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                } else if (iD < 30) {
                    this.T1 = 1.0f;
                } else if (iD < 40) {
                    this.T1 = 2.0f;
                } else {
                    this.T1 = 3.0f;
                }
                this.T1 *= this.f;
                if (Math.random() < 0.5d) {
                    this.T1 = -this.T1;
                }
            } else {
                ut1 ut1Var3 = this.I0;
                float f5 = this.B2;
                ut1Var3.n = f5;
                ut1Var.n = f5;
                ut1Var3.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ut1Var.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ut1Var.f = this.d + ((Math.random() < 0.5d ? 1 : -1) * (this.n2.g - this.t2));
                ut1 ut1Var4 = this.I0;
                float f6 = this.b;
                ut1 ut1Var5 = this.H0;
                ut1Var4.f = f6 - ut1Var5.f;
                ut1Var5.g = (this.v2 - this.s2) - ut1Var5.o(this.B2);
                ut1 ut1Var6 = this.I0;
                ut1Var6.g = (this.v2 - this.s2) - ut1Var6.o(this.B2);
                ut1 ut1Var7 = this.H0;
                this.I0.l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ut1Var7.l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2 ez2Var2 = this.G2;
                ez2Var2.m = this.d - ez2Var2.g;
                ez2Var2.n = this.I2 - ez2Var2.h;
                ez2Var2.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var2.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var2.B = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var2.y = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var2.x = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var2.w = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var2.u = 1.0f;
                ez2Var2.s = 1.0f;
                int iD2 = this.m2.k.d();
                this.p1.o(App.X1(xz1.h5) + ": " + iD2);
                this.p2.k = this.x2 + (((float) Math.random()) * ((this.y2 - this.x2) - this.z2));
                ez2 ez2Var3 = this.p2;
                float f7 = (this.v2 - this.r2) - ez2Var3.h;
                ez2Var3.l = f7;
                ez2 ez2Var4 = this.q2;
                ez2Var4.k = ez2Var3.k;
                ez2Var4.l = f7;
                if (iD2 < 50) {
                    this.A2 = iD2 / 6.0f;
                } else {
                    this.A2 = 8.33f;
                }
                this.A2 *= this.f;
                if (Math.random() < 0.5d) {
                    this.A2 = -this.A2;
                }
            }
            o0();
        }
        this.t1 = false;
        this.s1 = false;
        this.q1 = false;
        this.v1 = false;
        this.u1 = false;
        this.w1 = false;
        this.x1 = false;
        this.y1 = true;
        this.L1 = false;
        this.K1 = false;
        this.J1 = false;
        this.I1 = false;
    }

    @Override // defpackage.g33
    public boolean s(int i, float f, float f2) {
        if (!super.s(i, f, f2) && this.O2 == null) {
            int i2 = this.n0;
            boolean z = false;
            if (i2 != 3) {
                if (i2 == 4 && this.o1 && this.q1) {
                    this.A1 = f;
                    this.B1 = f2;
                    if (Math.abs(this.d - f) <= this.C1 && Math.abs(this.z1 - f2) <= this.D1) {
                        z = true;
                    }
                    this.r1 = z;
                }
            } else if (this.f1.k(f, f2, false)) {
                this.O2 = this.f1;
            }
        }
        return true;
    }

    public final void s0() {
        ut1 ut1Var = this.H0;
        ut1 ut1Var2 = this.I0;
        ut1Var2.n = 0.3f;
        ut1Var.n = 0.3f;
        ut1Var2.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ut1Var.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ut1Var.f = this.M2.c();
        this.H0.g = this.M2.d();
        this.I0.f = this.M2.e();
        this.I0.g = this.M2.f();
        ut1 ut1Var3 = this.H0;
        this.I0.l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ut1Var3.l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        o0();
    }

    @Override // defpackage.g33
    public boolean t(int i, float f, float f2, float f3, float f4) {
        if (super.t(i, f, f2, f3, f4) || this.b0 != null) {
            return true;
        }
        if (f2 < this.e) {
            float f5 = f3 - f;
            float f6 = this.d;
            if (f5 > f6) {
                C0();
                this.a.m.d(ap2.B);
                return true;
            }
            if (f5 >= (-f6)) {
                return true;
            }
            A0();
            this.a.m.d(ap2.B);
            return true;
        }
        if (!this.t0 || f2 >= this.c * 0.7d) {
            return true;
        }
        float f7 = f3 - f;
        float f8 = this.d;
        if (f7 > f8) {
            D0();
            this.a.m.d(ap2.B);
            return true;
        }
        if (f7 >= (-f8)) {
            return true;
        }
        B0();
        this.a.m.d(ap2.B);
        return true;
    }

    public final void t0() {
        ut1 ut1Var = this.H0;
        ut1 ut1Var2 = this.I0;
        float f = this.J0;
        ut1Var2.n = f;
        ut1Var.n = f;
        ut1Var2.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ut1Var.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ut1Var.f = this.b * 0.9f;
        ut1Var.g = (this.c * 0.8f) - ut1Var.o(f);
        ut1 ut1Var3 = this.I0;
        ut1Var3.f = this.b * 0.1f;
        ut1Var3.g = (this.c * 0.8f) - ut1Var3.o(this.J0);
        ut1 ut1Var4 = this.H0;
        this.I0.l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ut1Var4.l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        n0();
    }

    @Override // defpackage.g33
    public void u() {
        this.a.m.d(ap2.B);
        j60 j60Var = this.b0;
        if (j60Var == null) {
            AppView.p(this.l0.e(), this.l0, null);
            return;
        }
        j60 j60Var2 = j60Var.f;
        if (j60Var2 != null) {
            I(j60Var2);
        } else {
            j();
        }
    }

    public void u0(gk gkVar) {
        fk fkVarV = gkVar.v();
        float fI = this.c2.i();
        float fJ = this.c2.j();
        this.c2.q(fkVarV.o());
        this.c2.s(fI, fJ);
        this.l2 = fkVarV.r();
        this.j2 = fkVarV.s();
    }

    @Override // defpackage.g33
    public void v() {
        j60 j60Var = this.b0;
        if (j60Var == null || !(j60Var instanceof ak2)) {
            this.a.m.d(ap2.B);
            I(new ak2(this.a, this.l0, this, this.b0));
        }
    }

    public void v0(nu nuVar) {
        this.f1.q(nuVar.k(this.a));
        float f = this.d;
        ez2 ez2Var = this.f1;
        float f2 = f - ez2Var.g;
        float f3 = this.f;
        float f4 = f2 + (10.0f * f3);
        this.g1 = f4;
        float f5 = (this.c - ez2Var.h) - (f3 * 55.0f);
        this.h1 = f5;
        ez2Var.x(f4, f5);
    }

    public void w0(gh0 gh0Var) {
        float fI = this.G2.i();
        float fJ = this.G2.j();
        this.G2.q(gh0Var.k(this.a));
        this.G2.s(fI, fJ);
        this.H2 = gh0Var.o() * this.f;
    }

    @Override // defpackage.g33
    public boolean x(int i, float f, float f2, float f3, float f4, float f5, float f6) {
        if (!super.x(i, f, f2, f3, f4, f5, f6)) {
            ez2 ez2Var = this.O2;
            if (ez2Var != null) {
                ez2Var.e(f3, f4, false);
            } else if (this.H0.x(f, f2) && this.H0.x(f3, f4)) {
                this.H0.M(SystemClock.elapsedRealtime() / 1000.0d);
            } else if (this.I0.x(f, f2) && this.I0.x(f3, f4)) {
                double dElapsedRealtime = SystemClock.elapsedRealtime() / 1000.0d;
                if (this.I0.M(dElapsedRealtime)) {
                    this.l0.C();
                    zp2 zp2Var = this.l0;
                    if (zp2Var.u < 100.0d && dElapsedRealtime > this.K0) {
                        this.K0 = dElapsedRealtime + 2.0d;
                        zp2Var.D.i.e();
                        ut1 ut1Var = this.I0;
                        d(ut1Var.d, ut1Var.e);
                        this.a.m.d(ap2.p);
                    }
                }
            } else if (this.n0 == 4 && this.b0 == null) {
                int i2 = this.v0;
                boolean z = this.q1;
                if (i2 == 1) {
                    if (z) {
                        if (this.r1 && f4 < this.c2.j()) {
                            double dAtan2 = (float) Math.atan2(f4 - this.B1, f3 - this.A1);
                            this.c2.p = this.f * 10.0f * ((float) Math.cos(dAtan2));
                            this.c2.q = this.g * 10.0f * ((float) Math.sin(dAtan2));
                            float f7 = this.U1;
                            float f8 = this.f;
                            this.e2 = f7 + (((1.1f * f6) * f8) / this.g);
                            this.c2.B = f5 / f8;
                            double dElapsedRealtime2 = SystemClock.elapsedRealtime() / 1000.0d;
                            this.H1 = 1.0d + dElapsedRealtime2;
                            double d = dElapsedRealtime2 + 0.1d;
                            this.F1 = d;
                            this.G1 = d;
                            this.r1 = false;
                            this.q1 = false;
                            this.s1 = true;
                            if (this.M1.k.d() == 0) {
                                this.M1.h.e();
                            }
                            this.t0 = false;
                        }
                    } else if (this.s1 && !this.t1 && SystemClock.elapsedRealtime() / 1000.0d > this.F1) {
                        this.c2.p += 0.03f * f5;
                    }
                } else if (z && this.r1 && f4 < this.G2.j()) {
                    double dAtan22 = (float) Math.atan2(f4 - this.B1, f3 - this.A1);
                    this.G2.p = this.f * 10.0f * ((float) Math.cos(dAtan22));
                    this.G2.q = this.g * 10.0f * ((float) Math.sin(dAtan22));
                    this.J2 = this.w2;
                    double dElapsedRealtime3 = SystemClock.elapsedRealtime() / 1000.0d;
                    this.H1 = 1.0d + dElapsedRealtime3;
                    this.F1 = 0.1d + dElapsedRealtime3;
                    this.G1 = dElapsedRealtime3 + 0.15d;
                    this.r1 = false;
                    this.q1 = false;
                    this.s1 = true;
                    if (this.m2.k.d() == 0) {
                        this.m2.h.e();
                    }
                    this.t0 = false;
                }
            }
        }
        return true;
    }

    public void x0(tp0 tp0Var) {
        this.N1.q(tp0Var.k(this.a));
        ez2 ez2Var = this.N1;
        ez2Var.x(this.d - ez2Var.g, (this.c * 0.7f) - ez2Var.f);
        ez2 ez2Var2 = this.N1;
        float f = ez2Var2.l + ez2Var2.f;
        this.U1 = f;
        this.Y1 = (f + (this.f * 10.0f)) - this.H0.o(this.X1);
        this.Z1 = (this.U1 + (this.f * 10.0f)) - this.I0.o(this.X1);
    }

    public void y0(bt1 bt1Var) {
        this.n2.q(bt1Var.l(this.a));
        this.r2 = bt1Var.w() * this.f;
        this.s2 = bt1Var.n() * this.f;
        this.t2 = bt1Var.o() * this.f;
        this.n2.s(this.d, this.c * 0.7f);
        ez2 ez2Var = this.n2;
        float f = ez2Var.l + ez2Var.f;
        this.v2 = f;
        this.w2 = f - this.r2;
        float f2 = ez2Var.k + (this.t2 * 2.0f);
        this.x2 = f2;
        this.y2 = this.b - f2;
        this.o2.q(bt1Var.s(this.a));
        ez2 ez2Var2 = this.o2;
        ez2 ez2Var3 = this.n2;
        ez2Var2.k = ez2Var3.k;
        ez2Var2.l = ez2Var3.l;
    }

    @Override // defpackage.g33
    public void z(boolean z) {
        super.z(z);
        this.H0.S();
        this.H0.T();
        this.I0.S();
        this.I0.T();
    }

    public void z0(p62 p62Var) {
        this.N0 = p62Var;
        p0();
    }
}
