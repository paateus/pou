package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f21 extends vz0 implements ea4 {
    private static final f21 DEFAULT_INSTANCE;
    public static final int c = 6;
    private int bitField0_;
    private a21 gmaSdkMonitoringMessage_;

    static {
        f21 f21Var = new f21();
        DEFAULT_INSTANCE = f21Var;
        vz0.a((Class<f21>) f21.class, f21Var);
    }

    public static e5 v() {
        return (e5) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = z1.a[dVar.ordinal()];
        if (i == 1) {
            return new f21();
        }
        if (i == 2) {
            return new e5();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0001\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0000\u0006\u1009\u0000", new Object[]{"bitField0_", "gmaSdkMonitoringMessage_"});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(f21.class);
    }

    public final void a(a21 a21Var) {
        Objects.requireNonNull(a21Var);
        this.gmaSdkMonitoringMessage_ = a21Var;
        this.bitField0_ |= 1;
    }
}
