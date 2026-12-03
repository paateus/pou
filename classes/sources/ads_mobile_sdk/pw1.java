package ads_mobile_sdk;

import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pw1 implements z54 {
    public final qn a;

    public pw1(qn qnVar) {
        qnVar.getClass();
        this.a = qnVar;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.MEMORY;
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        Runtime runtime = Runtime.getRuntime();
        return new q01(new ow1(runtime.freeMemory(), runtime.maxMemory(), runtime.totalMemory(), ((rs1) this.a.a).c));
    }
}
