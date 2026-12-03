package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sk extends vz0.a implements ea4 {
    public sk() {
        super(th.DEFAULT_INSTANCE);
    }

    public final sk h(long j) {
        d();
        th thVar = (th) this.b;
        thVar.bitField0_ |= 4;
        thVar.evtTime_ = j;
        return this;
    }

    public final sk i(String str) {
        d();
        ((th) this.b).b(str);
        return this;
    }

    public final sk j(long j) {
        d();
        th thVar = (th) this.b;
        thVar.bitField0_ |= 32;
        thVar.uptSignal_ = j;
        return this;
    }

    public final sk l(String str) {
        d();
        ((th) this.b).c(str);
        return this;
    }

    public final void m(long j) {
        d();
        th thVar = (th) this.b;
        thVar.bitField0_ |= 16;
        thVar.vcdSignal_ = j;
    }

    public final void n(String str) {
        d();
        ((th) this.b).d(str);
    }

    public final sk p() {
        d();
        ((th) this.b).w();
        return this;
    }
}
