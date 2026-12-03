package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class x6 extends vz0.a implements ea4 {
    public x6() {
        super(hv.DEFAULT_INSTANCE);
    }

    public final void h(int i) {
        d();
        ((hv) this.b).numPreloadedAds_ = i;
    }

    public final void i(boolean z) {
        d();
        ((hv) this.b).preloaderInFlight_ = z;
    }

    public final void j(int i) {
        d();
        ((hv) this.b).numPreloaders_ = i;
    }

    public final void l(int i) {
        d();
        ((hv) this.b).preloaderNumAdsAvailable_ = i;
    }

    public final void m(int i) {
        d();
        ((hv) this.b).totalInflightAdLimit_ = i;
    }
}
