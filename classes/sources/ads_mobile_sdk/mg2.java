package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mg2 extends lt2 implements bn0 {
    public final /* synthetic */ pg2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg2(pg2 pg2Var, r10 r10Var) {
        super(2, r10Var);
        this.a = pg2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new mg2(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new mg2(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        pg2 pg2Var = this.a;
        i04 i04Var = pg2Var.U;
        if (i04Var == null) {
            return null;
        }
        ((r31) pg2Var.J.getValue()).o.set(false);
        if (i04Var.c.indexOfChild(pg2Var.g()) == -1) {
            i04Var.c.addView(pg2Var.g(), i04Var.b, i04Var.a);
        }
        return j03.a;
    }
}
