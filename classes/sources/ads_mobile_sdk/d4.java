package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d4 extends defpackage.go3 {
    public final a4 c;
    public final ex0 d;

    public d4(a4 a4Var, ex0 ex0Var) {
        a4Var.getClass();
        ex0Var.getClass();
        this.c = a4Var;
        this.d = ex0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ads_mobile_sdk.nc1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(r10 r10Var) {
        c4 c4Var;
        if (r10Var instanceof c4) {
            c4Var = (c4) r10Var;
            int i = c4Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4Var.c = i - Integer.MIN_VALUE;
            } else {
                c4Var = new c4(this, r10Var);
            }
        }
        Object objA = c4Var.a;
        Object objF = xz0.f();
        int i2 = c4Var.c;
        if (i2 == 0) {
            n32.b(objA);
            ex0 ex0Var = this.d;
            ex0Var.getClass();
            Boolean bool = Boolean.TRUE;
            ir irVar = yr.b;
            if (((Boolean) ex0Var.a("gads:ad_id_init_enabled", bool, irVar)).booleanValue()) {
                ex0 ex0Var2 = this.d;
                ex0Var2.getClass();
                if (!((Boolean) ex0Var2.a("gads:ad_id_init_from_signal_source_enabled", Boolean.FALSE, irVar)).booleanValue()) {
                    a4 a4Var = this.c;
                    c4Var.c = 1;
                    a4Var.getClass();
                    objA = ou.a((ou) a4Var, (r10) c4Var);
                    if (objA == objF) {
                        return objF;
                    }
                }
            }
            return new q01(j03.a);
        }
        if (i2 != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(objA);
        return new q01(j03.a);
    }
}
