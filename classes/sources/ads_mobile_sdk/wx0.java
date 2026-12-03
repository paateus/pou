package ads_mobile_sdk;

import defpackage.rk3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wx0 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ yx0 b;
    public final /* synthetic */ dy c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx0(yx0 yx0Var, dy dyVar, r10 r10Var) {
        super(2, r10Var);
        this.b = yx0Var;
        this.c = dyVar;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new wx0(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new wx0(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            rk3 rk3Var = this.b.H;
            dy dyVar = this.c;
            tx0 tx0Var = tx0.CLOSE_AD;
            this.a = 1;
            if (rk3Var.a(dyVar, tx0Var, null, this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }
}
