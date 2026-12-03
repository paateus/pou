package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k00 extends lt2 implements nm0 {
    public int a;
    public final /* synthetic */ o00 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k00(o00 o00Var, r10 r10Var) {
        super(1, r10Var);
        this.b = o00Var;
    }

    public final r10 create(r10 r10Var) {
        return new k00(this.b, r10Var);
    }

    public final Object invoke(Object obj) {
        return new k00(this.b, (r10) obj).invokeSuspend(j03.a);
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
        o00 o00Var = this.b;
        this.a = 1;
        Object objG = zn.g(o00Var.c, new g00(o00Var, true, null, null), this);
        return objG == objF ? objF : objG;
    }
}
