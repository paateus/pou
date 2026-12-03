package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ta0 extends vz0 implements ea4 {
    private static final ta0 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    private int bitField0_;
    private String name_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String value_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        ta0 ta0Var = new ta0();
        DEFAULT_INSTANCE = ta0Var;
        vz0.a((Class<ta0>) ta0.class, ta0Var);
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = bk.a[dVar.ordinal()];
        if (i == 1) {
            return new ta0();
        }
        if (i == 2) {
            return new qk();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u1008\u0000\u0002\u1008\u0001", new Object[]{"bitField0_", "name_", "value_"});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(ta0.class);
    }
}
