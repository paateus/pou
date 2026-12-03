package ads_mobile_sdk;

import defpackage.me3;
import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class to1 implements o54 {
    public final me3 a;

    public to1(me3 me3Var) {
        me3Var.getClass();
        this.a = me3Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        Integer numQ;
        boolean zA = vz0.a("1", map.get("transparentBackground"));
        String str = (String) map.get("blurRadius");
        ((yy0) this.a).a((str == null || (numQ = zr2.q(str)) == null) ? 0 : numQ.intValue(), zA);
        return j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_INTERSTITIAL_PROPERTIES;
    }
}
