package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class n04 implements defpackage.hp3 {
    public final r14 a;
    public final ex0 b;

    public n04(r14 r14Var, ex0 ex0Var) {
        r14Var.getClass();
        ex0Var.getClass();
        this.a = r14Var;
        this.b = ex0Var;
    }

    @Override // defpackage.hp3
    public final Object a(Map map, r10 r10Var) {
        ex0 ex0Var = this.b;
        ex0Var.getClass();
        List list = (List) map.get((String) ex0Var.a("gads:webview_prefetch_resource_url_header", "X-Afma-Creative-Resource-Urls", yr.o));
        if (list == null) {
            return j03.a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!es2.f0((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return j03.a;
        }
        r14 r14Var = this.a;
        r14Var.getClass();
        Object objA = r14.a(r14Var, arrayList, r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }
}
