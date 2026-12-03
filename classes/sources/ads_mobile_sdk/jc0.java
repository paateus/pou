package ads_mobile_sdk;

import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jc0 implements o54 {
    public final o20 a;

    public jc0(o20 o20Var) {
        o20Var.getClass();
        this.a = o20Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        boolean zA = vz0.a(map.get("custom_close"), "1");
        o20 o20Var = this.a;
        ic0 ic0Var = new ic0(r31Var, zA, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(ic0Var, null), 2, (Object) null);
        return j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_CUSTOM_CLOSE;
    }
}
