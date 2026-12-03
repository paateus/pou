package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ln extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ pn b;
    public final /* synthetic */ jm c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ln(pn pnVar, jm jmVar, r10 r10Var) {
        super(2, r10Var);
        this.b = pnVar;
        this.c = jmVar;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ln(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new ln(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            mm mmVar = this.b.b;
            jm jmVar = this.c;
            this.a = 1;
            Object objA = ((defpackage.n40) mmVar.a.get()).a(new lm(jmVar, null), this);
            if (objA != xz0.f()) {
                objA = j03.a;
            }
            if (objA == objF) {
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
