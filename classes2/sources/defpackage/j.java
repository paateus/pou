package defpackage;

import defpackage.w40;
import defpackage.xx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class j implements w40, xx {
    @Override // defpackage.w40
    public abstract byte A();

    @Override // defpackage.xx
    public final double B(y82 y82Var, int i) {
        y82Var.getClass();
        return H();
    }

    @Override // defpackage.xx
    public final char C(y82 y82Var, int i) {
        y82Var.getClass();
        return g();
    }

    @Override // defpackage.xx
    public final short D(y82 y82Var, int i) {
        y82Var.getClass();
        return E();
    }

    @Override // defpackage.w40
    public abstract short E();

    @Override // defpackage.w40
    public float F() {
        Object objJ = J();
        objJ.getClass();
        return ((Float) objJ).floatValue();
    }

    @Override // defpackage.xx
    public final long G(y82 y82Var, int i) {
        y82Var.getClass();
        return w();
    }

    @Override // defpackage.w40
    public double H() {
        Object objJ = J();
        objJ.getClass();
        return ((Double) objJ).doubleValue();
    }

    public Object I(b60 b60Var, Object obj) {
        b60Var.getClass();
        return r(b60Var);
    }

    public Object J() {
        throw new k92(g12.b(getClass()) + " can't retrieve untyped values");
    }

    public void b(y82 y82Var) {
        y82Var.getClass();
    }

    @Override // defpackage.w40
    public xx c(y82 y82Var) {
        y82Var.getClass();
        return this;
    }

    @Override // defpackage.xx
    public int e(y82 y82Var) {
        return xx.a.a(this, y82Var);
    }

    @Override // defpackage.w40
    public boolean f() {
        Object objJ = J();
        objJ.getClass();
        return ((Boolean) objJ).booleanValue();
    }

    @Override // defpackage.w40
    public char g() {
        Object objJ = J();
        objJ.getClass();
        return ((Character) objJ).charValue();
    }

    @Override // defpackage.xx
    public final float h(y82 y82Var, int i) {
        y82Var.getClass();
        return F();
    }

    @Override // defpackage.xx
    public final String k(y82 y82Var, int i) {
        y82Var.getClass();
        return t();
    }

    @Override // defpackage.xx
    public w40 l(y82 y82Var, int i) {
        y82Var.getClass();
        return q(y82Var.h(i));
    }

    @Override // defpackage.w40
    public abstract int m();

    @Override // defpackage.xx
    public final byte n(y82 y82Var, int i) {
        y82Var.getClass();
        return A();
    }

    public Object o(y82 y82Var, int i, b60 b60Var, Object obj) {
        y82Var.getClass();
        b60Var.getClass();
        return I(b60Var, obj);
    }

    @Override // defpackage.w40
    public Void p() {
        return null;
    }

    @Override // defpackage.w40
    public w40 q(y82 y82Var) {
        y82Var.getClass();
        return this;
    }

    @Override // defpackage.w40
    public Object r(b60 b60Var) {
        return w40.a.a(this, b60Var);
    }

    @Override // defpackage.xx
    public final int s(y82 y82Var, int i) {
        y82Var.getClass();
        return m();
    }

    @Override // defpackage.w40
    public String t() {
        Object objJ = J();
        objJ.getClass();
        return (String) objJ;
    }

    @Override // defpackage.xx
    public final Object u(y82 y82Var, int i, b60 b60Var, Object obj) {
        y82Var.getClass();
        b60Var.getClass();
        return (b60Var.getDescriptor().c() || x()) ? I(b60Var, obj) : p();
    }

    @Override // defpackage.w40
    public int v(y82 y82Var) {
        y82Var.getClass();
        Object objJ = J();
        objJ.getClass();
        return ((Integer) objJ).intValue();
    }

    @Override // defpackage.w40
    public abstract long w();

    @Override // defpackage.w40
    public boolean x() {
        return true;
    }

    @Override // defpackage.xx
    public boolean y() {
        return xx.a.b(this);
    }

    @Override // defpackage.xx
    public final boolean z(y82 y82Var, int i) {
        y82Var.getClass();
        return f();
    }
}
