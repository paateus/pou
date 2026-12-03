package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fq extends vz0.a implements ea4 {
    public fq() {
        super(wt1.DEFAULT_INSTANCE);
    }

    public final void h(float f) {
        d();
        wt1 wt1Var = (wt1) this.b;
        wt1Var.bitField0_ |= 2;
        wt1Var.logSampleRate_ = f;
    }

    public final void i(long j) {
        d();
        wt1 wt1Var = (wt1) this.b;
        wt1Var.bitField0_ |= 4;
        wt1Var.logBufferSize_ = j;
    }

    public final void j(String str) {
        d();
        ((wt1) this.b).b(str);
    }

    public final void l(long j) {
        d();
        wt1 wt1Var = (wt1) this.b;
        wt1Var.bitField0_ |= 8;
        wt1Var.logIntervalMs_ = j;
    }
}
