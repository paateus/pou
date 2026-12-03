package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d61 extends lt2 implements bn0 {
    public final /* synthetic */ e61 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d61(e61 e61Var, r10 r10Var) {
        super(2, r10Var);
        this.a = e61Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new d61(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new d61(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        r31 r31Var = (r31) this.a.b.d.get();
        if (r31Var != null) {
            r31Var.setVisibility(8);
        }
        this.a.c.h.getAndSet(false);
        return j03.a;
    }
}
