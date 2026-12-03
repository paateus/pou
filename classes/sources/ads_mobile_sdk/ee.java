package ads_mobile_sdk;

import ads_mobile_sdk.u24;
import ads_mobile_sdk.vz0;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ee extends vz0 implements ea4 {
    private static final ee DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    private int bitField0_;
    private ju1<String, String> extras_ = ju1.b();
    private String format_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        ee eeVar = new ee();
        DEFAULT_INSTANCE = eeVar;
        vz0.a((Class<ee>) ee.class, eeVar);
    }

    public static y4 x() {
        return (y4) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = j2.a[dVar.ordinal()];
        if (i == 1) {
            return new ee();
        }
        if (i == 2) {
            return new y4();
        }
        if (i == 3) {
            u24.a aVar = u24.a.k;
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u1208\u0000\u00022", new Object[]{"bitField0_", "format_", "extras_", gu1.a(aVar, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, aVar, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED)});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(ee.class);
    }

    public final void b(String str) {
        this.bitField0_ |= 1;
        this.format_ = str;
    }

    public final Map v() {
        return Collections.unmodifiableMap(this.extras_);
    }

    public final String w() {
        return this.format_;
    }
}
