package ads_mobile_sdk;

import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tm2 implements o54 {
    public final g30 a;
    public final ex0 b;

    public tm2(g30 g30Var, ex0 ex0Var) {
        g30Var.getClass();
        ex0Var.getClass();
        this.a = g30Var;
        this.b = ex0Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        String str = (String) map.get("key");
        String str2 = (String) map.get("value");
        if (str == null || str.length() == 0) {
            return j03.a;
        }
        if (vz0.a(str, "cachedMediaIds")) {
            ex0 ex0Var = this.b;
            ex0Var.getClass();
            if (!((Boolean) ex0Var.a("gads:cached_media_ids_signal:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                return j03.a;
            }
        }
        g30 g30Var = this.a;
        g30Var.getClass();
        Object objA = g30.a(g30Var, str, str2, r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_PERSISTENT_SDK_CORE_DATA;
    }
}
