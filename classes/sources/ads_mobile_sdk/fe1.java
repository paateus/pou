package ads_mobile_sdk;

import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fe1 extends lt2 implements bn0 {
    public ng1 a;
    public if1 b;
    public int c;
    public final /* synthetic */ if1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe1(if1 if1Var, r10 r10Var) {
        super(2, r10Var);
        this.d = if1Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new fe1(this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new fe1(this.d, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        if1 if1Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        Object objF = xz0.f();
        int i = this.c;
        try {
            if (i == 0) {
                n32.b(obj);
                if1Var = this.d;
                ng1 ng1Var3 = if1Var.x;
                this.a = ng1Var3;
                this.b = if1Var;
                this.c = 1;
                if (ng1Var3.c(null, this) != objF) {
                    ng1Var = ng1Var3;
                }
                return objF;
            }
            if (i != 1) {
                if (i != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = this.a;
                try {
                    n32.b(obj);
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th) {
                    th = th;
                    ng1Var = ng1Var2;
                    ng1Var.b(null);
                    throw th;
                }
            }
            if1Var = this.b;
            ng1 ng1Var4 = this.a;
            n32.b(obj);
            ng1Var = ng1Var4;
            Long lD = fn.d(Long.MAX_VALUE);
            this.a = ng1Var;
            this.b = null;
            this.c = 2;
            if (if1.a(if1Var, null, null, null, "{}", lD, null, null, null, null, this, 487) != objF) {
                ng1Var2 = ng1Var;
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                return j03Var2;
            }
            return objF;
        } catch (Throwable th2) {
            th = th2;
            ng1Var.b(null);
            throw th;
        }
    }
}
