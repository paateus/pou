package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class q8 extends vz0.a implements ea4 {
    public q8() {
        super(ie.DEFAULT_INSTANCE);
    }

    public final void h(long j) {
        d();
        ((ie) this.b).adapterInitializationTimeoutMs_ = j;
    }

    public final void i(ArrayList arrayList) {
        d();
        ie ieVar = (ie) this.b;
        yh1.c cVar = ieVar.allowedFormats_;
        if (!cVar.b()) {
            ieVar.allowedFormats_ = vz0.a(cVar);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ieVar.allowedFormats_.b(((t11) obj).getNumber());
        }
    }

    public final void j(Set set) {
        d();
        ie ieVar = (ie) this.b;
        yh1.f fVar = ieVar.allowedAdUnits_;
        if (!fVar.b()) {
            ieVar.allowedAdUnits_ = vz0.a(fVar);
        }
        f.a(set, ieVar.allowedAdUnits_);
    }

    public final void l(Set set) {
        d();
        ie ieVar = (ie) this.b;
        yh1.f fVar = ieVar.allowedAdapterClasses_;
        if (!fVar.b()) {
            ieVar.allowedAdapterClasses_ = vz0.a(fVar);
        }
        f.a(set, ieVar.allowedAdapterClasses_);
    }

    public final void m(Set set) {
        d();
        ie ieVar = (ie) this.b;
        yh1.f fVar = ieVar.excludedAdapterClasses_;
        if (!fVar.b()) {
            ieVar.excludedAdapterClasses_ = vz0.a(fVar);
        }
        f.a(set, ieVar.excludedAdapterClasses_);
    }

    public final void n(Set set) {
        d();
        ie ieVar = (ie) this.b;
        yh1.f fVar = ieVar.initializedAdapterClasses_;
        if (!fVar.b()) {
            ieVar.initializedAdapterClasses_ = vz0.a(fVar);
        }
        f.a(set, ieVar.initializedAdapterClasses_);
    }

    public final List p() {
        return Collections.unmodifiableList(((ie) this.b).allowedAdUnits_);
    }

    public final List q() {
        return Collections.unmodifiableList(((ie) this.b).allowedAdapterClasses_);
    }

    public final List r() {
        ie ieVar = (ie) this.b;
        ieVar.getClass();
        return new yh1.d(ieVar.allowedFormats_, ie.allowedFormats_converter_);
    }

    public final List s() {
        return Collections.unmodifiableList(((ie) this.b).excludedAdapterClasses_);
    }

    public final List t() {
        return Collections.unmodifiableList(((ie) this.b).initializedAdapterClasses_);
    }
}
