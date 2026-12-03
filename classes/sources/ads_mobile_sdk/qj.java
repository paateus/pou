package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qj extends vz0.a implements ea4 {
    public qj() {
        super(ri.DEFAULT_INSTANCE);
    }

    public final void h(String str) {
        Objects.requireNonNull(str);
        d();
        ri riVar = (ri) this.b;
        if (!riVar.logs_.d()) {
            riVar.logs_ = riVar.logs_.f();
        }
        riVar.logs_.remove(str);
    }

    public final void i(String str, e11 e11Var) {
        Objects.requireNonNull(str);
        Objects.requireNonNull(e11Var);
        d();
        ri riVar = (ri) this.b;
        if (!riVar.logs_.d()) {
            riVar.logs_ = riVar.logs_.f();
        }
        riVar.logs_.put(str, e11Var);
    }

    public final Map j() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(((ri) this.b).logs_));
    }
}
