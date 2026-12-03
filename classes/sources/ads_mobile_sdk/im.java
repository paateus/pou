package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class im extends vz0.a implements ea4 {
    public im() {
        super(ua3.DEFAULT_INSTANCE);
    }

    public final void h(long j) {
        d();
        ua3 ua3Var = (ua3) this.b;
        ua3Var.bitField0_ |= 8;
        ua3Var.jseLastUpdateTimeMs_ = j;
    }

    public final void i(String str) {
        d();
        ((ua3) this.b).b(str);
    }

    public final void j(long j) {
        d();
        ua3 ua3Var = (ua3) this.b;
        ua3Var.bitField0_ |= 2;
        ua3Var.lastUpdateTimeMs_ = j;
    }

    public final void l(String str) {
        d();
        ((ua3) this.b).c(str);
    }
}
