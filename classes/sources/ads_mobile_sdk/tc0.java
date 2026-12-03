package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tc0 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ uc0 b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc0(uc0 uc0Var, String str, r10 r10Var) {
        super(2, r10Var);
        this.b = uc0Var;
        this.c = str;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new tc0(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new tc0(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            uc0 uc0Var = this.b;
            String str = this.c;
            this.a = 1;
            if (uc0.a(uc0Var, str, this) == objF) {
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
