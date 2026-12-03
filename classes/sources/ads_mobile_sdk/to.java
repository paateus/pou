package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class to extends vz0.a implements ea4 {
    public to() {
        super(vv0.DEFAULT_INSTANCE);
    }

    public final void h(int i) {
        d();
        vv0 vv0Var = (vv0) this.b;
        vv0Var.bitField0_ |= 2;
        vv0Var.sessionsSinceUpdate_ = i;
    }

    public final void i(k30 k30Var) {
        d();
        ((vv0) this.b).a(k30Var);
    }

    public final void j(String str) {
        Objects.requireNonNull(str);
        d();
        vv0 vv0Var = (vv0) this.b;
        if (!vv0Var.storedSdkCoreData_.d()) {
            vv0Var.storedSdkCoreData_ = vv0Var.storedSdkCoreData_.f();
        }
        vv0Var.storedSdkCoreData_.remove(str);
    }

    public final void l(String str, String str2) {
        Objects.requireNonNull(str);
        Objects.requireNonNull(str2);
        d();
        vv0 vv0Var = (vv0) this.b;
        if (!vv0Var.storedSdkCoreData_.d()) {
            vv0Var.storedSdkCoreData_ = vv0Var.storedSdkCoreData_.f();
        }
        vv0Var.storedSdkCoreData_.put(str, str2);
    }

    public final void m(String str) {
        d();
        ((vv0) this.b).b(str);
    }

    public final void n(String str) {
        d();
        ((vv0) this.b).c(str);
    }

    public final int p() {
        return ((vv0) this.b).sessionsSinceUpdate_;
    }

    public final Map q() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(((vv0) this.b).storedSdkCoreData_));
    }

    public final void r() {
        d();
        vv0 vv0Var = (vv0) this.b;
        vv0Var.bitField0_ |= 4;
        vv0Var.hasSdkInitializedPreviously_ = true;
    }
}
