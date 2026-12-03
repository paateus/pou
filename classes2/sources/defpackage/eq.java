package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class eq extends gx {
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(eq.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public eq(r10 r10Var, Throwable th, boolean z) {
        if (th == null) {
            th = new CancellationException("Continuation " + r10Var + " was cancelled normally");
        }
        super(th, z);
    }

    public final boolean e() {
        return c.compareAndSet(this, 0, 1);
    }
}
