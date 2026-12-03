package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class uf extends vz0.a implements ea4 {
    public uf() {
        super(o1.DEFAULT_INSTANCE);
    }

    public final void h(int i) {
        d();
        o1 o1Var = (o1) this.b;
        o1Var.bitField0_ |= 8;
        o1Var.androidApiVersion_ = i;
    }

    public final void i(long j) {
        d();
        o1 o1Var = (o1) this.b;
        o1Var.bitField0_ |= 2;
        o1Var.versionCode_ = j;
    }

    public final void j(String str) {
        Objects.requireNonNull(str);
        d();
        o1 o1Var = (o1) this.b;
        if (!o1Var.pools_.d()) {
            o1Var.pools_ = o1Var.pools_.f();
        }
        o1Var.pools_.remove(str);
    }

    public final void l(String str, rx0 rx0Var) {
        Objects.requireNonNull(str);
        Objects.requireNonNull(rx0Var);
        d();
        o1 o1Var = (o1) this.b;
        if (!o1Var.pools_.d()) {
            o1Var.pools_ = o1Var.pools_.f();
        }
        o1Var.pools_.put(str, rx0Var);
    }

    public final void m(String str) {
        d();
        ((o1) this.b).b(str);
    }

    public final void n(String str) {
        d();
        ((o1) this.b).c(str);
    }

    public final void p(String str) {
        d();
        ((o1) this.b).d(str);
    }

    public final void q() {
        d();
        o1 o1Var = (o1) this.b;
        if (!o1Var.pools_.d()) {
            o1Var.pools_ = o1Var.pools_.f();
        }
        o1Var.pools_.clear();
    }

    public final Map r() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(((o1) this.b).pools_));
    }
}
