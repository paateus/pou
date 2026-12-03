package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c2 extends vz0.a implements ea4 {
    public c2() {
        super(d9.DEFAULT_INSTANCE);
    }

    public final void h(long j) {
        d();
        d9 d9Var = (d9) this.b;
        d9Var.bitField0_ |= 2;
        d9Var.createTimeMs_ = j;
    }

    public final void i(b9 b9Var) {
        d();
        d9 d9Var = (d9) this.b;
        d9Var.getClass();
        d9Var.status_ = b9Var.getNumber();
        d9Var.bitField0_ |= 8;
    }

    public final void j(String str) {
        d();
        ((d9) this.b).b(str);
    }

    public final void l(String str) {
        d();
        ((d9) this.b).c(str);
    }
}
