package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class iy {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(iy.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(iy.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public iy(iy iyVar) {
        this._prev$volatile = iyVar;
    }

    public final void b() {
        b.set(this, null);
    }

    public final iy c() {
        iy iyVarH = h();
        while (iyVarH != null && iyVarH.k()) {
            iyVarH = (iy) b.get(iyVarH);
        }
        return iyVarH;
    }

    public final iy d() {
        iy iyVarE;
        iy iyVarE2 = e();
        iyVarE2.getClass();
        while (iyVarE2.k() && (iyVarE = iyVarE2.e()) != null) {
            iyVarE2 = iyVarE;
        }
        return iyVarE2;
    }

    public final iy e() {
        Object objG = g();
        if (objG == hy.a) {
            return null;
        }
        return (iy) objG;
    }

    public final Object g() {
        return a.get(this);
    }

    public final iy h() {
        return (iy) b.get(this);
    }

    public abstract boolean k();

    public final boolean l() {
        return e() == null;
    }

    public final boolean m() {
        return i0.a(a, this, (Object) null, hy.a);
    }

    public final void n() {
        Object obj;
        if (l()) {
            return;
        }
        while (true) {
            iy iyVarC = c();
            iy iyVarD = d();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            do {
                obj = atomicReferenceFieldUpdater.get(iyVarD);
            } while (!i0.a(atomicReferenceFieldUpdater, iyVarD, obj, ((iy) obj) == null ? null : iyVarC));
            if (iyVarC != null) {
                a.set(iyVarC, iyVarD);
            }
            if (!iyVarD.k() || iyVarD.l()) {
                if (iyVarC == null || !iyVarC.k()) {
                    return;
                }
            }
        }
    }

    public final boolean o(iy iyVar) {
        return i0.a(a, this, (Object) null, iyVar);
    }
}
