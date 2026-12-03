package ads_mobile_sdk;

import defpackage.ja4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jj1 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ kj1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj1(kj1 kj1Var, r10 r10Var) {
        super(2, r10Var);
        this.b = kj1Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new jj1(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new jj1(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            bb2 bb2Var = this.b.f;
            this.a = 1;
            bb2Var.getClass();
            obj = bb2.b(bb2Var, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        ja4 ja4Var = (ja4) obj;
        if (ja4Var instanceof i01) {
            return (i01) ja4Var;
        }
        ja4Var.getClass();
        ac3 ac3Var = ((ec3) ((q01) ja4Var).b).b;
        return ac3Var.d == null ? new m01("Raw JSON for cache is missing", kk1.a) : new q01(ac3Var);
    }
}
