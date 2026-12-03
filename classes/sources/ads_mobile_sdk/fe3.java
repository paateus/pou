package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fe3 extends lt2 implements bn0 {
    public final /* synthetic */ ge3 a;
    public final /* synthetic */ r31 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe3(ge3 ge3Var, r31 r31Var, r10 r10Var) {
        super(2, r10Var);
        this.a = ge3Var;
        this.b = r31Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new fe3(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new fe3(this.a, this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        this.a.c.h.getAndSet(true);
        this.b.setVisibility(0);
        return j03.a;
    }
}
