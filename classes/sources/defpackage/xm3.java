package defpackage;

import ads_mobile_sdk.aj1;
import ads_mobile_sdk.bj1;
import ads_mobile_sdk.cj1;
import ads_mobile_sdk.dj1;
import ads_mobile_sdk.ec3;
import ads_mobile_sdk.kq0;
import ads_mobile_sdk.ub3;
import ads_mobile_sdk.ui1;
import ads_mobile_sdk.vi1;
import ads_mobile_sdk.wi1;
import ads_mobile_sdk.ws3;
import ads_mobile_sdk.xi1;
import ads_mobile_sdk.yi1;
import ads_mobile_sdk.zi1;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xm3 extends kq0 implements hp3, ep3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm3(o20 o20Var, Map map, ub3 ub3Var) {
        super(o20Var, map, ub3Var);
        o20Var.getClass();
        map.getClass();
        ub3Var.getClass();
    }

    @Override // defpackage.hp3
    public final Object a(Map map, r10 r10Var) {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map2 = (Map) lo1Var.a();
        Map map3 = (Map) lo1Var.b();
        if (!map2.isEmpty()) {
            for (Map.Entry entry : map2.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                Map map4 = map;
                wi1 wi1Var = new wi1("onAdResponseHeaders", str, kz3Var, null, map4);
                ub3Var.getClass();
                ub3Var.b.u(wi1Var);
                map = map4;
            }
        }
        Map map5 = map;
        for (Map.Entry entry2 : map3.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            xi1 xi1Var = new xi1("onAdResponseHeaders", str2, kz3Var2, null, map5);
            Map map6 = map5;
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(xi1Var, null), 2, (Object) null);
            map5 = map6;
        }
        return j03.a;
    }

    @Override // defpackage.hp3
    public final Object c(r10 r10Var) {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                yi1 yi1Var = new yi1("onRequestStarted", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(yi1Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            zi1 zi1Var = new zi1("onRequestStarted", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(zi1Var, null), 2, (Object) null);
        }
        return j03.a;
    }

    @Override // defpackage.hp3
    public final j03 j() {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                cj1 cj1Var = new cj1("onSignalCollectionSucceeded", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(cj1Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            dj1 dj1Var = new dj1("onSignalCollectionSucceeded", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(dj1Var, null), 2, (Object) null);
        }
        return j03.a;
    }

    @Override // defpackage.hp3
    public final Object a(ec3 ec3Var, r10 r10Var) {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                ec3 ec3Var2 = ec3Var;
                ui1 ui1Var = new ui1("onAdResponse", str, kz3Var, null, ec3Var2);
                ub3Var.getClass();
                ub3Var.b.u(ui1Var);
                ec3Var = ec3Var2;
            }
        }
        ec3 ec3Var3 = ec3Var;
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            vi1 vi1Var = new vi1("onAdResponse", str2, kz3Var2, null, ec3Var3);
            ec3 ec3Var4 = ec3Var3;
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(vi1Var, null), 2, (Object) null);
            ec3Var3 = ec3Var4;
        }
        return j03.a;
    }

    @Override // defpackage.hp3
    public final Object a(BaseRequest baseRequest, r10 r10Var) {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                BaseRequest baseRequest2 = baseRequest;
                aj1 aj1Var = new aj1("onSignalCollectionStarted", str, kz3Var, null, baseRequest2);
                ub3Var.getClass();
                ub3Var.b.u(aj1Var);
                baseRequest = baseRequest2;
            }
        }
        BaseRequest baseRequest3 = baseRequest;
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            bj1 bj1Var = new bj1("onSignalCollectionStarted", str2, kz3Var2, null, baseRequest3);
            BaseRequest baseRequest4 = baseRequest3;
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(bj1Var, null), 2, (Object) null);
            baseRequest3 = baseRequest4;
        }
        return j03.a;
    }
}
