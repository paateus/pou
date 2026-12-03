package ads_mobile_sdk;

import defpackage.ng1;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class m24 extends kq0 implements defpackage.nf3 {
    public final ng1 d;
    public Boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m24(o20 o20Var, Map map, ub3 ub3Var) {
        super(o20Var, map, ub3Var);
        o20Var.getClass();
        map.getClass();
        ub3Var.getClass();
        this.d = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.nf3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ey3 ey3Var, r10 r10Var) {
        h24 h24Var;
        ng1 ng1Var;
        if (r10Var instanceof h24) {
            h24Var = (h24) r10Var;
            int i = h24Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                h24Var.f = i - Integer.MIN_VALUE;
            } else {
                h24Var = new h24(this, r10Var);
            }
        }
        Object obj = h24Var.d;
        Object objF = xz0.f();
        int i2 = h24Var.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.d;
            h24Var.a = this;
            h24Var.b = ey3Var;
            h24Var.c = ng1Var;
            h24Var.f = 1;
            if (ng1Var.c(null, h24Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = h24Var.c;
            ey3Var = h24Var.b;
            m24 m24Var = h24Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = m24Var;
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
                        i24 i24Var = new i24("onWebViewVisibilityChanged (true)", str, kz3Var, null);
                        ub3Var.getClass();
                        ub3Var.b.u(i24Var);
                    }
                }
                for (Map.Entry entry2 : map2.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    defpackage.kz3 kz3Var2 = (defpackage.kz3) entry2.getValue();
                    o20 o20Var = this.a;
                    j24 j24Var = new j24("onWebViewVisibilityChanged (true)", str2, kz3Var2, null);
                    sb0 sb0Var = sb0.a;
                    o20Var.getClass();
                    sb0Var.getClass();
                    zn.d(o20Var, sb0Var, (s20) null, new ws3(j24Var, null), 2, (Object) null);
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
                        k24 k24Var = new k24("onWebViewVisibilityChanged (false)", str3, kz3Var3, null);
                        ub3Var2.getClass();
                        ub3Var2.b.u(k24Var);
                    }
                }
                for (Map.Entry entry4 : map4.entrySet()) {
                    String str4 = (String) entry4.getKey();
                    defpackage.kz3 kz3Var4 = (defpackage.kz3) entry4.getValue();
                    o20 o20Var2 = this.a;
                    l24 l24Var = new l24("onWebViewVisibilityChanged (false)", str4, kz3Var4, null);
                    sb0 sb0Var2 = sb0.a;
                    o20Var2.getClass();
                    sb0Var2.getClass();
                    zn.d(o20Var2, sb0Var2, (s20) null, new ws3(l24Var, null), 2, (Object) null);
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
