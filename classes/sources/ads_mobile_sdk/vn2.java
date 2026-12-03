package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vn2 extends lt2 implements bn0 {
    public final /* synthetic */ ao2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vn2(ao2 ao2Var, r10 r10Var) {
        super(2, r10Var);
        this.a = ao2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new vn2(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new vn2(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        ao2 ao2Var = this.a;
        do2 do2Var = ao2Var.i;
        if (do2Var != null) {
            ao2Var.a(do2Var);
        }
        this.a.i = null;
        return j03.a;
    }
}
