package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class q1 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ nm0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(nm0 nm0Var, r10 r10Var) {
        super(2, r10Var);
        this.b = nm0Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        q1 q1Var = new q1(this.b, r10Var);
        q1Var.a = obj;
        return q1Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        q1 q1Var = new q1(this.b, (r10) obj2);
        q1Var.a = (o1) obj;
        return q1Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        return this.b.invoke((o1) this.a);
    }
}
