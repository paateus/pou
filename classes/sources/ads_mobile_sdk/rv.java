package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rv extends lt2 implements nm0 {
    public final /* synthetic */ uv a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rv(uv uvVar, r10 r10Var) {
        super(1, r10Var);
        this.a = uvVar;
    }

    public final r10 create(r10 r10Var) {
        return new rv(this.a, r10Var);
    }

    public final Object invoke(Object obj) {
        return new rv(this.a, (r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        return uv.a(this.a);
    }
}
