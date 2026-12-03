package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class cs1 extends vz0 implements ea4 {
    private static final cs1 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    private String functionName_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private int numIsolates_;

    static {
        cs1 cs1Var = new cs1();
        DEFAULT_INSTANCE = cs1Var;
        vz0.a((Class<cs1>) cs1.class, cs1Var);
    }

    public static x1 v() {
        return (x1) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = c1.a[dVar.ordinal()];
        if (i == 1) {
            return new cs1();
        }
        if (i == 2) {
            return new x1();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0208\u0002\u0004", new Object[]{"functionName_", "numIsolates_"});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(cs1.class);
    }

    public final void b(String str) {
        Objects.requireNonNull(str);
        this.functionName_ = str;
    }
}
