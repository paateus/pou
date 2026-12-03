package defpackage;

import defpackage.yb0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class k implements yb0, yx {
    @Override // defpackage.yb0
    public abstract void A(long j);

    @Override // defpackage.yx
    public void B(y82 y82Var, int i, l92 l92Var, Object obj) {
        y82Var.getClass();
        l92Var.getClass();
        if (H(y82Var, i)) {
            p(l92Var, obj);
        }
    }

    @Override // defpackage.yx
    public final void C(y82 y82Var, int i, byte b) {
        y82Var.getClass();
        if (H(y82Var, i)) {
            k(b);
        }
    }

    @Override // defpackage.yb0
    public void E(String str) {
        str.getClass();
        J(str);
    }

    @Override // defpackage.yx
    public final void F(y82 y82Var, int i, float f) {
        y82Var.getClass();
        if (H(y82Var, i)) {
            o(f);
        }
    }

    @Override // defpackage.yb0
    public yx G(y82 y82Var, int i) {
        return yb0.a.a(this, y82Var, i);
    }

    public boolean H(y82 y82Var, int i) {
        y82Var.getClass();
        return true;
    }

    public void I(l92 l92Var, Object obj) {
        yb0.a.c(this, l92Var, obj);
    }

    public void J(Object obj) {
        obj.getClass();
        throw new k92("Non-serializable " + g12.b(obj.getClass()) + " is not supported by " + g12.b(getClass()) + " encoder");
    }

    public void b(y82 y82Var) {
        y82Var.getClass();
    }

    @Override // defpackage.yb0
    public yx c(y82 y82Var) {
        y82Var.getClass();
        return this;
    }

    public boolean e(y82 y82Var, int i) {
        return yx.a.a(this, y82Var, i);
    }

    @Override // defpackage.yb0
    public void f() {
        throw new k92("'null' is not supported by default");
    }

    @Override // defpackage.yb0
    public void g(double d) {
        J(Double.valueOf(d));
    }

    @Override // defpackage.yb0
    public abstract void h(short s);

    @Override // defpackage.yx
    public final void i(y82 y82Var, int i, int i2) {
        y82Var.getClass();
        if (H(y82Var, i)) {
            w(i2);
        }
    }

    @Override // defpackage.yx
    public final void j(y82 y82Var, int i, long j) {
        y82Var.getClass();
        if (H(y82Var, i)) {
            A(j);
        }
    }

    @Override // defpackage.yb0
    public abstract void k(byte b);

    @Override // defpackage.yb0
    public void l(boolean z) {
        J(Boolean.valueOf(z));
    }

    @Override // defpackage.yb0
    public yb0 m(y82 y82Var) {
        y82Var.getClass();
        return this;
    }

    @Override // defpackage.yx
    public final void n(y82 y82Var, int i, boolean z) {
        y82Var.getClass();
        if (H(y82Var, i)) {
            l(z);
        }
    }

    @Override // defpackage.yb0
    public void o(float f) {
        J(Float.valueOf(f));
    }

    @Override // defpackage.yb0
    public void p(l92 l92Var, Object obj) {
        yb0.a.d(this, l92Var, obj);
    }

    @Override // defpackage.yx
    public final void q(y82 y82Var, int i, double d) {
        y82Var.getClass();
        if (H(y82Var, i)) {
            g(d);
        }
    }

    @Override // defpackage.yb0
    public void r(char c) {
        J(Character.valueOf(c));
    }

    @Override // defpackage.yb0
    public void s() {
        yb0.a.b(this);
    }

    @Override // defpackage.yb0
    public void t(y82 y82Var, int i) {
        y82Var.getClass();
        J(Integer.valueOf(i));
    }

    @Override // defpackage.yx
    public final void u(y82 y82Var, int i, char c) {
        y82Var.getClass();
        if (H(y82Var, i)) {
            r(c);
        }
    }

    @Override // defpackage.yx
    public final void v(y82 y82Var, int i, String str) {
        y82Var.getClass();
        str.getClass();
        if (H(y82Var, i)) {
            E(str);
        }
    }

    @Override // defpackage.yb0
    public abstract void w(int i);

    public void x(y82 y82Var, int i, l92 l92Var, Object obj) {
        y82Var.getClass();
        l92Var.getClass();
        if (H(y82Var, i)) {
            I(l92Var, obj);
        }
    }

    @Override // defpackage.yx
    public final yb0 y(y82 y82Var, int i) {
        y82Var.getClass();
        return H(y82Var, i) ? m(y82Var.h(i)) : nk1.a;
    }

    @Override // defpackage.yx
    public final void z(y82 y82Var, int i, short s) {
        y82Var.getClass();
        if (H(y82Var, i)) {
            h(s);
        }
    }
}
