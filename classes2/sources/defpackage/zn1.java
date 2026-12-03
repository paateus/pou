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
import java.util.Arrays;
import java.util.Calendar;
import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class zn1 extends g33 {
    public ez2 A0;
    public float A1;
    public float A2;
    public ez2 B0;
    public float B1;
    public float B2;
    public ez2 C0;
    public double C1;
    public float C2;
    public ez2 D0;
    public double D1;
    public float D2;
    public ez2 E0;
    public double E1;
    public dz2 E2;
    public ez2 F0;
    public double F1;
    public fq F2;
    public ut1 G0;
    public boolean G1;
    public lm2 G2;
    public float H0;
    public boolean H1;
    public Bitmap H2;
    public double I0;
    public do0 I1;
    public Bitmap I2;
    public p62 J0;
    public ez2 J1;
    public ez2 J2;
    public Paint K0;
    public float K1;
    public dz2 K2;
    public Paint L0;
    public float L1;
    public ep1 L2;
    public float M0;
    public float M1;
    public ez2 M2;
    public Bitmap N0;
    public float N1;
    public dz2 N2;
    public ez2 O0;
    public float O1;
    public ez2 O2;
    public double P0;
    public float P1;
    public RectF Q0;
    public float Q1;
    public Paint R0;
    public dz2 R1;
    public ez2 S0;
    public Paint S1;
    public dz2 T0;
    public float T1;
    public ez2 U0;
    public float U1;
    public dz2 V0;
    public float V1;
    public bw0 W0;
    public ez2 W1;
    public ez2 X0;
    public float X1;
    public dz2 Y0;
    public float Y1;
    public ez2 Z0;
    public float Z1;
    public int a1;
    public float a2;
    public ArrayList b1;
    public float b2;
    public boolean c1;
    public float c2;
    public ez2 d1;
    public float d2;
    public dz2 e1;
    public double e2;
    public float f1;
    public int f2;
    public float g1;
    public do0 g2;
    public int h1;
    public ez2 h2;
    public ez2[] i1;
    public ez2 i2;
    public int j1;
    public ez2 j2;
    public int k0;
    public float k1;
    public ez2 k2;
    public int l0;
    public float l1;
    public float l2;
    public int m0;
    public boolean m1;
    public float m2;
    public int n0;
    public dz2 n1;
    public float n2;
    public boolean o0;
    public boolean o1;
    public float o2;
    public boolean p0;
    public boolean p1;
    public float p2;
    public float q0;
    public boolean q1;
    public float q2;
    public boolean r0;
    public boolean r1;
    public float r2;
    public int s0;
    public boolean s1;
    public float s2;
    public int t0;
    public boolean t1;
    public float t2;
    public int u0;
    public boolean u1;
    public float u2;
    public int v0;
    public boolean v1;
    public float v2;
    public boolean w0;
    public boolean w1;
    public float w2;
    public boolean x0;
    public float x1;
    public float x2;
    public float y0;
    public float y1;
    public boolean y2;
    public dz2 z0;
    public float z1;
    public ez2 z2;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            zn1.this.F2.h(zn1.this.j.l0.d);
            zn1.this.L2.l(zn1.this.j.m0.d);
            if (zn1.this.l0 == 5 && zn1.this.s0 == 3) {
                zn1.this.r0();
            }
        }
    }

    public zn1(App app, zp2 zp2Var, int i, int i2) {
        super(app, zp2Var);
        this.k0 = i;
        this.t0 = i2;
    }

    private void F0() {
        int i = this.s0;
        this.u0 = i;
        int i2 = this.l0;
        if (i2 == 4) {
            J0(i == 1 ? 2 : 1);
            u0(true);
        } else if (i2 == 5) {
            J0(i != 3 ? 3 : 4);
            s0();
        }
        this.v0 = this.s0;
        float f = this.b;
        this.y0 = f;
        this.x0 = true;
        this.w0 = true;
        if (this.o0) {
            this.o0 = false;
            if (this.p0) {
                f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            this.q0 = f;
        }
    }

    private void H0() {
        int i = this.s0;
        this.v0 = i;
        int i2 = this.l0;
        if (i2 == 4) {
            J0(i == 1 ? 2 : 1);
            u0(true);
        } else if (i2 == 5) {
            J0(i != 3 ? 3 : 4);
            s0();
        }
        this.u0 = this.s0;
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.y0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.x0 = false;
        this.w0 = true;
        if (this.o0) {
            this.o0 = false;
            if (!this.p0) {
                f = this.b;
            }
            this.q0 = f;
        }
    }

    private void J0(int i) {
        int i2 = this.l0;
        if (i2 == 4) {
            if (i == 0) {
                i = 1;
            }
            if (i == 1) {
                this.A1 = this.f * 50.0f;
            } else {
                if (i != 2) {
                    i = 2;
                }
                this.A1 = this.f * 80.0f;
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
        this.s0 = i;
    }

    private void Y(boolean z, float f, float f2) {
        double dAbs = Math.abs((f2 - this.Y1) / this.W1.q);
        float fRandom = (float) (f + (this.W1.p * dAbs));
        float f3 = this.N1;
        if (fRandom >= f3) {
            float f4 = this.O1;
            if (fRandom <= f4) {
                fRandom = this.G0.d < f4 ? ((((float) Math.random()) * this.J1.e) / 3.0f) + f4 : f3 - (((float) Math.random()) * this.J1.e);
            }
        }
        ut1 ut1Var = this.G0;
        ez2 ez2Var = this.J1;
        float f5 = ez2Var.k;
        ut1Var.f = Math.max(f5, Math.min(fRandom, ez2Var.e + f5));
        ut1 ut1Var2 = this.G0;
        ut1Var2.l = ((ut1Var2.f - ut1Var2.d) * 0.6f) / this.f;
        if (z) {
            ut1Var2.i = (float) (((Math.max(this.Y1, this.L1) - this.U1) * 2.0f) / dAbs);
        }
        this.a.m.d(Math.random() < 0.5d ? ap2.r : ap2.s);
    }

    private void Z(Canvas canvas) {
        this.S0.f(canvas);
        this.T0.c(canvas);
        this.V0.c(canvas);
        this.U0.f(canvas);
    }

    private void a0(int i, Canvas canvas) {
        if (i == 1) {
            this.W0.a(canvas);
            return;
        }
        if (i == 2) {
            this.L2.b(canvas);
            return;
        }
        if (i != 3) {
            if (i == 4) {
                d0(canvas);
                return;
            } else {
                if (i != 5) {
                    return;
                }
                d0(canvas);
                return;
            }
        }
        ArrayList arrayList = this.b1;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((bp0) obj).f(canvas);
        }
        this.Z0.f(canvas);
    }

    private void b0(Canvas canvas) {
        if (!this.o0) {
            a0(this.l0, canvas);
            return;
        }
        canvas.save();
        canvas.translate(this.q0 - this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        a0(this.m0, canvas);
        canvas.translate(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        a0(this.n0, canvas);
        canvas.restore();
    }

    private void c0(int i, Canvas canvas) {
        if (i == 1) {
            this.J1.f(canvas);
            if (!this.m1 || this.r1) {
                return;
            }
            canvas.drawRect(this.N1, this.L1, this.O1, this.Q1, this.S1);
            return;
        }
        if (i != 2) {
            if (i == 3) {
                this.L2.b(canvas);
                this.F2.a(canvas);
                return;
            } else {
                if (i != 4) {
                    return;
                }
                this.G2.f(canvas);
                return;
            }
        }
        this.h2.f(canvas);
        if (this.o0 || this.w0) {
            this.i2.f(canvas);
            if (this.m1) {
                this.j2.f(canvas);
                this.k2.f(canvas);
            }
        }
    }

    private void d0(Canvas canvas) {
        if (!this.w0) {
            c0(this.s0, canvas);
            return;
        }
        canvas.save();
        canvas.translate(this.y0 - this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        c0(this.u0, canvas);
        canvas.translate(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        c0(this.v0, canvas);
        canvas.restore();
    }

    private void e0() {
        ez2[] ez2VarArr = this.i1;
        int i = this.j1;
        int i2 = i + 1;
        this.j1 = i2;
        ez2 ez2Var = ez2VarArr[i];
        if (i2 == this.h1) {
            this.j1 = 0;
        }
        ez2Var.s((float) (this.d1.k + (Math.random() * r7.e)), this.d1.j());
    }

    public static String j0(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "" : App.X1(xz1.i2) : App.X1(xz1.t4) : App.X1(xz1.k2) : App.X1(xz1.e4) : App.X1(xz1.B2);
    }

    private void n0(float f, float f2) {
        double dAbs = Math.abs((f2 - this.C2) / this.z2.q);
        float f3 = (float) (this.j2.k + (this.u2 * dAbs));
        float f4 = this.r2;
        if (f3 < f4) {
            f3 = (f4 - f3) + f4;
        } else {
            float f5 = this.t2;
            float f6 = f3 + f5;
            float f7 = this.s2;
            if (f6 > f7) {
                f3 = (f7 - f5) - ((f3 + f5) - f7);
            }
        }
        float f8 = (float) (f + (dAbs * this.z2.p));
        if (f8 < f3 || f8 > this.t2 + f3) {
            this.y2 = false;
            this.w2 = this.q2;
        } else {
            this.y2 = true;
            this.w2 = this.q2 - this.G0.o(this.v2);
        }
        ut1 ut1Var = this.G0;
        float f9 = f3 + (this.t2 / 2.0f);
        ut1Var.f = f9;
        ut1Var.i = (Math.abs(f9 - ut1Var.d) * (-0.7f)) / 10.0f;
        if (!this.y2) {
            ut1 ut1Var2 = this.G0;
            ut1Var2.l = ((ut1Var2.f - ut1Var2.d) * 0.6f) / this.f;
        }
        this.G1 = true;
        this.a.m.d(Math.random() < 0.5d ? ap2.r : ap2.s);
    }

    private void p0(double d) {
        if (d > this.e2) {
            this.e2 = d + 0.4d;
            this.a.m.f(this.f2, this.d2);
        }
    }

    private void q0() {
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
        int iN = this.J0.n();
        if (iN >= 0) {
            int iN2 = iN - 16777216;
            Paint paint = this.K0;
            if (f != 1.0f) {
                iN2 = n23.n(iN2, f);
            }
            paint.setColor(iN2);
            this.K0.setShader(null);
        } else if (f != 0.6f) {
            int i2 = (int) (f * 255.0f);
            float f3 = i2;
            this.K0.setColor(Color.argb(255, 0, (int) (((0.66f * f3) / 255.0f) * f3), i2));
            this.K0.setShader(null);
        } else if (this.N0 != null) {
            Paint paint2 = this.K0;
            Bitmap bitmap = this.N0;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            paint2.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        }
        int iO = this.J0.o() - 16777216;
        Paint paint3 = this.L0;
        if (f != 1.0f) {
            iO = n23.n(iO, f);
        }
        paint3.setColor(iO);
        Bitmap bitmapK = this.J0.k(this.a);
        ez2 ez2Var = this.O0;
        if (f != 1.0f) {
            ez2Var.q(n23.c(bitmapK, f));
        } else {
            ez2Var.q(bitmapK);
        }
        this.M0 = this.e + (this.J0.s() * this.f);
        this.O0.s(this.d, this.e);
        this.R0.setAlpha((int) ((1.0f - f) * 255.0f));
    }

    private void s0() {
        boolean z = this.s0 == 3;
        if (z) {
            r0();
            if (this.H2 == null) {
                this.H2 = n23.t("outside/drive.png");
            }
        } else {
            v0();
            if (this.I2 == null) {
                this.I2 = n23.t("outside/skate.png");
            }
        }
        this.J2.q(z ? this.H2 : this.I2);
        ez2 ez2Var = this.J2;
        ez2Var.s(this.d, (this.c - (this.f * 30.0f)) - ez2Var.h);
        this.K2.o(App.X1(z ? xz1.w0 : xz1.O5));
        this.K2.l(this.d, this.c - (this.f * 10.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void u0(boolean z) {
        if (this.j.z) {
            this.m1 = false;
            v0();
        } else {
            this.m1 = true;
            int i = this.s0;
            ut1 ut1Var = this.G0;
            if (i == 1) {
                ut1Var.n = this.T1;
                ut1Var.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                if (z) {
                    ut1Var.f = this.d;
                }
                ut1Var.g = this.U1;
                ut1Var.l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2 ez2Var = this.W1;
                ez2Var.m = this.d - ez2Var.g;
                ez2Var.n = this.X1 - ez2Var.h;
                ez2Var.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var.B = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var.y = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var.x = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var.w = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var.u = 1.0f;
                ez2Var.s = 1.0f;
                int iD = this.I1.k.d();
                this.n1.o(App.X1(xz1.q2) + ": " + iD);
                float f = 100.0f;
                if (iD >= 10) {
                    if (iD >= 20) {
                        if (iD < 30) {
                            f = 80.0f;
                        } else if (iD >= 40) {
                            f = 90.0f;
                        }
                    }
                }
                float f2 = f * this.f;
                float fRandom = (float) (this.K1 + (Math.random() * ((this.M1 - this.K1) - f2)));
                this.N1 = fRandom;
                this.O1 = fRandom + f2;
                if (iD < 5) {
                    this.P1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                } else if (iD < 10) {
                    this.P1 = 1.0f;
                } else if (iD < 15) {
                    this.P1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                } else if (iD < 20) {
                    this.P1 = 1.0f;
                } else if (iD < 25) {
                    this.P1 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                } else if (iD < 30) {
                    this.P1 = 1.0f;
                } else if (iD < 40) {
                    this.P1 = 2.0f;
                } else {
                    this.P1 = 3.0f;
                }
                this.P1 *= this.f;
                if (Math.random() < 0.5d) {
                    this.P1 = -this.P1;
                }
            } else {
                ut1Var.n = this.v2;
                ut1Var.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ut1Var.f = this.d + ((Math.random() < 0.5d ? 1 : -1) * (this.h2.g - this.n2));
                ut1 ut1Var2 = this.G0;
                ut1Var2.g = (this.p2 - this.m2) - ut1Var2.o(this.v2);
                this.G0.l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2 ez2Var2 = this.z2;
                ez2Var2.m = this.d - ez2Var2.g;
                ez2Var2.n = this.B2 - ez2Var2.h;
                ez2Var2.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var2.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var2.B = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var2.y = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var2.x = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var2.w = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var2.u = 1.0f;
                ez2Var2.s = 1.0f;
                int iD2 = this.g2.k.d();
                this.n1.o(App.X1(xz1.h5) + ": " + iD2);
                this.j2.k = this.r2 + (((float) Math.random()) * ((this.s2 - this.r2) - this.t2));
                ez2 ez2Var3 = this.j2;
                float f3 = (this.p2 - this.l2) - ez2Var3.h;
                ez2Var3.l = f3;
                ez2 ez2Var4 = this.k2;
                ez2Var4.k = ez2Var3.k;
                ez2Var4.l = f3;
                if (iD2 < 50) {
                    this.u2 = iD2 / 6.0f;
                } else {
                    this.u2 = 8.33f;
                }
                this.u2 *= this.f;
                if (Math.random() < 0.5d) {
                    this.u2 = -this.u2;
                }
            }
        }
        this.r1 = false;
        this.q1 = false;
        this.o1 = false;
        this.t1 = false;
        this.s1 = false;
        this.u1 = false;
        this.v1 = false;
        this.w1 = true;
        this.H1 = false;
        this.G1 = false;
        this.G0.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // defpackage.g33
    public boolean A(int i, float f, float f2) {
        if (!super.A(i, f, f2) && this.b0 == null) {
            if (this.U0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                I(new el2(this.a, this.j, this, (j60) null, this.G0));
            } else if (this.S0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                I(new ir1(this.a, this.j, this, null));
            } else if (this.C0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                E0();
            } else if (this.D0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                G0();
            } else if (this.r0 && this.E0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                F0();
            } else if (this.r0 && this.F0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                H0();
            } else if (this.A0.k(f, f2, false)) {
                this.a.m.d(ap2.x);
                this.G0.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                this.G0.R();
                this.L2.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                this.L2.f();
                I(new r80(this.a, this.j, this));
                dz2 dz2Var = this.z0;
                float f3 = dz2Var.b;
                dz2Var.b = this.f * 15.0f;
                dz2Var.h(Paint.Align.LEFT);
                E();
                dz2 dz2Var2 = this.Y;
                float f4 = this.b;
                dz2 dz2Var3 = this.z0;
                dz2Var2.l(f4 - dz2Var3.b, dz2Var3.c);
                this.Y.h(Paint.Align.RIGHT);
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) this.b, (int) this.c, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    b(canvas, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    this.Y.c(canvas);
                    this.z0.c(canvas);
                    I(new ik1(this.a, this.j, this, bitmapCreateBitmap));
                } catch (OutOfMemoryError unused) {
                    this.a.e4("Oups, not enough memory! Try again");
                }
                dz2 dz2Var4 = this.z0;
                dz2Var4.b = f3;
                dz2Var4.h(Paint.Align.CENTER);
            } else {
                int i2 = this.l0;
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                if (i2 == 5) {
                                    if (this.J2.k(f, f2, false)) {
                                        this.a.m.d(ap2.B);
                                        if (this.s0 == 3) {
                                            AppView.n(this.j.K.g(21), this.j);
                                        } else {
                                            I(new vo0(this.a, this.j, this, (j60) null, new ArrayList(Arrays.asList(17, 22))));
                                        }
                                    } else if (this.B0.k(f, f2, false)) {
                                        this.a.m.d(ap2.B);
                                        this.a.S3(xz1.i2, xz1.j2, true);
                                    }
                                }
                            } else if (this.j.z && this.X0.k(f, f2, false)) {
                                this.a.m.d(ap2.B);
                                AppView.p(5, this.j, null);
                            } else if (this.B0.k(f, f2, false)) {
                                this.a.m.d(ap2.B);
                                do0 do0Var = this.s0 == 1 ? this.I1 : this.g2;
                                I(do0Var.v().s(this.a, this.j, this, do0Var, null));
                            }
                        } else if (this.B0.k(f, f2, false)) {
                            this.a.m.d(ap2.B);
                            this.a.S3(xz1.k2, xz1.l2, true);
                        }
                    } else if (this.M2.k(f, f2, false)) {
                        this.a.m.d(ap2.B);
                        AppView.n(this.j.K.g(24), this.j);
                    } else if (this.B0.k(f, f2, false)) {
                        this.a.m.d(ap2.B);
                        this.a.S3(xz1.e4, xz1.j4, true);
                    }
                } else if (this.X0.k(f, f2, false)) {
                    this.a.m.d(ap2.B);
                    AppView.p(this.j.e(), this.j, null);
                } else if (this.B0.k(f, f2, false)) {
                    this.a.m.d(ap2.B);
                    this.a.S3(xz1.B2, xz1.C2, true);
                }
            }
        }
        return true;
    }

    public void A0(tp0 tp0Var) {
        this.J1.q(tp0Var.k(this.a));
        ez2 ez2Var = this.J1;
        ez2Var.x(this.d - ez2Var.g, (this.c * 0.7f) - ez2Var.f);
        ez2 ez2Var2 = this.J1;
        float f = ez2Var2.l + ez2Var2.f;
        this.Q1 = f;
        this.U1 = (f + (this.f * 10.0f)) - this.G0.o(this.T1);
    }

    @Override // defpackage.g33
    public void B(int i, float f, float f2) {
        ez2 ez2Var;
        if (this.l0 != 4 || !this.m1 || !this.q1) {
            this.G0.z(f, f2);
            this.L2.e(f, f2);
        }
        if (this.b0 != null || (ez2Var = this.O2) == null || ez2Var != this.d1 || f2 >= this.l1) {
            return;
        }
        float f3 = this.k1;
        zp2 zp2Var = this.j;
        if (f > f3) {
            if (zp2Var.t) {
                e0();
                if (this.G0.P(this)) {
                    ut1 ut1Var = this.G0;
                    d(ut1Var.d, ut1Var.e);
                    P();
                    this.a.m.d(ap2.A);
                    this.G0.a();
                    return;
                }
                return;
            }
            return;
        }
        if (zp2Var.B) {
            e0();
            boolean z = this.c1;
            this.c1 = !z;
            if (z) {
                return;
            }
            ArrayList arrayList = this.b1;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((bp0) obj).J();
            }
            if (((bp0) this.b1.get(0)).T) {
                return;
            }
            this.j.D(this, false);
            d(((bp0) this.b1.get(2)).i(), ((bp0) this.b1.get(2)).j());
            P();
            this.a.m.d(ap2.A);
        }
    }

    public void B0(cr1 cr1Var) {
        this.S0.q(cr1Var.k(this.a));
        ez2 ez2Var = this.S0;
        float f = this.f;
        ez2Var.x(15.0f * f, (this.c - (f * 30.0f)) - ez2Var.f);
    }

    @Override // defpackage.g33
    public boolean C(int i, float f, float f2) {
        ez2 ez2Var;
        if (!super.C(i, f, f2) && (ez2Var = this.O2) != null) {
            ez2 ez2Var2 = this.d1;
            if (ez2Var == ez2Var2) {
                ez2Var2.m = this.f1;
                ez2Var2.n = this.g1;
            }
            this.O2 = null;
        }
        if (this.l0 != 4 || !this.m1 || (!this.q1 && this.s0 != 2)) {
            this.G0.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        int i2 = this.l0;
        if (i2 != 2 && i2 != 5) {
            return true;
        }
        this.L2.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        return true;
    }

    public void C0(bt1 bt1Var) {
        this.h2.q(bt1Var.l(this.a));
        this.l2 = bt1Var.w() * this.f;
        this.m2 = bt1Var.n() * this.f;
        this.n2 = bt1Var.o() * this.f;
        this.h2.s(this.d, this.c * 0.7f);
        ez2 ez2Var = this.h2;
        float f = ez2Var.l + ez2Var.f;
        this.p2 = f;
        this.q2 = f - this.l2;
        float f2 = ez2Var.k + (this.n2 * 2.0f);
        this.r2 = f2;
        this.s2 = this.b - f2;
        this.i2.q(bt1Var.s(this.a));
        ez2 ez2Var2 = this.i2;
        ez2 ez2Var3 = this.h2;
        ez2Var2.k = ez2Var3.k;
        ez2Var2.l = ez2Var3.l;
    }

    public void D0(p62 p62Var) {
        this.J0 = p62Var;
        q0();
    }

    public void E0() {
        int i = this.l0;
        this.m0 = i;
        if (i == 1) {
            I0(2, 0);
        } else if (i == 2) {
            I0(3, 0);
        } else if (i == 3) {
            I0(4, this.a.w);
        } else if (i == 4) {
            I0(5, this.a.x);
        } else if (i == 5) {
            I0(1, 0);
        }
        this.n0 = this.l0;
        float f = this.b;
        this.q0 = f;
        this.p0 = true;
        this.o0 = true;
        if (this.w0) {
            this.w0 = false;
            if (this.x0) {
                f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            this.y0 = f;
        }
    }

    @Override // defpackage.g33
    public void F() {
        super.F();
        this.M0 = this.e + (this.J0.s() * this.f);
        this.O0.s(this.d, this.e);
        this.W0.c(this.d, this.c * 0.75f);
        RectF rectF = this.Q0;
        rectF.right = this.b;
        float f = this.W0.q;
        float f2 = this.f;
        float f3 = f - (45.0f * f2);
        rectF.top = f3;
        rectF.bottom = f3 + (100.0f * f2);
        this.Z0.x(f2 * 25.0f, this.c * 0.73f);
        float fJ = this.Z0.j();
        ArrayList arrayList = this.b1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bp0) obj).M(this.Z0.k, fJ);
        }
        float f4 = this.f;
        float f5 = 85.0f * f4;
        float f6 = f4 * 15.0f;
        this.A0.x(f6, f5);
        ez2 ez2Var = this.B0;
        ez2Var.x((this.b - this.A0.k) - ez2Var.e, f5);
        ez2 ez2Var2 = this.D0;
        ez2 ez2Var3 = this.A0;
        ez2Var2.x(ez2Var3.k + ez2Var3.e + f6, f5);
        ez2 ez2Var4 = this.C0;
        ez2Var4.x((this.B0.k - f6) - ez2Var4.e, f5);
        dz2 dz2Var = this.z0;
        ez2 ez2Var5 = this.D0;
        float f7 = ez2Var5.k;
        float f8 = ez2Var5.e;
        dz2Var.l(f7 + f8 + ((this.C0.k - (f7 + f8)) / 2.0f), this.f * 124.0f);
        this.F0.x(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.e);
        ez2 ez2Var6 = this.E0;
        ez2Var6.x(this.b - ez2Var6.e, this.F0.l);
        float f9 = this.c;
        float f10 = this.f;
        float f11 = f9 - (f10 * 10.0f);
        float f12 = f11 - (20.0f * f10);
        ez2 ez2Var7 = this.S0;
        ez2Var7.x(f10 * 15.0f, f12 - ez2Var7.f);
        this.T0.l(this.S0.k, f11);
        ez2 ez2Var8 = this.U0;
        ez2Var8.x((this.b - (this.f * 15.0f)) - ez2Var8.e, f12 - ez2Var8.f);
        this.V0.l(this.b - (this.f * 15.0f), f11);
        ez2 ez2Var9 = this.X0;
        ez2Var9.x(this.d - ez2Var9.g, f12 - ez2Var9.f);
        this.Y0.l(this.d, f11);
        float f13 = this.d;
        ez2 ez2Var10 = this.d1;
        float f14 = f13 - ez2Var10.g;
        this.f1 = f14;
        float f15 = f12 - ez2Var10.f;
        this.g1 = f15;
        ez2Var10.x(f14, f15);
        this.e1.l(this.d, f11);
        this.k1 = (this.b * 0.8f) - (this.G0.o(this.H0) * 0.8f);
        this.l1 = this.c * 0.6f;
        for (int i2 = 0; i2 < this.h1; i2++) {
            this.i1[i2].l = this.c;
        }
        this.n1.l(this.d, this.c - (this.f * 10.0f));
        float f16 = this.c;
        this.x1 = f16 - (this.f * 80.0f);
        ez2 ez2Var11 = this.J1;
        ez2Var11.x(this.d - ez2Var11.g, (f16 * 0.7f) - ez2Var11.f);
        ez2 ez2Var12 = this.J1;
        float f17 = ez2Var12.l + ez2Var12.f;
        this.Q1 = f17;
        this.U1 = (f17 + (this.f * 10.0f)) - this.G0.o(this.T1);
        float f18 = this.f;
        float f19 = 16.0f * f18;
        ez2 ez2Var13 = this.J1;
        float f20 = ez2Var13.k;
        this.K1 = f20 + f19;
        this.M1 = (f20 + ez2Var13.e) - f19;
        float f21 = ez2Var13.l;
        this.L1 = f19 + f21;
        this.R1.l(this.d, f21 - (f18 * 10.0f));
        float f22 = this.x1;
        this.X1 = f22;
        this.W1.s(this.d, f22);
        this.h2.s(this.d, this.c * 0.7f);
        ez2 ez2Var14 = this.h2;
        float f23 = ez2Var14.l;
        float f24 = ez2Var14.f + f23;
        this.p2 = f24;
        this.q2 = f24 - this.l2;
        float f25 = ez2Var14.k;
        float f26 = (this.n2 * 2.0f) + f25;
        this.r2 = f26;
        this.s2 = this.b - f26;
        ez2 ez2Var15 = this.i2;
        ez2Var15.k = f25;
        ez2Var15.l = f23;
        float f27 = this.x1;
        this.B2 = f27;
        this.z2.s(this.d, f27);
        this.E2.l(this.d, this.c - (this.f * 10.0f));
        this.F2.i(this.d, this.c * 0.76f);
        this.G2.x(this.b * 0.32f, this.F2.h);
        t0();
        ez2 ez2Var16 = this.M2;
        ez2Var16.s(this.d, f12 - ez2Var16.h);
        this.N2.l(this.d, this.c - (this.f * 10.0f));
        int i3 = this.l0;
        if (i3 == 4) {
            u0(true);
        } else if (i3 == 5) {
            s0();
        } else {
            v0();
        }
    }

    public void G0() {
        int i = this.l0;
        this.n0 = i;
        if (i == 1) {
            I0(5, this.a.x);
        } else if (i == 2) {
            I0(1, 0);
        } else if (i == 3) {
            I0(2, 0);
        } else if (i == 4) {
            I0(3, 0);
        } else if (i == 5) {
            I0(4, this.a.w);
        }
        this.m0 = this.l0;
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.q0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.p0 = false;
        this.o0 = true;
        if (this.w0) {
            this.w0 = false;
            if (!this.x0) {
                f = this.b;
            }
            this.y0 = f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void I0(int i, int i2) {
        if (i == this.l0 && i2 == this.s0) {
            return;
        }
        this.l0 = i;
        this.G0.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.L2.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        J0(i2);
        if (i == 1) {
            v0();
            this.r0 = false;
        } else if (i == 2) {
            v0();
            t0();
            this.r0 = false;
        } else if (i != 3) {
            if (i == 4) {
                u0(true);
                this.r0 = true;
            } else if (i == 5) {
                s0();
                this.r0 = true;
            }
        }
        this.z0.o(j0(i));
    }

    @Override // defpackage.g33
    public void K(double d) {
        super.K(d);
        if (d > this.P0) {
            this.P0 = 60.0d + d;
            q0();
        }
        if (this.o0) {
            boolean z = this.p0;
            float f = this.q0;
            if (z) {
                float f2 = f - (f / 5.0f);
                this.q0 = f2;
                if (((int) f2) == 0) {
                    this.o0 = false;
                }
            } else {
                float f3 = this.b;
                this.q0 = f + ((f3 - f) / 5.0f);
                if (((int) (r7 + 1.0f)) == f3) {
                    this.o0 = false;
                }
            }
        } else if (this.w0) {
            boolean z2 = this.x0;
            float f4 = this.y0;
            if (z2) {
                float f5 = f4 - (f4 / 5.0f);
                this.y0 = f5;
                if (((int) f5) == 0) {
                    this.w0 = false;
                }
            } else {
                float f6 = this.b;
                this.y0 = f4 + ((f6 - f4) / 5.0f);
                if (((int) (r7 + 1.0f)) == f6) {
                    this.w0 = false;
                }
            }
        }
        this.G0.o0(d);
        this.G0.q0();
        this.G0.p0();
        int i = this.l0;
        boolean z3 = true;
        if (i == 1) {
            this.G0.t0();
            this.G0.v0();
            return;
        }
        if (i == 2) {
            this.G0.t0();
            this.G0.v0();
            this.L2.s(d);
            return;
        }
        if (i == 3) {
            this.G0.t0();
            this.G0.v0();
            ArrayList arrayList = this.b1;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((bp0) obj).O(d);
            }
            ez2 ez2Var = this.d1;
            zp2 zp2Var = this.j;
            if (!zp2Var.t && !zp2Var.B) {
                z3 = false;
            }
            ez2Var.p(Boolean.valueOf(z3));
            this.d1.B(d);
            this.d1.C();
            for (int i3 = 0; i3 < this.h1; i3++) {
                ez2 ez2Var2 = this.i1[i3];
                if (ez2Var2.l < this.c) {
                    ez2Var2.C();
                }
            }
            return;
        }
        if (i != 4) {
            if (i != 5) {
                return;
            }
            this.G0.t0();
            this.G0.v0();
            if (this.s0 == 3) {
                this.L2.s(d);
                return;
            }
            return;
        }
        int i4 = this.s0;
        boolean z4 = this.o1;
        if (i4 != 1) {
            if (z4 || this.w1) {
                this.G0.t0();
                this.G0.v0();
                this.z2.C();
                this.z2.D();
                this.z2.E();
                if (this.m1) {
                    float f7 = this.u2;
                    if (f7 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        ez2 ez2Var3 = this.j2;
                        float f8 = ez2Var3.k + f7;
                        ez2Var3.k = f8;
                        this.k2.k = f8;
                        float f9 = ez2Var3.k;
                        if (f9 <= this.r2) {
                            this.u2 = Math.abs(f7);
                        } else if (f9 + this.t2 >= this.s2) {
                            this.u2 = -Math.abs(f7);
                        }
                    }
                    this.G0.z(this.j2.i(), this.j2.j());
                }
                if (!this.w1 || d <= this.C1) {
                    return;
                }
                this.o1 = true;
                this.w1 = false;
                return;
            }
            if (this.q1) {
                this.j.x();
                this.G0.t0();
                ut1 ut1Var = this.G0;
                if (ut1Var.i == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    ut1Var.v0();
                } else {
                    ut1Var.u0();
                }
                ez2 ez2Var4 = this.z2;
                if (ez2Var4.p != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || ez2Var4.q != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    ez2Var4.C();
                }
                float fI = this.z2.i();
                float fJ = this.z2.j();
                if (this.r1) {
                    this.z2.E();
                    if (this.t1 || this.s1) {
                        float f10 = this.C2;
                        ez2 ez2Var5 = this.z2;
                        if (fJ < f10) {
                            ez2Var5.q += this.o2;
                        } else {
                            ez2Var5.q -= this.o2;
                        }
                    }
                    this.z2.C();
                    if (d > this.F1) {
                        u0(false);
                        this.C1 = d + 0.3d;
                        this.r0 = true;
                    }
                } else {
                    float f11 = this.C2;
                    if (fJ > f11) {
                        float f12 = (((fJ - f11) * 0.5f) / (this.B2 - f11)) + 0.5f;
                        this.z2.z(f12, f12);
                    }
                    if (d > this.E1) {
                        this.E1 = d + 999.0d;
                        n0(fI, fJ);
                    }
                    float f13 = this.u2;
                    if (f13 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        ez2 ez2Var6 = this.j2;
                        float f14 = ez2Var6.k + f13;
                        ez2Var6.k = f14;
                        this.k2.k = f14;
                        float f15 = ez2Var6.k;
                        if (f15 <= this.r2) {
                            this.u2 = Math.abs(f13);
                        } else if (f15 + this.t2 >= this.s2) {
                            this.u2 = -Math.abs(f13);
                        }
                    }
                    if (fJ < this.C2 || d > this.F1) {
                        ez2 ez2Var7 = this.z2;
                        ez2Var7.x = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        ez2Var7.w = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        if (fI > this.s2 || fI <= this.r2) {
                            this.v1 = true;
                        } else if (this.y2) {
                            this.t1 = true;
                            this.g2.k.e();
                            this.g2.n.e();
                            this.j.D.l.e();
                            d(fI, fJ);
                            P();
                            int iD = this.g2.k.d();
                            if (iD > this.g2.l.d()) {
                                this.g2.l.g(iD);
                                this.g2.m.g(285);
                                this.j.v0.c(660, this);
                                this.j.c = true;
                            }
                            this.n1.o(App.X1(xz1.h5) + ": " + iD);
                            this.a.m.d(ap2.p);
                            this.a.h.h.a(this.g2, iD);
                        } else {
                            this.s1 = true;
                        }
                        if (this.t1) {
                            ez2 ez2Var8 = this.z2;
                            float f16 = this.D2;
                            ez2Var8.u = f16;
                            ez2Var8.s = f16;
                            ez2Var8.s(fI, this.q2 + (this.f * 2.0f));
                            ez2 ez2Var9 = this.z2;
                            ez2Var9.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            ez2Var9.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        } else if (this.s1) {
                            ez2 ez2Var10 = this.z2;
                            float f17 = this.D2;
                            ez2Var10.u = f17;
                            ez2Var10.s = f17;
                            ez2Var10.s(fI, this.q2 + (this.f * 2.0f));
                            ez2 ez2Var11 = this.z2;
                            ez2Var11.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            ez2Var11.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        } else if (this.v1) {
                            ez2 ez2Var12 = this.z2;
                            float f18 = this.D2 - 0.05f;
                            ez2Var12.u = f18;
                            ez2Var12.s = f18;
                            ez2Var12.m = ez2Var12.k + (ez2Var12.p * 5.0f);
                            ez2Var12.n = ez2Var12.l + (ez2Var12.q * 3.0f);
                            ez2Var12.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            ez2Var12.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        }
                        if (!this.t1) {
                            this.g2.k.g(0);
                        }
                        this.r1 = true;
                        this.F1 = d + 1.2d;
                    }
                }
                if (!this.G1) {
                    if (this.H1) {
                        ut1 ut1Var2 = this.G0;
                        if (ut1Var2.e < this.w2) {
                            ut1Var2.i += this.o2;
                            return;
                        } else {
                            ut1Var2.i -= this.o2;
                            return;
                        }
                    }
                    return;
                }
                ut1 ut1Var3 = this.G0;
                float f19 = ut1Var3.e;
                float f20 = this.w2;
                if (f19 < f20) {
                    ut1Var3.i += this.x2;
                    ut1Var3.z(this.j2.i(), this.j2.j());
                    return;
                }
                if (this.y2) {
                    boolean z5 = this.r1;
                    ut1Var3.e = f20 + (z5 ? fJ - this.C2 : this.f * 2.0f);
                    ut1Var3.i = z5 ? this.z2.q : 0.0f;
                    ut1Var3.a();
                } else {
                    ut1Var3.e = f20 + (this.f * 2.0f);
                    ut1Var3.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    this.a.m.d(Math.random() < 0.5d ? ap2.M : ap2.N);
                }
                ut1 ut1Var4 = this.G0;
                ut1Var4.l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ut1Var4.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                this.G1 = false;
                this.H1 = true;
                return;
            }
            return;
        }
        if (z4 || this.w1) {
            this.G0.t0();
            this.G0.v0();
            this.W1.C();
            this.W1.D();
            this.W1.E();
            if (this.m1) {
                float f21 = this.P1;
                if (f21 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    float f22 = this.N1 + f21;
                    this.N1 = f22;
                    float f23 = this.O1 + f21;
                    this.O1 = f23;
                    if (f22 <= this.K1) {
                        this.P1 = Math.abs(f21);
                    } else if (f23 >= this.M1) {
                        this.P1 = -Math.abs(f21);
                    }
                }
            }
            if (!this.w1 || d <= this.C1) {
                return;
            }
            this.o1 = true;
            this.w1 = false;
            return;
        }
        if (this.q1) {
            this.j.x();
            this.G0.t0();
            ut1 ut1Var5 = this.G0;
            if (ut1Var5.i == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ut1Var5.v0();
            } else {
                ut1Var5.u0();
            }
            ez2 ez2Var13 = this.W1;
            if (ez2Var13.p != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || ez2Var13.q != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ez2Var13.C();
            }
            float fI2 = this.W1.i();
            float fJ2 = this.W1.j();
            ez2 ez2Var14 = this.W1;
            if (ez2Var14.B != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ez2Var14.D();
            }
            ut1 ut1Var6 = this.G0;
            if (ut1Var6.e < this.U1) {
                ut1Var6.i += this.V1;
            } else if (ut1Var6.i != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ut1Var6.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            if (this.r1) {
                this.W1.E();
                ez2 ez2Var15 = this.W1;
                ez2Var15.q += this.c2;
                ez2Var15.a(0.99f);
                ez2 ez2Var16 = this.W1;
                if (ez2Var16.l > this.b2) {
                    float f24 = ez2Var16.q;
                    if (f24 > this.c2) {
                        ez2Var16.q = -Math.abs(f24);
                        p0(d);
                    }
                }
                if (this.s1) {
                    float f25 = this.a2;
                    if (fI2 + f25 > this.M1) {
                        ez2 ez2Var17 = this.W1;
                        ez2Var17.p = -Math.abs(ez2Var17.p);
                        p0(d);
                    } else if (fI2 - f25 < this.K1) {
                        ez2 ez2Var18 = this.W1;
                        ez2Var18.p = Math.abs(ez2Var18.p);
                        p0(d);
                    }
                    if (fJ2 - this.a2 < this.L1) {
                        ez2 ez2Var19 = this.W1;
                        ez2Var19.q = Math.abs(ez2Var19.q);
                        p0(d);
                    }
                }
                if (d > this.F1) {
                    u0(false);
                    this.C1 = d + 0.3d;
                    this.r0 = true;
                    return;
                }
                return;
            }
            ut1Var6.z(fI2, fJ2);
            float f26 = this.Y1;
            if (fJ2 > f26) {
                float f27 = (((fJ2 - f26) * 0.5f) / (this.X1 - f26)) + 0.5f;
                this.W1.z(f27, f27);
            }
            if (d > this.E1) {
                this.E1 = d + 999.0d;
                Y(true, fI2, fJ2);
            }
            float f28 = this.P1;
            if (f28 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                float f29 = this.N1 + f28;
                this.N1 = f29;
                float f30 = this.O1 + f28;
                this.O1 = f30;
                if (f29 <= this.K1) {
                    this.P1 = Math.abs(f28);
                } else if (f30 >= this.M1) {
                    this.P1 = -Math.abs(f28);
                }
            }
            if (fJ2 < this.Y1 || d > this.F1) {
                ez2 ez2Var20 = this.W1;
                ez2Var20.x = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var20.w = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2 ez2Var21 = this.J1;
                float f31 = ez2Var21.k;
                if (fI2 > ez2Var21.e + f31) {
                    this.v1 = true;
                } else if (fI2 > this.M1) {
                    this.u1 = true;
                } else if (fI2 > this.K1) {
                    if (fJ2 > this.Q1) {
                        this.v1 = true;
                    } else if (fJ2 > this.L1) {
                        if (fI2 < this.N1 || fI2 > this.O1) {
                            this.u1 = true;
                            ut1 ut1Var7 = this.G0;
                            if (ez2Var20.d(ut1Var7.d, ut1Var7.e) > this.G0.o(this.T1)) {
                                Y(false, fI2, fJ2);
                                ez2 ez2Var22 = this.W1;
                                ez2Var22.p = (this.G0.d > fI2 ? -1 : 1) * 2.0f * Math.abs(ez2Var22.p);
                            }
                        } else {
                            this.s1 = true;
                            this.I1.k.e();
                            this.I1.n.e();
                            this.j.D.l.e();
                            d(fI2, fJ2);
                            P();
                            int iD2 = this.I1.k.d();
                            if (iD2 > this.I1.l.d()) {
                                this.I1.l.g(iD2);
                                this.I1.m.g(285);
                                this.j.v0.c(630, this);
                                this.j.c = true;
                            }
                            this.n1.o(App.X1(xz1.q2) + ": " + iD2);
                            this.G0.a();
                            this.a.m.d(ap2.p);
                            this.a.h.h.a(this.I1, iD2);
                        }
                    } else if (fJ2 > ez2Var21.l) {
                        this.u1 = true;
                    } else {
                        this.v1 = true;
                    }
                } else if (fI2 > f31) {
                    this.u1 = true;
                } else {
                    this.v1 = true;
                }
                boolean z6 = this.s1;
                if (z6) {
                    ez2 ez2Var23 = this.W1;
                    ez2Var23.u = 0.5f;
                    ez2Var23.s = 0.5f;
                    float f32 = this.Q1;
                    float f33 = this.g;
                    this.b2 = f32 - (25.0f * f33);
                    ez2Var23.q *= this.f / f33;
                } else if (this.u1) {
                    ez2 ez2Var24 = this.W1;
                    ez2Var24.u = 0.6f;
                    ez2Var24.s = 0.6f;
                    this.b2 = this.Q1 + (this.g * 50.0f);
                    ez2Var24.q = -ez2Var24.q;
                } else if (this.v1) {
                    ez2 ez2Var25 = this.W1;
                    ez2Var25.u = 0.4f;
                    ez2Var25.s = 0.4f;
                    ez2 ez2Var26 = this.J1;
                    this.b2 = ez2Var26.l + ez2Var26.h;
                }
                this.b2 -= this.W1.f * this.Z1;
                if (!z6) {
                    this.I1.k.g(0);
                }
                this.r1 = true;
                this.F1 = d + 1.0d;
            }
        }
    }

    public void K0() {
        r0();
    }

    @Override // defpackage.g33
    public void b(Canvas canvas, float f) {
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.M0, this.K0);
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.M0, this.b, this.c, this.L0);
        this.O0.f(canvas);
        canvas.drawOval(this.Q0, this.R0);
        int i = this.l0;
        boolean z = true;
        if (i == 1) {
            b0(canvas);
            this.G0.d(canvas);
            Z(canvas);
            this.X0.f(canvas);
            this.Y0.c(canvas);
        } else if (i != 2) {
            if (i == 3) {
                b0(canvas);
                this.G0.d(canvas);
                Z(canvas);
                for (int i2 = 0; i2 < this.h1; i2++) {
                    ez2 ez2Var = this.i1[i2];
                    if (ez2Var.l < this.c) {
                        ez2Var.g(canvas, f);
                    }
                }
                this.d1.f(canvas);
                this.e1.c(canvas);
            } else if (i == 4) {
                if (this.s0 != 1) {
                    if (!this.o0 && !this.w0) {
                        z = false;
                    }
                    if (this.o1 || this.w1) {
                        b0(canvas);
                        if (!z) {
                            this.i2.f(canvas);
                        }
                        if (this.m1) {
                            if (!z) {
                                this.j2.f(canvas);
                                this.k2.f(canvas);
                            }
                            this.z2.g(canvas, f);
                            this.n1.c(canvas);
                        } else {
                            this.X0.f(canvas);
                            this.E2.c(canvas);
                        }
                        this.G0.d(canvas);
                    } else if (this.t1) {
                        b0(canvas);
                        if (!z) {
                            this.i2.f(canvas);
                        }
                        this.z2.g(canvas, f);
                        this.n1.c(canvas);
                        this.G0.d(canvas);
                    } else {
                        b0(canvas);
                        if (this.H1) {
                            this.G0.d(canvas);
                            if (!z) {
                                this.i2.f(canvas);
                            }
                        } else {
                            if (!z) {
                                this.j2.f(canvas);
                            }
                            this.G0.d(canvas);
                            if (!z) {
                                this.i2.f(canvas);
                                this.k2.f(canvas);
                            }
                        }
                        this.z2.g(canvas, f);
                        this.n1.c(canvas);
                    }
                } else if (this.o1 || this.w1) {
                    b0(canvas);
                    this.G0.d(canvas);
                    if (this.m1) {
                        this.W1.g(canvas, f);
                        this.n1.c(canvas);
                    } else {
                        this.X0.f(canvas);
                        this.E2.c(canvas);
                    }
                } else if (!this.r1 || this.u1) {
                    b0(canvas);
                    this.G0.d(canvas);
                    this.W1.g(canvas, f);
                    this.n1.c(canvas);
                } else if (this.s1) {
                    b0(canvas);
                    this.R1.c(canvas);
                    this.W1.g(canvas, f);
                    this.n1.c(canvas);
                    this.G0.d(canvas);
                } else {
                    this.W1.g(canvas, f);
                    this.n1.c(canvas);
                    b0(canvas);
                    this.G0.d(canvas);
                }
                Z(canvas);
            } else if (i == 5) {
                if (this.s0 == 3) {
                    this.G0.d(canvas);
                    b0(canvas);
                } else {
                    b0(canvas);
                    this.G0.d(canvas);
                }
                this.J2.f(canvas);
                this.K2.c(canvas);
                Z(canvas);
            }
        } else {
            b0(canvas);
            this.G0.d(canvas);
            this.M2.f(canvas);
            this.N2.c(canvas);
            Z(canvas);
        }
        if (this.b0 == null) {
            this.z0.c(canvas);
            this.D0.f(canvas);
            this.C0.f(canvas);
            if (this.r0) {
                this.F0.f(canvas);
                this.E0.f(canvas);
            }
            this.A0.f(canvas);
            this.B0.f(canvas);
        }
        super.b(canvas, f);
    }

    public fq f0() {
        return this.F2;
    }

    @Override // defpackage.g33
    public int g() {
        return 5;
    }

    public ep1 g0() {
        return this.L2;
    }

    public ut1 h0() {
        return this.G0;
    }

    public int i0() {
        int i = this.k0;
        return i != 0 ? i : this.l0;
    }

    public float k0() {
        return this.U0.l;
    }

    @Override // defpackage.g33
    public void l() {
        this.K0 = new Paint(1);
        this.L0 = new Paint(1);
        Paint paint = new Paint(1);
        this.R0 = paint;
        paint.setColor(-256);
        this.Q0 = new RectF(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.O0 = new ez2(null);
        this.N0 = n23.t("scenes/stars.png");
        D0(this.j.c0.b);
        dz2 dz2Var = new dz2("", 28.0f, -1, 7.0f, -16777216, this.a.z, this.f * 170.0f);
        this.z0 = dz2Var;
        Paint.Align align = Paint.Align.CENTER;
        dz2Var.h(align);
        this.A0 = new ez2(n23.t("icons/camera.png"));
        this.B0 = new ez2(n23.t("icons/help.png"));
        this.C0 = new ez2(n23.t("icons/next.png"));
        this.D0 = new ez2(n23.t("icons/prev.png"));
        this.E0 = new ez2(n23.t("icons/next_naked.png"));
        this.F0 = new ez2(n23.t("icons/prev_naked.png"));
        ez2 ez2Var = new ez2(null);
        this.S0 = ez2Var;
        ez2Var.o();
        this.T0 = new dz2(this.a.getString(xz1.k4), 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 130.0f);
        B0(this.j.M.b);
        ez2 ez2Var2 = new ez2(n23.t("shop/shop.png"));
        this.U0 = ez2Var2;
        ez2Var2.o();
        dz2 dz2Var2 = new dz2(this.a.getString(xz1.L5), 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 130.0f);
        this.V0 = dz2Var2;
        dz2Var2.h(Paint.Align.RIGHT);
        ut1 ut1Var = new ut1(this.a, this.j);
        this.G0 = ut1Var;
        this.m = ut1Var;
        this.H0 = 0.5f;
        ut1Var.g0(0.5f);
        this.W0 = new bw0(this.a, this.j);
        ez2 ez2Var3 = new ez2(n23.t("room/door.png"));
        this.X0 = ez2Var3;
        ez2Var3.o();
        dz2 dz2Var3 = new dz2(this.a.getString(xz1.N0), 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 180.0f);
        this.Y0 = dz2Var3;
        dz2Var3.h(align);
        this.Z0 = new ez2(n23.t("flowers/dirt.png"));
        this.a1 = 5;
        this.b1 = new ArrayList(this.a1);
        for (int i = 0; i < this.a1; i++) {
            ArrayList arrayList = this.b1;
            App app = this.a;
            zp2 zp2Var = this.j;
            arrayList.add(new bp0(app, zp2Var, i, zp2Var.B));
        }
        ez2 ez2Var4 = new ez2(null);
        this.d1 = ez2Var4;
        ez2Var4.o();
        dz2 dz2Var4 = new dz2(this.a.getString(xz1.b0), 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 180.0f);
        this.e1 = dz2Var4;
        dz2Var4.h(Paint.Align.CENTER);
        x0(this.j.i0.b);
        this.h1 = (int) ((AppView.m * 60.0f) / 1.667f);
        Bitmap bitmapT = n23.t("clouds/raindrop.png");
        this.i1 = new ez2[this.h1];
        for (int i2 = 0; i2 < this.h1; i2++) {
            ez2 ez2Var5 = new ez2(bitmapT);
            ez2Var5.q = this.f * 7.0f;
            this.i1[i2] = ez2Var5;
        }
        dz2 dz2Var5 = new dz2("", 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 180.0f);
        this.n1 = dz2Var5;
        Paint.Align align2 = Paint.Align.CENTER;
        dz2Var5.h(align2);
        this.I1 = this.j.K.g(15);
        this.J1 = new ez2(null);
        dz2 dz2Var6 = new dz2(App.X1(xz1.p2), 75.0f, -16711936, 10.0f, -16777216, this.a.z);
        this.R1 = dz2Var6;
        dz2Var6.h(align2);
        A0(this.j.h0.b);
        Paint paint2 = new Paint(1);
        this.S1 = paint2;
        paint2.setColor(1711341312);
        this.T1 = 0.3f;
        this.V1 = this.f * 0.5f;
        ez2 ez2Var6 = new ez2(null);
        this.W1 = ez2Var6;
        ez2Var6.o();
        w0(this.j.J.d);
        this.Z1 = 0.5f;
        this.a2 = this.f * 25.0f;
        this.c2 = this.g * 0.5f;
        this.g2 = this.j.K.g(18);
        this.h2 = new ez2(null);
        this.i2 = new ez2(null);
        C0(this.j.j0.b);
        this.o2 = this.f * 0.1f;
        this.j2 = new ez2(n23.t("pools/score back.png"));
        this.k2 = new ez2(n23.t("pools/score front.png"));
        float f = this.f;
        this.t2 = 100.0f * f;
        this.v2 = 0.27f;
        this.x2 = f * 2.5f;
        ez2 ez2Var7 = new ez2(null);
        this.z2 = ez2Var7;
        ez2Var7.o();
        y0(this.j.k0.b);
        this.D2 = 0.6f;
        this.B1 = this.f * 50.0f;
        dz2 dz2Var7 = new dz2(this.a.getString(xz1.g6), 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 180.0f);
        this.E2 = dz2Var7;
        dz2Var7.h(align2);
        this.F2 = new fq(this.a, this.j);
        zp2 zp2Var2 = this.j;
        this.G2 = new lm2(1.0f, zp2Var2.p0.d, zp2Var2.q0.d);
        this.J2 = new ez2(null);
        dz2 dz2Var8 = new dz2("", 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 180.0f);
        this.K2 = dz2Var8;
        dz2Var8.h(align2);
        this.L2 = new ep1();
        this.M2 = new ez2(n23.t("outside/walk.png"));
        dz2 dz2Var9 = new dz2(this.a.getString(xz1.v6), 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 180.0f);
        this.N2 = dz2Var9;
        dz2Var9.h(align2);
        zp2 zp2Var3 = this.j;
        zp2Var3.w = true;
        zp2Var3.A();
        this.G0.O();
        new Thread(new a()).start();
        I0(this.k0, this.t0);
    }

    public lm2 l0() {
        return this.G2;
    }

    public int m0() {
        return this.s0;
    }

    public void o0() {
        ArrayList arrayList = this.b1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bp0) obj).K();
        }
    }

    public final void r0() {
        ut1 ut1Var = this.G0;
        ut1Var.n = 0.3f;
        ut1Var.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ut1Var.f = this.F2.c();
        this.G0.g = this.F2.d();
        this.G0.l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.L2.a(this.F2.e(), this.F2.f());
        this.L2.p(0.5f);
    }

    @Override // defpackage.g33
    public boolean s(int i, float f, float f2) {
        if (!super.s(i, f, f2) && this.O2 == null) {
            int i2 = this.l0;
            boolean z = false;
            if (i2 != 3) {
                if (i2 == 4 && this.m1 && this.o1) {
                    this.y1 = f;
                    this.z1 = f2;
                    if (Math.abs(this.d - f) <= this.A1 && Math.abs(this.x1 - f2) <= this.B1) {
                        z = true;
                    }
                    this.p1 = z;
                }
            } else if (this.d1.k(f, f2, false)) {
                this.O2 = this.d1;
            }
        }
        return true;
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
                G0();
                this.a.m.d(ap2.B);
                return true;
            }
            if (f5 >= (-f6)) {
                return true;
            }
            E0();
            this.a.m.d(ap2.B);
            return true;
        }
        if (!this.r0 || f2 >= this.c * 0.7d) {
            return true;
        }
        float f7 = f3 - f;
        float f8 = this.d;
        if (f7 > f8) {
            H0();
            this.a.m.d(ap2.B);
            return true;
        }
        if (f7 >= (-f8)) {
            return true;
        }
        F0();
        this.a.m.d(ap2.B);
        return true;
    }

    public final void t0() {
        this.L2.n(this.b * 0.35f, this.c * 0.76f);
        this.L2.p(1.0f);
    }

    @Override // defpackage.g33
    public void u() {
        this.a.m.d(ap2.B);
        j60 j60Var = this.b0;
        if (j60Var == null) {
            AppView.p(this.j.e(), this.j, null);
            return;
        }
        j60 j60Var2 = j60Var.f;
        if (j60Var2 != null) {
            I(j60Var2);
        } else {
            j();
        }
    }

    @Override // defpackage.g33
    public void v() {
        j60 j60Var = this.b0;
        if (j60Var == null || !(j60Var instanceof ak2)) {
            this.a.m.d(ap2.B);
            I(new ak2(this.a, this.j, this, this.b0));
        }
    }

    public final void v0() {
        ut1 ut1Var = this.G0;
        float f = this.H0;
        ut1Var.n = f;
        ut1Var.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ut1Var.f = this.b * 0.8f;
        ut1Var.g = (this.c * 0.8f) - ut1Var.o(f);
        this.G0.l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public void w0(gk gkVar) {
        fk fkVarV = gkVar.v();
        float fI = this.W1.i();
        float fJ = this.W1.j();
        this.W1.q(fkVarV.o());
        this.W1.s(fI, fJ);
        this.f2 = fkVarV.r();
        this.d2 = fkVarV.s();
    }

    @Override // defpackage.g33
    public boolean x(int i, float f, float f2, float f3, float f4, float f5, float f6) {
        if (!super.x(i, f, f2, f3, f4, f5, f6)) {
            ez2 ez2Var = this.O2;
            if (ez2Var != null) {
                ez2Var.e(f3, f4, false);
            } else if (this.G0.x(f, f2) && this.G0.x(f3, f4)) {
                double dElapsedRealtime = SystemClock.elapsedRealtime() / 1000.0d;
                if (this.G0.M(dElapsedRealtime)) {
                    this.j.C();
                    zp2 zp2Var = this.j;
                    if (zp2Var.u < 100.0d && dElapsedRealtime > this.I0) {
                        this.I0 = dElapsedRealtime + 2.0d;
                        zp2Var.D.i.e();
                        P();
                        ut1 ut1Var = this.G0;
                        d(ut1Var.d, ut1Var.e);
                        this.a.m.d(ap2.p);
                    }
                }
            } else if (this.l0 == 4 && this.b0 == null) {
                int i2 = this.s0;
                boolean z = this.o1;
                if (i2 == 1) {
                    if (z) {
                        if (this.p1 && f4 < this.W1.j()) {
                            double dAtan2 = (float) Math.atan2(f4 - this.z1, f3 - this.y1);
                            this.W1.p = this.f * 10.0f * ((float) Math.cos(dAtan2));
                            this.W1.q = this.g * 10.0f * ((float) Math.sin(dAtan2));
                            float f7 = this.Q1;
                            float f8 = this.f;
                            this.Y1 = f7 + (((1.1f * f6) * f8) / this.g);
                            this.W1.B = f5 / f8;
                            double dElapsedRealtime2 = SystemClock.elapsedRealtime() / 1000.0d;
                            this.F1 = 1.0d + dElapsedRealtime2;
                            double d = dElapsedRealtime2 + 0.1d;
                            this.D1 = d;
                            this.E1 = d;
                            this.p1 = false;
                            this.o1 = false;
                            this.q1 = true;
                            if (this.I1.k.d() == 0) {
                                this.I1.h.e();
                            }
                            this.r0 = false;
                        }
                    } else if (this.q1 && !this.r1 && SystemClock.elapsedRealtime() / 1000.0d > this.D1) {
                        this.W1.p += 0.03f * f5;
                    }
                } else if (z && this.p1 && f4 < this.z2.j()) {
                    double dAtan22 = (float) Math.atan2(f4 - this.z1, f3 - this.y1);
                    this.z2.p = this.f * 10.0f * ((float) Math.cos(dAtan22));
                    this.z2.q = this.g * 10.0f * ((float) Math.sin(dAtan22));
                    this.C2 = this.q2;
                    double dElapsedRealtime3 = SystemClock.elapsedRealtime() / 1000.0d;
                    this.F1 = 1.0d + dElapsedRealtime3;
                    this.D1 = 0.1d + dElapsedRealtime3;
                    this.E1 = dElapsedRealtime3 + 0.15d;
                    this.p1 = false;
                    this.o1 = false;
                    this.q1 = true;
                    if (this.g2.k.d() == 0) {
                        this.g2.h.e();
                    }
                    this.r0 = false;
                }
            }
        }
        return true;
    }

    public void x0(nu nuVar) {
        this.d1.q(nuVar.k(this.a));
        float f = this.d;
        ez2 ez2Var = this.d1;
        float f2 = f - ez2Var.g;
        this.f1 = f2;
        float f3 = (this.c - (this.f * 30.0f)) - ez2Var.f;
        this.g1 = f3;
        ez2Var.x(f2, f3);
    }

    public void y0(gh0 gh0Var) {
        float fI = this.z2.i();
        float fJ = this.z2.j();
        this.z2.q(gh0Var.k(this.a));
        this.z2.s(fI, fJ);
        this.A2 = gh0Var.o() * this.f;
    }

    @Override // defpackage.g33
    public void z(boolean z) {
        super.z(z);
        this.G0.S();
        this.G0.T();
    }

    public void z0(hi0 hi0Var, int i) {
        ((bp0) this.b1.get(i)).N(hi0Var);
    }
}
