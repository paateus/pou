package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xf extends vz0.a implements ea4 {
    public xf() {
        super(od3.DEFAULT_INSTANCE);
    }

    public final void h(int i) {
        d();
        od3 od3Var = (od3) this.b;
        od3Var.bitField0_ |= 2;
        od3Var.totalInflightAdLimit_ = i;
    }

    public final void i(xp0 xp0Var) {
        d();
        ((od3) this.b).a(xp0Var);
    }

    public final void j(boolean z) {
        d();
        od3 od3Var = (od3) this.b;
        od3Var.bitField0_ |= 8;
        od3Var.isServingGdprApplicable_ = z;
    }

    public final void l() {
        d();
        od3 od3Var = (od3) this.b;
        od3Var.eoidData_ = null;
        od3Var.bitField0_ &= -5;
    }

    public final void m() {
        d();
        od3 od3Var = (od3) this.b;
        od3Var.bitField0_ |= 1;
        od3Var.isInstallReferrerReported_ = true;
    }
}
