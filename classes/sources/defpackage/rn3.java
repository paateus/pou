package defpackage;

import ads_mobile_sdk.a73;
import ads_mobile_sdk.b73;
import ads_mobile_sdk.c73;
import ads_mobile_sdk.d73;
import ads_mobile_sdk.e73;
import ads_mobile_sdk.jq0;
import ads_mobile_sdk.kq0;
import ads_mobile_sdk.ub3;
import ads_mobile_sdk.ws3;
import ads_mobile_sdk.z63;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rn3 extends kq0 implements bq3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rn3(o20 o20Var, Map map, ub3 ub3Var) {
        super(o20Var, map, ub3Var);
        o20Var.getClass();
        map.getClass();
        ub3Var.getClass();
    }

    @Override // defpackage.bq3
    public final Object a(RewardItem rewardItem, r10 r10Var) {
        lo1 lo1VarA = kq0.a(this.b, jq0.a);
        Map map = (Map) lo1VarA.a();
        Map map2 = (Map) lo1VarA.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                RewardItem rewardItem2 = rewardItem;
                z63 z63Var = new z63("onRewardGranted", str, kz3Var, null, rewardItem2);
                ub3Var.getClass();
                ub3Var.b.u(z63Var);
                rewardItem = rewardItem2;
            }
        }
        RewardItem rewardItem3 = rewardItem;
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            a73 a73Var = new a73("onRewardGranted", str2, kz3Var2, null, rewardItem3);
            RewardItem rewardItem4 = rewardItem3;
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(a73Var, null), 2, (Object) null);
            rewardItem3 = rewardItem4;
        }
        return j03.a;
    }

    @Override // defpackage.bq3
    public final Object g(r10 r10Var) {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                b73 b73Var = new b73("onRewardedVideoComplete", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(b73Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            c73 c73Var = new c73("onRewardedVideoComplete", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(c73Var, null), 2, (Object) null);
        }
        return j03.a;
    }

    @Override // defpackage.bq3
    public final Object l(r10 r10Var) {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                d73 d73Var = new d73("onRewardedVideoStart", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(d73Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            e73 e73Var = new e73("onRewardedVideoStart", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(e73Var, null), 2, (Object) null);
        }
        return j03.a;
    }
}
