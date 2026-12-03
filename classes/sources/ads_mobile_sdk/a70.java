package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a70 extends t71 implements lm0 {
    public final /* synthetic */ k70 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a70(k70 k70Var) {
        super(0);
        this.a = k70Var;
    }

    public final Object invoke() {
        k70 k70Var = this.a;
        cn0 cn0Var = k70Var.g;
        ex0 ex0Var = k70Var.b;
        if (cn0Var == null) {
            return Boolean.valueOf(ex0Var != null ? ((Boolean) ex0Var.a("gads:use_cronet_fallback_provider_for_offline_client:enabled", Boolean.TRUE, yr.b)).booleanValue() : true);
        }
        if (ex0Var == null || ((Boolean) ex0Var.a("gads:initialize_device_tier_manager_in_cronet_provider:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
            this.a.g.b();
        }
        ex0 ex0Var2 = this.a.b;
        return Boolean.valueOf(((mm0) this.a.g.b.get()).getNumber() <= (ex0Var2 != null ? ((Number) ex0Var2.a("gads:cronet_fallback_device_memory_threshold", Integer.valueOf(ex0.B), yr.f)).intValue() : ex0.B));
    }
}
