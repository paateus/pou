package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ua extends vz0.a implements ea4 {
    public ua() {
        super(k22.DEFAULT_INSTANCE);
    }

    public final void h(long j) {
        d();
        ((k22) this.b).appVersionCode_ = j;
    }

    public final void i(String str, boolean z) {
        Objects.requireNonNull(str);
        d();
        k22 k22Var = (k22) this.b;
        if (!k22Var.adUnitToUseMediaView_.d()) {
            k22Var.adUnitToUseMediaView_ = k22Var.adUnitToUseMediaView_.f();
        }
        k22Var.adUnitToUseMediaView_.put(str, Boolean.valueOf(z));
    }

    public final Map j() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(((k22) this.b).adUnitToUseMediaView_));
    }
}
