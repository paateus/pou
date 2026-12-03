package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ba3 extends vz0 implements ea4 {
    private static final ba3 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    private int evictionReason_;
    private int scarRequestType_;
    private String requestId_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String requestAgent_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        ba3 ba3Var = new ba3();
        DEFAULT_INSTANCE = ba3Var;
        vz0.a((Class<ba3>) ba3.class, ba3Var);
    }

    public static ev v() {
        return (ev) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = ot.a[dVar.ordinal()];
        if (i == 1) {
            return new ba3();
        }
        if (i == 2) {
            return new ev();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002\u0208\u0003\f\u0004\u0208", new Object[]{"evictionReason_", "requestId_", "scarRequestType_", "requestAgent_"});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(ba3.class);
    }

    public final void b(String str) {
        this.requestAgent_ = str;
    }

    public final void c(String str) {
        this.requestId_ = str;
    }
}
