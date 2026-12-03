package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lg extends vz0 implements ea4 {
    private static final lg DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    private int bitField0_;
    private long source_ = -1;
    private int isPhysicalInput_ = 1000;
    private int verified_ = 1000;

    static {
        lg lgVar = new lg();
        DEFAULT_INSTANCE = lgVar;
        vz0.a((Class<lg>) lg.class, lgVar);
    }

    public static wb v() {
        return (wb) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = iq.a[dVar.ordinal()];
        if (i == 1) {
            return new lg();
        }
        if (i == 2) {
            return new wb();
        }
        if (i == 3) {
            qh qhVar = qh.a;
            return vz0.a(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u1002\u0000\u0002\u180c\u0001\u0003\u180c\u0002", new Object[]{"bitField0_", "source_", "isPhysicalInput_", qhVar, "verified_", qhVar});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(lg.class);
    }
}
