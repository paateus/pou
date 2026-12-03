package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ta1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(ta1.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile;

    public ta1(boolean z) {
        this._cur$volatile = new ua1(8, z);
    }

    public final boolean a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        while (true) {
            ua1 ua1Var = (ua1) atomicReferenceFieldUpdater.get(this);
            int iA = ua1Var.a(obj);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                i0.a(a, this, ua1Var, ua1Var.l());
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        while (true) {
            ua1 ua1Var = (ua1) atomicReferenceFieldUpdater.get(this);
            if (ua1Var.d()) {
                return;
            } else {
                i0.a(a, this, ua1Var, ua1Var.l());
            }
        }
    }

    public final int c() {
        return ((ua1) a.get(this)).g();
    }

    public final Object e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        while (true) {
            ua1 ua1Var = (ua1) atomicReferenceFieldUpdater.get(this);
            Object objM = ua1Var.m();
            if (objM != ua1.h) {
                return objM;
            }
            i0.a(a, this, ua1Var, ua1Var.l());
        }
    }
}
