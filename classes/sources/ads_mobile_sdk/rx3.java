package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rx3 extends lt2 implements bn0 {
    public final /* synthetic */ q41 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx3(q41 q41Var, r10 r10Var) {
        super(2, r10Var);
        this.a = q41Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new rx3(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new rx3(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        j03 j03Var;
        xz0.f();
        n32.b(obj);
        q41 q41Var = this.a;
        synchronized (q41Var.f) {
            boolean zIsMuted = q41Var.isMuted();
            k41 k41Var = q41Var.i;
            k41 k41Var2 = k41.e;
            q41Var.i = k41Var2;
            zn.d(q41Var.a, (a20) null, (s20) null, new l41(q41Var, k41Var, k41Var2, zIsMuted, zIsMuted, null), 3, (Object) null);
            j03Var = j03.a;
        }
        return j03Var;
    }
}
