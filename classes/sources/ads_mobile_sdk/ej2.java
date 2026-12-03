package ads_mobile_sdk;

import ads_mobile_sdk.u24;
import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ej2 extends vz0 implements ea4 {
    private static final ej2 DEFAULT_INSTANCE;
    public static final int c = 9;
    public static final int d = 1;
    public static final int e = 11;
    public static final int f = 12;
    public static final int g = 2;
    public static final int h = 3;
    public static final int i = 4;
    public static final int j = 13;
    public static final int k = 5;
    public static final int l = 6;
    public static final int m = 7;
    public static final int n = 8;
    public static final int o = 10;
    public static final int p = 14;
    private boolean allowCompression_;
    private boolean allowCookies_;
    private int bitField0_;
    private int errorCode_;
    private zt1 pattern_;
    private ju1<String, String> include_ = ju1.b();
    private String ruleLabel_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private yh1.f andRules_ = vz0.k();
    private yh1.f elseRules_ = vz0.k();
    private yh1.f includeSignals_ = vz0.k();
    private yh1.f blobUrlKeys_ = vz0.k();
    private yh1.f allowedKeys_ = vz0.k();
    private yh1.f consoleLogs_ = vz0.k();
    private String errorString_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String baseUrl_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        ej2 ej2Var = new ej2();
        DEFAULT_INSTANCE = ej2Var;
        vz0.a((Class<ej2>) ej2.class, ej2Var);
    }

    public final yh1.f A() {
        return this.blobUrlKeys_;
    }

    public final yh1.f B() {
        return this.consoleLogs_;
    }

    public final yh1.f C() {
        return this.elseRules_;
    }

    public final int D() {
        return this.errorCode_;
    }

    public final String E() {
        return this.errorString_;
    }

    public final Map F() {
        return Collections.unmodifiableMap(this.include_);
    }

    public final yh1.f G() {
        return this.includeSignals_;
    }

    public final zt1 H() {
        zt1 zt1Var = this.pattern_;
        return zt1Var == null ? zt1.w() : zt1Var;
    }

    public final String I() {
        return this.ruleLabel_;
    }

    public final boolean J() {
        return (this.bitField0_ & 64) != 0;
    }

    public final boolean K() {
        return (this.bitField0_ & 32) != 0;
    }

    public final boolean L() {
        return (this.bitField0_ & 16) != 0;
    }

    public final boolean M() {
        return (this.bitField0_ & 8) != 0;
    }

    public final boolean N() {
        return (this.bitField0_ & 4) != 0;
    }

    public final boolean O() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i2 = t3.a[dVar.ordinal()];
        if (i2 == 1) {
            return new ej2();
        }
        if (i2 == 2) {
            return new b5();
        }
        if (i2 == 3) {
            u24.a aVar = u24.a.k;
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u000e\u0000\u0001\u0001\u000e\u000e\u0001\u0006\u0000\u0001\u1009\u0001\u00022\u0003\u001b\u0004\u021a\u0005\u021a\u0006\u1208\u0002\u0007\u1004\u0003\b\u1208\u0004\t\u1208\u0000\n\u1007\u0005\u000b\u001b\f\u001b\r\u021a\u000e\u1007\u0006", new Object[]{"bitField0_", "pattern_", "include_", gu1.a(aVar, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, aVar, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED), "includeSignals_", ia1.class, "blobUrlKeys_", "consoleLogs_", "errorString_", "errorCode_", "baseUrl_", "ruleLabel_", "allowCookies_", "andRules_", ej2.class, "elseRules_", ej2.class, "allowedKeys_", "allowCompression_"});
        }
        if (i2 == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i2 != 5) {
            return null;
        }
        return vz0.b(ej2.class);
    }

    public final boolean v() {
        return this.allowCompression_;
    }

    public final boolean w() {
        return this.allowCookies_;
    }

    public final yh1.f x() {
        return this.allowedKeys_;
    }

    public final yh1.f y() {
        return this.andRules_;
    }

    public final String z() {
        return this.baseUrl_;
    }
}
