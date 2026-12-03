package ads_mobile_sdk;

import com.google.common.base.Splitter;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xc3 implements defpackage.cy3 {
    public final zd3 a;

    public xc3(zd3 zd3Var) {
        zd3Var.getClass();
        this.a = zd3Var;
    }

    @Override // defpackage.cy3
    public final Object a(JsonObject jsonObject, j jVar) {
        int iA = ds1.a(jsonObject, "total_inflight_ad_limit", 0);
        if (iA > 0) {
            Object objA = this.a.a(iA, jVar);
            return objA == xz0.f() ? objA : j03.a;
        }
        Splitter splitter = f01.a;
        f01.b("Received non-positive total_inflight_ad_limit: " + iA, null);
        return j03.a;
    }
}
