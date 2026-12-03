package ads_mobile_sdk;

import ads_mobile_sdk.u24;
import ads_mobile_sdk.vz0;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vp2 extends vz0 implements ea4 {
    private static final vp2 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    private int bitField0_;
    private ju1<String, ne3> includeSignals_ = ju1.b();
    private zt1 pattern_;

    static {
        vp2 vp2Var = new vp2();
        DEFAULT_INSTANCE = vp2Var;
        vz0.a((Class<vp2>) vp2.class, vp2Var);
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = vm.a[dVar.ordinal()];
        if (i == 1) {
            return new vp2();
        }
        if (i == 2) {
            return new no();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u1009\u0000\u00022", new Object[]{"bitField0_", "pattern_", "includeSignals_", gu1.a(u24.a.k, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, u24.a.m, ne3.w())});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(vp2.class);
    }

    public final Map v() {
        return Collections.unmodifiableMap(this.includeSignals_);
    }

    public final zt1 w() {
        zt1 zt1Var = this.pattern_;
        return zt1Var == null ? zt1.w() : zt1Var;
    }

    public final boolean x() {
        return (this.bitField0_ & 1) != 0;
    }
}
