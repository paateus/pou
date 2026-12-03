package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zc3 implements defpackage.cy3 {
    public final g30 a;

    public zc3(g30 g30Var) {
        g30Var.getClass();
        this.a = g30Var;
    }

    @Override // defpackage.cy3
    public final Object a(JsonObject jsonObject, j jVar) {
        if (ds1.a(jsonObject, "clear", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED).length() > 0) {
            Object objB = this.a.B(jVar);
            return objB == xz0.f() ? objB : j03.a;
        }
        String strA = ds1.a(jsonObject, "cookie", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        if (strA.length() <= 0) {
            return j03.a;
        }
        Object objB2 = this.a.b(strA, (r10) jVar);
        return objB2 == xz0.f() ? objB2 : j03.a;
    }
}
