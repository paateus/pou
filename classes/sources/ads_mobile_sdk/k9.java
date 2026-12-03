package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k9 extends vz0.a implements ea4 {
    public k9() {
        super(j42.DEFAULT_INSTANCE);
    }

    public final void h(int i) {
        d();
        j42 j42Var = (j42) this.b;
        j42Var.bitField0_ |= 1;
        j42Var.sccgDir_ = i;
    }

    public final void i() {
        d();
        j42 j42Var = (j42) this.b;
        j42Var.bitField0_ |= 2;
        j42Var.sccgTap_ = true;
    }
}
