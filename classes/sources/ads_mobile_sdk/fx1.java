package ads_mobile_sdk;

import defpackage.id4;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fx1 extends rr3 {
    public final uj2 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx1(s11 s11Var, List list, UUID uuid, ks3 ks3Var, int i, int i2, rr3 rr3Var, boolean z) {
        super(s11Var, ks3Var, uuid, rr3Var, System.currentTimeMillis(), z);
        s11Var.getClass();
        list.getClass();
        uuid.getClass();
        ks3Var.getClass();
        this.g = new uj2(i2, ks3Var, s11Var, list, uuid, rr3Var != null ? rr3Var.c() : -1, i, f(), f() - id4.a, id4.b < 0 ? -1L : f() - id4.b, z, null, null, null, -2048);
    }

    @Override // ads_mobile_sdk.rr3
    public final rr3 a(s11 s11Var, List list, boolean z) {
        s11Var.getClass();
        list.getClass();
        uj2 uj2Var = this.g;
        return new fx1(s11Var, list, uj2Var.e, this.a, uj2Var.g + 1, uj2Var.a + 1, this, z);
    }

    @Override // ads_mobile_sdk.rr3
    public final uj2 e() {
        return this.g;
    }

    @Override // ads_mobile_sdk.rr3
    public final void h() {
        uj2 uj2Var = this.g;
        a aVar = s80.b;
        long jCurrentTimeMillis = System.currentTimeMillis();
        defpackage.w80 w80Var = defpackage.w80.d;
        uj2Var.p = s80.N(u80.t(jCurrentTimeMillis, w80Var), u80.t(this.c, w80Var));
    }
}
