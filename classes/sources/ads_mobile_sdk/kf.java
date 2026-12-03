package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kf extends vz0.a implements ea4 {
    public kf() {
        super(on3.DEFAULT_INSTANCE);
    }

    public final kf h(int i) {
        d();
        ((on3) this.b).requiredScreenHoldSec_ = i;
        return this;
    }

    public final kf i(nn3 nn3Var) {
        d();
        on3 on3Var = (on3) this.b;
        on3Var.getClass();
        on3Var.videoAutoplayStartTime_ = nn3Var.getNumber();
        return this;
    }

    public final kf j(boolean z) {
        d();
        ((on3) this.b).settleEndDueToAppBackground_ = z;
        return this;
    }

    public final kf l(int i) {
        d();
        ((on3) this.b).settleCount_ = i;
        return this;
    }
}
