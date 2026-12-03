package ads_mobile_sdk;

import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yk2 extends lt2 implements bn0 {
    public ng1 a;
    public al2 b;
    public defpackage.lo1 c;
    public int d;
    public final /* synthetic */ al2 e;
    public final /* synthetic */ defpackage.lo1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk2(al2 al2Var, defpackage.lo1 lo1Var, r10 r10Var) {
        super(2, r10Var);
        this.e = al2Var;
        this.f = lo1Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new yk2(this.e, this.f, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new yk2(this.e, this.f, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        al2 al2Var;
        ng1 ng1Var;
        defpackage.lo1 lo1Var;
        Object objF = xz0.f();
        int i = this.d;
        if (i == 0) {
            n32.b(obj);
            al2Var = this.e;
            ng1 ng1Var2 = al2Var.m;
            defpackage.lo1 lo1Var2 = this.f;
            this.a = ng1Var2;
            this.b = al2Var;
            this.c = lo1Var2;
            this.d = 1;
            if (ng1Var2.c(null, this) == objF) {
                return objF;
            }
            ng1Var = ng1Var2;
            lo1Var = lo1Var2;
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lo1Var = this.c;
            al2Var = this.b;
            ng1Var = this.a;
            n32.b(obj);
        }
        try {
            return fn.a(al2Var.n.remove(lo1Var));
        } finally {
            ng1Var.b(null);
        }
    }
}
