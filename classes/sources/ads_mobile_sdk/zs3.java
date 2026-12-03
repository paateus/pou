package ads_mobile_sdk;

import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zs3 implements o54 {
    public final j92 a;

    public zs3(j92 j92Var) {
        j92Var.getClass();
        this.a = j92Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        j92 j92Var = this.a;
        j92Var.g.getAndSet(true);
        Object objB = j92Var.b(r10Var);
        if (objB != xz0.f()) {
            objB = j03.a;
        }
        return objB == xz0.f() ? objB : j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_TRACK_ACTIVE_VIEW_UNIT;
    }
}
