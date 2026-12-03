package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wy1 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ bz1 c;
    public final /* synthetic */ r31 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wy1(String str, bz1 bz1Var, r31 r31Var, r10 r10Var) {
        super(2, r10Var);
        this.b = str;
        this.c = bz1Var;
        this.d = r31Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new wy1(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            xs3.a(this.b, null, 6);
            ix1 ix1Var = this.c.a;
            r31 r31Var = this.d;
            String str = this.b;
            this.a = 1;
            ix1Var.getClass();
            if (ix1.a(r31Var, str, "resize", this) == objF) {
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
