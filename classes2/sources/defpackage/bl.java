package defpackage;

import android.graphics.Canvas;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class bl {
    public float a;
    public float b = 90.0f;
    public km c;
    public ut1 d;
    public ep1 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public double n;

    public bl(float f) {
        this.a = f;
    }

    public void a(Canvas canvas, float f) {
        canvas.save();
        q23 q23Var = this.c.f;
        canvas.translate(q23Var.a * f, (-q23Var.b) * f);
        ut1 ut1Var = this.d;
        if (ut1Var != null) {
            ut1Var.d(canvas);
        } else {
            this.e.b(canvas);
        }
        canvas.restore();
    }

    public void b(float f, float f2) {
        ut1 ut1Var = this.d;
        if (ut1Var != null) {
            ut1Var.z(f, f2);
        } else {
            this.e.e(f, f2);
        }
    }

    public void c() {
        this.g = true;
        this.f = true;
        this.j = false;
        this.i = false;
        this.h = false;
        e();
    }

    public void d(boolean z) {
        this.k = true;
        ut1 ut1Var = this.d;
        if (ut1Var != null) {
            ut1Var.m0(z);
        } else {
            this.e.q(z);
        }
    }

    public void e() {
        if (this.k) {
            this.k = false;
            ut1 ut1Var = this.d;
            if (ut1Var != null) {
                ut1Var.n0();
            } else {
                this.e.r();
            }
        }
    }

    public void f() {
        ut1 ut1Var = this.d;
        if (ut1Var == null) {
            this.e.o(this.c.k().a * this.a, ((-this.c.k().b) * this.a) + this.b);
            return;
        }
        ut1Var.d = this.c.k().a * this.a;
        this.d.e = (((-this.c.k().b) * this.a) + this.b) - this.d.q;
    }
}
