package ads_mobile_sdk;

import defpackage.fd4;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d93 implements fd4 {
    public final v3 a;
    public final i2 b;
    public final AtomicBoolean c;

    public d93(v3 v3Var, i2 i2Var) {
        v3Var.getClass();
        i2Var.getClass();
        this.a = v3Var;
        this.b = i2Var;
        this.c = new AtomicBoolean(false);
    }

    @Override // defpackage.fd4
    public final Object b(boolean z, r10 r10Var) {
        if (!z || !this.c.compareAndSet(false, true)) {
            return j03.a;
        }
        h2 h2Var = this.b.q0;
        h2 h2Var2 = h2.g;
        v3 v3Var = this.a;
        if (h2Var == h2Var2) {
            Object objK = v3Var.k(r10Var);
            return objK == xz0.f() ? objK : j03.a;
        }
        Object objR = v3Var.r(r10Var);
        return objR == xz0.f() ? objR : j03.a;
    }
}
