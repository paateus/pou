package ads_mobile_sdk;

import defpackage.o54;
import defpackage.ut3;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h1 implements o54 {
    public final ut3 a;

    public h1(ut3 ut3Var) {
        ut3Var.getClass();
        this.a = ut3Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        String str = (String) map.get("disabled");
        this.a.a.set(!(str != null && Boolean.parseBoolean(str)));
        return j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_BACK_BUTTON;
    }
}
