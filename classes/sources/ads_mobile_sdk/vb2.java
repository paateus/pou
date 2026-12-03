package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vb2 extends vz0 implements ea4 {
    private static final vb2 DEFAULT_INSTANCE;
    public static final int c = 1;
    private boolean deviceOnline_;

    static {
        vb2 vb2Var = new vb2();
        DEFAULT_INSTANCE = vb2Var;
        vz0.a((Class<vb2>) vb2.class, vb2Var);
    }

    public static lo v() {
        return (lo) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = rm.a[dVar.ordinal()];
        if (i == 1) {
            return new vb2();
        }
        if (i == 2) {
            return new lo();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0007", new Object[]{"deviceOnline_"});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(vb2.class);
    }
}
