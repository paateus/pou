package ads_mobile_sdk;

import defpackage.ix3;
import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class td1 implements o54 {
    public final ix3 a;

    public td1(ix3 ix3Var) {
        ix3Var.getClass();
        this.a = ix3Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        String str = (String) map.get("disabled");
        ((mo) this.a).a.set(!(str != null && Boolean.parseBoolean(str)));
        return j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_BACK_BUTTON;
    }
}
