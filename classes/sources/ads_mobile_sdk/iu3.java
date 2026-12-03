package ads_mobile_sdk;

import android.widget.Toolbar;
import defpackage.rk3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class iu3 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ nu3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iu3(nu3 nu3Var, r10 r10Var) {
        super(2, r10Var);
        this.b = nu3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new iu3(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new iu3(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            nu3 nu3Var = this.b;
            Toolbar toolbar = nu3Var.t;
            if (toolbar != null) {
                rk3 rk3Var = nu3Var.H;
                tx0 tx0Var = tx0.NOT_VISIBLE;
                this.a = 1;
                if (rk3Var.a(toolbar, tx0Var, null, this) == objF) {
                    return objF;
                }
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
