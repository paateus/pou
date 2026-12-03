package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class s8 extends vz0.a implements ea4 {
    public s8() {
        super(kk2.DEFAULT_INSTANCE);
    }

    public final void h(int i) {
        d();
        kk2 kk2Var = (kk2) this.b;
        kk2Var.bitField0_ |= 2;
        kk2Var.numAdsCleared_ = i;
    }

    public final void i(ik2 ik2Var) {
        d();
        kk2 kk2Var = (kk2) this.b;
        kk2Var.getClass();
        kk2Var.fillDisabledReason_ = ik2Var.getNumber();
        kk2Var.bitField0_ |= 4;
    }

    public final void j(jk2 jk2Var) {
        d();
        kk2 kk2Var = (kk2) this.b;
        kk2Var.getClass();
        kk2Var.clearReason_ = jk2Var.getNumber();
        kk2Var.bitField0_ |= 1;
    }
}
