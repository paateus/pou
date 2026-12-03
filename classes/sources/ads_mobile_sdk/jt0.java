package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jt0 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ defpackage.xo3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jt0(defpackage.xo3 xo3Var, r10 r10Var) {
        super(2, r10Var);
        this.b = xo3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        jt0 jt0Var = new jt0(this.b, r10Var);
        jt0Var.a = obj;
        return jt0Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        jt0 jt0Var = new jt0(this.b, (r10) obj2);
        jt0Var.a = (r31) obj;
        return jt0Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        ((r31) this.a).q = this.b;
        return j03.a;
    }
}
