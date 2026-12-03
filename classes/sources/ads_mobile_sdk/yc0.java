package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yc0 extends lt2 implements bn0 {
    public final /* synthetic */ zc0 a;
    public final /* synthetic */ Exception b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc0(zc0 zc0Var, Exception exc, r10 r10Var) {
        super(2, r10Var);
        this.a = zc0Var;
        this.b = exc;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new yc0(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new yc0(this.a, this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        ((as3) this.a.d).a("CustomTabsClient.newSession", (Throwable) new Exception(this.b));
        return j03.a;
    }
}
