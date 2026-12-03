package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ld extends vz0.a implements ea4 {
    public ld() {
        super(nm2.DEFAULT_INSTANCE);
    }

    public final void h(int i) {
        d();
        nm2 nm2Var = (nm2) this.b;
        nm2Var.bitField0_ |= 16;
        nm2Var.numAdsInCachedResponse_ = i;
    }

    public final void i(long j) {
        d();
        nm2 nm2Var = (nm2) this.b;
        nm2Var.bitField0_ |= 32;
        nm2Var.timeInCacheMs_ = j;
    }

    public final void j(mm2 mm2Var) {
        d();
        nm2 nm2Var = (nm2) this.b;
        nm2Var.getClass();
        nm2Var.cacheMissReason_ = mm2Var.getNumber();
        nm2Var.bitField0_ |= 4;
    }

    public final void l(boolean z) {
        d();
        nm2 nm2Var = (nm2) this.b;
        nm2Var.bitField0_ |= 1;
        nm2Var.cacheHit_ = z;
    }

    public final void m(int i) {
        d();
        nm2 nm2Var = (nm2) this.b;
        nm2Var.bitField0_ |= 8;
        nm2Var.numRequestedAds_ = i;
    }

    public final void n(boolean z) {
        d();
        nm2 nm2Var = (nm2) this.b;
        nm2Var.bitField0_ |= 2;
        nm2Var.isFromPreviousSession_ = z;
    }
}
