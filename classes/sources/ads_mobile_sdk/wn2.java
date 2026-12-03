package ads_mobile_sdk;

import android.view.View;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wn2 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ ao2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wn2(ao2 ao2Var, r10 r10Var) {
        super(2, r10Var);
        this.b = ao2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new wn2(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new wn2(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            do2 do2Var = this.b.i;
            if (do2Var != null) {
                sn2 sn2Var = do2Var.i;
                if (sn2Var != null) {
                    do2Var.removeView(sn2Var);
                    do2Var.i = null;
                }
                ao2 ao2Var = this.b;
                do2 do2Var2 = ao2Var.i;
                if (do2Var2 != null && ao2Var.b.a((View) do2Var2, false)) {
                    this.b.a(do2Var);
                }
                do2Var.setVisibility(8);
            }
            fm0 fm0Var = (fm0) this.b.j.get();
            if (fm0Var != null) {
                this.a = 1;
                defpackage.wx3 wx3Var = o21.f;
                zn.d(p20.a(rk1.b.plus(getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new tl0(fm0Var, null), 3, (Object) null);
                if (j03.a == objF) {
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
