package ads_mobile_sdk;

import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gj extends lt2 implements bn0 {
    public ng1 a;
    public sj b;
    public int c;
    public final /* synthetic */ sj d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj(sj sjVar, r10 r10Var) {
        super(2, r10Var);
        this.d = sjVar;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new gj(this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new gj(this.d, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        ng1 ng1Var;
        sj sjVar;
        Object objF = xz0.f();
        int i = this.c;
        if (i == 0) {
            n32.b(obj);
            sj sjVar2 = this.d;
            ng1Var = sjVar2.w;
            this.a = ng1Var;
            this.b = sjVar2;
            this.c = 1;
            if (ng1Var.c(null, this) == objF) {
                return objF;
            }
            sjVar = sjVar2;
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sjVar = this.b;
            ng1Var = this.a;
            n32.b(obj);
        }
        try {
            a aVar = s80.b;
            sjVar.f.getClass();
            sjVar.x = u80.t(System.currentTimeMillis(), defpackage.w80.d);
            j03 j03Var = j03.a;
            ng1Var.b(null);
            sj sjVar3 = this.d;
            if (sjVar3.s != aj.a) {
                sjVar3.y.u(j03Var);
            }
            return j03Var;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }
}
