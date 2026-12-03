package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class so extends vz0.a implements ea4 {
    public so() {
        super(vt.DEFAULT_INSTANCE);
    }

    public final void h(long j) {
        d();
        vt vtVar = (vt) this.b;
        vtVar.bitField0_ |= 1;
        vtVar.major_ = j;
    }

    public final void i(long j) {
        d();
        vt vtVar = (vt) this.b;
        vtVar.bitField0_ |= 4;
        vtVar.micro_ = j;
    }

    public final void j(long j) {
        d();
        vt vtVar = (vt) this.b;
        vtVar.bitField0_ |= 2;
        vtVar.minor_ = j;
    }
}
