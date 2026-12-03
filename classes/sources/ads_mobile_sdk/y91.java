package ads_mobile_sdk;

import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class y91 implements o54 {
    public final qn a;

    public y91(qn qnVar) {
        qnVar.getClass();
        this.a = qnVar;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        String str = (String) map.get("key");
        String str2 = (String) map.get("value");
        if (str == null || str.length() == 0) {
            return j03.a;
        }
        qn qnVar = this.a;
        qnVar.getClass();
        Object objA = qn.a(qnVar, str, str2, r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_IN_MEMORY_SDK_CORE_DATA;
    }
}
