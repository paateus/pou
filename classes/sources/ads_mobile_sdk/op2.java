package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class op2 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ s93 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op2(s93 s93Var, r10 r10Var) {
        super(2, r10Var);
        this.b = s93Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        op2 op2Var = new op2(this.b, r10Var);
        op2Var.a = obj;
        return op2Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        op2 op2Var = new op2(this.b, (r10) obj2);
        op2Var.a = (r31) obj;
        return op2Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        ((r31) this.a).b().u = this.b;
        return j03.a;
    }
}
