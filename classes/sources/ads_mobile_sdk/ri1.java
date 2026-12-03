package ads_mobile_sdk;

import defpackage.ja4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ri1 extends lt2 implements bn0 {
    public vi2 a;
    public int b;
    public final /* synthetic */ si1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri1(si1 si1Var, r10 r10Var) {
        super(2, r10Var);
        this.c = si1Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ri1(this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new ri1(this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        vi2 vi2Var;
        Object objF = xz0.f();
        int i = this.b;
        if (i == 0) {
            n32.b(obj);
            si1 si1Var = this.c;
            vi2Var = si1Var.g;
            defpackage.y04 y04Var = si1Var.f;
            this.a = vi2Var;
            this.b = 1;
            obj = y04Var.b(this);
            if (obj != objF) {
            }
        }
        if (i != 1) {
            if (i == 2) {
                n32.b(obj);
                return obj;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        vi2Var = this.a;
        n32.b(obj);
        ja4 ja4Var = (ja4) obj;
        if (ja4Var instanceof i01) {
            return (i01) ja4Var;
        }
        ja4Var.getClass();
        ec3 ec3Var = (ec3) ((q01) ja4Var).b;
        this.a = null;
        this.b = 2;
        Object objA = vi2Var.a(ec3Var, (r10) this);
        return objA == objF ? objF : objA;
    }
}
