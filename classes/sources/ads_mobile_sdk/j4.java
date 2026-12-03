package ads_mobile_sdk;

import defpackage.db4;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j4 implements db4 {
    public final qn a;
    public final j53 b;
    public final AtomicBoolean c;
    public final AtomicBoolean d;

    public j4(qn qnVar, j53 j53Var, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2) {
        qnVar.getClass();
        j53Var.getClass();
        atomicBoolean.getClass();
        atomicBoolean2.getClass();
        this.a = qnVar;
        this.b = j53Var;
        this.c = atomicBoolean;
        this.d = atomicBoolean2;
    }

    @Override // defpackage.db4
    public final Object b(r10 r10Var) {
        if (this.c.getAndSet(false)) {
            qn qnVar = this.a;
            j53 j53Var = this.b;
            qnVar.getClass();
            j53Var.getClass();
            AtomicInteger atomicInteger = (AtomicInteger) qnVar.d.get(j53Var);
            if (atomicInteger != null) {
                atomicInteger.decrementAndGet();
            }
        }
        if (this.d.getAndSet(false)) {
            qn qnVar2 = this.a;
            j53 j53Var2 = this.b;
            qnVar2.getClass();
            j53Var2.getClass();
            AtomicInteger atomicInteger2 = (AtomicInteger) qnVar2.e.get(j53Var2);
            if (atomicInteger2 != null) {
                atomicInteger2.decrementAndGet();
            }
        }
        return j03.a;
    }
}
