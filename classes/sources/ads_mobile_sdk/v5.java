package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v5 extends vz0.a implements ea4 {
    public v5() {
        super(gt1.DEFAULT_INSTANCE);
    }

    public final v5 h(long j) {
        d();
        gt1 gt1Var = (gt1) this.b;
        gt1Var.bitField0_ |= 32;
        gt1Var.eventCount_ = j;
        return this;
    }

    public final void i(vl3 vl3Var) {
        d();
        gt1 gt1Var = (gt1) this.b;
        gt1Var.getClass();
        gt1Var.status_ = vl3Var.a;
        gt1Var.bitField0_ |= 4;
    }

    public final void j(String str) {
        d();
        ((gt1) this.b).b(str);
    }

    public final v5 l(long j) {
        d();
        gt1 gt1Var = (gt1) this.b;
        gt1Var.bitField0_ |= 1;
        gt1Var.eventId_ = j;
        return this;
    }

    public final v5 m(String str) {
        d();
        ((gt1) this.b).c(str);
        return this;
    }

    public final v5 n(long j) {
        d();
        gt1 gt1Var = (gt1) this.b;
        gt1Var.bitField0_ |= 2;
        gt1Var.runtimeMs_ = j;
        return this;
    }

    public final void p(String str) {
        d();
        ((gt1) this.b).d(str);
    }
}
