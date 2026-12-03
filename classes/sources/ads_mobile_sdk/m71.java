package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class m71 extends lt2 implements nm0 {
    public final /* synthetic */ h32 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m71(h32 h32Var, r10 r10Var) {
        super(1, r10Var);
        this.a = h32Var;
    }

    public final r10 create(r10 r10Var) {
        return new m71(this.a, r10Var);
    }

    public final Object invoke(Object obj) {
        return new m71(this.a, (r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        byte[] bArrBytes;
        xz0.f();
        n32.b(obj);
        i32 i32VarA = this.a.a();
        if (i32VarA == null || (bArrBytes = i32VarA.bytes()) == null) {
            bArrBytes = new byte[0];
        }
        return new p53(bArrBytes);
    }
}
