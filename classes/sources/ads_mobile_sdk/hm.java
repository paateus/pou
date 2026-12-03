package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hm extends vz0.a implements ea4 {
    public hm() {
        super(u7.DEFAULT_INSTANCE);
    }

    public final void h(String str) {
        Objects.requireNonNull(str);
        d();
        u7 u7Var = (u7) this.b;
        if (!u7Var.queryIdToAdQualityDataMap_.d()) {
            u7Var.queryIdToAdQualityDataMap_ = u7Var.queryIdToAdQualityDataMap_.f();
        }
        u7Var.queryIdToAdQualityDataMap_.remove(str);
    }

    public final void i(String str, o6 o6Var) {
        Objects.requireNonNull(str);
        d();
        u7 u7Var = (u7) this.b;
        if (!u7Var.queryIdToAdQualityDataMap_.d()) {
            u7Var.queryIdToAdQualityDataMap_ = u7Var.queryIdToAdQualityDataMap_.f();
        }
        u7Var.queryIdToAdQualityDataMap_.put(str, o6Var);
    }

    public final Map j() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(((u7) this.b).queryIdToAdQualityDataMap_));
    }
}
