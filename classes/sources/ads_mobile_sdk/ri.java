package ads_mobile_sdk;

import ads_mobile_sdk.u24;
import ads_mobile_sdk.vz0;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ri extends vz0 implements ea4 {
    private static final ri DEFAULT_INSTANCE;
    public static final int c = 1;
    private ju1<String, e11> logs_ = ju1.b();

    static {
        ri riVar = new ri();
        DEFAULT_INSTANCE = riVar;
        vz0.a((Class<ri>) ri.class, riVar);
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = ai.a[dVar.ordinal()];
        if (i == 1) {
            return new ri();
        }
        if (i == 2) {
            return new qj();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"logs_", gu1.a(u24.a.k, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, u24.a.m, e11.v())});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(ri.class);
    }

    public final Map w() {
        return Collections.unmodifiableMap(this.logs_);
    }

    public static ri v() {
        return DEFAULT_INSTANCE;
    }

    public static ri a(InputStream inputStream) {
        return (ri) vz0.a(DEFAULT_INSTANCE, inputStream);
    }
}
