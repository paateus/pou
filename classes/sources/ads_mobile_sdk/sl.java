package ads_mobile_sdk;

import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sl implements z54 {
    public final f0 a;

    public sl(f0 f0Var) {
        f0Var.getClass();
        this.a = f0Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.APP_OPEN;
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        boolean z;
        f0 f0Var = this.a;
        synchronized (f0Var) {
            z = f0Var.n;
        }
        return new q01(new rl(z));
    }
}
