package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wd1 implements defpackage.cy3 {
    public final if1 a;

    public wd1(if1 if1Var) {
        if1Var.getClass();
        this.a = if1Var;
    }

    @Override // defpackage.cy3
    public final Object a(JsonObject jsonObject, j jVar) throws Throwable {
        String strA = ds1.a(jsonObject, "gesture", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        if (vz0.a(strA, "shake")) {
            if1 if1Var = this.a;
            vd1 vd1Var = vd1.SHAKE;
            if1Var.getClass();
            Object objA = if1.a(if1Var, vd1Var, (r10) jVar);
            return objA == xz0.f() ? objA : j03.a;
        }
        boolean zA = vz0.a(strA, "flick");
        if1 if1Var2 = this.a;
        if (zA) {
            vd1 vd1Var2 = vd1.FLICK;
            if1Var2.getClass();
            Object objA2 = if1.a(if1Var2, vd1Var2, (r10) jVar);
            return objA2 == xz0.f() ? objA2 : j03.a;
        }
        vd1 vd1Var3 = vd1.NONE;
        if1Var2.getClass();
        Object objA3 = if1.a(if1Var2, vd1Var3, (r10) jVar);
        return objA3 == xz0.f() ? objA3 : j03.a;
    }
}
