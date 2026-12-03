package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v7 extends vz0.a implements ea4 {
    public v7() {
        super(hz3.DEFAULT_INSTANCE);
    }

    public final void h(long j) {
        d();
        ((hz3) this.b).maxTimePerTaskInUiThreadMs_ = j;
    }

    public final void i(List list) {
        d();
        hz3 hz3Var = (hz3) this.b;
        yh1.f fVar = hz3Var.nonUiThreadBlockingStartupLocations_;
        if (!fVar.b()) {
            hz3Var.nonUiThreadBlockingStartupLocations_ = vz0.a(fVar);
        }
        f.a(list, hz3Var.nonUiThreadBlockingStartupLocations_);
    }

    public final void j(long j) {
        d();
        ((hz3) this.b).totalTimeInUiThreadMs_ = j;
    }

    public final void l(List list) {
        d();
        hz3 hz3Var = (hz3) this.b;
        yh1.f fVar = hz3Var.uiThreadBlockingStartupLocations_;
        if (!fVar.b()) {
            hz3Var.uiThreadBlockingStartupLocations_ = vz0.a(fVar);
        }
        f.a(list, hz3Var.uiThreadBlockingStartupLocations_);
    }

    public final List m() {
        return Collections.unmodifiableList(((hz3) this.b).nonUiThreadBlockingStartupLocations_);
    }

    public final List n() {
        return Collections.unmodifiableList(((hz3) this.b).uiThreadBlockingStartupLocations_);
    }
}
