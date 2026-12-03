package defpackage;

import defpackage.xx;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class iu2 implements w40, xx {
    public final ArrayList a = new ArrayList();
    public boolean b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements lm0 {
        public final /* synthetic */ b60 j;
        public final /* synthetic */ Object k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(b60 b60Var, Object obj) {
            super(0);
            this.j = b60Var;
            this.k = obj;
        }

        @Override // defpackage.lm0
        public final Object invoke() {
            boolean zX = iu2.this.x();
            iu2 iu2Var = iu2.this;
            return zX ? iu2Var.I(this.j, this.k) : iu2Var.p();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends t71 implements lm0 {
        public final /* synthetic */ b60 j;
        public final /* synthetic */ Object k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(b60 b60Var, Object obj) {
            super(0);
            this.j = b60Var;
            this.k = obj;
        }

        @Override // defpackage.lm0
        public final Object invoke() {
            return iu2.this.I(this.j, this.k);
        }
    }

    @Override // defpackage.w40
    public final byte A() {
        return K(W());
    }

    @Override // defpackage.xx
    public final double B(y82 y82Var, int i) {
        y82Var.getClass();
        return M(V(y82Var, i));
    }

    @Override // defpackage.xx
    public final char C(y82 y82Var, int i) {
        y82Var.getClass();
        return L(V(y82Var, i));
    }

    @Override // defpackage.xx
    public final short D(y82 y82Var, int i) {
        y82Var.getClass();
        return S(V(y82Var, i));
    }

    @Override // defpackage.w40
    public final short E() {
        return S(W());
    }

    @Override // defpackage.w40
    public final float F() {
        return O(W());
    }

    @Override // defpackage.xx
    public final long G(y82 y82Var, int i) {
        y82Var.getClass();
        return R(V(y82Var, i));
    }

    @Override // defpackage.w40
    public final double H() {
        return M(W());
    }

    public Object I(b60 b60Var, Object obj) {
        b60Var.getClass();
        return r(b60Var);
    }

    public abstract boolean J(Object obj);

    public abstract byte K(Object obj);

    public abstract char L(Object obj);

    public abstract double M(Object obj);

    public abstract int N(Object obj, y82 y82Var);

    public abstract float O(Object obj);

    public w40 P(Object obj, y82 y82Var) {
        y82Var.getClass();
        X(obj);
        return this;
    }

    public abstract int Q(Object obj);

    public abstract long R(Object obj);

    public abstract short S(Object obj);

    public abstract String T(Object obj);

    public final Object U() {
        return bw.f0(this.a);
    }

    public abstract Object V(y82 y82Var, int i);

    public final Object W() {
        ArrayList arrayList = this.a;
        Object objRemove = arrayList.remove(tv.n(arrayList));
        this.b = true;
        return objRemove;
    }

    public final void X(Object obj) {
        this.a.add(obj);
    }

    public final Object Y(Object obj, lm0 lm0Var) {
        X(obj);
        Object objInvoke = lm0Var.invoke();
        if (!this.b) {
            W();
        }
        this.b = false;
        return objInvoke;
    }

    @Override // defpackage.xx
    public int e(y82 y82Var) {
        return xx.a.a(this, y82Var);
    }

    @Override // defpackage.w40
    public final boolean f() {
        return J(W());
    }

    @Override // defpackage.w40
    public final char g() {
        return L(W());
    }

    @Override // defpackage.xx
    public final float h(y82 y82Var, int i) {
        y82Var.getClass();
        return O(V(y82Var, i));
    }

    @Override // defpackage.xx
    public final String k(y82 y82Var, int i) {
        y82Var.getClass();
        return T(V(y82Var, i));
    }

    @Override // defpackage.xx
    public final w40 l(y82 y82Var, int i) {
        y82Var.getClass();
        return P(V(y82Var, i), y82Var.h(i));
    }

    @Override // defpackage.w40
    public final int m() {
        return Q(W());
    }

    @Override // defpackage.xx
    public final byte n(y82 y82Var, int i) {
        y82Var.getClass();
        return K(V(y82Var, i));
    }

    @Override // defpackage.xx
    public final Object o(y82 y82Var, int i, b60 b60Var, Object obj) {
        y82Var.getClass();
        b60Var.getClass();
        return Y(V(y82Var, i), new b(b60Var, obj));
    }

    @Override // defpackage.w40
    public final Void p() {
        return null;
    }

    @Override // defpackage.w40
    public final w40 q(y82 y82Var) {
        y82Var.getClass();
        return P(W(), y82Var);
    }

    @Override // defpackage.w40
    public abstract Object r(b60 b60Var);

    @Override // defpackage.xx
    public final int s(y82 y82Var, int i) {
        y82Var.getClass();
        return Q(V(y82Var, i));
    }

    @Override // defpackage.w40
    public final String t() {
        return T(W());
    }

    @Override // defpackage.xx
    public final Object u(y82 y82Var, int i, b60 b60Var, Object obj) {
        y82Var.getClass();
        b60Var.getClass();
        return Y(V(y82Var, i), new a(b60Var, obj));
    }

    @Override // defpackage.w40
    public final int v(y82 y82Var) {
        y82Var.getClass();
        return N(W(), y82Var);
    }

    @Override // defpackage.w40
    public final long w() {
        return R(W());
    }

    @Override // defpackage.w40
    public abstract boolean x();

    @Override // defpackage.xx
    public boolean y() {
        return xx.a.b(this);
    }

    @Override // defpackage.xx
    public final boolean z(y82 y82Var, int i) {
        y82Var.getClass();
        return J(V(y82Var, i));
    }
}
