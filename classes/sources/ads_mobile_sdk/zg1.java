package ads_mobile_sdk;

import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zg1 implements o54 {
    public final if1 a;

    public zg1(if1 if1Var) {
        if1Var.getClass();
        this.a = if1Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) throws Throwable {
        String str = (String) map.get("persistentData");
        if (str == null) {
            return j03.a;
        }
        if (es2.f0(str)) {
            return j03.a;
        }
        if1 if1Var = this.a;
        if1Var.getClass();
        Object objB = if1.b(if1Var, str, r10Var);
        return objB == xz0.f() ? objB : j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_INSPECTOR_UI_STORAGE;
    }
}
