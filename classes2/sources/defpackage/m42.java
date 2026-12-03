package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.SystemClock;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class m42 extends g33 {
    public Paint A0;
    public float A1;
    public float B0;
    public boolean B1;
    public float C0;
    public int C1;
    public Paint D0;
    public Paint D1;
    public ql0 E0;
    public ez2 E1;
    public ez2 F0;
    public Bitmap F1;
    public dz2 G0;
    public Bitmap G1;
    public int H0;
    public dz2 H1;
    public ez2 I0;
    public tr1 I1;
    public float J0;
    public ez2 J1;
    public float K0;
    public ez2 K1;
    public dz2 L0;
    public dz2 L1;
    public ez2 M0;
    public Paint M1;
    public ez2 N0;
    public ez2 N1;
    public Paint O0;
    public ez2 O1;
    public ez2 P0;
    public dz2 P1;
    public float Q0;
    public dz2 Q1;
    public float R0;
    public ez2 R1;
    public float S0;
    public dz2 S1;
    public float T0;
    public ArrayList T1;
    public dz2 U0;
    public ez2 U1;
    public int V0;
    public ez2[] W0;
    public int X0;
    public ez2 Y0;
    public float Z0;
    public float a1;
    public float b1;
    public dz2 c1;
    public boolean d1;
    public int e1;
    public ez2[] f1;
    public int g1;
    public Paint h1;
    public nk2 i1;
    public ez2 j1;
    public int k0;
    public dz2 k1;
    public int l0;
    public int l1;
    public int m0;
    public ez2 m1;
    public int n0;
    public float n1;
    public boolean o0;
    public float o1;
    public boolean p0;
    public dz2 p1;
    public float q0;
    public ez2 q1;
    public Matrix r0;
    public ez2 r1;
    public dz2 s0;
    public Paint s1;
    public ez2 t0;
    public ez2 t1;
    public ez2 u0;
    public ez2 u1;
    public ez2 v0;
    public dz2 v1;
    public ez2 w0;
    public dz2 w1;
    public ut1 x0;
    public float x1;
    public float y0;
    public float y1;
    public double z0;
    public float z1;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements App.y {
        public a() {
        }

        @Override // me.pou.app.App.y
        public void a(String str) {
            m42.this.a.h.g0(str, (m32) null);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements ym {
        public b() {
        }

        public void a(boolean z) {
            m42.this.a.s = !z;
        }
    }

    public m42(App app, zp2 zp2Var, int i) {
        super(app, zp2Var);
        this.k0 = i;
    }

    private void W(int i, Canvas canvas) {
        switch (i) {
            case 1:
                canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.D0);
                break;
            case 2:
                canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.O0);
                break;
            case 3:
                canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.h1);
                break;
            case 4:
                canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.s1);
                break;
            case 5:
                canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.D1);
                this.J1.f(canvas);
                break;
            case 6:
                canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.M1);
                break;
        }
    }

    private void X(Canvas canvas) {
        if (!this.o0) {
            W(this.l0, canvas);
            return;
        }
        canvas.save();
        canvas.translate(this.q0 - this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        W(this.m0, canvas);
        canvas.translate(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        W(this.n0, canvas);
        canvas.restore();
    }

    private void Y(int i, Canvas canvas) {
        int i2;
        if (i != 2) {
            return;
        }
        synchronized (this.T1) {
            try {
                ArrayList arrayList = this.T1;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ((it1) obj).f(canvas);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (int i4 = 0; i4 < this.e1; i4++) {
            ez2 ez2Var = this.f1[i4];
            if (ez2Var.C > 0) {
                ez2Var.f(canvas);
            }
        }
        for (i2 = 0; i2 < this.V0; i2++) {
            ez2 ez2Var2 = this.W0[i2];
            if (ez2Var2.l < this.c) {
                ez2Var2.f(canvas);
            }
        }
    }

    private void Z(Canvas canvas) {
        if (!this.o0) {
            Y(this.l0, canvas);
            return;
        }
        canvas.save();
        canvas.translate(this.q0 - this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Y(this.m0, canvas);
        canvas.translate(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Y(this.n0, canvas);
        canvas.restore();
    }

    public static String c0(int i) {
        return App.X1(d0(i));
    }

    public static int d0(int i) {
        switch (i) {
            case 1:
                return xz1.J2;
            case 2:
                return xz1.o;
            case 3:
                return xz1.L2;
            case 4:
                return xz1.f2;
            case 5:
                return xz1.r;
            case 6:
                return xz1.t2;
            default:
                return 0;
        }
    }

    private void u0(Paint paint, s43 s43Var) {
        int i = s43Var.o;
        if (i != 0) {
            paint.setColor(i - 16777216);
            paint.setShader(null);
            return;
        }
        Bitmap bitmapK = s43Var.k(this.a);
        if (bitmapK != null) {
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            BitmapShader bitmapShader = new BitmapShader(bitmapK, tileMode, tileMode);
            bitmapShader.setLocalMatrix(this.r0);
            paint.setShader(bitmapShader);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.g33
    public boolean A(int i, float f, float f2) {
        if (!super.A(i, f, f2)) {
            int i2 = 0;
            if (this.b0 == null && this.t0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                w0();
            } else if (this.b0 == null && this.u0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                x0();
            } else if (this.b0 != null || !this.v0.k(f, f2, false)) {
                switch (this.l0) {
                    case 1:
                        if (this.H0 > 1 && this.M0.k(f, f2, false)) {
                            this.a.m.d(ap2.B);
                            this.E0.f();
                            g0();
                            break;
                        } else if (this.H0 > 1 && this.N0.k(f, f2, false)) {
                            this.a.m.d(ap2.B);
                            this.E0.g();
                            g0();
                            break;
                        } else if (!this.F0.k(f, f2, false)) {
                            if (!this.R1.k(f, f2, false)) {
                                if (this.b0 == null && this.w0.k(f, f2, false)) {
                                    this.a.m.d(ap2.B);
                                    this.a.a4(xz1.J2, xz1.K2, true);
                                    break;
                                }
                            } else {
                                this.a.m.d(ap2.B);
                                I(new el2(this.a, this.j, this, (j60) null, this.x0));
                                break;
                            }
                        } else {
                            this.a.m.d(ap2.B);
                            I(new rl0(this.a, this.j, this, null));
                            break;
                        }
                        break;
                    case 2:
                        if (this.R1.k(f, f2, false)) {
                            this.a.m.d(ap2.B);
                            I(new el2(this.a, this.j, this, (j60) null, this.x0));
                        } else if (this.b0 == null && this.w0.k(f, f2, false)) {
                            this.a.m.d(ap2.B);
                            this.a.a4(xz1.o, xz1.p, true);
                        }
                        synchronized (this.T1) {
                            try {
                                Iterator it = this.T1.iterator();
                                while (it.hasNext()) {
                                    it1 it1Var = (it1) it.next();
                                    if (it1Var.k(f, f2, false)) {
                                        if (this.l0 == 6) {
                                            App.q3(1000L);
                                        }
                                        this.j.B();
                                        P();
                                        d(it1Var.i(), it1Var.j());
                                        this.a.m.d(ap2.p);
                                        it.remove();
                                        return true;
                                    }
                                }
                                break;
                            } finally {
                            }
                        }
                    case 3:
                        if (this.l1 > 1 && this.q1.k(f, f2, false)) {
                            this.a.m.d(ap2.B);
                            this.i1.f();
                            i0();
                            break;
                        } else if (this.l1 > 1 && this.r1.k(f, f2, false)) {
                            this.a.m.d(ap2.B);
                            this.i1.g();
                            i0();
                            break;
                        } else if (!this.j1.k(f, f2, false)) {
                            if (!this.R1.k(f, f2, false)) {
                                if (this.b0 == null && this.w0.k(f, f2, false)) {
                                    this.a.m.d(ap2.B);
                                    this.a.a4(xz1.L2, xz1.M2, true);
                                    break;
                                }
                            } else {
                                this.a.m.d(ap2.B);
                                I(new el2(this.a, this.j, this, (j60) null, this.x0));
                                break;
                            }
                        } else {
                            this.a.m.d(ap2.B);
                            I(new ok2(this.a, this.j, this, null));
                            break;
                        }
                        break;
                    case 4:
                        if (!this.t1.k(f, f2, false)) {
                            if (!this.R1.k(f, f2, false)) {
                                if (!this.u1.k(f, f2, false)) {
                                    if (this.b0 == null && this.w0.k(f, f2, false)) {
                                        this.a.m.d(ap2.B);
                                        this.a.a4(xz1.f2, xz1.g2, true);
                                        break;
                                    }
                                } else {
                                    this.a.m.d(ap2.B);
                                    ez2 ez2Var = this.u1;
                                    ez2Var.B = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                    ez2Var.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                    ez2Var.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                    ez2Var.m = this.d - (ez2Var.e / 2.0f);
                                    ez2Var.n = this.x1 - (ez2Var.f / 2.0f);
                                    this.B1 = false;
                                    break;
                                }
                            } else {
                                this.a.m.d(ap2.B);
                                I(new el2(this.a, this.j, this, (j60) null, this.x0));
                                break;
                            }
                        } else {
                            this.a.m.d(ap2.B);
                            I(new vo0(this.a, this.j, this, (j60) null, (ArrayList) null));
                            break;
                        }
                        break;
                    case 5:
                        if (!this.E1.k(f, f2, false)) {
                            if (!this.K1.k(f, f2, false)) {
                                if (!this.R1.k(f, f2, false)) {
                                    if (this.b0 == null && this.w0.k(f, f2, false)) {
                                        this.a.m.d(ap2.B);
                                        this.a.a4(xz1.r, xz1.s, true);
                                        break;
                                    }
                                } else {
                                    this.a.m.d(ap2.B);
                                    I(new el2(this.a, this.j, this, (j60) null, this.x0));
                                    break;
                                }
                            } else {
                                this.a.m.d(ap2.B);
                                I(new ju(this.a, this.j, this, null, this.x0));
                                break;
                            }
                        } else {
                            this.a.m.d(ap2.B);
                            zp2 zp2Var = this.j;
                            boolean z = zp2Var.w;
                            zp2Var.w = !z;
                            ez2 ez2Var2 = this.E1;
                            if (!z) {
                                ez2Var2.q(this.G1);
                                this.j.A();
                                this.x0.O();
                                break;
                            } else {
                                ez2Var2.q(this.F1);
                                if (!this.j.b()) {
                                    this.a.m.f(ap2.e, 1.25f - (this.j.j * 0.25f));
                                    break;
                                } else {
                                    this.j.L();
                                    this.x0.J();
                                    break;
                                }
                            }
                        }
                        break;
                    case 6:
                        if (!this.O1.k(f, f2, false)) {
                            ez2 ez2Var3 = this.N1;
                            if (ez2Var3 != null && ez2Var3.k(f, f2, false)) {
                                this.a.m.d(ap2.B);
                                this.a.r = !r0.r;
                                h0();
                                break;
                            } else if (!this.R1.k(f, f2, false)) {
                                if (this.b0 == null && this.w0.k(f, f2, false)) {
                                    App.q3(750L);
                                    this.a.m.d(ap2.B);
                                    this.a.a4(xz1.t2, xz1.u2, true);
                                    break;
                                }
                            } else {
                                this.a.m.d(ap2.B);
                                I(new el2(this.a, this.j, this, (j60) null, this.x0));
                                break;
                            }
                        } else {
                            this.a.m.d(ap2.B);
                            AppView.o(this.j.c(), this.j.d(), this.j, null);
                            break;
                        }
                        break;
                }
            } else {
                this.a.m.d(ap2.x);
                if (this.l0 != 4 || !this.B1) {
                    this.x0.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    this.x0.R();
                    synchronized (this.T1) {
                        try {
                            ArrayList arrayList = this.T1;
                            int size = arrayList.size();
                            while (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                ((it1) obj).J(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                            }
                        } finally {
                        }
                    }
                }
                I(new r80(this.a, this.j, this));
                dz2 dz2Var = this.s0;
                float f3 = dz2Var.b;
                dz2Var.b = this.f * 15.0f;
                dz2Var.h(Paint.Align.LEFT);
                E();
                dz2 dz2Var2 = this.Y;
                float f4 = this.b;
                dz2 dz2Var3 = this.s0;
                dz2Var2.l(f4 - dz2Var3.b, dz2Var3.c);
                this.Y.h(Paint.Align.RIGHT);
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) this.b, (int) this.c, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    b(canvas, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    this.Y.c(canvas);
                    this.s0.c(canvas);
                    I(new ik1(this.a, this.j, this, bitmapCreateBitmap));
                } catch (OutOfMemoryError unused) {
                    this.a.e4("Oups, not enough memory! Try again");
                }
                dz2 dz2Var4 = this.s0;
                dz2Var4.b = f3;
                dz2Var4.h(Paint.Align.CENTER);
            }
        }
        return true;
    }

    public final void A0() {
        ez2 ez2Var = this.J1;
        float f = this.d - ez2Var.g;
        ut1 ut1Var = this.x0;
        ez2Var.x(f, ut1Var.e + ut1Var.q + (this.I1.v() * this.f));
    }

    @Override // defpackage.g33
    public void B(int i, float f, float f2) {
        if (this.j.w && (!this.B1 || this.l0 != 4)) {
            this.x0.z(f, f2);
            synchronized (this.T1) {
                try {
                    ArrayList arrayList = this.T1;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((it1) obj).J(f, f2);
                    }
                } finally {
                }
            }
        }
        if (this.l0 == 2 && this.U1 == this.P0) {
            ut1 ut1Var = this.x0;
            if (f2 >= ut1Var.e || Math.abs(f - ut1Var.d) >= this.x0.r) {
                return;
            }
            float f3 = this.P0.k + this.S0;
            float fRandom = (float) Math.random();
            ez2 ez2Var = this.P0;
            float f4 = f3 + (fRandom * ((ez2Var.k + ez2Var.e) - f3));
            boolean z = false;
            boolean z2 = false;
            boolean z3 = true;
            for (ez2 ez2Var2 : this.f1) {
                if (ez2Var2.C > 0) {
                    if (!z2) {
                        z2 = true;
                    }
                    if (Math.abs(f4 - ez2Var2.i()) < ez2Var2.g) {
                        ez2Var2.A();
                        ez2Var2.C();
                        if (!z) {
                            z = true;
                        }
                    }
                    if (z3) {
                        z3 = ez2Var2.C == 0;
                    }
                }
            }
            if (z) {
                ez2[] ez2VarArr = this.W0;
                int i3 = this.X0;
                int i4 = i3 + 1;
                this.X0 = i4;
                ez2 ez2Var3 = ez2VarArr[i3];
                if (i4 == this.V0) {
                    this.X0 = 0;
                }
                ez2Var3.s(f4, this.P0.l + this.T0);
                this.x0.V.b();
            }
            if (z2 && z3) {
                if (this.d1) {
                    this.d1 = false;
                    this.j.D.j.a(5);
                    ut1 ut1Var2 = this.x0;
                    d(ut1Var2.d, ut1Var2.e);
                    P();
                    this.a.m.d(ap2.A);
                }
                this.P0.p(Boolean.FALSE);
                this.x0.a();
            }
        }
    }

    @Override // defpackage.g33
    public boolean C(int i, float f, float f2) {
        ez2 ez2Var;
        int i2 = 0;
        if (!super.C(i, f, f2) && (ez2Var = this.U1) != null) {
            if (ez2Var == this.I0) {
                hj0 hj0Var = (hj0) this.E0.a.a.get();
                if (this.x0.C(hj0Var, f, f2, this)) {
                    hj0Var.x(this.j, this);
                    this.E0.r();
                    g0();
                    this.I0.n(0);
                }
                ez2 ez2Var2 = this.I0;
                ez2Var2.m = this.J0;
                ez2Var2.n = this.K0;
            } else {
                ez2 ez2Var3 = this.P0;
                if (ez2Var == ez2Var3) {
                    ez2Var3.m = this.Q0;
                    ez2Var3.n = this.R0;
                } else {
                    ez2 ez2Var4 = this.Y0;
                    if (ez2Var == ez2Var4) {
                        ez2Var4.m = this.Z0;
                        ez2Var4.n = this.a1;
                        if (!this.j.y) {
                            this.x0.V.i();
                        }
                    } else {
                        ez2 ez2Var5 = this.m1;
                        if (ez2Var == ez2Var5) {
                            if (this.x0.y(ez2Var5)) {
                                if (((nt1) this.i1.a.a.get()).k(this.j, this.x0, this)) {
                                    this.m1.n(0);
                                    this.i1.s();
                                    i0();
                                } else {
                                    this.x0.X();
                                }
                            }
                            ez2 ez2Var6 = this.m1;
                            ez2Var6.m = this.n1;
                            ez2Var6.n = this.o1;
                        } else {
                            ez2 ez2Var7 = this.u1;
                            if (ez2Var == ez2Var7) {
                                float f3 = ez2Var7.k;
                                if (f3 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                    ez2Var7.k = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                } else {
                                    float f4 = ez2Var7.e;
                                    float f5 = f3 + f4;
                                    float f6 = this.b;
                                    if (f5 > f6) {
                                        ez2Var7.k = f6 - f4;
                                    }
                                }
                                float f7 = ez2Var7.l;
                                float f8 = this.o;
                                if (f7 < f8) {
                                    ez2Var7.l = f8;
                                } else {
                                    float f9 = ez2Var7.f;
                                    float f10 = f7 + f9;
                                    float f11 = this.c;
                                    if (f10 > f11) {
                                        ez2Var7.l = f11 - f9;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            this.U1 = null;
        }
        if (this.B1 && this.l0 == 4) {
            return true;
        }
        this.x0.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        synchronized (this.T1) {
            try {
                ArrayList arrayList = this.T1;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((it1) obj).J(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @Override // defpackage.g33
    public void D() {
        super.D();
        if (this.l0 == 6) {
            V();
        }
    }

    @Override // defpackage.g33
    public void F() {
        super.F();
        this.r0.setTranslate(this.d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.x0.b(this.d, this.c * 0.55625f);
        float f = this.f;
        float f2 = 85.0f * f;
        float f3 = f * 15.0f;
        this.v0.x(f3, f2);
        ez2 ez2Var = this.w0;
        ez2Var.x((this.b - this.v0.k) - ez2Var.e, f2);
        ez2 ez2Var2 = this.u0;
        ez2 ez2Var3 = this.v0;
        ez2Var2.x(ez2Var3.k + ez2Var3.e + f3, f2);
        ez2 ez2Var4 = this.t0;
        ez2Var4.x((this.w0.k - f3) - ez2Var4.e, f2);
        dz2 dz2Var = this.s0;
        ez2 ez2Var5 = this.u0;
        float f4 = ez2Var5.k;
        float f5 = ez2Var5.e;
        dz2Var.l(f4 + f5 + ((this.t0.k - (f4 + f5)) / 2.0f), this.f * 124.0f);
        float f6 = this.f;
        float f7 = f6 * 80.0f;
        this.C0 = f7;
        float f8 = this.c;
        this.B0 = f8 - f7;
        float f9 = f8 - (f6 * 10.0f);
        float f10 = f9 - (20.0f * f6);
        ez2 ez2Var6 = this.R1;
        ez2Var6.x((this.b - (f6 * 15.0f)) - ez2Var6.e, f10 - ez2Var6.f);
        this.S1.l(this.b - (this.f * 15.0f), f9);
        ez2 ez2Var7 = this.F0;
        ez2Var7.x(this.f * 15.0f, f10 - ez2Var7.f);
        this.G0.l(this.F0.k, f9);
        this.L0.l(this.d, this.c - (this.f * 10.0f));
        ez2 ez2Var8 = this.N0;
        float f11 = this.f;
        ez2Var8.x((f11 * 180.0f) - ez2Var8.e, (this.c - (f11 * 50.0f)) - ez2Var8.f);
        ez2 ez2Var9 = this.M0;
        float f12 = this.f;
        ez2Var9.x(f12 * 300.0f, (this.c - (f12 * 50.0f)) - ez2Var9.f);
        g0();
        ez2 ez2Var10 = this.P0;
        ez2Var10.x(this.F0.k, f10 - ez2Var10.f);
        ez2 ez2Var11 = this.P0;
        float f13 = ez2Var11.k;
        this.Q0 = f13;
        this.R0 = ez2Var11.l;
        this.U0.l(f13, f9);
        ez2 ez2Var12 = this.Y0;
        ez2Var12.x(this.d - ez2Var12.g, f10 - ez2Var12.f);
        ez2 ez2Var13 = this.Y0;
        this.Z0 = ez2Var13.k;
        this.a1 = ez2Var13.l;
        this.c1.l(ez2Var13.i(), f9);
        for (int i = 0; i < this.V0; i++) {
            this.W0[i].l = this.c;
        }
        ez2 ez2Var14 = this.j1;
        ez2Var14.x(this.F0.k, f10 - ez2Var14.f);
        this.k1.l(this.j1.k, f9);
        this.p1.l(this.d, this.c - (this.f * 10.0f));
        ez2 ez2Var15 = this.r1;
        float f14 = this.f;
        ez2Var15.x((180.0f * f14) - ez2Var15.e, (this.c - (f14 * 50.0f)) - ez2Var15.f);
        ez2 ez2Var16 = this.q1;
        float f15 = this.f;
        ez2Var16.x(300.0f * f15, (this.c - (f15 * 50.0f)) - ez2Var16.f);
        i0();
        ez2 ez2Var17 = this.t1;
        ez2Var17.x(this.f * 15.0f, f10 - ez2Var17.f);
        dz2 dz2Var2 = this.v1;
        ez2 ez2Var18 = this.t1;
        dz2Var2.l(ez2Var18.k + (ez2Var18.e / 2.0f), f9);
        float f16 = this.c - (this.f * 80.0f);
        this.x1 = f16;
        this.u1.s(this.d, f16);
        dz2 dz2Var3 = this.w1;
        ez2 ez2Var19 = this.u1;
        dz2Var3.l(ez2Var19.k + (ez2Var19.e / 2.0f), f9);
        A0();
        ez2 ez2Var20 = this.E1;
        ez2Var20.x(this.d - (ez2Var20.e / 2.0f), f10 - ez2Var20.f);
        this.H1.l(this.d, f9);
        ez2 ez2Var21 = this.K1;
        ez2Var21.x(this.f * 15.0f, f10 - ez2Var21.f);
        this.L1.l(this.K1.k, f9);
        ez2 ez2Var22 = this.N1;
        if (ez2Var22 != null) {
            ez2Var22.x(this.d - (ez2Var22.e / 2.0f), (f10 - ez2Var22.f) + (this.f * 7.0f));
            this.P1.l(this.d, f9);
        }
        ez2 ez2Var23 = this.O1;
        ez2Var23.x(this.f * 15.0f, f10 - ez2Var23.f);
        this.Q1.l(this.f * 15.0f, f9);
        synchronized (this.T1) {
            try {
                this.T1.clear();
                for (int i2 = 0; i2 < this.j.s; i2++) {
                    U();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.g33
    public void I(j60 j60Var) {
        if (this.l0 == 6) {
            App.q3(750L);
        }
        super.I(j60Var);
    }

    @Override // defpackage.g33
    public void K(double d) {
        super.K(d);
        z = false;
        boolean z = false;
        int i = 0;
        if (this.o0) {
            boolean z2 = this.p0;
            float f = this.q0;
            if (z2) {
                float f2 = f - (f / 5.0f);
                this.q0 = f2;
                if (((int) f2) == 0) {
                    this.o0 = false;
                }
            } else {
                float f3 = this.b;
                this.q0 = f + ((f3 - f) / 5.0f);
                if (((int) (r2 + 1.0f)) == f3) {
                    this.o0 = false;
                }
            }
        }
        this.x0.o0(d);
        switch (this.l0) {
            case 1:
                this.I0.p(Boolean.valueOf(this.j.m));
                this.I0.B(d);
                this.I0.C();
                this.I0.A();
                return;
            case 2:
                this.P0.B(d);
                this.P0.C();
                for (int i2 = 0; i2 < this.V0; i2++) {
                    ez2 ez2Var = this.W0[i2];
                    if (ez2Var.l < this.c) {
                        ez2Var.C();
                    }
                }
                this.Y0.p(Boolean.valueOf(this.j.t));
                this.Y0.B(d);
                this.Y0.C();
                for (int i3 = 0; i3 < this.e1; i3++) {
                    ez2 ez2Var2 = this.f1[i3];
                    if (ez2Var2.C > 0) {
                        ez2Var2.E();
                    }
                }
                return;
            case 3:
                this.m1.B(d);
                this.m1.C();
                this.m1.A();
                return;
            case 4:
                this.t1.p(Boolean.valueOf(this.j.u < 30.0d));
                this.t1.B(d);
                ez2 ez2Var3 = this.U1;
                ez2 ez2Var4 = this.u1;
                if (ez2Var3 != ez2Var4) {
                    ez2Var4.C();
                    this.u1.D();
                    this.u1.a(0.99f);
                    ez2 ez2Var5 = this.u1;
                    float f4 = ez2Var5.k;
                    if (f4 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        ez2Var5.p = Math.abs(ez2Var5.p);
                        ez2 ez2Var6 = this.u1;
                        ez2Var6.B = ez2Var6.p / this.f;
                        this.a.m.f(this.C1, this.y1);
                    } else if (f4 + ez2Var5.e > this.b) {
                        ez2Var5.p = -Math.abs(ez2Var5.p);
                        ez2 ez2Var7 = this.u1;
                        ez2Var7.B = ez2Var7.p / this.f;
                        this.a.m.f(this.C1, this.y1);
                    } else {
                        float f5 = ez2Var5.l;
                        if (f5 < this.o) {
                            ez2Var5.q = Math.abs(ez2Var5.q);
                            ez2 ez2Var8 = this.u1;
                            ez2Var8.B = ez2Var8.p / this.f;
                            this.a.m.f(this.C1, this.y1);
                        } else if (f5 + ez2Var5.f > this.c) {
                            ez2Var5.q = -Math.abs(ez2Var5.q);
                            ez2 ez2Var9 = this.u1;
                            ez2Var9.B = ez2Var9.p / this.f;
                            this.a.m.f(this.C1, this.y1);
                        }
                    }
                    if (this.B1) {
                        if (Math.abs(this.u1.p) >= this.f || Math.abs(this.u1.q) >= this.f) {
                            this.j.p();
                        } else {
                            this.B1 = false;
                            this.x0.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                            synchronized (this.T1) {
                                try {
                                    ArrayList arrayList = this.T1;
                                    int size = arrayList.size();
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList.get(i4);
                                        i4++;
                                        ((it1) obj).J(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                }
                if (this.B1) {
                    float fI = this.u1.i();
                    float fJ = this.u1.j();
                    this.x0.z(fI, fJ);
                    synchronized (this.T1) {
                        try {
                            ArrayList arrayList2 = this.T1;
                            int size2 = arrayList2.size();
                            while (i < size2) {
                                Object obj2 = arrayList2.get(i);
                                i++;
                                ((it1) obj2).J(fI, fJ);
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            case 5:
                ez2 ez2Var10 = this.E1;
                zp2 zp2Var = this.j;
                boolean z3 = zp2Var.w;
                if ((z3 && zp2Var.z) || (!z3 && !zp2Var.y)) {
                    z = true;
                }
                ez2Var10.p(Boolean.valueOf(z));
                this.E1.B(d);
                return;
            case 6:
                ez2 ez2Var11 = this.N1;
                if (ez2Var11 != null) {
                    ez2Var11.B(d);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public void U() {
        it1 it1Var = new it1();
        float fRandom = (float) (it1Var.g + (Math.random() * (this.b - it1Var.e)));
        float f = this.x0.e;
        float f2 = this.f;
        it1Var.s(fRandom, (float) ((f + (140.0f * f2)) - ((f2 * 50.0f) * Math.pow(Math.abs(fRandom - r2.d) / this.d, 2.0d))));
        this.T1.add(it1Var);
    }

    public final void V() {
        if (this.N1 == null) {
            return;
        }
        this.a.g4();
        this.x0.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.N1.p(Boolean.FALSE);
    }

    @Override // defpackage.g33
    public boolean a() {
        j60 j60Var = this.b0;
        return j60Var == null || this.a.E > 0 || !(j60Var instanceof rb3);
    }

    public final void a0() {
        if (this.N1 == null) {
            return;
        }
        new c().start();
    }

    @Override // defpackage.g33
    public void b(Canvas canvas, float f) {
        X(canvas);
        this.x0.d(canvas);
        Z(canvas);
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.B0, this.b, this.c, this.A0);
        this.R1.f(canvas);
        this.S1.c(canvas);
        switch (this.l0) {
            case 1:
                this.F0.f(canvas);
                this.G0.c(canvas);
                this.L0.c(canvas);
                int i = this.H0;
                if (i > 0) {
                    if (i > 1) {
                        this.M0.f(canvas);
                        this.N0.f(canvas);
                    }
                    this.I0.f(canvas);
                    break;
                }
                break;
            case 2:
                this.c1.c(canvas);
                this.Y0.f(canvas);
                this.U0.c(canvas);
                this.P0.f(canvas);
                break;
            case 3:
                this.k1.c(canvas);
                this.j1.f(canvas);
                this.p1.c(canvas);
                int i2 = this.l1;
                if (i2 > 0) {
                    if (i2 > 1) {
                        this.q1.f(canvas);
                        this.r1.f(canvas);
                    }
                    this.m1.f(canvas);
                    break;
                }
                break;
            case 4:
                this.t1.f(canvas);
                this.v1.c(canvas);
                this.w1.c(canvas);
                ez2 ez2Var = this.U1;
                ez2 ez2Var2 = this.u1;
                if (ez2Var != ez2Var2) {
                    ez2Var2.g(canvas, f);
                    break;
                } else {
                    ez2Var2.f(canvas);
                    break;
                }
            case 5:
                this.K1.f(canvas);
                this.L1.c(canvas);
                this.E1.f(canvas);
                this.H1.c(canvas);
                if (!this.j.w) {
                    canvas.drawColor(-2013265920);
                    break;
                }
                break;
            case 6:
                this.O1.f(canvas);
                this.Q1.c(canvas);
                ez2 ez2Var3 = this.N1;
                if (ez2Var3 != null) {
                    ez2Var3.f(canvas);
                    this.P1.c(canvas);
                    break;
                }
                break;
        }
        if (this.b0 == null) {
            this.s0.c(canvas);
            this.u0.f(canvas);
            this.t0.f(canvas);
            this.v0.f(canvas);
            this.w0.f(canvas);
        }
        super.b(canvas, f);
    }

    public int b0() {
        return this.l0;
    }

    public float e0() {
        return this.R1.l;
    }

    public final /* synthetic */ void f0() {
        J();
        z0();
    }

    @Override // defpackage.g33
    public int g() {
        return 2;
    }

    public void g0() {
        int size = this.E0.size();
        this.H0 = size;
        if (size == 0) {
            this.L0.o(this.a.getString(xz1.p1));
            this.L0.l(this.d, this.c - (this.f * 30.0f));
            return;
        }
        n2 n2Var = this.E0.a;
        hj0 hj0Var = (hj0) n2Var.a.get();
        this.I0.q(hj0Var.w().o());
        this.I0.s(this.d, this.c - (this.f * 80.0f));
        ez2 ez2Var = this.I0;
        this.J0 = ez2Var.k;
        this.K0 = ez2Var.l;
        this.L0.o(hj0Var.w().s() + " x" + n2Var.b);
        this.L0.l(this.d, this.c - (this.f * 10.0f));
    }

    public void h0() {
        if (this.N1 == null) {
            return;
        }
        boolean z = this.a.r;
        int i = this.l0;
        if (z) {
            if (i == 6) {
                V();
            }
            this.N1.n(Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
            this.P1.o(App.X1(xz1.T3));
            return;
        }
        if (i == 6) {
            a0();
        }
        this.N1.n(255);
        this.P1.o(App.X1(xz1.f3));
    }

    public void i0() {
        int size = this.i1.size();
        this.l1 = size;
        if (size == 0) {
            this.p1.o(this.a.getString(xz1.J5));
            this.p1.l(this.d, this.c - (this.f * 30.0f));
            return;
        }
        ar2 ar2Var = this.i1.a;
        nt1 nt1Var = (nt1) ar2Var.a.get();
        this.m1.q(nt1Var.l(this.a));
        this.m1.s(this.d, this.c - (this.f * 80.0f));
        ez2 ez2Var = this.m1;
        this.n1 = ez2Var.k;
        this.o1 = ez2Var.l;
        this.p1.o(nt1Var.n() + " x" + ar2Var.b);
        this.p1.l(this.d, this.c - (this.f * 10.0f));
        if (this.j.q && ((nt1Var instanceof tu0) || (nt1Var instanceof do2))) {
            this.m1.p(Boolean.TRUE);
        } else {
            this.m1.p(Boolean.FALSE);
        }
    }

    @Override // defpackage.g33
    public void j() {
        if (this.l0 == 6) {
            App.q3(750L);
        }
        super.j();
    }

    public void j0(gk gkVar) {
        fk fkVarV = gkVar.v();
        this.u1.q(fkVarV.o());
        ez2 ez2Var = this.u1;
        float f = ez2Var.k;
        if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            ez2Var.k = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        } else {
            float f2 = ez2Var.e;
            float f3 = f + f2;
            float f4 = this.b;
            if (f3 > f4) {
                ez2Var.k = f4 - f2;
            } else {
                float f5 = ez2Var.l;
                float f6 = this.o;
                if (f5 < f6) {
                    ez2Var.l = f6;
                } else {
                    float f7 = ez2Var.f;
                    float f8 = f5 + f7;
                    float f9 = this.c;
                    if (f8 > f9) {
                        ez2Var.l = f9 - f7;
                    }
                }
            }
        }
        if (ez2Var.p == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            ez2Var.s(this.d, this.x1);
        }
        this.C1 = fkVarV.r();
        this.y1 = fkVarV.s();
    }

    public void k0(s43 s43Var) {
        u0(this.O0, s43Var);
    }

    @Override // defpackage.g33
    public void l() {
        dz2 dz2Var = new dz2("", 28.0f, -1, 7.0f, -16777216, this.a.z, this.f * 170.0f);
        this.s0 = dz2Var;
        Paint.Align align = Paint.Align.CENTER;
        dz2Var.h(align);
        this.r0 = new Matrix();
        this.t0 = new ez2(n23.t("icons/next.png"));
        this.u0 = new ez2(n23.t("icons/prev.png"));
        this.v0 = new ez2(n23.t("icons/camera.png"));
        this.w0 = new ez2(n23.t("icons/help.png"));
        ut1 ut1Var = new ut1(this.a, this.j);
        this.x0 = ut1Var;
        this.m = ut1Var;
        this.y0 = this.f * 150.0f;
        Paint paint = new Paint();
        this.A0 = paint;
        paint.setColor(1677721600);
        this.R1 = new ez2(n23.t("shop/shop.png")).o();
        dz2 dz2Var2 = new dz2(this.a.getString(xz1.L5), 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 100.0f);
        this.S1 = dz2Var2;
        dz2Var2.h(Paint.Align.RIGHT);
        Bitmap bitmapT = n23.t("icons/next.png");
        Bitmap bitmapT2 = n23.t("icons/prev.png");
        this.D0 = new Paint();
        o0(this.j.E.b);
        this.E0 = this.j.s0;
        this.F0 = new ez2(n23.t("fridges/fridge.png")).o();
        this.G0 = new dz2(this.a.getString(xz1.o1), 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 100.0f);
        ez2 ez2VarO = new ez2(null).o();
        this.I0 = ez2VarO;
        ez2VarO.E = 5;
        dz2 dz2Var3 = new dz2("", 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 260.0f);
        this.L0 = dz2Var3;
        dz2Var3.h(align);
        this.M0 = new ez2(bitmapT);
        this.N0 = new ez2(bitmapT2);
        this.e1 = 50;
        this.f1 = new ez2[50];
        for (int i = 0; i < this.e1; i++) {
            ez2 ez2Var = new ez2(null);
            ez2Var.q = this.f;
            ez2Var.n(0);
            ez2Var.E = -5;
            this.f1[i] = ez2Var;
        }
        this.V0 = (int) ((AppView.m * 60.0f) / 1.667f);
        Bitmap bitmapT3 = n23.t("clouds/raindrop.png");
        this.W0 = new ez2[this.V0];
        for (int i2 = 0; i2 < this.V0; i2++) {
            ez2 ez2Var2 = new ez2(bitmapT3);
            ez2Var2.q = this.f * 7.0f;
            this.W0[i2] = ez2Var2;
        }
        this.O0 = new Paint();
        k0(this.j.E.c);
        this.P0 = new ez2(null).o();
        s0(this.j.H.b);
        this.U0 = new dz2(this.a.getString(xz1.M5), 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 130.0f);
        this.Y0 = new ez2(null).o();
        t0(this.j.I.b);
        dz2 dz2Var4 = new dz2(this.a.getString(xz1.R5), 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 180.0f);
        this.c1 = dz2Var4;
        Paint.Align align2 = Paint.Align.CENTER;
        dz2Var4.h(align2);
        this.b1 = this.f * 60.0f;
        this.h1 = new Paint();
        p0(this.j.E.d);
        this.j1 = new ez2(n23.t("shelves/shelf.png")).o();
        this.k1 = new dz2(this.a.getString(xz1.I5), 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 100.0f);
        this.i1 = this.j.t0;
        ez2 ez2VarO2 = new ez2(null).o();
        this.m1 = ez2VarO2;
        ez2VarO2.E = 5;
        dz2 dz2Var5 = new dz2("", 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 260.0f);
        this.p1 = dz2Var5;
        dz2Var5.h(align2);
        this.q1 = new ez2(bitmapT);
        this.r1 = new ez2(bitmapT2);
        this.s1 = new Paint();
        m0(this.j.E.f);
        this.t1 = new ez2(n23.t("room/joystick.png")).o();
        dz2 dz2Var6 = new dz2(this.a.getString(xz1.h2), 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 130.0f);
        this.v1 = dz2Var6;
        dz2Var6.h(align2);
        this.u1 = new ez2(null).o();
        dz2 dz2Var7 = new dz2(this.a.getString(xz1.m), 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 180.0f);
        this.w1 = dz2Var7;
        dz2Var7.h(align2);
        j0(this.j.J.d);
        this.D1 = new Paint();
        l0(this.j.E.e);
        this.J1 = new ez2(null);
        r0(this.j.o0.d);
        this.E1 = new ez2(null).o();
        dz2 dz2Var8 = new dz2(this.a.getString(xz1.N2), 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 180.0f);
        this.H1 = dz2Var8;
        dz2Var8.h(align2);
        q0(this.j.L.b);
        this.K1 = new ez2(n23.t("closets/closet.png"));
        this.L1 = new dz2(this.a.getString(xz1.a0), 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 130.0f);
        this.M1 = new Paint();
        n0(this.j.E.g);
        if (this.a.k4()) {
            this.N1 = new ez2(n23.t("room/micro.png")).o();
            dz2 dz2Var9 = new dz2("", 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 180.0f);
            this.P1 = dz2Var9;
            dz2Var9.h(align2);
        }
        h0();
        this.O1 = new ez2(n23.t("room/door.png")).o();
        this.Q1 = new dz2(this.a.getString(xz1.W3), 25.0f, -16777216, 4.0f, -1, this.a.z, this.f * 130.0f);
        this.T1 = new ArrayList();
        y0(this.k0);
    }

    public void l0(s43 s43Var) {
        u0(this.D1, s43Var);
    }

    public void m0(s43 s43Var) {
        u0(this.s1, s43Var);
    }

    public void n0(s43 s43Var) {
        u0(this.M1, s43Var);
    }

    public void o0(s43 s43Var) {
        u0(this.D0, s43Var);
    }

    public void p0(s43 s43Var) {
        u0(this.h1, s43Var);
    }

    @Override // defpackage.g33
    public void q() {
        super.q();
        if (this.l0 == 6) {
            V();
        }
    }

    public void q0(u71 u71Var) {
        this.G1 = u71Var.l(this.a);
        Bitmap bitmapO = u71Var.o(this.a);
        this.F1 = bitmapO;
        ez2 ez2Var = this.E1;
        if (this.j.w) {
            bitmapO = this.G1;
        }
        ez2Var.q(bitmapO);
        ez2 ez2Var2 = this.E1;
        ez2Var2.x(this.d - (ez2Var2.e / 2.0f), (this.c - (this.f * 30.0f)) - ez2Var2.f);
    }

    @Override // defpackage.g33
    public void r() {
        super.r();
        if (this.l0 != 6 || this.a.r) {
            return;
        }
        a0();
    }

    public void r0(ur1 ur1Var) {
        tr1 tr1VarV = ur1Var.v();
        this.I1 = tr1VarV;
        this.J1.q(tr1VarV.q(false));
        A0();
    }

    @Override // defpackage.g33
    public boolean s(int i, float f, float f2) {
        if (!super.s(i, f, f2) && this.U1 == null) {
            int i2 = this.l0;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4 && this.u1.k(f, f2, false)) {
                            this.U1 = this.u1;
                        }
                    } else if (this.l1 > 0 && this.m1.k(f, f2, false)) {
                        this.U1 = this.m1;
                    }
                } else if (this.P0.k(f, f2, false)) {
                    this.U1 = this.P0;
                } else if (this.Y0.k(f, f2, false)) {
                    this.U1 = this.Y0;
                }
            } else if (this.H0 > 0 && this.I0.k(f, f2, false)) {
                this.U1 = this.I0;
            }
        }
        return true;
    }

    public void s0(vl2 vl2Var) {
        this.P0.q(vl2Var.k(this.a));
        this.S0 = vl2Var.n() * this.f;
        this.T0 = vl2Var.o() * this.f;
    }

    @Override // defpackage.g33
    public boolean t(int i, float f, float f2, float f3, float f4) {
        if (super.t(i, f, f2, f3, f4) || f2 >= this.e || this.b0 != null) {
            return true;
        }
        float f5 = f3 - f;
        float f6 = this.d;
        if (f5 > f6) {
            x0();
            this.a.m.d(ap2.B);
            return true;
        }
        if (f5 >= (-f6)) {
            return true;
        }
        w0();
        this.a.m.d(ap2.B);
        return true;
    }

    public void t0(jo2 jo2Var) {
        this.Y0.q(jo2Var.k(this.a));
        this.Y0.x(this.Z0, this.a1);
        Bitmap bitmapL = jo2Var.l(this.a);
        for (int i = 0; i < this.e1; i++) {
            this.f1[i].q(bitmapL);
        }
    }

    @Override // defpackage.g33
    public void u() {
        j60 j60Var = this.b0;
        App app = this.a;
        if (j60Var == null) {
            app.m.d(ap2.B);
            this.a.moveTaskToBack(true);
            return;
        }
        app.m.d(ap2.B);
        j60 j60Var2 = this.b0;
        j60 j60Var3 = j60Var2.f;
        if (j60Var3 != null) {
            I(j60Var3);
        } else {
            if (j60Var2 instanceof rb3) {
                return;
            }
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
        App app = this.a;
        if (app.r0 && app.h.f.equals("")) {
            App app2 = this.a;
            app2.r0 = false;
            app2.W3(new a(), this.a.u0);
        } else {
            App app3 = this.a;
            if (app3.E == 0) {
                I(new rb3(app3, this.j, this, (j60) null, false, new l42(this)));
            } else {
                z0();
            }
        }
    }

    @Override // defpackage.g33
    public void w(float f) {
        A0();
    }

    public void w0() {
        int i = this.l0;
        this.m0 = i;
        switch (i) {
            case 1:
                y0(2);
                break;
            case 2:
                y0(3);
                break;
            case 3:
                y0(4);
                break;
            case 4:
                y0(5);
                break;
            case 5:
                y0(6);
                break;
            case 6:
                y0(1);
                break;
        }
        this.n0 = this.l0;
        this.q0 = this.b;
        this.p0 = true;
        this.o0 = true;
    }

    @Override // defpackage.g33
    public boolean x(int i, float f, float f2, float f3, float f4, float f5, float f6) {
        if (!super.x(i, f, f2, f3, f4, f5, f6)) {
            ez2 ez2Var = this.U1;
            if (ez2Var != null) {
                ez2Var.e(f3, f4, false);
                ez2 ez2Var2 = this.U1;
                ez2 ez2Var3 = this.Y0;
                if (ez2Var2 == ez2Var3) {
                    if (this.x0.y(ez2Var3)) {
                        ez2[] ez2VarArr = this.f1;
                        int i2 = this.g1;
                        int i3 = i2 + 1;
                        this.g1 = i3;
                        ez2 ez2Var4 = ez2VarArr[i2];
                        if (i3 == this.e1) {
                            this.g1 = 0;
                        }
                        ez2Var4.s(this.Y0.i(), this.Y0.j());
                        ez2Var4.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        float fRandom = (float) Math.random();
                        ez2Var4.u = fRandom;
                        ez2Var4.s = fRandom;
                        if (Math.random() < 0.5d) {
                            ez2Var4.s = -ez2Var4.s;
                        }
                        ez2Var4.n(255);
                        if (this.x0.K(this)) {
                            d(this.Y0.i(), this.Y0.j());
                            P();
                            this.a.m.d(ap2.A);
                            this.d1 = true;
                            this.P0.p(Boolean.TRUE);
                        }
                    }
                } else if (ez2Var2 == this.I0) {
                    ut1 ut1Var = this.x0;
                    if (ed1.a(f3, f4, ut1Var.d, ut1Var.e) < this.y0) {
                        this.x0.D((hj0) this.E0.a.a.get());
                    }
                } else {
                    ez2 ez2Var5 = this.u1;
                    if (ez2Var2 == ez2Var5) {
                        ez2Var5.e(f3, f4, true);
                        float fAbs = Math.abs(this.z1);
                        float fAbs2 = Math.abs(f5);
                        float fAbs3 = Math.abs(this.A1);
                        float fAbs4 = Math.abs(f6);
                        if (fAbs2 > fAbs - 10.0f && fAbs4 > fAbs3 - 10.0f) {
                            ez2 ez2Var6 = this.u1;
                            ez2Var6.p = f5;
                            ez2Var6.q = f6;
                        }
                        this.z1 = f5;
                        this.A1 = f6;
                        this.B1 = true;
                    }
                }
            } else if (this.j.w && this.x0.x(f, f2) && this.x0.x(f3, f4)) {
                double dElapsedRealtime = SystemClock.elapsedRealtime() / 1000.0d;
                if (this.x0.M(dElapsedRealtime)) {
                    this.j.C();
                    zp2 zp2Var = this.j;
                    if (zp2Var.u < 100.0d && dElapsedRealtime > this.z0) {
                        this.z0 = dElapsedRealtime + 2.0d;
                        zp2Var.D.i.e();
                        P();
                        ut1 ut1Var2 = this.x0;
                        d(ut1Var2.d, ut1Var2.e);
                        this.a.m.d(ap2.p);
                    }
                    if (this.l0 == 6) {
                        App.q3(1500L);
                    }
                }
            }
        }
        return true;
    }

    public void x0() {
        int i = this.l0;
        this.n0 = i;
        switch (i) {
            case 1:
                y0(6);
                break;
            case 2:
                y0(1);
                break;
            case 3:
                y0(2);
                break;
            case 4:
                y0(3);
                break;
            case 5:
                y0(4);
                break;
            case 6:
                y0(5);
                break;
        }
        this.m0 = this.l0;
        this.q0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.p0 = false;
        this.o0 = true;
    }

    public void y0(int i) {
        if (this.l0 == i) {
            return;
        }
        switch (i) {
            case 1:
                g0();
                zp2 zp2Var = this.j;
                zp2Var.w = true;
                zp2Var.A();
                this.x0.O();
                break;
            case 2:
                zp2 zp2Var2 = this.j;
                zp2Var2.w = true;
                zp2Var2.A();
                this.x0.O();
                break;
            case 3:
                i0();
                zp2 zp2Var3 = this.j;
                zp2Var3.w = true;
                zp2Var3.A();
                this.x0.O();
                break;
            case 4:
                zp2 zp2Var4 = this.j;
                zp2Var4.w = true;
                zp2Var4.A();
                this.x0.O();
                break;
            case 5:
                boolean z = this.j.w;
                ez2 ez2Var = this.E1;
                if (!z) {
                    ez2Var.q(this.F1);
                    break;
                } else {
                    ez2Var.q(this.G1);
                    break;
                }
            case 6:
                zp2 zp2Var5 = this.j;
                zp2Var5.w = true;
                zp2Var5.A();
                this.x0.O();
                break;
        }
        this.s0.o(c0(i));
        if (i != 6 || this.a.r) {
            V();
        } else {
            a0();
        }
        this.l0 = i;
        v0();
    }

    @Override // defpackage.g33
    public void z(boolean z) {
        super.z(z);
        if (z) {
            this.j.v0.a(this);
        }
    }

    public final void z0() {
        App app = this.a;
        if (app.g) {
            int i = this.l0;
            if (i == 1) {
                if (this.j.u0.b.d() == 0) {
                    this.a.m.d(ap2.o);
                    this.a.a4(xz1.B6, xz1.C6, false);
                    return;
                }
                return;
            }
            if (i == 2) {
                zp2 zp2Var = this.j;
                if (zp2Var.t && zp2Var.u0.a() == 0) {
                    this.a.a4(xz1.o, xz1.p, false);
                    return;
                }
                return;
            }
            if (i == 4 && !app.q0) {
                app.q0 = true;
                if (!app.s || App.N0 < 33) {
                    return;
                }
                app.w1(new b());
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c extends Thread {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class b implements m32 {
            public b() {
            }

            public void q0() {
                m42 m42Var = m42.this;
                m42Var.a.r = true;
                m42Var.h0();
            }
        }

        public c() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m42.this.a.f4(new a(), new b());
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements n43 {
            public a() {
            }

            @Override // defpackage.n43
            public boolean a() {
                if (m42.this.l0 != 6) {
                    return false;
                }
                m42 m42Var = m42.this;
                if (m42Var.b0 != null) {
                    return false;
                }
                m42Var.N1.p(Boolean.TRUE);
                m42 m42Var2 = m42.this;
                m42Var2.x0.z(m42Var2.N1.i(), m42.this.N1.j());
                return true;
            }

            @Override // defpackage.n43
            public void c(float f) {
                c cVar = c.this;
                if (f <= 0.05f) {
                    m42.this.x0.Y.f();
                    return;
                }
                xt1 xt1Var = m42.this.x0.Y;
                if (f > 1.0f) {
                    f = 1.0f;
                }
                xt1Var.k(f);
            }

            @Override // defpackage.n43
            public void d() {
                m42.this.N1.p(Boolean.FALSE);
            }

            @Override // defpackage.n43
            public void e() {
                m42.this.x0.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }

            @Override // defpackage.n43
            public void b() {
            }
        }
    }
}
