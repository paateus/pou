package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class oi2 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ vi2 b;
    public final /* synthetic */ n01 c;
    public final /* synthetic */ i2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi2(vi2 vi2Var, n01 n01Var, i2 i2Var, r10 r10Var) {
        super(2, r10Var);
        this.b = vi2Var;
        this.c = n01Var;
        this.d = i2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new oi2(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            v33 v33Var = this.b.e;
            n01 n01Var = this.c;
            i2 i2Var = this.d;
            long jC = s80.b.c();
            this.a = 1;
            if (v33Var.a(n01Var, i2Var, jC, this) == objF) {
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
