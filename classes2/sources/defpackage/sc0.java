package defpackage;

import defpackage.rc0;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class sc0 extends qc0 {
    public abstract Thread N0();

    public void O0(long j, rc0.c cVar) {
        e50.i.c1(j, cVar);
    }

    public final void P0() {
        Thread threadN0 = N0();
        if (Thread.currentThread() != threadN0) {
            n0.a();
            LockSupport.unpark(threadN0);
        }
    }
}
