package ads_mobile_sdk;

import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ck implements o54 {
    public final v3 a;

    public ck(v3 v3Var) {
        v3Var.getClass();
        this.a = v3Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        String str = (String) map.get("name");
        if (str == null) {
            f01.c("App event with no name parameter.", null);
            return j03.a;
        }
        j03 j03VarA = this.a.a(str, (String) map.get("info"), r10Var);
        return j03VarA == xz0.f() ? j03VarA : j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_APP_EVENT;
    }
}
