package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d11 extends vz0 implements ea4 {
    private static final d11 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 4;
    public static final int f = 3;
    private int status_;
    private String stacktrace_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String topException_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String conduitTraceKey_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        d11 d11Var = new d11();
        DEFAULT_INSTANCE = d11Var;
        vz0.a((Class<d11>) d11.class, d11Var);
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = kt.a[dVar.ordinal()];
        if (i == 1) {
            return new d11();
        }
        if (i == 2) {
            return new y1();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002\u0208\u0003\u0208\u0004\u0208", new Object[]{"status_", "stacktrace_", "conduitTraceKey_", "topException_"});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(d11.class);
    }
}
