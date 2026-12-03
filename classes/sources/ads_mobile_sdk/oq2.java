package ads_mobile_sdk;

import defpackage.x84;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class oq2 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ rq2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oq2(rq2 rq2Var, r10 r10Var) {
        super(2, r10Var);
        this.b = rq2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new oq2(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new oq2(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            x84 x84Var = this.b.a;
            this.a = 1;
            Object objA = ((pt2) x84Var).a(s11.CUI_NAME_CENTRALIZED_MANAGER_RESUME_FOR_AD_CLOSE, (r10) this);
            if (objA != xz0.f()) {
                objA = j03.a;
            }
            if (objA == objF) {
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
