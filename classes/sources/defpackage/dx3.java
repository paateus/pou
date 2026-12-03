package defpackage;

import ads_mobile_sdk.g41;
import ads_mobile_sdk.r31;
import ads_mobile_sdk.u11;
import ads_mobile_sdk.y31;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dx3 implements o54 {
    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        if (map.keySet().contains("start")) {
            g41 g41VarB = r31Var.b();
            g41VarB.l.incrementAndGet();
            g41VarB.d();
            return j03.a;
        }
        if (map.keySet().contains("stop")) {
            g41 g41VarB2 = r31Var.b();
            g41VarB2.l.decrementAndGet();
            g41VarB2.d();
            return j03.a;
        }
        if (!map.keySet().contains("cancel")) {
            return j03.a;
        }
        g41 g41VarB3 = r31Var.b();
        g41VarB3.k.set(true);
        zn.d(g41VarB3.c, (a20) null, (s20) null, new y31(g41VarB3, null), 3, (Object) null);
        g41VarB3.d();
        j03 j03Var = j03.a;
        xz0.f();
        return j03Var;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_DELAY_PAGE_LOADED;
    }

    @Override // defpackage.o54
    public final boolean i() {
        return true;
    }
}
