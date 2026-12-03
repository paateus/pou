package ads_mobile_sdk;

import defpackage.ih3;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gp implements ih3 {
    public final defpackage.xo3 a;
    public final AtomicBoolean b;

    public gp(defpackage.xo3 xo3Var) {
        xo3Var.getClass();
        this.a = xo3Var;
        this.b = new AtomicBoolean(false);
    }

    @Override // defpackage.ih3
    public final Object d(r10 r10Var) {
        if (!this.b.compareAndSet(false, true)) {
            return j03.a;
        }
        Object objB = this.a.b(r10Var);
        return objB == xz0.f() ? objB : j03.a;
    }
}
