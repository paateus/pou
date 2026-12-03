package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wb extends vz0.a implements ea4 {
    public wb() {
        super(lg.DEFAULT_INSTANCE);
    }

    public final wb h(long j) {
        d();
        lg lgVar = (lg) this.b;
        lgVar.bitField0_ |= 1;
        lgVar.source_ = j;
        return this;
    }

    public final wb i(rh rhVar) {
        d();
        lg lgVar = (lg) this.b;
        lgVar.getClass();
        lgVar.isPhysicalInput_ = rhVar.a;
        lgVar.bitField0_ |= 2;
        return this;
    }

    public final wb j(rh rhVar) {
        d();
        lg lgVar = (lg) this.b;
        lgVar.getClass();
        lgVar.verified_ = rhVar.a;
        lgVar.bitField0_ |= 4;
        return this;
    }
}
