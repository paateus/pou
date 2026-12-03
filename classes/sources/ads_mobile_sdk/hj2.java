package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hj2 extends vz0 implements ea4 {
    private static final hj2 DEFAULT_INSTANCE;
    public static final int c = 1;
    private yh1.f rules_ = vz0.k();

    static {
        hj2 hj2Var = new hj2();
        DEFAULT_INSTANCE = hj2Var;
        vz0.a((Class<hj2>) hj2.class, hj2Var);
    }

    public static hj2 v() {
        return DEFAULT_INSTANCE;
    }

    public static i6 y() {
        return (i6) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = t5.a[dVar.ordinal()];
        if (i == 1) {
            return new hj2();
        }
        if (i == 2) {
            return new i6();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"rules_", ej2.class});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(hj2.class);
    }

    public final int w() {
        return this.rules_.size();
    }

    public final yh1.f x() {
        return this.rules_;
    }

    public static hj2 a(byte[] bArr) {
        return (hj2) vz0.a(DEFAULT_INSTANCE, bArr);
    }
}
