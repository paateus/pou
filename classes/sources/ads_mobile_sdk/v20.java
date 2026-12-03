package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v20 extends lt2 implements bn0 {
    public final /* synthetic */ g30 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v20(g30 g30Var, r10 r10Var) {
        super(2, r10Var);
        this.a = g30Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new v20(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new v20(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        g30 g30Var = this.a;
        g30Var.i.getClass();
        g30Var.D = o21.b();
        return j03.a;
    }
}
