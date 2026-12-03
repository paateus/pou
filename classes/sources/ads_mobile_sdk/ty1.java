package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ty1 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ bz1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ty1(bz1 bz1Var, boolean z, r10 r10Var) {
        super(2, r10Var);
        this.b = bz1Var;
        this.c = z;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ty1(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new ty1(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            bz1 bz1Var = this.b;
            boolean z = this.c;
            this.a = 1;
            if (bz1.a(bz1Var, z, (r10) this) == objF) {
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
