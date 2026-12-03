package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class uj extends vz0.a implements ea4 {
    public uj() {
        super(rx0.DEFAULT_INSTANCE);
    }

    public final void h(String str) {
        Objects.requireNonNull(str);
        d();
        rx0 rx0Var = (rx0) this.b;
        if (!rx0Var.adResponseLists_.d()) {
            rx0Var.adResponseLists_ = rx0Var.adResponseLists_.f();
        }
        rx0Var.adResponseLists_.remove(str);
    }

    public final void i(String str, j9 j9Var) {
        Objects.requireNonNull(str);
        Objects.requireNonNull(j9Var);
        d();
        rx0 rx0Var = (rx0) this.b;
        if (!rx0Var.adResponseLists_.d()) {
            rx0Var.adResponseLists_ = rx0Var.adResponseLists_.f();
        }
        rx0Var.adResponseLists_.put(str, j9Var);
    }

    public final void j(Map map) {
        d();
        rx0 rx0Var = (rx0) this.b;
        if (!rx0Var.adResponseLists_.d()) {
            rx0Var.adResponseLists_ = rx0Var.adResponseLists_.f();
        }
        rx0Var.adResponseLists_.putAll(map);
    }

    public final void l() {
        d();
        rx0 rx0Var = (rx0) this.b;
        if (!rx0Var.adResponseLists_.d()) {
            rx0Var.adResponseLists_ = rx0Var.adResponseLists_.f();
        }
        rx0Var.adResponseLists_.clear();
    }

    public final Map m() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(((rx0) this.b).adResponseLists_));
    }
}
