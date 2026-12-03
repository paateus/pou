package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mk extends vz0.a implements ea4 {
    public mk() {
        super(wt.DEFAULT_INSTANCE);
    }

    public final void h(int i) {
        d();
        wt wtVar = (wt) this.b;
        wtVar.bitField0_ |= 128;
        wtVar.adapterBehaviorBitmap_ = i;
    }

    public final void i(long j) {
        d();
        wt wtVar = (wt) this.b;
        wtVar.bitField0_ |= 64;
        wtVar.latencyMs_ = j;
    }

    public final void j(tt ttVar) {
        d();
        ((wt) this.b).a(ttVar);
    }

    public final void l(vt vtVar) {
        d();
        ((wt) this.b).a(vtVar);
    }

    public final void m(String str) {
        d();
        ((wt) this.b).b(str);
    }

    public final void n(vt vtVar) {
        d();
        ((wt) this.b).b(vtVar);
    }

    public final void p(String str) {
        d();
        ((wt) this.b).c(str);
    }

    public final String q() {
        return ((wt) this.b).adapterClassName_;
    }
}
