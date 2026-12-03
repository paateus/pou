package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class us extends vz0.a implements ea4 {
    public us() {
        super(y90.DEFAULT_INSTANCE);
    }

    public final us h(int i) {
        d();
        y90 y90Var = (y90) this.b;
        y90Var.bitField0_ |= 1;
        y90Var.id_ = i;
        return this;
    }

    public final us i(a90 a90Var) {
        d();
        ((y90) this.b).a(a90Var);
        return this;
    }

    public final us j(w90 w90Var) {
        d();
        y90 y90Var = (y90) this.b;
        y90Var.getClass();
        y90Var.adResourceType_ = w90Var.a;
        y90Var.bitField0_ |= 64;
        return this;
    }

    public final us l(String str) {
        d();
        ((y90) this.b).b(str);
        return this;
    }
}
