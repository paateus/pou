package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dt3 extends lt2 implements nm0 {
    public final /* synthetic */ lt3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt3(lt3 lt3Var, r10 r10Var) {
        super(1, r10Var);
        this.a = lt3Var;
    }

    public final r10 create(r10 r10Var) {
        return new dt3(this.a, r10Var);
    }

    public final Object invoke(Object obj) {
        return new dt3(this.a, (r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        lt3 lt3Var = this.a;
        return lt3Var.o.a(lt3Var.f.a.a.s(), lt3Var.p);
    }
}
