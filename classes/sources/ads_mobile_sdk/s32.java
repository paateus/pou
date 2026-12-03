package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class s32 extends lt2 implements bn0 {
    public final /* synthetic */ t32 a;
    public final /* synthetic */ defpackage.m14 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s32(t32 t32Var, defpackage.m14 m14Var, r10 r10Var) {
        super(2, r10Var);
        this.a = t32Var;
        this.b = m14Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new s32(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new s32(this.a, this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        t32.a(this.a, this.b);
        this.a.a(this.b);
        return j03.a;
    }
}
