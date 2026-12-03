package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ws3 extends lt2 implements bn0 {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ bn0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws3(bn0 bn0Var, r10 r10Var) {
        super(2, r10Var);
        this.c = bn0Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        ws3 ws3Var = new ws3(this.c, r10Var);
        ws3Var.b = obj;
        return ws3Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        ws3 ws3Var = new ws3(this.c, (r10) obj2);
        ws3Var.b = (o20) obj;
        return ws3Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            o20 o20Var = (o20) this.b;
            hs3.a(hs3.b(), null);
            bn0 bn0Var = this.c;
            this.a = 1;
            if (bn0Var.invoke(o20Var, this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }
}
