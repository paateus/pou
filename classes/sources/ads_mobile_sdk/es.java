package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class es {
    public final ex0 a;
    public final a20 b;

    public es(ex0 ex0Var, a20 a20Var) {
        ex0Var.getClass();
        a20Var.getClass();
        this.a = ex0Var;
        this.b = a20Var;
    }

    public final Object a(nm0 nm0Var, s10 s10Var) {
        ex0 ex0Var = this.a;
        ex0Var.getClass();
        return ((Boolean) ex0Var.a("gads:call_all_methods_on_ui_thread:enabled", Boolean.FALSE, yr.b)).booleanValue() ? zn.g(this.b, new ds(nm0Var, null), s10Var) : nm0Var.invoke(s10Var);
    }
}
