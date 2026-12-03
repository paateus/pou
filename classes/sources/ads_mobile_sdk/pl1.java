package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pl1 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ defpackage.lp3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl1(defpackage.lp3 lp3Var, r10 r10Var) {
        super(2, r10Var);
        this.b = lp3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new pl1(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new pl1(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            defpackage.lp3 lp3Var = this.b;
            this.a = 1;
            obj = ((nc1) lp3Var.a.get()).t(this);
            if (obj == objF) {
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
