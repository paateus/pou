package ads_mobile_sdk;

import defpackage.i64;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dp3 extends lt2 implements bn0 {
    public final /* synthetic */ gp3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp3(gp3 gp3Var, r10 r10Var) {
        super(2, r10Var);
        this.a = gp3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new dp3(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new dp3(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        i64 i64Var = this.a.e;
        i64Var.getClass();
        defpackage.lo1 lo1Var = new defpackage.lo1(dc1.i(), i64Var.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                defpackage.kz3 kz3Var = (defpackage.kz3) entry.getValue();
                ub3 ub3Var = i64Var.c;
                nq3 nq3Var = new nq3("onVideoPause", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(nq3Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            defpackage.kz3 kz3Var2 = (defpackage.kz3) entry2.getValue();
            o20 o20Var = i64Var.a;
            oq3 oq3Var = new oq3("onVideoPause", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(oq3Var, null), 2, (Object) null);
        }
        return j03.a;
    }
}
