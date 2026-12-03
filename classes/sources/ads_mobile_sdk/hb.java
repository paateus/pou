package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hb extends vz0.a implements ea4 {
    public hb() {
        super(l42.DEFAULT_INSTANCE);
    }

    public final void h() {
        d();
        l42 l42Var = (l42) this.b;
        l42Var.bitField0_ |= 2;
        l42Var.clickToExpandRequested_ = true;
    }

    public final void i() {
        d();
        l42 l42Var = (l42) this.b;
        l42Var.bitField0_ |= 4;
        l42Var.customControlsRequested_ = true;
    }

    public final void j() {
        d();
        l42 l42Var = (l42) this.b;
        l42Var.bitField0_ |= 1;
        l42Var.startMuted_ = true;
    }
}
