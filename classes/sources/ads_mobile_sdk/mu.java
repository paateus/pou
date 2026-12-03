package ads_mobile_sdk;

import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mu extends lt2 implements bn0 {
    public ng1 a;
    public ou b;
    public int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ ou e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu(long j, ou ouVar, r10 r10Var) {
        super(2, r10Var);
        this.d = j;
        this.e = ouVar;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new mu(this.d, this.e, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new mu(this.d, this.e, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        ou ouVar;
        ng1 ng1Var;
        Object objF = xz0.f();
        int i = this.c;
        if (i == 0) {
            n32.b(obj);
            long j = this.d;
            this.c = 1;
            if (t50.b(j, this) != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ouVar = this.b;
            ng1Var = this.a;
            n32.b(obj);
            try {
                ouVar.j = ouVar.g();
                ouVar.k = null;
                return j03.a;
            } finally {
                ng1Var.b(null);
            }
        }
        n32.b(obj);
        ou ouVar2 = this.e;
        ng1 ng1Var2 = ouVar2.h;
        this.a = ng1Var2;
        this.b = ouVar2;
        this.c = 2;
        if (ng1Var2.c(null, this) != objF) {
            ouVar = ouVar2;
            ng1Var = ng1Var2;
            ouVar.j = ouVar.g();
            ouVar.k = null;
            return j03.a;
        }
        return objF;
    }
}
