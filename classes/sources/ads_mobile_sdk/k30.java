package ads_mobile_sdk;

import ads_mobile_sdk.u24;
import ads_mobile_sdk.vz0;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k30 extends vz0 implements ea4 {
    private static final k30 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    private int bitField0_;
    private u00 consentAllowlist_;
    private hj2 patternMatchingFlag_;
    private yp2 preProcessingFlag_;
    private ju1<String, String> concatenatedSignalsMap_ = ju1.b();
    private String consentStringJson_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String consentStateJson_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        k30 k30Var = new k30();
        DEFAULT_INSTANCE = k30Var;
        vz0.a((Class<k30>) k30.class, k30Var);
    }

    public static va D() {
        return (va) DEFAULT_INSTANCE.h();
    }

    public static k30 z() {
        return DEFAULT_INSTANCE;
    }

    public final hj2 A() {
        hj2 hj2Var = this.patternMatchingFlag_;
        return hj2Var == null ? hj2.v() : hj2Var;
    }

    public final yp2 B() {
        yp2 yp2Var = this.preProcessingFlag_;
        return yp2Var == null ? yp2.v() : yp2Var;
    }

    public final boolean C() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = i9.a[dVar.ordinal()];
        if (i == 1) {
            return new k30();
        }
        if (i == 2) {
            return new va();
        }
        if (i == 3) {
            u24.a aVar = u24.a.k;
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0001\u0000\u0000\u0001\u1208\u0000\u0002\u1208\u0001\u0003\u1009\u0002\u0004\u1009\u0003\u00052\u0006\u1009\u0004", new Object[]{"bitField0_", "consentStringJson_", "consentStateJson_", "patternMatchingFlag_", "preProcessingFlag_", "concatenatedSignalsMap_", gu1.a(aVar, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, aVar, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED), "consentAllowlist_"});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(k30.class);
    }

    public final void b(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 2;
        this.consentStateJson_ = str;
    }

    public final void c(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 1;
        this.consentStringJson_ = str;
    }

    public final Map v() {
        return Collections.unmodifiableMap(this.concatenatedSignalsMap_);
    }

    public final u00 w() {
        u00 u00Var = this.consentAllowlist_;
        return u00Var == null ? u00.y() : u00Var;
    }

    public final String x() {
        return this.consentStateJson_;
    }

    public final String y() {
        return this.consentStringJson_;
    }

    public final void a(u00 u00Var) {
        Objects.requireNonNull(u00Var);
        this.consentAllowlist_ = u00Var;
        this.bitField0_ |= 16;
    }
}
