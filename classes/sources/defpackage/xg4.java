package defpackage;

import ads_mobile_sdk.kq0;
import ads_mobile_sdk.tx1;
import ads_mobile_sdk.ub3;
import ads_mobile_sdk.ux1;
import ads_mobile_sdk.vx1;
import ads_mobile_sdk.ws3;
import ads_mobile_sdk.wx1;
import ads_mobile_sdk.xx1;
import ads_mobile_sdk.yx1;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xg4 extends kq0 implements ih3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xg4(o20 o20Var, Map map, ub3 ub3Var) {
        super(o20Var, map, ub3Var);
        o20Var.getClass();
        map.getClass();
        ub3Var.getClass();
    }

    @Override // defpackage.ih3
    public final Object d(r10 r10Var) {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                xx1 xx1Var = new xx1("onMraidUnload", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(xx1Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            yx1 yx1Var = new yx1("onMraidUnload", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(yx1Var, null), 2, (Object) null);
        }
        return j03.a;
    }

    @Override // defpackage.ih3
    public final j03 e(r10 r10Var) {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                tx1 tx1Var = new tx1("onMraidAdResized", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(tx1Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            ux1 ux1Var = new ux1("onMraidAdResized", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(ux1Var, null), 2, (Object) null);
        }
        return j03.a;
    }

    @Override // defpackage.ih3
    public final j03 i(r10 r10Var) {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                vx1 vx1Var = new vx1("onMraidResizedAdClosed", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(vx1Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            wx1 wx1Var = new wx1("onMraidResizedAdClosed", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(wx1Var, null), 2, (Object) null);
        }
        return j03.a;
    }
}
