package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xz3 extends t71 implements lm0 {
    public final /* synthetic */ yz3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz3(yz3 yz3Var) {
        super(0);
        this.a = yz3Var;
    }

    public final Object invoke() {
        ex0 ex0Var = this.a.e;
        ex0Var.getClass();
        Boolean bool = (Boolean) ex0Var.a("gads:startup_webview_during_initialization:enabled", Boolean.FALSE, yr.b);
        bool.getClass();
        return bool;
    }
}
