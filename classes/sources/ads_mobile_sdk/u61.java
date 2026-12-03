package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class u61 extends vz0 implements ea4 {
    private static final u61 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    private int action_;
    private String message_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        u61 u61Var = new u61();
        DEFAULT_INSTANCE = u61Var;
        vz0.a((Class<u61>) u61.class, u61Var);
    }

    public static nk v() {
        return (nk) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = yj.a[dVar.ordinal()];
        if (i == 1) {
            return new u61();
        }
        if (i == 2) {
            return new nk();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u0208", new Object[]{"action_", "message_"});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(u61.class);
    }

    public final void b(String str) {
        this.message_ = str;
    }
}
