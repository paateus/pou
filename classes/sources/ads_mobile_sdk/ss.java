package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ss extends vz0.a implements ea4 {
    public ss() {
        super(a90.DEFAULT_INSTANCE);
    }

    public final void h(w80 w80Var) {
        d();
        ((a90) this.b).a(w80Var);
    }

    public final List i() {
        return Collections.unmodifiableList(((a90) this.b).headers_);
    }
}
