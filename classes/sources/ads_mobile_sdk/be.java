package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class be extends vz0 implements ea4 {
    private static final be DEFAULT_INSTANCE;
    public static final int c = 1;
    private yh1.f initializationData_ = vz0.k();

    static {
        be beVar = new be();
        DEFAULT_INSTANCE = beVar;
        vz0.a((Class<be>) be.class, beVar);
    }

    public static n x() {
        return (n) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = jv.a[dVar.ordinal()];
        if (i == 1) {
            return new be();
        }
        if (i == 2) {
            return new n();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"initializationData_", ee.class});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(be.class);
    }

    public static be v() {
        return DEFAULT_INSTANCE;
    }

    public final List w() {
        return this.initializationData_;
    }
}
