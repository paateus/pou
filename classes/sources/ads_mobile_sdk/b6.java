package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b6 extends vz0.a implements ea4 {
    public b6() {
        super(h42.DEFAULT_INSTANCE);
    }

    public final void h(int i) {
        d();
        h42 h42Var = (h42) this.b;
        h42Var.bitField0_ |= 8;
        h42Var.preferredAdChoicesPosition_ = i;
    }

    public final void i(j42 j42Var) {
        d();
        ((h42) this.b).a(j42Var);
    }

    public final void j(l42 l42Var) {
        d();
        ((h42) this.b).a(l42Var);
    }

    public final void l(String str) {
        d();
        ((h42) this.b).b(str);
    }

    public final void m() {
        d();
        h42 h42Var = (h42) this.b;
        h42Var.bitField0_ |= 16;
        h42Var.disableImageLoading_ = true;
    }

    public final void n() {
        d();
        h42 h42Var = (h42) this.b;
        h42Var.bitField0_ |= 64;
        h42Var.isBannerAllowed_ = true;
    }

    public final void p() {
        d();
        h42 h42Var = (h42) this.b;
        h42Var.bitField0_ |= 128;
        h42Var.isNativeAllowed_ = true;
    }

    public final void q() {
        d();
        h42 h42Var = (h42) this.b;
        h42Var.bitField0_ |= 4;
        h42Var.useCustomMute_ = true;
    }
}
