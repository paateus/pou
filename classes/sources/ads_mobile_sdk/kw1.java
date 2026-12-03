package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kw1 extends vz0 implements ea4 {
    private static final kw1 DEFAULT_INSTANCE;
    public static final int c = 1;
    private yh1.f adNetworkInfo_ = vz0.k();

    static {
        kw1 kw1Var = new kw1();
        DEFAULT_INSTANCE = kw1Var;
        vz0.a((Class<kw1>) kw1.class, kw1Var);
    }

    public static eb x() {
        return (eb) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = oa.a[dVar.ordinal()];
        if (i == 1) {
            return new kw1();
        }
        if (i == 2) {
            return new eb();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"adNetworkInfo_", ev1.class});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(kw1.class);
    }

    public static kw1 w() {
        return DEFAULT_INSTANCE;
    }

    public final List v() {
        return this.adNetworkInfo_;
    }
}
