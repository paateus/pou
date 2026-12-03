package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gb extends vz0 implements ea4 {
    private static final gb DEFAULT_INSTANCE;
    public static final int c = 18;
    private xa adshieldMonitoringMessage_;
    private int bitField0_;

    static {
        gb gbVar = new gb();
        DEFAULT_INSTANCE = gbVar;
        vz0.a((Class<gb>) gb.class, gbVar);
    }

    public static o5 v() {
        return (o5) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = f5.a[dVar.ordinal()];
        if (i == 1) {
            return new gb();
        }
        if (i == 2) {
            return new o5();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0001\u0000\u0001\u0012\u0012\u0001\u0000\u0000\u0000\u0012\u1009\u0000", new Object[]{"bitField0_", "adshieldMonitoringMessage_"});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(gb.class);
    }

    public final void a(xa xaVar) {
        Objects.requireNonNull(xaVar);
        this.adshieldMonitoringMessage_ = xaVar;
        this.bitField0_ |= 1;
    }
}
