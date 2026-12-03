package defpackage;

import defpackage.up;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class zp extends x60 implements xp, r20, p43 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(zp.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(zp.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(zp.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final r10 d;
    public final a20 e;

    public zp(r10 r10Var, int i) {
        super(i);
        this.d = r10Var;
        this.e = r10Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = g2.a;
    }

    public static /* synthetic */ void S(zp zpVar, Object obj, int i, cn0 cn0Var, int i2, Object obj2) {
        if (obj2 != null) {
            nk.a("Super calls with default arguments not supported in this target, function: resumeImpl");
            return;
        }
        if ((i2 & 4) != 0) {
            cn0Var = null;
        }
        zpVar.R(obj, i, cn0Var);
    }

    public static j03 j(nm0 nm0Var, Throwable th, Object obj, a20 a20Var) {
        nm0Var.invoke(th);
        return j03.a;
    }

    public final Object A() {
        b21 b21Var;
        boolean zK = K();
        if (W()) {
            if (z() == null) {
                H();
            }
            if (zK) {
                O();
            }
            return xz0.f();
        }
        if (zK) {
            O();
        }
        Object objB = B();
        if (objB instanceof gx) {
            throw ((gx) objB).a;
        }
        if (!y60.b(this.c) || (b21Var = (b21) getContext().get(b21.So)) == null || b21Var.isActive()) {
            return f(objB);
        }
        CancellationException cancellationExceptionL = b21Var.l();
        c(objB, cancellationExceptionL);
        throw cancellationExceptionL;
    }

    public final Object B() {
        return g.get(this);
    }

    public final String C() {
        Object objB = B();
        return objB instanceof uk1 ? "Active" : objB instanceof eq ? "Cancelled" : "Completed";
    }

    public void G() {
        h70 h70VarH = H();
        if (h70VarH != null && b()) {
            h70VarH.e();
            h.set(this, sk1.a);
        }
    }

    public final h70 H() {
        b21 b21Var = (b21) getContext().get(b21.So);
        if (b21Var == null) {
            return null;
        }
        h70 h70VarJ = k21.j(b21Var, false, new dt(this), 1, null);
        i0.a(h, this, (Object) null, h70VarJ);
        return h70VarJ;
    }

    public final void I(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof g2) {
                if (i0.a(g, this, obj2, obj)) {
                    return;
                }
            } else if ((obj2 instanceof up) || (obj2 instanceof v72)) {
                L(obj, obj2);
            } else {
                if (obj2 instanceof gx) {
                    gx gxVar = (gx) obj2;
                    if (!gxVar.c()) {
                        L(obj, obj2);
                    }
                    if (obj2 instanceof eq) {
                        Throwable th = gxVar.a;
                        if (obj instanceof up) {
                            l((up) obj, th);
                            return;
                        } else {
                            obj.getClass();
                            o((v72) obj, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj2 instanceof ex) {
                    ex exVar = (ex) obj2;
                    if (exVar.b != null) {
                        L(obj, obj2);
                    }
                    if (obj instanceof v72) {
                        return;
                    }
                    obj.getClass();
                    up upVar = (up) obj;
                    if (exVar.c()) {
                        l(upVar, exVar.e);
                        return;
                    } else {
                        if (i0.a(g, this, obj2, ex.b(exVar, null, upVar, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (obj instanceof v72) {
                        return;
                    }
                    obj.getClass();
                    if (i0.a(g, this, obj2, new ex(obj2, (up) obj, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    public final void J(up upVar) {
        I(upVar);
    }

    public final boolean K() {
        if (!y60.c(this.c)) {
            return false;
        }
        r10 r10Var = this.d;
        r10Var.getClass();
        return ((u60) r10Var).r();
    }

    public final void L(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public String M() {
        return "CancellableContinuation";
    }

    public final void N(Throwable th) {
        if (r(th)) {
            return;
        }
        v(th);
        u();
    }

    public final void O() {
        Throwable thW;
        r10 r10Var = this.d;
        u60 u60Var = r10Var instanceof u60 ? (u60) r10Var : null;
        if (u60Var == null || (thW = u60Var.w(this)) == null) {
            return;
        }
        t();
        v(thW);
    }

    public final boolean P() {
        Object obj = g.get(this);
        if ((obj instanceof ex) && ((ex) obj).d != null) {
            t();
            return false;
        }
        f.set(this, 536870911);
        g.set(this, g2.a);
        return true;
    }

    public void Q(Object obj, final nm0 nm0Var) {
        R(obj, this.c, nm0Var != null ? new cn0() { // from class: yp
            @Override // defpackage.cn0
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                return zp.j(nm0Var, (Throwable) obj2, obj3, (a20) obj4);
            }
        } : null);
    }

    public final void R(Object obj, int i, cn0 cn0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof uk1)) {
                zp zpVar = this;
                Object obj3 = obj;
                cn0 cn0Var2 = cn0Var;
                if (obj2 instanceof eq) {
                    eq eqVar = (eq) obj2;
                    if (eqVar.e()) {
                        if (cn0Var2 != null) {
                            zpVar.m(cn0Var2, eqVar.a, obj3);
                            return;
                        }
                        return;
                    }
                }
                zpVar.k(obj3);
                jb4.a();
                return;
            }
            zp zpVar2 = this;
            Object obj4 = obj;
            int i2 = i;
            cn0 cn0Var3 = cn0Var;
            if (i0.a(g, zpVar2, obj2, zpVar2.T((uk1) obj2, obj4, i2, cn0Var3, null))) {
                zpVar2.u();
                zpVar2.w(i2);
                return;
            } else {
                this = zpVar2;
                obj = obj4;
                i = i2;
                cn0Var = cn0Var3;
            }
        }
    }

    public final Object T(uk1 uk1Var, Object obj, int i, cn0 cn0Var, Object obj2) {
        if (obj instanceof gx) {
            return obj;
        }
        if ((y60.b(i) || obj2 != null) && !(cn0Var == null && !(uk1Var instanceof up) && obj2 == null)) {
            return new ex(obj, uk1Var instanceof up ? (up) uk1Var : null, cn0Var, obj2, null, 16, null);
        }
        return obj;
    }

    public final boolean U() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 == 1) {
                    return false;
                }
                t72.a("Already resumed");
                return false;
            }
        } while (!f.compareAndSet(this, i, 1073741824 + (536870911 & i)));
        return true;
    }

    public final ot2 V(Object obj, Object obj2, cn0 cn0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        while (true) {
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof uk1)) {
                Object obj4 = obj2;
                if ((obj3 instanceof ex) && obj4 != null && ((ex) obj3).d == obj4) {
                    return aq.a;
                }
                return null;
            }
            zp zpVar = this;
            Object obj5 = obj;
            Object obj6 = obj2;
            cn0 cn0Var2 = cn0Var;
            if (i0.a(g, zpVar, obj3, zpVar.T((uk1) obj3, obj5, this.c, cn0Var2, obj6))) {
                zpVar.u();
                return aq.a;
            }
            this = zpVar;
            obj = obj5;
            cn0Var = cn0Var2;
            obj2 = obj6;
        }
    }

    public final boolean W() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 == 2) {
                    return false;
                }
                t72.a("Already suspended");
                return false;
            }
        } while (!f.compareAndSet(this, i, 536870912 + (536870911 & i)));
        return true;
    }

    @Override // defpackage.p43
    public void a(v72 v72Var, int i) {
        int i2;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
        do {
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                t72.a("invokeOnCancellation should be called at most once");
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        I(v72Var);
    }

    @Override // defpackage.xp
    public boolean b() {
        return !(B() instanceof uk1);
    }

    @Override // defpackage.x60
    public void c(Object obj, Throwable th) {
        Throwable th2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof uk1) {
                t72.a("Not completed");
                return;
            }
            if (obj2 instanceof gx) {
                return;
            }
            if (obj2 instanceof ex) {
                ex exVar = (ex) obj2;
                if (exVar.c()) {
                    t72.a("Must be called at most once");
                    return;
                }
                Throwable th3 = th;
                th2 = th3;
                if (i0.a(g, this, obj2, ex.b(exVar, null, null, null, null, th3, 15, null))) {
                    exVar.d(this, th2);
                    return;
                }
            } else {
                th2 = th;
                if (i0.a(g, this, obj2, new ex(obj2, null, null, null, th2, 14, null))) {
                    return;
                }
            }
            th = th2;
        }
    }

    @Override // defpackage.x60
    public final r10 d() {
        return this.d;
    }

    @Override // defpackage.x60
    public Throwable e(Object obj) {
        Throwable thE = super.e(obj);
        if (thE != null) {
            return thE;
        }
        return null;
    }

    @Override // defpackage.x60
    public Object f(Object obj) {
        return obj instanceof ex ? ((ex) obj).a : obj;
    }

    @Override // defpackage.r20
    public r20 getCallerFrame() {
        r10 r10Var = this.d;
        if (r10Var instanceof r20) {
            return (r20) r10Var;
        }
        return null;
    }

    @Override // defpackage.r10
    public a20 getContext() {
        return this.e;
    }

    @Override // defpackage.x60
    public Object h() {
        return B();
    }

    @Override // defpackage.xp
    public void i(nm0 nm0Var) {
        bq.c(this, new up.a(nm0Var));
    }

    @Override // defpackage.xp
    public boolean isActive() {
        return B() instanceof uk1;
    }

    public final Void k(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    public final void l(up upVar, Throwable th) {
        try {
            upVar.f(th);
        } catch (Throwable th2) {
            l20.a(getContext(), new hx("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void m(cn0 cn0Var, Throwable th, Object obj) {
        try {
            cn0Var.invoke(th, obj, getContext());
        } catch (Throwable th2) {
            l20.a(getContext(), new hx("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.xp
    public void n(h20 h20Var, Object obj) {
        r10 r10Var = this.d;
        u60 u60Var = r10Var instanceof u60 ? (u60) r10Var : null;
        S(this, obj, (u60Var != null ? u60Var.d : null) == h20Var ? 4 : this.c, null, 4, null);
    }

    public final void o(v72 v72Var, Throwable th) {
        int i = f.get(this) & 536870911;
        if (i == 536870911) {
            t72.a("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            v72Var.s(i, th, getContext());
        } catch (Throwable th2) {
            l20.a(getContext(), new hx("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.xp
    public Object p(Throwable th) {
        return V(new gx(th, false, 2, null), null, null);
    }

    @Override // defpackage.xp
    public Object q(Object obj, Object obj2, cn0 cn0Var) {
        return V(obj, obj2, cn0Var);
    }

    public final boolean r(Throwable th) {
        if (!K()) {
            return false;
        }
        r10 r10Var = this.d;
        r10Var.getClass();
        return ((u60) r10Var).t(th);
    }

    @Override // defpackage.r10
    public void resumeWith(Object obj) {
        S(this, ix.c(obj, this), this.c, null, 4, null);
    }

    @Override // defpackage.xp
    public void s(Object obj, cn0 cn0Var) {
        R(obj, this.c, cn0Var);
    }

    public final void t() {
        h70 h70VarZ = z();
        if (h70VarZ == null) {
            return;
        }
        h70VarZ.e();
        h.set(this, sk1.a);
    }

    public String toString() {
        return M() + '(' + u40.c(this.d) + "){" + C() + "}@" + u40.b(this);
    }

    public final void u() {
        if (K()) {
            return;
        }
        t();
    }

    @Override // defpackage.xp
    public boolean v(Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof uk1)) {
                return false;
            }
        } while (!i0.a(g, this, obj, new eq(this, th, (obj instanceof up) || (obj instanceof v72))));
        uk1 uk1Var = (uk1) obj;
        if (uk1Var instanceof up) {
            l((up) obj, th);
        } else if (uk1Var instanceof v72) {
            o((v72) obj, th);
        }
        u();
        w(this.c);
        return true;
    }

    public final void w(int i) {
        if (U()) {
            return;
        }
        y60.a(this, i);
    }

    @Override // defpackage.xp
    public void x(Object obj) {
        w(this.c);
    }

    public Throwable y(b21 b21Var) {
        return b21Var.l();
    }

    public final h70 z() {
        return (h70) h.get(this);
    }
}
