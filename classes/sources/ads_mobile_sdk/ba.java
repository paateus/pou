package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ba extends vz0.a implements ea4 {
    public ba() {
        super(kh1.DEFAULT_INSTANCE);
    }

    public final void h(long j) {
        d();
        ((kh1) this.b).installBeginTimestampSeconds_ = j;
    }

    public final void i(jh1 jh1Var) {
        d();
        kh1 kh1Var = (kh1) this.b;
        kh1Var.getClass();
        kh1Var.installReferrerErrorCode_ = jh1Var.getNumber();
    }

    public final void j(String str) {
        d();
        ((kh1) this.b).b(str);
    }

    public final void l(boolean z) {
        d();
        ((kh1) this.b).googlePlayInstant_ = z;
    }

    public final void m(long j) {
        d();
        ((kh1) this.b).installBeginTimestampServerSeconds_ = j;
    }

    public final void n(String str) {
        d();
        ((kh1) this.b).c(str);
    }

    public final void p(long j) {
        d();
        ((kh1) this.b).referrerClickTimestampSeconds_ = j;
    }

    public final void q(long j) {
        d();
        ((kh1) this.b).referrerClickTimestampServerSeconds_ = j;
    }
}
