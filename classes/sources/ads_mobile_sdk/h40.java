package ads_mobile_sdk;

import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h40 extends lt2 implements bn0 {
    public bn0 a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ f40 d;
    public final /* synthetic */ bn0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h40(f40 f40Var, bn0 bn0Var, r10 r10Var) {
        super(2, r10Var);
        this.d = f40Var;
        this.e = bn0Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        h40 h40Var = new h40(this.d, this.e, r10Var);
        h40Var.c = obj;
        return h40Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        ng1 ng1Var;
        bn0 bn0Var;
        Throwable th;
        ng1 ng1Var2;
        Object objF = xz0.f();
        int i = this.b;
        try {
            if (i == 0) {
                n32.b(obj);
                p20.f((o20) this.c);
                ng1Var = this.d.a;
                bn0Var = this.e;
                this.c = ng1Var;
                this.a = bn0Var;
                this.b = 1;
                if (wz0.d(g40.a, ng1Var, this) != xz0.f()) {
                    r10 r10VarC = wz0.c(this);
                    a aVar = l32.b;
                    r10VarC.resumeWith(l32.b(j03.a));
                }
                Object objF2 = xz0.f();
                if (objF2 == xz0.f()) {
                    t40.c(this);
                }
                if (objF2 != xz0.f()) {
                    objF2 = j03.a;
                }
                if (objF2 != objF) {
                }
                return objF;
            }
            if (i != 1) {
                if (i != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) this.c;
                try {
                    n32.b(obj);
                    ng1.a.c(ng1Var2, null, 1, null);
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    ng1.a.c(ng1Var2, null, 1, null);
                    throw th;
                }
            }
            bn0Var = this.a;
            ng1 ng1Var3 = (ng1) this.c;
            n32.b(obj);
            ng1Var = ng1Var3;
            this.c = ng1Var;
            this.a = null;
            this.b = 2;
            Object objE = p20.e(bn0Var, this);
            if (objE != objF) {
                ng1 ng1Var4 = ng1Var;
                obj = objE;
                ng1Var2 = ng1Var4;
                ng1.a.c(ng1Var2, null, 1, null);
                return obj;
            }
            return objF;
        } catch (Throwable th3) {
            ng1 ng1Var5 = ng1Var;
            th = th3;
            ng1Var2 = ng1Var5;
            ng1.a.c(ng1Var2, null, 1, null);
            throw th;
        }
    }
}
