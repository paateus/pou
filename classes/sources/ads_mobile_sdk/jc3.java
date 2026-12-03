package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jc3 extends x93 {
    public final /* synthetic */ kc3 b;

    public jc3(kc3 kc3Var) {
        this.b = kc3Var;
    }

    @Override // ads_mobile_sdk.x93
    public final void a() {
        lc3 lc3Var = this.b.a;
        lc3Var.b.a("unlinkToDeath", new Object[0]);
        lc3Var.n.asBinder().unlinkToDeath(lc3Var.k, 0);
        lc3 lc3Var2 = this.b.a;
        lc3Var2.n = null;
        lc3Var2.g = false;
    }
}
