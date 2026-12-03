package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pg1 extends lt2 implements bn0 {
    public final /* synthetic */ og1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg1(og1 og1Var, r10 r10Var) {
        super(2, r10Var);
        this.a = og1Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new pg1(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        og1 og1Var = this.a;
        new pg1(og1Var, (r10) obj2);
        j03 j03Var = j03.a;
        xz0.f();
        n32.b(j03Var);
        return og1Var;
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        return this.a;
    }
}
