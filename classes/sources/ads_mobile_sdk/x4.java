package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class x4 extends vz0.a implements ea4 {
    public x4() {
        super(ea3.DEFAULT_INSTANCE);
    }

    public final void h(ba3 ba3Var) {
        d();
        ((ea3) this.b).a(ba3Var);
    }

    public final List i() {
        return Collections.unmodifiableList(((ea3) this.b).evictions_);
    }
}
