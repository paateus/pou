package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pt0 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ zy b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt0(zy zyVar, r10 r10Var) {
        super(2, r10Var);
        this.b = zyVar;
    }

    public final r10 create(Object obj, r10 r10Var) {
        pt0 pt0Var = new pt0(this.b, r10Var);
        pt0Var.a = obj;
        return pt0Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        pt0 pt0Var = new pt0(this.b, (r10) obj2);
        pt0Var.a = (r31) obj;
        return pt0Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        g41 g41VarB = ((r31) this.a).b();
        g41VarB.o.setValue(g41VarB, g41.w[3], Boolean.valueOf(this.b.u));
        return j03.a;
    }
}
