package defpackage;

import ads_mobile_sdk.kq0;
import ads_mobile_sdk.lq3;
import ads_mobile_sdk.mq3;
import ads_mobile_sdk.ub3;
import ads_mobile_sdk.ws3;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class i64 extends kq0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i64(o20 o20Var, Map map, ub3 ub3Var) {
        super(o20Var, map, ub3Var);
        o20Var.getClass();
        map.getClass();
        ub3Var.getClass();
    }

    public final void onVideoMute(boolean z) {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                boolean z2 = z;
                lq3 lq3Var = new lq3("onVideoMute", str, kz3Var, null, z2);
                ub3Var.getClass();
                ub3Var.b.u(lq3Var);
                z = z2;
            }
        }
        boolean z3 = z;
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            mq3 mq3Var = new mq3("onVideoMute", str2, kz3Var2, null, z3);
            boolean z4 = z3;
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(mq3Var, null), 2, (Object) null);
            z3 = z4;
        }
    }
}
