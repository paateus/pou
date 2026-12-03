package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class zz0 extends m21 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(zz0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;
    public final nm0 e;

    public zz0(nm0 nm0Var) {
        this.e = nm0Var;
    }

    @Override // defpackage.m21
    public boolean v() {
        return true;
    }

    @Override // defpackage.m21
    public void w(Throwable th) {
        if (f.compareAndSet(this, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
