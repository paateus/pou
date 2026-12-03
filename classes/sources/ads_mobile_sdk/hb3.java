package ads_mobile_sdk;

import defpackage.vm3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hb3 extends nc1 {
    public final o20 c;
    public final ex0 d;
    public final defpackage.au3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb3(o20 o20Var, ex0 ex0Var, defpackage.au3 au3Var) {
        super((s11) null, 1);
        o20Var.getClass();
        ex0Var.getClass();
        au3Var.getClass();
        this.c = o20Var;
        this.d = ex0Var;
        this.e = au3Var;
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        vm3 vm3Var = this.d.s;
        vm3Var.getClass();
        if (((Boolean) vm3Var.a("gads:initialize_sdk_core_as_init_task:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
            o20 o20Var = this.c;
            gb3 gb3Var = new gb3(this, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(gb3Var, null), 2, (Object) null);
        }
        return new q01(j03.a);
    }
}
