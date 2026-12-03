package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class w60 extends a72 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(w60.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public w60(a20 a20Var, r10 r10Var) {
        super(a20Var, r10Var);
    }

    private final boolean a1() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = e;
        do {
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                t72.a("Already resumed");
                return false;
            }
        } while (!e.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean b1() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = e;
        do {
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                t72.a("Already suspended");
                return false;
            }
        } while (!e.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // defpackage.a72, defpackage.o21
    public void E(Object obj) {
        T0(obj);
    }

    @Override // defpackage.a72, defpackage.g
    public void T0(Object obj) {
        if (a1()) {
            return;
        }
        v60.b(wz0.c(this.d), ix.a(obj, this.d));
    }

    public final Object Y0() {
        if (b1()) {
            return xz0.f();
        }
        Object objH = p21.h(j0());
        if (objH instanceof gx) {
            throw ((gx) objH).a;
        }
        return objH;
    }
}
