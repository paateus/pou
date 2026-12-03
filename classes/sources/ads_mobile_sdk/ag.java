package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ag extends vz0.a implements ea4 {
    public ag() {
        super(og1.DEFAULT_INSTANCE);
    }

    public final void h(long j) {
        d();
        ((og1) this.b).networkExtrasExpirationSecs_ = j;
    }

    public final void i(vd1 vd1Var) {
        d();
        og1 og1Var = (og1) this.b;
        og1Var.getClass();
        og1Var.gesture_ = vd1Var.getNumber();
    }

    public final void j(String str) {
        d();
        ((og1) this.b).b(str);
    }

    public final void l(boolean z) {
        d();
        ((og1) this.b).isGloballyAllowlisted_ = z;
    }

    public final void m(String str) {
        d();
        ((og1) this.b).c(str);
    }

    public final void n(boolean z) {
        d();
        ((og1) this.b).isLinkedDevice_ = z;
    }

    public final void p(String str) {
        d();
        ((og1) this.b).d(str);
    }

    public final void q(boolean z) {
        d();
        ((og1) this.b).isTestMode_ = z;
    }

    public final void r(String str) {
        d();
        ((og1) this.b).e(str);
    }
}
