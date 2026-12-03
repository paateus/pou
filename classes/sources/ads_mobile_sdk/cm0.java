package ads_mobile_sdk;

import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class cm0 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ fm0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm0(fm0 fm0Var, r10 r10Var) {
        super(2, r10Var);
        this.b = fm0Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new cm0(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new cm0(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        List<defpackage.lo1> listV0;
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            fm0 fm0Var = this.b;
            this.a = 1;
            synchronized (fm0Var) {
                listV0 = bw.v0(fm0Var.r);
                fm0Var.r.clear();
                fm0Var.s.set(false);
                j03 j03Var = j03.a;
            }
            for (defpackage.lo1 lo1Var : listV0) {
                String str = (String) lo1Var.a();
                String str2 = (String) lo1Var.b();
                defpackage.wx3 wx3Var = o21.f;
                zn.d(p20.a(rk1.b.plus(getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new pl0(null, fm0Var, str, str2), 3, (Object) null);
            }
            if (j03.a == objF) {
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
