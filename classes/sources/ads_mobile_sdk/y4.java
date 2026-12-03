package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class y4 extends vz0.a implements ea4 {
    public y4() {
        super(ee.DEFAULT_INSTANCE);
    }

    public final void h(String str) {
        d();
        ((ee) this.b).b(str);
    }

    public final void i(String str, String str2) {
        Objects.requireNonNull(str);
        Objects.requireNonNull(str2);
        d();
        ee eeVar = (ee) this.b;
        if (!eeVar.extras_.d()) {
            eeVar.extras_ = eeVar.extras_.f();
        }
        eeVar.extras_.put(str, str2);
    }

    public final Map j() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(((ee) this.b).extras_));
    }
}
