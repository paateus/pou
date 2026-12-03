package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ie extends vz0 implements ea4 {
    private static final ie DEFAULT_INSTANCE;
    private static final yh1.d.a allowedFormats_converter_ = new q5();
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    private long adapterInitializationTimeoutMs_;
    private int allowedFormatsMemoizedSerializedSize;
    private yh1.c allowedFormats_ = vz0.i();
    private yh1.f allowedAdUnits_ = vz0.k();
    private yh1.f allowedAdapterClasses_ = vz0.k();
    private yh1.f excludedAdapterClasses_ = vz0.k();
    private yh1.f initializedAdapterClasses_ = vz0.k();

    static {
        ie ieVar = new ie();
        DEFAULT_INSTANCE = ieVar;
        vz0.a((Class<ie>) ie.class, ieVar);
    }

    public static q8 v() {
        return (q8) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = e6.a[dVar.ordinal()];
        if (i == 1) {
            return new ie();
        }
        if (i == 2) {
            return new q8();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0005\u0000\u0001\u0002\u0002,\u0003\u021a\u0004\u021a\u0005\u021a\u0006\u021a", new Object[]{"adapterInitializationTimeoutMs_", "allowedFormats_", "allowedAdUnits_", "allowedAdapterClasses_", "excludedAdapterClasses_", "initializedAdapterClasses_"});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(ie.class);
    }
}
