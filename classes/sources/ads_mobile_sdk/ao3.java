package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ao3 implements defpackage.cy3 {
    public final if1 a;

    public ao3(if1 if1Var) {
        if1Var.getClass();
        this.a = if1Var;
    }

    @Override // defpackage.cy3
    public final Object a(JsonObject jsonObject, j jVar) throws Throwable {
        String strA = ds1.a(jsonObject, "test_mode_enabled", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        if (es2.f0(strA)) {
            return j03.a;
        }
        if1 if1Var = this.a;
        boolean z = Boolean.parseBoolean(strA);
        if1Var.getClass();
        Object objB = if1.b(if1Var, z, (r10) jVar);
        return objB == xz0.f() ? objB : j03.a;
    }
}
