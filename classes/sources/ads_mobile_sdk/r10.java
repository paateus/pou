package ads_mobile_sdk;

import defpackage.ja4;
import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r10 extends lt2 implements nm0 {
    public ja4 a;
    public ng1 b;
    public g30 c;
    public int d;
    public final /* synthetic */ g30 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r10(g30 g30Var, r10 r10Var) {
        super(1, r10Var);
        this.e = g30Var;
    }

    public final r10 create(r10 r10Var) {
        return new r10(this.e, r10Var);
    }

    public final Object invoke(Object obj) {
        return new r10(this.e, (r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        ja4 ja4Var;
        g30 g30Var;
        ng1 ng1Var;
        Object objF = xz0.f();
        int i = this.d;
        if (i == 0) {
            n32.b(obj);
            bm bmVar = this.e.k;
            this.d = 1;
            bmVar.getClass();
            obj = bm.a(bmVar, this);
            if (obj != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g30Var = this.c;
            ng1Var = this.b;
            ja4Var = this.a;
            n32.b(obj);
            try {
                g30Var.K = (fu) ((q01) ja4Var).b;
                j03 j03Var = j03.a;
                return ja4Var;
            } finally {
                ng1Var.b(null);
            }
        }
        n32.b(obj);
        ja4 ja4Var2 = (ja4) obj;
        if (!(ja4Var2 instanceof q01)) {
            return ja4Var2;
        }
        g30 g30Var2 = this.e;
        ng1 ng1Var2 = g30Var2.J;
        this.a = ja4Var2;
        this.b = ng1Var2;
        this.c = g30Var2;
        this.d = 2;
        if (ng1Var2.c(null, this) != objF) {
            ja4Var = ja4Var2;
            g30Var = g30Var2;
            ng1Var = ng1Var2;
            g30Var.K = (fu) ((q01) ja4Var).b;
            j03 j03Var2 = j03.a;
            return ja4Var;
        }
        return objF;
    }
}
