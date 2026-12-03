package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class q20 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ g30 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q20(g30 g30Var, boolean z, boolean z2, r10 r10Var) {
        super(2, r10Var);
        this.b = g30Var;
        this.c = z;
        this.d = z2;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new q20(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            g30 g30Var = this.b;
            boolean z = this.c;
            boolean z2 = this.d;
            this.a = 1;
            if (g30.a(g30Var, z, z2, (r10) this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }
}
