package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mq extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ nq b;
    public final /* synthetic */ h41 c;
    public final /* synthetic */ defpackage.r24 d;
    public final /* synthetic */ r31 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq(nq nqVar, h41 h41Var, defpackage.r24 r24Var, r31 r31Var, r10 r10Var) {
        super(2, r10Var);
        this.b = nqVar;
        this.c = h41Var;
        this.d = r24Var;
        this.e = r31Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new mq(this.b, this.c, this.d, this.e, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            nq nqVar = this.b;
            h41 h41Var = this.c;
            i2 i2Var = nqVar.f;
            tk0 tk0VarB = this.d.b();
            this.a = 1;
            if (defpackage.ge3.a(nqVar, h41Var, i2Var, tk0VarB, this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        this.e.onPause();
        return j03.a;
    }
}
