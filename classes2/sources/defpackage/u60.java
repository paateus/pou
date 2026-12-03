package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class u60 extends x60 implements r20, r10 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(u60.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final h20 d;
    public final r10 e;
    public Object f;
    public final Object g;

    public u60(h20 h20Var, r10 r10Var) {
        super(-1);
        this.d = h20Var;
        this.e = r10Var;
        this.f = v60.a;
        this.g = lv2.e(getContext());
    }

    @Override // defpackage.r20
    public r20 getCallerFrame() {
        r10 r10Var = this.e;
        if (r10Var instanceof r20) {
            return (r20) r10Var;
        }
        return null;
    }

    @Override // defpackage.r10
    public a20 getContext() {
        return this.e.getContext();
    }

    @Override // defpackage.x60
    public Object h() {
        Object obj = this.f;
        this.f = v60.a;
        return obj;
    }

    public final void j() {
        while (h.get(this) == v60.b) {
        }
    }

    public final zp k() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                h.set(this, v60.b);
                return null;
            }
            if (obj instanceof zp) {
                if (i0.a(h, this, obj, v60.b)) {
                    return (zp) obj;
                }
            } else if (obj != v60.b && !(obj instanceof Throwable)) {
                n21.a("Inconsistent state ", obj);
                return null;
            }
        }
    }

    public final void l(a20 a20Var, Object obj) {
        this.f = obj;
        this.c = 1;
        this.d.m(a20Var, this);
    }

    public final zp m() {
        Object obj = h.get(this);
        if (obj instanceof zp) {
            return (zp) obj;
        }
        return null;
    }

    public final boolean r() {
        return h.get(this) != null;
    }

    @Override // defpackage.r10
    public void resumeWith(Object obj) {
        Object objB = ix.b(obj);
        if (v60.d(this.d, getContext())) {
            this.f = objB;
            this.c = 0;
            v60.c(this.d, getContext(), this);
            return;
        }
        qc0 qc0VarB = mv2.a.b();
        if (qc0VarB.z0()) {
            this.f = objB;
            this.c = 0;
            qc0VarB.p0(this);
            return;
        }
        qc0VarB.w0(true);
        try {
            a20 context = getContext();
            Object objF = lv2.f(context, this.g);
            try {
                this.e.resumeWith(obj);
                j03 j03Var = j03.a;
                while (qc0VarB.F0()) {
                }
            } finally {
                lv2.d(context, objF);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final boolean t(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            ot2 ot2Var = v60.b;
            if (vz0.a(obj, ot2Var)) {
                if (i0.a(h, this, ot2Var, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (i0.a(h, this, obj, (Object) null)) {
                    return false;
                }
            }
        }
    }

    public String toString() {
        return "DispatchedContinuation[" + this.d + ", " + u40.c(this.e) + ']';
    }

    public final void u() {
        j();
        zp zpVarM = m();
        if (zpVarM != null) {
            zpVarM.t();
        }
    }

    public final Throwable w(xp xpVar) {
        ot2 ot2Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            ot2Var = v60.b;
            if (obj != ot2Var) {
                if (!(obj instanceof Throwable)) {
                    n21.a("Inconsistent state ", obj);
                    return null;
                }
                if (i0.a(h, this, obj, (Object) null)) {
                    return (Throwable) obj;
                }
                kn.a("Failed requirement.");
                return null;
            }
        } while (!i0.a(h, this, ot2Var, xpVar));
        return null;
    }

    @Override // defpackage.x60
    public r10 d() {
        return this;
    }
}
