package ads_mobile_sdk;

import defpackage.mo3;
import defpackage.ng1;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jd extends kq0 implements defpackage.uw3, mo3 {
    public final ng1 d;
    public ey3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd(o20 o20Var, Map map, ub3 ub3Var) {
        super(o20Var, map, ub3Var);
        o20Var.getClass();
        map.getClass();
        ub3Var.getClass();
        this.d = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(jd jdVar, ey3 ey3Var, r10 r10Var) {
        gd gdVar;
        ng1 ng1Var;
        if (r10Var instanceof gd) {
            gdVar = (gd) r10Var;
            int i = gdVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                gdVar.f = i - Integer.MIN_VALUE;
            } else {
                gdVar = new gd(jdVar, r10Var);
            }
        }
        Object obj = gdVar.d;
        Object objF = xz0.f();
        int i2 = gdVar.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = jdVar.d;
            gdVar.a = jdVar;
            gdVar.b = ey3Var;
            gdVar.c = ng1Var;
            gdVar.f = 1;
            if (ng1Var.c(null, gdVar) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = gdVar.c;
            ey3Var = gdVar.b;
            jd jdVar2 = gdVar.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            jdVar = jdVar2;
        }
        ey3 ey3Var2 = ey3Var;
        try {
            ey3 ey3Var3 = jdVar.e;
            if (ey3Var3 != null && vz0.a(ey3Var2, ey3Var3)) {
                j03 j03Var = j03.a;
                ng1Var.b(null);
                return j03Var;
            }
            jdVar.e = ey3Var2;
            String str = "onViewabilityEvent (" + ey3Var2.b + ")";
            defpackage.lo1 lo1Var = new defpackage.lo1(dc1.i(), jdVar.f());
            Map map = (Map) lo1Var.a();
            Map map2 = (Map) lo1Var.b();
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    jdVar.i().a(new hd(str, (String) entry.getKey(), (defpackage.kz3) entry.getValue(), null, ey3Var2));
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                xs3.a(jdVar.g(), new id(str, (String) entry2.getKey(), (defpackage.kz3) entry2.getValue(), null, ey3Var2));
            }
            j03 j03Var2 = j03.a;
            ng1Var.b(null);
            return j03Var2;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    @Override // defpackage.mo3
    public final Object c(ey3 ey3Var, r10 r10Var) {
        Object objA = a(this, ey3Var, r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.uw3
    public final Object a(ey3 ey3Var, r10 r10Var) {
        return a(this, ey3Var, r10Var);
    }
}
