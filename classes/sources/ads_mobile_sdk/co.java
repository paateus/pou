package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class co extends vz0.a implements ea4 {
    public co() {
        super(uv2.DEFAULT_INSTANCE);
    }

    public final void h(long j) {
        d();
        uv2 uv2Var = (uv2) this.b;
        uv2Var.bitField0_ |= 64;
        uv2Var.appStartProgramUpdateDelayMs_ = j;
    }

    public final void i(String str) {
        d();
        ((uv2) this.b).b(str);
    }

    public final void j(boolean z) {
        d();
        uv2 uv2Var = (uv2) this.b;
        uv2Var.bitField0_ |= 128;
        uv2Var.enableRetryDownload_ = z;
    }

    public final void l(long j) {
        d();
        uv2 uv2Var = (uv2) this.b;
        uv2Var.bitField0_ |= 256;
        uv2Var.maxRetryCount_ = j;
    }

    public final void m(boolean z) {
        d();
        uv2 uv2Var = (uv2) this.b;
        uv2Var.bitField0_ |= 4;
        uv2Var.updateBeforeInitialization_ = z;
    }

    public final void n(long j) {
        d();
        uv2 uv2Var = (uv2) this.b;
        uv2Var.bitField0_ |= 16;
        uv2Var.programAlmostExpiredMs_ = j;
    }

    public final void p(long j) {
        d();
        uv2 uv2Var = (uv2) this.b;
        uv2Var.bitField0_ |= 512;
        uv2Var.retryBaseIntervalMs_ = j;
    }
}
