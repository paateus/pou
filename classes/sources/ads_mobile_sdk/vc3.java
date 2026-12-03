package ads_mobile_sdk;

import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vc3 implements defpackage.cy3 {
    public final zd3 a;

    public vc3(zd3 zd3Var) {
        zd3Var.getClass();
        this.a = zd3Var;
    }

    @Override // defpackage.cy3
    public final Object a(JsonObject jsonObject, j jVar) {
        if (!jsonObject.I("sga")) {
            return j03.a;
        }
        boolean zA = ds1.a(jsonObject, "sga", false);
        zd3 zd3Var = this.a;
        zd3Var.getClass();
        Object objA = zd3.a(zd3Var, new vd3(zA), jVar);
        if (objA != xz0.f()) {
            objA = j03.a;
        }
        return objA == xz0.f() ? objA : j03.a;
    }
}
