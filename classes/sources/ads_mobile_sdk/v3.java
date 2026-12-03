package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdValue;
import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;
import defpackage.ih3;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v3 extends kq0 implements defpackage.wd3, ih3 {
    public final i2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;
    public final AtomicBoolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(o20 o20Var, Map map, i2 i2Var, ub3 ub3Var) {
        super(o20Var, map, ub3Var);
        o20Var.getClass();
        map.getClass();
        i2Var.getClass();
        ub3Var.getClass();
        this.d = i2Var;
        this.e = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
    }

    @Override // defpackage.wd3
    public final j03 a(String str, String str2, r10 r10Var) {
        defpackage.lo1 lo1Var = new defpackage.lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                defpackage.kz3 kz3Var = (defpackage.kz3) entry.getValue();
                ub3 ub3Var = this.c;
                String str4 = str;
                p3 p3Var = new p3("onAppEvent", str3, kz3Var, null, str4, str2);
                ub3Var.getClass();
                ub3Var.b.u(p3Var);
                str = str4;
            }
        }
        String str5 = str;
        String str6 = str2;
        for (Map.Entry entry2 : map2.entrySet()) {
            String str7 = (String) entry2.getKey();
            defpackage.kz3 kz3Var2 = (defpackage.kz3) entry2.getValue();
            o20 o20Var = this.a;
            q3 q3Var = new q3("onAppEvent", str7, kz3Var2, null, str5, str6);
            String str8 = str5;
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(q3Var, null), 2, (Object) null);
            str5 = str8;
            str6 = str6;
        }
        return j03.a;
    }

    @Override // defpackage.wd3
    public final j03 e() {
        defpackage.lo1 lo1Var = new defpackage.lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                defpackage.kz3 kz3Var = (defpackage.kz3) entry.getValue();
                ub3 ub3Var = this.c;
                f3 f3Var = new f3("onAdPolled", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(f3Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            defpackage.kz3 kz3Var2 = (defpackage.kz3) entry2.getValue();
            o20 o20Var = this.a;
            g3 g3Var = new g3("onAdPolled", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(g3Var, null), 2, (Object) null);
        }
        return j03.a;
    }

    @Override // defpackage.wd3
    public final j03 f(r10 r10Var) {
        defpackage.lo1 lo1Var = new defpackage.lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                defpackage.kz3 kz3Var = (defpackage.kz3) entry.getValue();
                ub3 ub3Var = this.c;
                l3 l3Var = new l3("onAdSwipeGestureClicked", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(l3Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            defpackage.kz3 kz3Var2 = (defpackage.kz3) entry2.getValue();
            o20 o20Var = this.a;
            m3 m3Var = new m3("onAdSwipeGestureClicked", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(m3Var, null), 2, (Object) null);
        }
        return j03.a;
    }

    @Override // defpackage.wd3
    public final Object h(r10 r10Var) {
        defpackage.lo1 lo1VarA = kq0.a(this.b, jq0.a);
        Map map = (Map) lo1VarA.a();
        Map map2 = (Map) lo1VarA.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                defpackage.kz3 kz3Var = (defpackage.kz3) entry.getValue();
                ub3 ub3Var = this.c;
                x2 x2Var = new x2("onAdDismissedFullscreenContent", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(x2Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            defpackage.kz3 kz3Var2 = (defpackage.kz3) entry2.getValue();
            o20 o20Var = this.a;
            y2 y2Var = new y2("onAdDismissedFullscreenContent", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(y2Var, null), 2, (Object) null);
        }
        return j03.a;
    }

    @Override // defpackage.ih3
    public final j03 i(r10 r10Var) {
        Object objH = h(r10Var);
        if (objH != xz0.f()) {
            objH = j03.a;
        }
        return (j03) objH;
    }

    @Override // defpackage.wd3
    public final Object j(r10 r10Var) {
        Object objE = p20.e(new o3(this, "onAdWillBeReturned", null), r10Var);
        return objE == xz0.f() ? objE : j03.a;
    }

    @Override // defpackage.wd3
    public final Object k(r10 r10Var) {
        defpackage.lo1 lo1Var = new defpackage.lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                defpackage.kz3 kz3Var = (defpackage.kz3) entry.getValue();
                ub3 ub3Var = this.c;
                h3 h3Var = new h3("onAdPresentation", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(h3Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            defpackage.kz3 kz3Var2 = (defpackage.kz3) entry2.getValue();
            o20 o20Var = this.a;
            i3 i3Var = new i3("onAdPresentation", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(i3Var, null), 2, (Object) null);
        }
        return j03.a;
    }

    @Override // defpackage.wd3
    public final Object o(r10 r10Var) {
        defpackage.lo1 lo1Var = new defpackage.lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                defpackage.kz3 kz3Var = (defpackage.kz3) entry.getValue();
                ub3 ub3Var = this.c;
                r2 r2Var = new r2("onAdClicked", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(r2Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            defpackage.kz3 kz3Var2 = (defpackage.kz3) entry2.getValue();
            o20 o20Var = this.a;
            s2 s2Var = new s2("onAdClicked", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(s2Var, null), 2, (Object) null);
        }
        return j03.a;
    }

    @Override // defpackage.wd3
    public final Object p(r10 r10Var) {
        defpackage.lo1 lo1VarA = kq0.a(this.b, jq0.a);
        Map map = (Map) lo1VarA.a();
        Map map2 = (Map) lo1VarA.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                defpackage.kz3 kz3Var = (defpackage.kz3) entry.getValue();
                ub3 ub3Var = this.c;
                j3 j3Var = new j3("onAdShowedFullscreenContent", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(j3Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            defpackage.kz3 kz3Var2 = (defpackage.kz3) entry2.getValue();
            o20 o20Var = this.a;
            k3 k3Var = new k3("onAdShowedFullscreenContent", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(k3Var, null), 2, (Object) null);
        }
        return j03.a;
    }

    @Override // defpackage.wd3
    public final Object r(r10 r10Var) {
        j03 j03VarA;
        if (this.d.H0) {
            return j03.a;
        }
        if (this.e.getAndSet(true)) {
            return j03.a;
        }
        defpackage.lo1 lo1Var = new defpackage.lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                defpackage.kz3 kz3Var = (defpackage.kz3) entry.getValue();
                ub3 ub3Var = this.c;
                b3 b3Var = new b3("onAdImpression", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(b3Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            defpackage.kz3 kz3Var2 = (defpackage.kz3) entry2.getValue();
            o20 o20Var = this.a;
            c3 c3Var = new c3("onAdImpression", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(c3Var, null), 2, (Object) null);
        }
        xc xcVar = this.d.m;
        return xcVar == null ? j03.a : (xcVar.a == zc.g && !this.f.getAndSet(true) && (j03VarA = a(new AdValue(xcVar.c, xcVar.b, xcVar.d), r10Var)) == xz0.f()) ? j03VarA : j03.a;
    }

    @Override // defpackage.ih3
    public final j03 e(r10 r10Var) {
        Object objP = p(r10Var);
        if (objP != xz0.f()) {
            objP = j03.a;
        }
        return (j03) objP;
    }

    public final j03 a(AdValue adValue, w53 w53Var) {
        if (this.f.getAndSet(true)) {
            return j03.a;
        }
        j03 j03VarA = a(adValue, (r10) w53Var);
        return j03VarA == xz0.f() ? j03VarA : j03.a;
    }

    @Override // defpackage.wd3
    public final j03 a(String str, r10 r10Var) {
        defpackage.lo1 lo1Var = new defpackage.lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                defpackage.kz3 kz3Var = (defpackage.kz3) entry.getValue();
                ub3 ub3Var = this.c;
                String str3 = str;
                r3 r3Var = new r3("onCustomClick", str2, kz3Var, null, str3);
                ub3Var.getClass();
                ub3Var.b.u(r3Var);
                str = str3;
            }
        }
        String str4 = str;
        for (Map.Entry entry2 : map2.entrySet()) {
            String str5 = (String) entry2.getKey();
            defpackage.kz3 kz3Var2 = (defpackage.kz3) entry2.getValue();
            o20 o20Var = this.a;
            s3 s3Var = new s3("onCustomClick", str5, kz3Var2, null, str4);
            String str6 = str4;
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(s3Var, null), 2, (Object) null);
            str4 = str6;
        }
        return j03.a;
    }

    @Override // defpackage.wd3
    public final Object a(FullScreenContentError fullScreenContentError, r10 r10Var) {
        defpackage.lo1 lo1Var = new defpackage.lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                defpackage.kz3 kz3Var = (defpackage.kz3) entry.getValue();
                ub3 ub3Var = this.c;
                FullScreenContentError fullScreenContentError2 = fullScreenContentError;
                z2 z2Var = new z2("onAdFailedToShowFullScreenContent", str, kz3Var, null, fullScreenContentError2);
                ub3Var.getClass();
                ub3Var.b.u(z2Var);
                fullScreenContentError = fullScreenContentError2;
            }
        }
        FullScreenContentError fullScreenContentError3 = fullScreenContentError;
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            defpackage.kz3 kz3Var2 = (defpackage.kz3) entry2.getValue();
            o20 o20Var = this.a;
            a3 a3Var = new a3("onAdFailedToShowFullScreenContent", str2, kz3Var2, null, fullScreenContentError3);
            FullScreenContentError fullScreenContentError4 = fullScreenContentError3;
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(a3Var, null), 2, (Object) null);
            fullScreenContentError3 = fullScreenContentError4;
        }
        return j03.a;
    }

    @Override // defpackage.wd3
    public final j03 a(AdValue adValue, r10 r10Var) {
        defpackage.lo1 lo1Var = new defpackage.lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                defpackage.kz3 kz3Var = (defpackage.kz3) entry.getValue();
                ub3 ub3Var = this.c;
                AdValue adValue2 = adValue;
                d3 d3Var = new d3("onAdPaid", str, kz3Var, null, adValue2);
                ub3Var.getClass();
                ub3Var.b.u(d3Var);
                adValue = adValue2;
            }
        }
        AdValue adValue3 = adValue;
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            defpackage.kz3 kz3Var2 = (defpackage.kz3) entry2.getValue();
            o20 o20Var = this.a;
            e3 e3Var = new e3("onAdPaid", str2, kz3Var2, null, adValue3);
            AdValue adValue4 = adValue3;
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(e3Var, null), 2, (Object) null);
            adValue3 = adValue4;
        }
        return j03.a;
    }

    @Override // defpackage.wd3
    public final Object a(r10 r10Var) {
        if (!this.g.getAndSet(true)) {
            defpackage.lo1 lo1Var = new defpackage.lo1(dc1.i(), this.b);
            Map map = (Map) lo1Var.a();
            Map map2 = (Map) lo1Var.b();
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    defpackage.kz3 kz3Var = (defpackage.kz3) entry.getValue();
                    ub3 ub3Var = this.c;
                    t2 t2Var = new t2("onAdDestroyed", str, kz3Var, null);
                    ub3Var.getClass();
                    ub3Var.b.u(t2Var);
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                String str2 = (String) entry2.getKey();
                defpackage.kz3 kz3Var2 = (defpackage.kz3) entry2.getValue();
                o20 o20Var = this.a;
                u2 u2Var = new u2("onAdDestroyed", str2, kz3Var2, null);
                sb0 sb0Var = sb0.a;
                o20Var.getClass();
                sb0Var.getClass();
                zn.d(o20Var, sb0Var, (s20) null, new ws3(u2Var, null), 2, (Object) null);
            }
        }
        return j03.a;
    }
}
