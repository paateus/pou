package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class q14 extends t71 implements lm0 {
    public final /* synthetic */ r14 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q14(r14 r14Var) {
        super(0);
        this.a = r14Var;
    }

    public final Object invoke() {
        ex0 ex0Var = this.a.c;
        ex0Var.getClass();
        Boolean bool = (Boolean) ex0Var.a("gads:use_gma_profile:enabled", Boolean.FALSE, yr.b);
        bool.getClass();
        return bool;
    }
}
