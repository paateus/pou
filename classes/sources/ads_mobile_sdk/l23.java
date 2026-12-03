package ads_mobile_sdk;

import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l23 extends lt2 implements nm0 {
    public ng1 a;
    public e33 b;
    public int c;
    public final /* synthetic */ e33 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l23(e33 e33Var, r10 r10Var) {
        super(1, r10Var);
        this.d = e33Var;
    }

    public final r10 create(r10 r10Var) {
        return new l23(this.d, r10Var);
    }

    public final Object invoke(Object obj) {
        return new l23(this.d, (r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        e33 e33Var;
        ng1 ng1Var;
        Object objF = xz0.f();
        int i = this.c;
        if (i == 0) {
            n32.b(obj);
            e33 e33Var2 = this.d;
            ng1 ng1Var2 = e33Var2.e;
            this.a = ng1Var2;
            this.b = e33Var2;
            this.c = 1;
            if (ng1Var2.c(null, this) == objF) {
                return objF;
            }
            e33Var = e33Var2;
            ng1Var = ng1Var2;
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e33Var = this.b;
            ng1Var = this.a;
            n32.b(obj);
        }
        try {
            return s80.k(e33Var.m);
        } finally {
            ng1Var.b(null);
        }
    }
}
