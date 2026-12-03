package ads_mobile_sdk;

import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g23 implements o54 {
    public final defpackage.xo3 a;

    public g23(defpackage.xo3 xo3Var) {
        xo3Var.getClass();
        this.a = xo3Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        String str = (String) map.get("action");
        if (vz0.a("pause", str)) {
            Object objA = this.a.a(true, r10Var);
            return objA == xz0.f() ? objA : j03.a;
        }
        if (!vz0.a("resume", str)) {
            return j03.a;
        }
        Object objC = this.a.c(true, r10Var);
        return objC == xz0.f() ? objC : j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_NAME_REFRESH;
    }
}
