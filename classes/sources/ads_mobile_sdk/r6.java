package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r6 extends vz0.a implements ea4 {
    public r6() {
        super(iv2.DEFAULT_INSTANCE);
    }

    public final r6 h(hh2 hh2Var) {
        d();
        ((iv2) this.b).a(hh2Var);
        return this;
    }

    public final r6 i(jv2 jv2Var) {
        d();
        ((iv2) this.b).a(jv2Var);
        return this;
    }

    public final r6 j(yh1.c cVar) {
        d();
        iv2 iv2Var = (iv2) this.b;
        yh1.c cVar2 = iv2Var.activeExperimentIds_;
        if (!cVar2.b()) {
            iv2Var.activeExperimentIds_ = vz0.a(cVar2);
        }
        f.a(cVar, iv2Var.activeExperimentIds_);
        return this;
    }

    public final r6 l(yn ynVar) {
        d();
        iv2 iv2Var = (iv2) this.b;
        iv2Var.getClass();
        iv2Var.architecture_ = ynVar.a;
        iv2Var.bitField0_ |= 1;
        return this;
    }
}
