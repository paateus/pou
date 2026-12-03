package defpackage;

import defpackage.ls;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class py extends un {
    public final int m;
    public final qn n;

    public py(int i, qn qnVar, nm0 nm0Var) {
        super(i, nm0Var);
        this.m = i;
        this.n = qnVar;
        if (qnVar == qn.a) {
            om3.a("This implementation does not support suspension for senders, use ", g12.b(un.class).c(), " instead");
            throw null;
        }
        if (i >= 1) {
            return;
        }
        gs2.a("Buffered channel capacity must be at least 1, but ", i, " was specified");
        throw null;
    }

    public static /* synthetic */ Object q1(py pyVar, Object obj, r10 r10Var) throws Throwable {
        d03 d03VarC;
        Object objS1 = pyVar.s1(obj, true);
        if (!(objS1 instanceof ls.a)) {
            return j03.a;
        }
        ls.e(objS1);
        nm0 nm0Var = pyVar.b;
        if (nm0Var == null || (d03VarC = vm1.c(nm0Var, obj, null, 2, null)) == null) {
            throw pyVar.k0();
        }
        xc0.a(d03VarC, pyVar.k0());
        throw d03VarC;
    }

    @Override // defpackage.un, defpackage.m82
    public Object k(Object obj, r10 r10Var) {
        return q1(this, obj, r10Var);
    }

    public final Object r1(Object obj, boolean z) {
        nm0 nm0Var;
        d03 d03VarC;
        Object objU = super.u(obj);
        if (ls.i(objU) || ls.h(objU)) {
            return objU;
        }
        if (!z || (nm0Var = this.b) == null || (d03VarC = vm1.c(nm0Var, obj, null, 2, null)) == null) {
            return ls.b.c(j03.a);
        }
        throw d03VarC;
    }

    public final Object s1(Object obj, boolean z) {
        return this.n == qn.c ? r1(obj, z) : g1(obj);
    }

    @Override // defpackage.un, defpackage.m82
    public Object u(Object obj) {
        return s1(obj, false);
    }

    @Override // defpackage.un
    public boolean y0() {
        return this.n == qn.b;
    }
}
