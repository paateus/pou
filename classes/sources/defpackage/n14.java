package defpackage;

import ads_mobile_sdk.kq0;
import ads_mobile_sdk.m4;
import ads_mobile_sdk.n4;
import ads_mobile_sdk.ub3;
import ads_mobile_sdk.ws3;
import android.os.Bundle;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class n14 extends kq0 implements f44 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n14(o20 o20Var, Map map, ub3 ub3Var) {
        super(o20Var, map, ub3Var);
        o20Var.getClass();
        map.getClass();
        ub3Var.getClass();
    }

    @Override // defpackage.f44
    public final Object a(Bundle bundle, r10 r10Var) {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                Bundle bundle2 = bundle;
                m4 m4Var = new m4("onAdMetadataChanged", str, kz3Var, null, bundle2);
                ub3Var.getClass();
                ub3Var.b.u(m4Var);
                bundle = bundle2;
            }
        }
        Bundle bundle3 = bundle;
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            n4 n4Var = new n4("onAdMetadataChanged", str2, kz3Var2, null, bundle3);
            Bundle bundle4 = bundle3;
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(n4Var, null), 2, (Object) null);
            bundle3 = bundle4;
        }
        return j03.a;
    }
}
