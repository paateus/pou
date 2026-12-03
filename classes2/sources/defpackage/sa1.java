package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class sa1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(sa1.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(sa1.class, Object.class, "_prev$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(sa1.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    public final boolean c(sa1 sa1Var, int i) {
        sa1 sa1VarM;
        do {
            sa1VarM = m();
            if (sa1VarM instanceof ca1) {
                return (((ca1) sa1VarM).d & i) == 0 && sa1VarM.c(sa1Var, i);
            }
        } while (!sa1VarM.d(sa1Var, this));
        return true;
    }

    public final boolean d(sa1 sa1Var, sa1 sa1Var2) {
        b.set(sa1Var, this);
        a.set(sa1Var, sa1Var2);
        if (!i0.a(a, this, sa1Var2, sa1Var)) {
            return false;
        }
        sa1Var.j(sa1Var2);
        return true;
    }

    public final boolean f(sa1 sa1Var) {
        b.set(sa1Var, this);
        a.set(sa1Var, this);
        while (k() == this) {
            if (i0.a(a, this, this, sa1Var)) {
                sa1Var.j(this);
                return true;
            }
        }
        return false;
    }

    public final void g(int i) {
        c(new ca1(i), i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if (i0.a(defpackage.sa1.a, r3, r2, ((defpackage.q22) r4).a) != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sa1 h() {
        while (true) {
            sa1 sa1Var = (sa1) b.get(this);
            sa1 sa1Var2 = sa1Var;
            while (true) {
                sa1 sa1Var3 = null;
                while (true) {
                    Object obj = a.get(sa1Var2);
                    if (obj == this) {
                        if (sa1Var == sa1Var2 || i0.a(b, this, sa1Var, sa1Var2)) {
                            break;
                        }
                    } else {
                        if (q()) {
                            return null;
                        }
                        if (!(obj instanceof q22)) {
                            obj.getClass();
                            sa1Var3 = sa1Var2;
                            sa1Var2 = (sa1) obj;
                        } else {
                            if (sa1Var3 != null) {
                                break;
                            }
                            sa1Var2 = (sa1) b.get(sa1Var2);
                        }
                    }
                }
                sa1Var2 = sa1Var3;
            }
        }
    }

    public final sa1 i(sa1 sa1Var) {
        while (sa1Var.q()) {
            sa1Var = (sa1) b.get(sa1Var);
        }
        return sa1Var;
    }

    public final void j(sa1 sa1Var) {
        sa1 sa1Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
        do {
            sa1Var2 = (sa1) atomicReferenceFieldUpdater.get(sa1Var);
            if (k() != sa1Var) {
                return;
            }
        } while (!i0.a(b, sa1Var, sa1Var2, this));
        if (q()) {
            sa1Var.h();
        }
    }

    public final Object k() {
        return a.get(this);
    }

    public final sa1 l() {
        sa1 sa1Var;
        Object objK = k();
        q22 q22Var = objK instanceof q22 ? (q22) objK : null;
        if (q22Var != null && (sa1Var = q22Var.a) != null) {
            return sa1Var;
        }
        objK.getClass();
        return (sa1) objK;
    }

    public final sa1 m() {
        sa1 sa1VarH = h();
        return sa1VarH == null ? i((sa1) b.get(this)) : sa1VarH;
    }

    public boolean q() {
        return k() instanceof q22;
    }

    public boolean r() {
        return s() == null;
    }

    public final sa1 s() {
        Object objK;
        sa1 sa1Var;
        do {
            objK = k();
            if (objK instanceof q22) {
                return ((q22) objK).a;
            }
            if (objK == this) {
                return (sa1) objK;
            }
            objK.getClass();
            sa1Var = (sa1) objK;
        } while (!i0.a(a, this, objK, sa1Var.t()));
        sa1Var.h();
        return null;
    }

    public final q22 t() {
        q22 q22Var = (q22) c.get(this);
        if (q22Var != null) {
            return q22Var;
        }
        q22 q22Var2 = new q22(this);
        c.set(this, q22Var2);
        return q22Var2;
    }

    public String toString() {
        return new iy1(this) { // from class: sa1.a
            @Override // defpackage.w61
            public Object get() {
                return u40.a(this.receiver);
            }
        } + '@' + u40.b(this);
    }
}
