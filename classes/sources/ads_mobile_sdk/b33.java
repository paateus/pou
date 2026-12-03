package ads_mobile_sdk;

import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b33 extends lt2 implements bn0 {
    public ng1 a;
    public e33 b;
    public int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e33 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b33(long j, e33 e33Var, r10 r10Var) {
        super(2, r10Var);
        this.d = j;
        this.e = e33Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new b33(this.d, this.e, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new b33(this.d, this.e, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        e33 e33Var;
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
            e33Var = this.b;
            ng1Var = this.a;
            n32.b(obj);
            try {
                defpackage.dx dxVar = e33Var.h;
                ng1Var.b(null);
                dxVar.a();
                return j03.a;
            } catch (Throwable th) {
                ng1Var.b(null);
                throw th;
            }
        }
        n32.b(obj);
        e33 e33Var2 = this.e;
        ng1 ng1Var2 = e33Var2.e;
        this.a = ng1Var2;
        this.b = e33Var2;
        this.c = 2;
        if (ng1Var2.c(null, this) != objF) {
            e33Var = e33Var2;
            ng1Var = ng1Var2;
            defpackage.dx dxVar2 = e33Var.h;
            ng1Var.b(null);
            dxVar2.a();
            return j03.a;
        }
        return objF;
    }
}
