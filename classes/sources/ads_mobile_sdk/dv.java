package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dv extends vz0.a implements ea4 {
    public dv() {
        super(aa0.DEFAULT_INSTANCE);
    }

    public final void h(String str) {
        d();
        ((aa0) this.b).b(str);
    }

    public final void i(boolean z) {
        d();
        aa0 aa0Var = (aa0) this.b;
        aa0Var.bitField0_ |= 4;
        aa0Var.isInstantApps_ = z;
    }
}
