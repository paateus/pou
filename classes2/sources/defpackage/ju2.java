package defpackage;

import defpackage.yb0;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class ju2 implements yb0, yx {
    public final ArrayList a = new ArrayList();

    private final boolean H(y82 y82Var, int i) {
        Z(X(y82Var, i));
        return true;
    }

    @Override // defpackage.yb0
    public final void A(long j) {
        R(Y(), j);
    }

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
        K(X(y82Var, i), b);
    }

    @Override // defpackage.yb0
    public final void E(String str) {
        str.getClass();
        T(Y(), str);
    }

    @Override // defpackage.yx
    public final void F(y82 y82Var, int i, float f) {
        y82Var.getClass();
        O(X(y82Var, i), f);
    }

    @Override // defpackage.yb0
    public yx G(y82 y82Var, int i) {
        return yb0.a.a(this, y82Var, i);
    }

    public void I(l92 l92Var, Object obj) {
        yb0.a.c(this, l92Var, obj);
    }

    public abstract void J(Object obj, boolean z);

    public abstract void K(Object obj, byte b);

    public abstract void L(Object obj, char c);

    public abstract void M(Object obj, double d);

    public abstract void N(Object obj, y82 y82Var, int i);

    public abstract void O(Object obj, float f);

    public yb0 P(Object obj, y82 y82Var) {
        y82Var.getClass();
        Z(obj);
        return this;
    }

    public abstract void Q(Object obj, int i);

    public abstract void R(Object obj, long j);

    public abstract void S(Object obj, short s);

    public abstract void T(Object obj, String str);

    public abstract void U(y82 y82Var);

    public final Object V() {
        return bw.e0(this.a);
    }

    public final Object W() {
        return bw.f0(this.a);
    }

    public abstract Object X(y82 y82Var, int i);

    public final Object Y() {
        if (this.a.isEmpty()) {
            throw new k92("No tag in stack for requested element");
        }
        ArrayList arrayList = this.a;
        return arrayList.remove(tv.n(arrayList));
    }

    public final void Z(Object obj) {
        this.a.add(obj);
    }

    @Override // defpackage.yx
    public final void b(y82 y82Var) {
        y82Var.getClass();
        if (!this.a.isEmpty()) {
            Y();
        }
        U(y82Var);
    }

    @Override // defpackage.yb0
    public final void g(double d) {
        M(Y(), d);
    }

    @Override // defpackage.yb0
    public final void h(short s) {
        S(Y(), s);
    }

    @Override // defpackage.yx
    public final void i(y82 y82Var, int i, int i2) {
        y82Var.getClass();
        Q(X(y82Var, i), i2);
    }

    @Override // defpackage.yx
    public final void j(y82 y82Var, int i, long j) {
        y82Var.getClass();
        R(X(y82Var, i), j);
    }

    @Override // defpackage.yb0
    public final void k(byte b) {
        K(Y(), b);
    }

    @Override // defpackage.yb0
    public final void l(boolean z) {
        J(Y(), z);
    }

    @Override // defpackage.yb0
    public final yb0 m(y82 y82Var) {
        y82Var.getClass();
        return P(Y(), y82Var);
    }

    @Override // defpackage.yx
    public final void n(y82 y82Var, int i, boolean z) {
        y82Var.getClass();
        J(X(y82Var, i), z);
    }

    @Override // defpackage.yb0
    public final void o(float f) {
        O(Y(), f);
    }

    @Override // defpackage.yb0
    public abstract void p(l92 l92Var, Object obj);

    @Override // defpackage.yx
    public final void q(y82 y82Var, int i, double d) {
        y82Var.getClass();
        M(X(y82Var, i), d);
    }

    @Override // defpackage.yb0
    public final void r(char c) {
        L(Y(), c);
    }

    @Override // defpackage.yb0
    public final void t(y82 y82Var, int i) {
        y82Var.getClass();
        N(Y(), y82Var, i);
    }

    @Override // defpackage.yx
    public final void u(y82 y82Var, int i, char c) {
        y82Var.getClass();
        L(X(y82Var, i), c);
    }

    @Override // defpackage.yx
    public final void v(y82 y82Var, int i, String str) {
        y82Var.getClass();
        str.getClass();
        T(X(y82Var, i), str);
    }

    @Override // defpackage.yb0
    public final void w(int i) {
        Q(Y(), i);
    }

    @Override // defpackage.yx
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
        return P(X(y82Var, i), y82Var.h(i));
    }

    @Override // defpackage.yx
    public final void z(y82 y82Var, int i, short s) {
        y82Var.getClass();
        S(X(y82Var, i), s);
    }
}
