package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.hardware.SensorEvent;
import android.os.SystemClock;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ul0 extends g33 {
    public ez2 A0;
    public ez2 B0;
    public Paint C0;
    public float D0;
    public float E0;
    public Paint F0;
    public Paint G0;
    public Paint H0;
    public Paint I0;
    public ez2 J0;
    public ez2 K0;
    public tr1 L0;
    public tr1 M0;
    public Paint N0;
    public ez2 O0;
    public float P0;
    public float Q0;
    public float R0;
    public float S0;
    public float T0;
    public boolean U0;
    public int V0;
    public Paint W0;
    public ez2 X0;
    public dz2 Y0;
    public ez2 Z0;
    public ez2 a1;
    public y13 k0;
    public ut1 l0;
    public ut1 m0;
    public double n0;
    public zp2 o0;
    public int p0;
    public int q0;
    public int r0;
    public int s0;
    public boolean t0;
    public boolean u0;
    public float v0;
    public float w0;
    public Matrix x0;
    public dz2 y0;
    public ez2 z0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public a() {
        }

        public void q0() {
            ez2 ez2Var = ul0.this.X0;
            StringBuilder sb = new StringBuilder("star/star");
            sb.append(ul0.this.k0.g ? "L" : "");
            sb.append(ul0.this.k0.h ? "R" : "");
            sb.append(".png");
            ez2Var.q(n23.t(sb.toString()));
            ul0.this.Y0.o("x" + ul0.this.k0.d);
            if (ul0.this.k0.g) {
                ul0.this.l0.N(SystemClock.elapsedRealtime() / 1000.0d);
            }
        }
    }

    public ul0(App app, zp2 zp2Var, int i) {
        super(app, zp2Var);
        this.k0 = zp2Var.b;
        this.o0 = app.j;
        this.p0 = i;
    }

    @Override // defpackage.g33
    public boolean A(int i, float f, float f2) {
        if (!super.A(i, f, f2) && this.b0 == null) {
            if (this.A0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                h0();
            } else if (this.B0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                i0();
            } else if (this.Z0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                AppView.l(1, 0, this.j);
            } else if (this.O0.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                ez2 ez2Var = this.O0;
                ez2Var.B = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ez2Var.m = this.P0 - (ez2Var.e / 2.0f);
                ez2Var.n = this.Q0 - (ez2Var.f / 2.0f);
                this.U0 = false;
            } else if (this.X0.k(f, f2, false)) {
                this.a.m.d(this.k0.g ? ap2.B : ap2.A);
                this.a.h.a0(this.k0, !r6.g, new a());
            } else if (this.z0.k(f, f2, false)) {
                this.a.m.d(ap2.x);
                if (!this.U0) {
                    this.l0.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    this.l0.R();
                    this.m0.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    this.m0.R();
                }
                I(new r80(this.a, this.j, this));
                E();
                this.Y.l(this.f * 15.0f, this.y0.c);
                dz2 dz2Var = this.Z;
                float f3 = dz2Var.c;
                float f4 = this.b;
                dz2 dz2Var2 = this.Y;
                dz2Var.l(f4 - dz2Var2.b, dz2Var2.c);
                this.Z.h(Paint.Align.RIGHT);
                dz2 dz2Var3 = this.y0;
                float f5 = dz2Var3.b;
                dz2Var3.l(this.d, f3);
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) this.b, (int) this.c, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    b(canvas, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    this.Y.c(canvas);
                    this.y0.c(canvas);
                    I(new ik1(this.a, this.j, this, bitmapCreateBitmap));
                } catch (OutOfMemoryError unused) {
                    this.a.e4("Oups, not enough memory! Try again");
                }
                this.Z.l(this.d, this.y0.c);
                this.Z.h(Paint.Align.CENTER);
                this.y0.l(f5, this.Y.c);
            }
        }
        return true;
    }

    @Override // defpackage.g33
    public void B(int i, float f, float f2) {
        if (this.U0) {
            return;
        }
        this.l0.z(f, f2);
        this.m0.z(f, f2);
    }

    @Override // defpackage.g33
    public boolean C(int i, float f, float f2) {
        ez2 ez2Var;
        if (!super.C(i, f, f2) && (ez2Var = this.a1) != null) {
            ez2 ez2Var2 = this.O0;
            if (ez2Var == ez2Var2) {
                float f3 = ez2Var2.k;
                if (f3 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    ez2Var2.k = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                } else {
                    float f4 = ez2Var2.e;
                    float f5 = f3 + f4;
                    float f6 = this.b;
                    if (f5 > f6) {
                        ez2Var2.k = f6 - f4;
                    }
                }
                float f7 = ez2Var2.l;
                float f8 = this.o;
                if (f7 < f8) {
                    ez2Var2.l = f8;
                } else {
                    float f9 = ez2Var2.f;
                    float f10 = f7 + f9;
                    float f11 = this.c;
                    if (f10 > f11) {
                        ez2Var2.l = f11 - f9;
                    }
                }
            }
            this.a1 = null;
        }
        if (this.U0) {
            return true;
        }
        this.l0.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.m0.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        return true;
    }

    @Override // defpackage.g33
    public void F() {
        super.F();
        this.w0 = this.c * 0.7f;
        this.x0.setTranslate(this.d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        ut1 ut1Var = this.l0;
        ut1Var.b(this.b * 0.75f, this.w0 - ut1Var.q);
        ut1 ut1Var2 = this.m0;
        ut1Var2.b(this.b * 0.25f, this.w0 - ut1Var2.q);
        float f = this.f;
        float f2 = 85.0f * f;
        float f3 = f * 15.0f;
        this.z0.x(f3, f2);
        ez2 ez2Var = this.B0;
        ez2 ez2Var2 = this.z0;
        ez2Var.x(ez2Var2.k + ez2Var2.e + f3, f2);
        ez2 ez2Var3 = this.A0;
        ez2Var3.x((this.b - this.z0.k) - ez2Var3.e, f2);
        dz2 dz2Var = this.y0;
        ez2 ez2Var4 = this.B0;
        float f4 = ez2Var4.k;
        float f5 = ez2Var4.e;
        dz2Var.l(f4 + f5 + ((this.A0.k - (f4 + f5)) / 2.0f), this.f * 124.0f);
        float f6 = this.f;
        float f7 = 80.0f * f6;
        this.E0 = f7;
        float f8 = this.c;
        this.D0 = f8 - f7;
        float f9 = f8 - (f6 * 65.0f);
        ez2 ez2Var5 = this.J0;
        ez2Var5.x(this.l0.d - ez2Var5.g, this.w0 + (this.L0.v() * 0.88f * this.f));
        ez2 ez2Var6 = this.K0;
        ez2Var6.x(this.m0.d - ez2Var6.g, this.w0 + (this.M0.v() * 0.88f * this.f));
        this.X0.s(this.f * 64.0f, f9);
        this.Y0.l(this.X0.i(), this.c - (this.f * 12.0f));
        this.Z0.s(this.d, (this.f * 5.0f) + f9);
        float f10 = this.b - (this.f * 68.0f);
        this.P0 = f10;
        this.Q0 = f9;
        this.O0.s(f10, f9);
    }

    @Override // defpackage.g33
    public void K(double d) {
        super.K(d);
        if (this.t0) {
            boolean z = this.u0;
            float f = this.v0;
            if (z) {
                float f2 = f - (f / 5.0f);
                this.v0 = f2;
                if (((int) f2) == 0) {
                    this.t0 = false;
                }
            } else {
                float f3 = this.b;
                this.v0 = f + ((f3 - f) / 5.0f);
                if (((int) (r2 + 1.0f)) == f3) {
                    this.t0 = false;
                }
            }
        }
        this.l0.o0(d);
        this.m0.o0(d);
        ez2 ez2Var = this.a1;
        ez2 ez2Var2 = this.O0;
        if (ez2Var != ez2Var2) {
            ez2Var2.C();
            this.O0.D();
            this.O0.a(0.99f);
            ez2 ez2Var3 = this.O0;
            float f4 = ez2Var3.k;
            if (f4 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ez2Var3.p = Math.abs(ez2Var3.p);
                ez2 ez2Var4 = this.O0;
                ez2Var4.B = ez2Var4.p / this.f;
                this.a.m.f(this.V0, this.R0);
            } else if (f4 + ez2Var3.e > this.b) {
                ez2Var3.p = -Math.abs(ez2Var3.p);
                ez2 ez2Var5 = this.O0;
                ez2Var5.B = ez2Var5.p / this.f;
                this.a.m.f(this.V0, this.R0);
            } else {
                float f5 = ez2Var3.l;
                if (f5 < this.o) {
                    ez2Var3.q = Math.abs(ez2Var3.q);
                    ez2 ez2Var6 = this.O0;
                    ez2Var6.B = ez2Var6.p / this.f;
                    this.a.m.f(this.V0, this.R0);
                } else if (f5 + ez2Var3.f > this.c) {
                    ez2Var3.q = -Math.abs(ez2Var3.q);
                    ez2 ez2Var7 = this.O0;
                    ez2Var7.B = ez2Var7.p / this.f;
                    this.a.m.f(this.V0, this.R0);
                }
            }
            if (this.U0) {
                if (Math.abs(this.O0.p) >= this.f || Math.abs(this.O0.q) >= this.f) {
                    this.o0.p();
                } else {
                    this.U0 = false;
                    this.l0.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    this.m0.z(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
            }
        }
        if (this.U0) {
            float fI = this.O0.i();
            float fJ = this.O0.j();
            this.l0.z(fI, fJ);
            this.m0.z(fI, fJ);
        }
    }

    public final void V(int i, Canvas canvas) {
        switch (i) {
            case 1:
                canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.F0);
                break;
            case 2:
                canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.G0);
                break;
            case 3:
                canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.H0);
                break;
            case 4:
                canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.N0);
                break;
            case 5:
                canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.I0);
                this.K0.f(canvas);
                this.J0.f(canvas);
                break;
            case 6:
                canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.b, this.c, this.W0);
                break;
        }
    }

    public final void W(Canvas canvas) {
        if (!this.t0) {
            V(this.q0, canvas);
            return;
        }
        canvas.save();
        canvas.translate(this.v0 - this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        V(this.r0, canvas);
        canvas.translate(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        V(this.s0, canvas);
        canvas.restore();
    }

    public final void Y(Canvas canvas) {
        if (!this.t0) {
            X(this.q0, canvas);
            return;
        }
        canvas.save();
        canvas.translate(this.v0 - this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        X(this.r0, canvas);
        canvas.translate(this.b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        X(this.s0, canvas);
        canvas.restore();
    }

    public void Z(gk gkVar) {
        fk fkVarV = gkVar.v();
        this.O0.q(fkVarV.o());
        ez2 ez2Var = this.O0;
        if (ez2Var.p == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            ez2Var.s(this.d, this.Q0);
        }
        this.V0 = fkVarV.r();
        this.R0 = fkVarV.s();
    }

    public void a0(s43 s43Var) {
        g0(this.G0, s43Var);
    }

    @Override // defpackage.g33
    public void b(Canvas canvas, float f) {
        W(canvas);
        this.l0.d(canvas);
        this.m0.d(canvas);
        Y(canvas);
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.D0, this.b, this.c, this.C0);
        this.Z0.f(canvas);
        this.X0.f(canvas);
        this.Y0.c(canvas);
        ez2 ez2Var = this.a1;
        ez2 ez2Var2 = this.O0;
        if (ez2Var == ez2Var2) {
            ez2Var2.f(canvas);
        } else {
            ez2Var2.g(canvas, f);
        }
        if (this.b0 == null) {
            this.z0.f(canvas);
            this.y0.c(canvas);
            this.B0.f(canvas);
            this.A0.f(canvas);
        }
        super.b(canvas, f);
    }

    public void b0(s43 s43Var) {
        g0(this.I0, s43Var);
    }

    public void c0(s43 s43Var) {
        g0(this.N0, s43Var);
    }

    public void d0(s43 s43Var) {
        g0(this.W0, s43Var);
    }

    public void e0(s43 s43Var) {
        g0(this.F0, s43Var);
    }

    public void f0(s43 s43Var) {
        g0(this.H0, s43Var);
    }

    public final void g0(Paint paint, s43 s43Var) {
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
            bitmapShader.setLocalMatrix(this.x0);
            paint.setShader(bitmapShader);
        }
    }

    public void h0() {
        int i = this.q0;
        this.r0 = i;
        switch (i) {
            case 1:
                j0(2);
                break;
            case 2:
                j0(3);
                break;
            case 3:
                j0(4);
                break;
            case 4:
                j0(5);
                break;
            case 5:
                j0(6);
                break;
            case 6:
                j0(1);
                break;
        }
        this.s0 = this.q0;
        this.v0 = this.b;
        this.u0 = true;
        this.t0 = true;
    }

    public void i0() {
        int i = this.q0;
        this.s0 = i;
        switch (i) {
            case 1:
                j0(6);
                break;
            case 2:
                j0(1);
                break;
            case 3:
                j0(2);
                break;
            case 4:
                j0(3);
                break;
            case 5:
                j0(4);
                break;
            case 6:
                j0(5);
                break;
        }
        this.r0 = this.q0;
        this.v0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.u0 = false;
        this.t0 = true;
    }

    public void j0(int i) {
        if (this.q0 == i) {
            return;
        }
        this.y0.o(m42.c0(i));
        this.q0 = i;
    }

    @Override // defpackage.g33
    public void l() {
        dz2 dz2Var = new dz2("", 28.0f, -1, 7.0f, -16777216, this.a.z, this.f * 170.0f);
        this.y0 = dz2Var;
        Paint.Align align = Paint.Align.CENTER;
        dz2Var.h(align);
        this.x0 = new Matrix();
        this.z0 = new ez2(n23.t("icons/camera.png"));
        this.A0 = new ez2(n23.t("icons/next.png"));
        this.B0 = new ez2(n23.t("icons/prev.png"));
        ut1 ut1Var = new ut1(this.a, this.j);
        this.l0 = ut1Var;
        ut1Var.g0(0.7f);
        ut1 ut1Var2 = new ut1(this.a, this.o0);
        this.m = ut1Var2;
        this.m0 = ut1Var2;
        ut1Var2.g0(0.7f);
        Paint paint = new Paint();
        this.C0 = paint;
        paint.setColor(-16777216);
        this.C0.setAlpha(100);
        this.F0 = new Paint();
        e0(this.j.E.b);
        this.G0 = new Paint();
        a0(this.j.E.c);
        this.H0 = new Paint();
        f0(this.j.E.d);
        this.N0 = new Paint();
        c0(this.j.E.f);
        this.O0 = new ez2(null).o();
        Z(this.j.J.d);
        this.I0 = new Paint();
        b0(this.j.E.e);
        tr1 tr1VarV = this.j.o0.d.v();
        this.L0 = tr1VarV;
        ez2 ez2Var = new ez2(tr1VarV.q(false));
        this.J0 = ez2Var;
        ez2Var.z(0.7f, 0.7f);
        tr1 tr1VarV2 = this.o0.o0.d.v();
        this.M0 = tr1VarV2;
        ez2 ez2Var2 = new ez2(tr1VarV2.q(false));
        this.K0 = ez2Var2;
        ez2Var2.z(0.7f, 0.7f);
        this.W0 = new Paint();
        d0(this.j.E.g);
        StringBuilder sb = new StringBuilder("star/star");
        sb.append(this.k0.g ? "L" : "");
        sb.append(this.k0.h ? "R" : "");
        sb.append(".png");
        ez2 ez2Var3 = new ez2(n23.t(sb.toString()));
        this.X0 = ez2Var3;
        ez2Var3.o();
        dz2 dz2Var2 = new dz2("x" + this.k0.d, 20.0f, -16777216, 4.0f, -1, this.a.z, this.f * 150.0f);
        this.Y0 = dz2Var2;
        dz2Var2.h(align);
        ez2 ez2Var4 = new ez2(n23.t("room/door.png"));
        this.Z0 = ez2Var4;
        ez2Var4.o();
        j0(this.p0);
    }

    @Override // defpackage.g33
    public boolean s(int i, float f, float f2) {
        if (super.s(i, f, f2) || this.a1 != null || !this.O0.k(f, f2, false)) {
            return true;
        }
        this.a1 = this.O0;
        return true;
    }

    @Override // defpackage.g33
    public boolean t(int i, float f, float f2, float f3, float f4) {
        if (super.t(i, f, f2, f3, f4) || f2 >= this.e || this.b0 != null) {
            return true;
        }
        float f5 = f3 - f;
        float f6 = this.d;
        if (f5 > f6) {
            i0();
            this.a.m.d(ap2.B);
            return true;
        }
        if (f5 >= (-f6)) {
            return true;
        }
        h0();
        this.a.m.d(ap2.B);
        return true;
    }

    @Override // defpackage.g33
    public void u() {
        this.a.m.d(ap2.B);
        j60 j60Var = this.b0;
        if (j60Var == null) {
            AppView.p(this.o0.e(), this.o0, null);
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
            I(new ak2(this.a, this.o0, this, this.b0));
        }
    }

    @Override // defpackage.g33
    public boolean x(int i, float f, float f2, float f3, float f4, float f5, float f6) {
        if (!super.x(i, f, f2, f3, f4, f5, f6)) {
            ez2 ez2Var = this.a1;
            if (ez2Var != null) {
                ez2Var.e(f3, f4, false);
                ez2 ez2Var2 = this.a1;
                ez2 ez2Var3 = this.O0;
                if (ez2Var2 == ez2Var3) {
                    ez2Var3.e(f3, f4, true);
                    float fAbs = Math.abs(this.S0);
                    float fAbs2 = Math.abs(f5);
                    float fAbs3 = Math.abs(this.T0);
                    float fAbs4 = Math.abs(f6);
                    if (fAbs2 > fAbs - 10.0f && fAbs4 > fAbs3 - 10.0f) {
                        ez2 ez2Var4 = this.O0;
                        ez2Var4.p = f5;
                        ez2Var4.q = f6;
                    }
                    this.S0 = f5;
                    this.T0 = f6;
                    this.U0 = true;
                }
            } else if (this.l0.x(f, f2) && this.l0.x(f3, f4)) {
                this.l0.M(SystemClock.elapsedRealtime() / 1000.0d);
            } else if (this.m0.x(f, f2) && this.m0.x(f3, f4)) {
                double dElapsedRealtime = SystemClock.elapsedRealtime() / 1000.0d;
                if (this.m0.M(dElapsedRealtime)) {
                    this.o0.C();
                    zp2 zp2Var = this.o0;
                    if (zp2Var.u < 100.0d && dElapsedRealtime > this.n0) {
                        this.n0 = dElapsedRealtime + 2.0d;
                        zp2Var.D.i.e();
                        ut1 ut1Var = this.m0;
                        d(ut1Var.d, ut1Var.e);
                        this.a.m.d(ap2.p);
                    }
                }
            }
        }
        return true;
    }

    @Override // defpackage.g33
    public void y(SensorEvent sensorEvent) {
    }

    public final void X(int i, Canvas canvas) {
    }
}
