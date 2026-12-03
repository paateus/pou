package ads_mobile_sdk;

import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ge3 implements o54 {
    public final a20 a;
    public final j12 b;
    public final j92 c;

    public ge3(a20 a20Var, j12 j12Var, j92 j92Var) {
        a20Var.getClass();
        j12Var.getClass();
        j92Var.getClass();
        this.a = a20Var;
        this.b = j12Var;
        this.c = j92Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        Object objG;
        r31 r31Var2 = (r31) this.b.d.get();
        return (r31Var2 == null || (objG = zn.g(this.a, new fe3(this, r31Var2, null), r10Var)) != xz0.f()) ? j03.a : objG;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_SHOW_OVERLAY;
    }
}
