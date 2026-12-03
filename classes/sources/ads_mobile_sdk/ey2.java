package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ey2 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ wy2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey2(wy2 wy2Var, r10 r10Var) {
        super(2, r10Var);
        this.b = wy2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ey2(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new ey2(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            e33 e33Var = this.b.r;
            this.a = 1;
            if (e33Var.s(this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        ((ck1) this.b.u.a("The backing field has not yet been initialized.")).destroy();
        return j03.a;
    }
}
