package defpackage;

import ads_mobile_sdk.ec3;
import ads_mobile_sdk.fi1;
import ads_mobile_sdk.gi1;
import ads_mobile_sdk.hi1;
import ads_mobile_sdk.i01;
import ads_mobile_sdk.i2;
import ads_mobile_sdk.ii1;
import ads_mobile_sdk.kq0;
import ads_mobile_sdk.ub3;
import ads_mobile_sdk.ws3;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hu3 extends kq0 implements bx3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu3(o20 o20Var, Map map, ub3 ub3Var) {
        super(o20Var, map, ub3Var);
        o20Var.getClass();
        map.getClass();
        ub3Var.getClass();
    }

    @Override // defpackage.bx3
    public final Object a(i01 i01Var, ResponseInfo responseInfo, r10 r10Var) {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                i01 i01Var2 = i01Var;
                fi1 fi1Var = new fi1("onAdFailedToLoad", str, kz3Var, null, i01Var2, responseInfo);
                ub3Var.getClass();
                ub3Var.b.u(fi1Var);
                i01Var = i01Var2;
            }
        }
        i01 i01Var3 = i01Var;
        ResponseInfo responseInfo2 = responseInfo;
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            gi1 gi1Var = new gi1("onAdFailedToLoad", str2, kz3Var2, null, i01Var3, responseInfo2);
            i01 i01Var4 = i01Var3;
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(gi1Var, null), 2, (Object) null);
            i01Var3 = i01Var4;
            responseInfo2 = responseInfo2;
        }
        return j03.a;
    }

    @Override // defpackage.bx3
    public final Object a(ec3 ec3Var, i2 i2Var, ResponseInfo responseInfo, r10 r10Var) {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                hi1 hi1Var = new hi1("onAdLoaded", str, kz3Var, null, ec3Var, i2Var, responseInfo);
                ub3Var.getClass();
                ub3Var.b.u(hi1Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            ii1 ii1Var = new ii1("onAdLoaded", str2, kz3Var2, null, ec3Var, i2Var, responseInfo);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(ii1Var, null), 2, (Object) null);
        }
        return j03.a;
    }
}
