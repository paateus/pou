package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class k21 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class a extends nn0 implements nm0 {
        public a(Object obj) {
            super(1, obj, m21.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        public final void f(Throwable th) {
            ((m21) this.receiver).w(th);
        }

        @Override // defpackage.nm0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            f((Throwable) obj);
            return j03.a;
        }
    }

    public static final dx a(b21 b21Var) {
        return new d21(b21Var);
    }

    public static /* synthetic */ dx b(b21 b21Var, int i, Object obj) {
        if ((i & 1) != 0) {
            b21Var = null;
        }
        return j21.a(b21Var);
    }

    public static final void c(a20 a20Var, CancellationException cancellationException) {
        b21 b21Var = (b21) a20Var.get(b21.So);
        if (b21Var != null) {
            b21Var.c(cancellationException);
        }
    }

    public static /* synthetic */ void d(a20 a20Var, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        j21.c(a20Var, cancellationException);
    }

    public static final h70 e(b21 b21Var, h70 h70Var) {
        return j(b21Var, false, new j70(h70Var), 1, null);
    }

    public static final void f(a20 a20Var) {
        b21 b21Var = (b21) a20Var.get(b21.So);
        if (b21Var != null) {
            j21.g(b21Var);
        }
    }

    public static final void g(b21 b21Var) {
        if (!b21Var.isActive()) {
            throw b21Var.l();
        }
    }

    public static final b21 h(a20 a20Var) {
        b21 b21Var = (b21) a20Var.get(b21.So);
        if (b21Var != null) {
            return b21Var;
        }
        n21.a("Current context doesn't contain Job in it: ", a20Var);
        return null;
    }

    public static final h70 i(b21 b21Var, boolean z, m21 m21Var) {
        return b21Var instanceof o21 ? ((o21) b21Var).p0(z, m21Var) : b21Var.f(m21Var.v(), z, new a(m21Var));
    }

    public static /* synthetic */ h70 j(b21 b21Var, boolean z, m21 m21Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return j21.i(b21Var, z, m21Var);
    }

    public static final boolean k(a20 a20Var) {
        b21 b21Var = (b21) a20Var.get(b21.So);
        if (b21Var != null) {
            return b21Var.isActive();
        }
        return true;
    }
}
