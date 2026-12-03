package ads_mobile_sdk;

import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p14 extends lt2 implements bn0 {
    public ng1 a;
    public r14 b;
    public String c;
    public int d;
    public final /* synthetic */ r14 e;
    public final /* synthetic */ String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p14(r14 r14Var, String str, r10 r10Var) {
        super(2, r10Var);
        this.e = r14Var;
        this.f = str;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new p14(this.e, this.f, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new p14(this.e, this.f, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        ng1 ng1Var;
        String str;
        r14 r14Var;
        Throwable th;
        ng1 ng1Var2;
        Object objF = xz0.f();
        int i = this.d;
        try {
            if (i == 0) {
                n32.b(obj);
                r14 r14Var2 = this.e;
                ng1Var = r14Var2.n;
                str = this.f;
                this.a = ng1Var;
                this.b = r14Var2;
                this.c = str;
                this.d = 1;
                if (ng1Var.c(null, this) != objF) {
                    r14Var = r14Var2;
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
                } catch (Throwable th2) {
                    th = th2;
                    ng1Var = ng1Var2;
                    ng1Var.b(null);
                    throw th;
                }
            }
            String str2 = this.c;
            r14Var = this.b;
            ng1 ng1Var3 = this.a;
            n32.b(obj);
            str = str2;
            ng1Var = ng1Var3;
            a20 a20Var = r14Var.d;
            o14 o14Var = new o14(r14Var, str, null);
            this.a = ng1Var;
            this.b = null;
            this.c = null;
            this.d = 2;
            if (zn.g(a20Var, o14Var, this) != objF) {
                ng1Var2 = ng1Var;
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                return j03Var2;
            }
            return objF;
        } catch (Throwable th3) {
            th = th3;
            ng1Var.b(null);
            throw th;
        }
    }
}
