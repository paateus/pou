package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class p20 {
    public static final o20 a(a20 a20Var) {
        if (a20Var.get(b21.So) == null) {
            a20Var = a20Var.plus(k21.b(null, 1, null));
        }
        return new o10(a20Var);
    }

    public static final o20 b() {
        return new o10(at2.b(null, 1, null).plus(c70.c()));
    }

    public static final void c(o20 o20Var, CancellationException cancellationException) {
        b21 b21Var = (b21) o20Var.getCoroutineContext().get(b21.So);
        if (b21Var != null) {
            b21Var.c(cancellationException);
        } else {
            n21.a("Scope cannot be cancelled because it does not have a job: ", o20Var);
        }
    }

    public static /* synthetic */ void d(o20 o20Var, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        c(o20Var, cancellationException);
    }

    public static final Object e(bn0 bn0Var, r10 r10Var) {
        a72 a72Var = new a72(r10Var.getContext(), r10Var);
        Object objD = g03.d(a72Var, a72Var, bn0Var);
        if (objD == xz0.f()) {
            t40.c(r10Var);
        }
        return objD;
    }

    public static final void f(o20 o20Var) {
        j21.f(o20Var.getCoroutineContext());
    }

    public static final boolean g(o20 o20Var) {
        b21 b21Var = (b21) o20Var.getCoroutineContext().get(b21.So);
        if (b21Var != null) {
            return b21Var.isActive();
        }
        return true;
    }

    public static final o20 h(o20 o20Var, a20 a20Var) {
        return new o10(o20Var.getCoroutineContext().plus(a20Var));
    }
}
