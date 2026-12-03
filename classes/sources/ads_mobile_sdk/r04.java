package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r04 implements defpackage.hp3 {
    public final r14 a;
    public final ex0 b;

    public r04(r14 r14Var, ex0 ex0Var) {
        r14Var.getClass();
        ex0Var.getClass();
        this.a = r14Var;
        this.b = ex0Var;
    }

    @Override // defpackage.hp3
    public final Object c(r10 r10Var) {
        ex0 ex0Var = this.b;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gads:webview_optimize_profile:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
            this.a.i();
        }
        return j03.a;
    }
}
