package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class x9 extends vz0.a implements ea4 {
    public x9() {
        super(j9.DEFAULT_INSTANCE);
    }

    public final void h(int i, d9 d9Var) {
        d();
        ((j9) this.b).a(i, d9Var);
    }

    public final void i(long j) {
        d();
        j9 j9Var = (j9) this.b;
        j9Var.bitField0_ |= 1;
        j9Var.lastAccessTimeMs_ = j;
    }

    public final void j(d9 d9Var) {
        d();
        ((j9) this.b).a(d9Var);
    }

    public final void l(List list) {
        d();
        j9 j9Var = (j9) this.b;
        yh1.f fVar = j9Var.responses_;
        if (!fVar.b()) {
            j9Var.responses_ = vz0.a(fVar);
        }
        f.a(list, j9Var.responses_);
    }

    public final void m() {
        d();
        j9 j9Var = (j9) this.b;
        j9Var.getClass();
        j9Var.responses_ = vz0.k();
    }

    public final List n() {
        return Collections.unmodifiableList(((j9) this.b).responses_);
    }
}
