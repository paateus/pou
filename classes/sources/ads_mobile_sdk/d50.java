package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d50 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ s24 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d50(s24 s24Var, r10 r10Var) {
        super(2, r10Var);
        this.b = s24Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        d50 d50Var = new d50(this.b, r10Var);
        d50Var.a = obj;
        return d50Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        d50 d50Var = new d50(this.b, (r10) obj2);
        d50Var.a = (r31) obj;
        return d50Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        ((r31) this.a).b().r = this.b;
        return j03.a;
    }
}
