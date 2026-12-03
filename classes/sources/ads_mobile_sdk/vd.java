package ads_mobile_sdk;

import defpackage.ng1;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vd extends kq0 implements defpackage.uw3 {
    public final ng1 d;
    public Boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd(o20 o20Var, Map map, ub3 ub3Var) {
        super(o20Var, map, ub3Var);
        o20Var.getClass();
        map.getClass();
        ub3Var.getClass();
        this.d = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.uw3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ey3 ey3Var, r10 r10Var) {
        qd qdVar;
        ng1 ng1Var;
        if (r10Var instanceof qd) {
            qdVar = (qd) r10Var;
            int i = qdVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                qdVar.f = i - Integer.MIN_VALUE;
            } else {
                qdVar = new qd(this, r10Var);
            }
        }
        Object obj = qdVar.d;
        Object objF = xz0.f();
        int i2 = qdVar.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.d;
            qdVar.a = this;
            qdVar.b = ey3Var;
            qdVar.c = ng1Var;
            qdVar.f = 1;
            if (ng1Var.c(null, qdVar) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = qdVar.c;
            ey3Var = qdVar.b;
            vd vdVar = qdVar.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = vdVar;
        }
        try {
            if (ey3Var.b && !vz0.a(this.e, fn.a(true))) {
                defpackage.lo1 lo1Var = new defpackage.lo1(dc1.i(), this.b);
                Map map = (Map) lo1Var.a();
                Map map2 = (Map) lo1Var.b();
                if (!map.isEmpty()) {
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        defpackage.kz3 kz3Var = (defpackage.kz3) entry.getValue();
                        ub3 ub3Var = this.c;
                        rd rdVar = new rd("onVisibilityChanged (true)", str, kz3Var, null);
                        ub3Var.getClass();
                        ub3Var.b.u(rdVar);
                    }
                }
                for (Map.Entry entry2 : map2.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    defpackage.kz3 kz3Var2 = (defpackage.kz3) entry2.getValue();
                    o20 o20Var = this.a;
                    sd sdVar = new sd("onVisibilityChanged (true)", str2, kz3Var2, null);
                    sb0 sb0Var = sb0.a;
                    o20Var.getClass();
                    sb0Var.getClass();
                    zn.d(o20Var, sb0Var, (s20) null, new ws3(sdVar, null), 2, (Object) null);
                }
            } else if (!ey3Var.b && !vz0.a(this.e, fn.a(false))) {
                defpackage.lo1 lo1Var2 = new defpackage.lo1(dc1.i(), this.b);
                Map map3 = (Map) lo1Var2.a();
                Map map4 = (Map) lo1Var2.b();
                if (!map3.isEmpty()) {
                    for (Map.Entry entry3 : map3.entrySet()) {
                        String str3 = (String) entry3.getKey();
                        defpackage.kz3 kz3Var3 = (defpackage.kz3) entry3.getValue();
                        ub3 ub3Var2 = this.c;
                        td tdVar = new td("onVisibilityChanged (false)", str3, kz3Var3, null);
                        ub3Var2.getClass();
                        ub3Var2.b.u(tdVar);
                    }
                }
                for (Map.Entry entry4 : map4.entrySet()) {
                    String str4 = (String) entry4.getKey();
                    defpackage.kz3 kz3Var4 = (defpackage.kz3) entry4.getValue();
                    o20 o20Var2 = this.a;
                    ud udVar = new ud("onVisibilityChanged (false)", str4, kz3Var4, null);
                    sb0 sb0Var2 = sb0.a;
                    o20Var2.getClass();
                    sb0Var2.getClass();
                    zn.d(o20Var2, sb0Var2, (s20) null, new ws3(udVar, null), 2, (Object) null);
                }
            }
            this.e = fn.a(ey3Var.b);
            j03 j03Var = j03.a;
            ng1Var.b(null);
            return j03Var;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }
}
