package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class q40 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ v3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q40(v3 v3Var, r10 r10Var) {
        super(2, r10Var);
        this.b = v3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        q40 q40Var = new q40(this.b, r10Var);
        q40Var.a = obj;
        return q40Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        q40 q40Var = new q40(this.b, (r10) obj2);
        q40Var.a = (r31) obj;
        return q40Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        g41 g41VarB = ((r31) this.a).b();
        g41VarB.p.setValue(g41VarB, g41.w[4], this.b);
        return j03.a;
    }
}
