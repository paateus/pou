package ads_mobile_sdk;

import defpackage.db4;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jz3 implements db4 {
    public final qn a;
    public final AtomicBoolean b;

    public jz3(qn qnVar, AtomicBoolean atomicBoolean) {
        qnVar.getClass();
        atomicBoolean.getClass();
        this.a = qnVar;
        this.b = atomicBoolean;
    }

    @Override // defpackage.db4
    public final Object b(r10 r10Var) {
        if (!this.b.getAndSet(true)) {
            rs1 rs1Var = (rs1) this.a.a;
            rs1Var.c = rs1Var.b.decrementAndGet();
        }
        return j03.a;
    }
}
