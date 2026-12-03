package ads_mobile_sdk;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class md implements defpackage.uw3 {
    public final v3 a;
    public final AtomicBoolean b;

    public md(v3 v3Var) {
        v3Var.getClass();
        this.a = v3Var;
        this.b = new AtomicBoolean(false);
    }

    @Override // defpackage.uw3
    public final Object a(ey3 ey3Var, r10 r10Var) {
        if (!ey3Var.b || !this.b.compareAndSet(false, true)) {
            return j03.a;
        }
        Object objR = this.a.r(r10Var);
        return objR == xz0.f() ? objR : j03.a;
    }
}
