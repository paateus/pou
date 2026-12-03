package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d6 extends vz0.a implements ea4 {
    public d6() {
        super(hc.DEFAULT_INSTANCE);
    }

    public final void h(String str) {
        d();
        ((hc) this.b).b(str);
    }

    public final void i(ArrayList arrayList) {
        d();
        hc hcVar = (hc) this.b;
        yh1.f fVar = hcVar.excludingRegexes_;
        if (!fVar.b()) {
            hcVar.excludingRegexes_ = vz0.a(fVar);
        }
        f.a(arrayList, hcVar.excludingRegexes_);
    }

    public final void j(ArrayList arrayList) {
        d();
        hc hcVar = (hc) this.b;
        yh1.f fVar = hcVar.includingRegexes_;
        if (!fVar.b()) {
            hcVar.includingRegexes_ = vz0.a(fVar);
        }
        f.a(arrayList, hcVar.includingRegexes_);
    }

    public final List l() {
        return Collections.unmodifiableList(((hc) this.b).excludingRegexes_);
    }

    public final List m() {
        return Collections.unmodifiableList(((hc) this.b).includingRegexes_);
    }
}
