package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vw2 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ px2 b;
    public final /* synthetic */ b21 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vw2(px2 px2Var, b21 b21Var, r10 r10Var) {
        super(2, r10Var);
        this.b = px2Var;
        this.c = b21Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new vw2(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new vw2(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            fk2 fk2Var = this.b.l;
            uw2 uw2Var = new uw2(this.c);
            this.a = 1;
            if (fk2Var.collect(uw2Var, this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        jb4.a();
        return null;
    }
}
