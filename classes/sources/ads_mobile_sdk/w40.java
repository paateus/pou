package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w40 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ ry1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w40(ry1 ry1Var, r10 r10Var) {
        super(2, r10Var);
        this.b = ry1Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        w40 w40Var = new w40(this.b, r10Var);
        w40Var.a = obj;
        return w40Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        w40 w40Var = new w40(this.b, (r10) obj2);
        w40Var.a = (r31) obj;
        return w40Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        ((r31) this.a).b().q = this.b;
        return j03.a;
    }
}
