package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class eb extends vz0.a implements ea4 {
    public eb() {
        super(kw1.DEFAULT_INSTANCE);
    }

    public final void h(ArrayList arrayList) {
        d();
        kw1 kw1Var = (kw1) this.b;
        yh1.f fVar = kw1Var.adNetworkInfo_;
        if (!fVar.b()) {
            kw1Var.adNetworkInfo_ = vz0.a(fVar);
        }
        f.a(arrayList, kw1Var.adNetworkInfo_);
    }

    public final List i() {
        return Collections.unmodifiableList(((kw1) this.b).adNetworkInfo_);
    }
}
