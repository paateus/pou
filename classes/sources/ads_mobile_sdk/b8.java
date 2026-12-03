package ads_mobile_sdk;

import defpackage.p54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b8 extends nc1 {
    public final p54 c;
    public final ex0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8(p54 p54Var, ex0 ex0Var) {
        super((s11) null, 3);
        p54Var.getClass();
        ex0Var.getClass();
        this.c = p54Var;
        this.d = ex0Var;
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        ex0 ex0Var = this.d;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gads:ad_quality_metrics:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
            q7 q7Var = (q7) this.c;
            zn.d(q7Var.d, (a20) null, (s20) null, new i7(q7Var, null), 3, (Object) null);
        }
        return new q01(j03.a);
    }
}
