package ads_mobile_sdk;

import defpackage.mo3;
import defpackage.ng1;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class z14 extends kq0 implements defpackage.nf3, mo3 {
    public final ng1 d;
    public ey3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z14(o20 o20Var, Map map, ub3 ub3Var) {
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
    public static /* synthetic */ Object a(z14 z14Var, ey3 ey3Var, r10 r10Var) {
        w14 w14Var;
        ng1 ng1Var;
        if (r10Var instanceof w14) {
            w14Var = (w14) r10Var;
            int i = w14Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                w14Var.f = i - Integer.MIN_VALUE;
            } else {
                w14Var = new w14(z14Var, r10Var);
            }
        }
        Object obj = w14Var.d;
        Object objF = xz0.f();
        int i2 = w14Var.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = z14Var.d;
            w14Var.a = z14Var;
            w14Var.b = ey3Var;
            w14Var.c = ng1Var;
            w14Var.f = 1;
            if (ng1Var.c(null, w14Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = w14Var.c;
            ey3Var = w14Var.b;
            z14 z14Var2 = w14Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            z14Var = z14Var2;
        }
        ey3 ey3Var2 = ey3Var;
        try {
            ey3 ey3Var3 = z14Var.e;
            if (ey3Var3 != null && vz0.a(ey3Var2, ey3Var3)) {
                j03 j03Var = j03.a;
                ng1Var.b(null);
                return j03Var;
            }
            z14Var.e = ey3Var2;
            String str = "onWebViewViewabilityEvent (" + ey3Var2.b + ")";
            defpackage.lo1 lo1Var = new defpackage.lo1(dc1.i(), z14Var.f());
            Map map = (Map) lo1Var.a();
            Map map2 = (Map) lo1Var.b();
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    z14Var.i().a(new x14(str, (String) entry.getKey(), (defpackage.kz3) entry.getValue(), null, ey3Var2));
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                xs3.a(z14Var.g(), new y14(str, (String) entry2.getKey(), (defpackage.kz3) entry2.getValue(), null, ey3Var2));
            }
            j03 j03Var2 = j03.a;
            ng1Var.b(null);
            return j03Var2;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    @Override // defpackage.nf3
    public final Object b(ey3 ey3Var, r10 r10Var) {
        return a(this, ey3Var, r10Var);
    }

    @Override // defpackage.mo3
    public final Object c(ey3 ey3Var, r10 r10Var) {
        Object objA = a(this, ey3Var, r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }
}
