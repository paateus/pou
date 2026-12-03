package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yh extends vz0.a implements ea4 {
    public yh() {
        super(qb0.DEFAULT_INSTANCE);
    }

    public final void h(hj2 hj2Var) {
        d();
        ((qb0) this.b).a(hj2Var);
    }

    public final void i(yp2 yp2Var) {
        d();
        ((qb0) this.b).a(yp2Var);
    }

    public final void j(Map map) {
        d();
        qb0 qb0Var = (qb0) this.b;
        if (!qb0Var.concatenatedSignalsMap_.d()) {
            qb0Var.concatenatedSignalsMap_ = qb0Var.concatenatedSignalsMap_.f();
        }
        qb0Var.concatenatedSignalsMap_.putAll(map);
    }

    public final Map l() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(((qb0) this.b).concatenatedSignalsMap_));
    }
}
