package ads_mobile_sdk;

import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class t91 {
    public static final /* synthetic */ v61[] b = {sv3.a(t91.class, "impressionData", "getImpressionData()Ljava/util/Map;", 0)};
    public final tn3 a = new tn3(null);

    public final String a() {
        tn3 tn3Var = this.a;
        v61[] v61VarArr = b;
        Map map = (Map) tn3Var.getValue(this, v61VarArr[0]);
        Object obj = map != null ? map.get("targetAppId") : null;
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            return str;
        }
        Map map2 = (Map) this.a.getValue(this, v61VarArr[0]);
        Object obj2 = map2 != null ? map2.get("targetPackageName") : null;
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        return null;
    }
}
