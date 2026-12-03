package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class jf0 {
    public float b;
    public float c;
    public Paint g;
    public jd0 h;
    public jd0 i;
    public float j;
    public float k;
    public boolean l;
    public double m;
    public double n;
    public double o;
    public double p;
    public oe0 q;
    public ez2 r;
    public boolean s;
    public zd0 t;
    public ez2 u;
    public boolean v;
    public ic1 w;
    public ez2 x;
    public float a = 2.25f;
    public Paint d = new Paint(1);
    public Paint e = new Paint(1);
    public Paint f = new Paint(1);

    public jf0(float f) {
        this.b = f;
        this.c = 30.0f * f * 2.25f;
        Paint paint = new Paint(1);
        this.g = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.h = new jd0(this.d, this.e, this.f, this.g, f);
        this.i = new jd0(this.d, this.e, this.f, this.g, f);
        this.o = 0.3d;
        l();
        ez2 ez2VarO = new ez2(null).o();
        this.r = ez2VarO;
        ez2VarO.z(f, f);
        ez2 ez2VarO2 = new ez2(null).o();
        this.u = ez2VarO2;
        ez2VarO2.z(f, f);
        this.x = new ez2(null).o();
    }

    public void a(float f, float f2) {
        this.h.a(f - this.c, f2);
        this.i.a(this.c + f, f2);
        this.j = f;
        this.k = f2;
        if (this.q != null) {
            w();
        }
        if (this.t != null) {
            v();
        }
        if (this.w != null) {
            x();
        }
    }

    public void b() {
        this.h.b();
        this.i.b();
    }

    public void c(Canvas canvas) {
        this.h.c(canvas);
        this.i.c(canvas);
        if (this.q != null) {
            this.r.f(canvas);
        }
    }

    public void d(Canvas canvas) {
        if (this.t != null) {
            this.u.f(canvas);
        }
    }

    public void e(Canvas canvas) {
        if (this.w != null) {
            this.x.f(canvas);
        }
    }

    public void f(Canvas canvas, boolean z) {
        this.h.e(canvas, z);
        this.i.e(canvas, z);
    }

    public float g() {
        return this.k;
    }

    public void h(float f, float f2) {
        this.h.f(f, f2);
        this.i.f(f, f2);
    }

    public void i() {
        this.h.g();
        this.i.g();
    }

    public void j() {
        this.h.h();
        this.i.h();
    }

    public void k() {
        this.h.i();
        this.i.i();
    }

    public void l() {
        this.m = (SystemClock.elapsedRealtime() / 1000) + 2 + (Math.random() * 2.0d);
    }

    public void m(ld0 ld0Var) {
        if (ld0Var != null) {
            this.d.setColor(ld0Var.v().n() - 16777216);
        }
    }

    public void n(zd0 zd0Var) {
        Bitmap bitmapO;
        if (zd0Var == null || (bitmapO = zd0Var.v().o()) == null) {
            this.t = null;
        } else {
            this.t = zd0Var;
            this.u.q(bitmapO);
            v();
        }
        this.s = this.t != null;
    }

    public void o(oe0 oe0Var) {
        if (oe0Var == null) {
            this.q = null;
            return;
        }
        Bitmap bitmapN = oe0Var.v().n();
        if (bitmapN == null) {
            this.q = null;
            return;
        }
        this.q = oe0Var;
        this.r.q(bitmapN);
        w();
    }

    public void p(af0 af0Var) {
        Paint paint = this.g;
        if (af0Var == null) {
            paint.setColor(-15658735);
            this.g.setStrokeWidth(this.a * 3.0f * this.b);
        } else {
            paint.setColor(af0Var.v().n());
            this.g.setStrokeWidth(af0Var.v().q() * this.a * this.b);
        }
    }

    public void q(mf0 mf0Var) {
        Paint paint = this.e;
        if (mf0Var == null) {
            paint.setColor(this.f.getColor());
            jd0 jd0Var = this.h;
            this.i.H = false;
            jd0Var.H = false;
            return;
        }
        paint.setColor(mf0Var.v().n());
        jd0 jd0Var2 = this.h;
        this.i.H = true;
        jd0Var2.H = true;
    }

    public void r(int i) {
        if (!this.h.H) {
            this.e.setColor(i);
        }
        this.f.setColor(i);
    }

    public void s(ic1 ic1Var) {
        Bitmap bitmapQ;
        if (ic1Var == null || (bitmapQ = ic1Var.v().q(this.b)) == null) {
            this.w = null;
        } else {
            this.w = ic1Var;
            this.x.q(bitmapQ);
            x();
        }
        this.v = this.w != null;
    }

    public void t(double d) {
        if (this.l) {
            if (d > this.n) {
                this.l = false;
                this.h.g();
                this.i.g();
                return;
            }
            return;
        }
        if (d > this.m) {
            this.l = true;
            this.h.b();
            this.i.b();
            this.n = d + this.o;
            l();
        }
    }

    public void u(double d) {
        if (d > this.p) {
            this.p = d + 0.05d;
            jd0 jd0Var = this.h;
            jd0 jd0Var2 = this.i;
            float f = -jd0Var2.J;
            jd0Var2.J = f;
            jd0Var.J = f;
        }
    }

    public final void v() {
        this.u.s(this.j, this.k + (this.t.v().v() * this.a * this.b));
    }

    public final void w() {
        this.r.s(this.j, this.k + (this.q.v().r() * this.a * this.b));
    }

    public final void x() {
        this.x.s(this.j, this.k + (this.w.v().v() * this.a * this.b));
    }
}
