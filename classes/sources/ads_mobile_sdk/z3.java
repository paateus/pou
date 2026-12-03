package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class z3 extends lt2 implements nm0 {
    public int a;
    public final /* synthetic */ a4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(a4 a4Var, r10 r10Var) {
        super(1, r10Var);
        this.b = a4Var;
    }

    public final r10 create(r10 r10Var) {
        return new z3(this.b, r10Var);
    }

    public final Object invoke(Object obj) {
        return new z3(this.b, (r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                n32.b(obj);
                return obj;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        g30 g30Var = this.b.l;
        this.a = 1;
        Object objC = g30Var.C(this);
        return objC == objF ? objF : objC;
    }
}
