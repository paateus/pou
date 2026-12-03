package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d5 extends vz0.a implements ea4 {
    public d5() {
        super(ev1.DEFAULT_INSTANCE);
    }

    public final void h(ArrayList arrayList) {
        d();
        ev1 ev1Var = (ev1) this.b;
        yh1.f fVar = ev1Var.adapters_;
        if (!fVar.b()) {
            ev1Var.adapters_ = vz0.a(fVar);
        }
        f.a(arrayList, ev1Var.adapters_);
    }

    public final void i(LinkedHashMap linkedHashMap) {
        d();
        ev1 ev1Var = (ev1) this.b;
        if (!ev1Var.data_.d()) {
            ev1Var.data_ = ev1Var.data_.f();
        }
        ev1Var.data_.putAll(linkedHashMap);
    }

    public final void j(ArrayList arrayList) {
        d();
        ev1 ev1Var = (ev1) this.b;
        yh1.f fVar = ev1Var.waterfallAdapters_;
        if (!fVar.b()) {
            ev1Var.waterfallAdapters_ = vz0.a(fVar);
        }
        f.a(arrayList, ev1Var.waterfallAdapters_);
    }

    public final List l() {
        return Collections.unmodifiableList(((ev1) this.b).adapters_);
    }

    public final Map m() {
        return Collections.unmodifiableMap(Collections.unmodifiableMap(((ev1) this.b).data_));
    }

    public final List n() {
        return Collections.unmodifiableList(((ev1) this.b).waterfallAdapters_);
    }
}
