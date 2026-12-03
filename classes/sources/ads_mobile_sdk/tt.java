package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tt extends vz0 implements ea4 {
    private static final tt DEFAULT_INSTANCE;
    public static final int c = 4;
    public static final int d = 5;
    private int bitField0_;
    private String errorDescription_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private int errorType_;

    static {
        tt ttVar = new tt();
        DEFAULT_INSTANCE = ttVar;
        vz0.a((Class<tt>) tt.class, ttVar);
    }

    public static bl v() {
        return (bl) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = w5.a[dVar.ordinal()];
        if (i == 1) {
            return new tt();
        }
        if (i == 2) {
            return new bl();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0004\u0005\u0002\u0000\u0000\u0000\u0004\u180c\u0000\u0005\u1008\u0001", new Object[]{"bitField0_", "errorType_", ht.a, "errorDescription_"});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(tt.class);
    }

    public final void b(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 2;
        this.errorDescription_ = str;
    }
}
