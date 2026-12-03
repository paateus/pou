package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class su3 extends lt2 implements bn0 {
    public /* synthetic */ Object a;

    public su3(r10 r10Var) {
        super(2, r10Var);
    }

    public final r10 create(Object obj, r10 r10Var) {
        su3 su3Var = new su3(r10Var);
        su3Var.a = obj;
        return su3Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        su3 su3Var = new su3((r10) obj2);
        su3Var.a = (r31) obj;
        return su3Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        g41 g41VarB = ((r31) this.a).b();
        g41VarB.n.setValue(g41VarB, g41.w[2], Boolean.TRUE);
        return j03.a;
    }
}
