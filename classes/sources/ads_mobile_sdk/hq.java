package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hq extends vz0.a implements ea4 {
    public hq() {
        super(xa.DEFAULT_INSTANCE);
    }

    public final hq h(long j) {
        d();
        xa xaVar = (xa) this.b;
        xaVar.bitField0_ |= 1;
        xaVar.apiLevel_ = j;
        return this;
    }

    public final hq i(j61 j61Var) {
        d();
        xa xaVar = (xa) this.b;
        xaVar.getClass();
        xaVar.hostType_ = j61Var.getNumber();
        xaVar.bitField0_ |= 2048;
        return this;
    }

    public final void j(gt1 gt1Var) {
        d();
        ((xa) this.b).a(gt1Var);
    }

    public final void l(in0 in0Var) {
        d();
        xa xaVar = (xa) this.b;
        xaVar.getClass();
        xaVar.deviceType_ = in0Var.a;
        xaVar.bitField0_ |= 16;
    }

    public final void m(yh1.c cVar) {
        d();
        xa xaVar = (xa) this.b;
        yh1.c cVar2 = xaVar.experimentIds_;
        if (!cVar2.b()) {
            xaVar.experimentIds_ = vz0.a(cVar2);
        }
        f.a(cVar, xaVar.experimentIds_);
    }

    public final void n(String str) {
        d();
        ((xa) this.b).b(str);
    }

    public final hq p(String str) {
        d();
        ((xa) this.b).c(str);
        return this;
    }

    public final void q(long j) {
        d();
        xa xaVar = (xa) this.b;
        xaVar.bitField0_ |= 64;
        xaVar.appVersionCode_ = j;
    }

    public final hq r(long j) {
        d();
        xa xaVar = (xa) this.b;
        xaVar.bitField0_ |= 1024;
        xaVar.requestedAdshieldVersion_ = j;
        return this;
    }

    public final hq s(String str) {
        d();
        ((xa) this.b).d(str);
        return this;
    }

    public final hq t(String str) {
        d();
        ((xa) this.b).e(str);
        return this;
    }

    public final void u(long j) {
        d();
        xa xaVar = (xa) this.b;
        xaVar.bitField0_ |= 512;
        xaVar.samplingDenominator_ = j;
    }

    public final hq v(String str) {
        d();
        ((xa) this.b).f(str);
        return this;
    }

    public final hq w(String str) {
        d();
        ((xa) this.b).g(str);
        return this;
    }

    public final void x() {
        d();
        xa xaVar = (xa) this.b;
        xaVar.getClass();
        xaVar.logEvents_ = vz0.k();
    }

    public final hq y() {
        mh2 mh2Var = mh2.ANDROID;
        d();
        xa xaVar = (xa) this.b;
        xaVar.getClass();
        xaVar.osType_ = mh2Var.getNumber();
        xaVar.bitField0_ |= 4096;
        return this;
    }
}
