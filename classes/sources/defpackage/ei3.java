package defpackage;

import ads_mobile_sdk.a1;
import ads_mobile_sdk.b1;
import ads_mobile_sdk.kq0;
import ads_mobile_sdk.m0;
import ads_mobile_sdk.n0;
import ads_mobile_sdk.o0;
import ads_mobile_sdk.p0;
import ads_mobile_sdk.q0;
import ads_mobile_sdk.r0;
import ads_mobile_sdk.s0;
import ads_mobile_sdk.t0;
import ads_mobile_sdk.u0;
import ads_mobile_sdk.ub3;
import ads_mobile_sdk.v0;
import ads_mobile_sdk.w0;
import ads_mobile_sdk.ws3;
import ads_mobile_sdk.x0;
import ads_mobile_sdk.y0;
import ads_mobile_sdk.z0;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ei3 extends kq0 implements em3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei3(o20 o20Var, Map map, ub3 ub3Var) {
        super(o20Var, map, ub3Var);
        o20Var.getClass();
        map.getClass();
        ub3Var.getClass();
    }

    @Override // defpackage.em3
    public final void a() {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                w0 w0Var = new w0("onStart", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(w0Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            x0 x0Var = new x0("onStart", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(x0Var, null), 2, (Object) null);
        }
    }

    @Override // defpackage.em3
    public final void b() {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                a1 a1Var = new a1("onUserLeaveHint", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(a1Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            b1 b1Var = new b1("onUserLeaveHint", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(b1Var, null), 2, (Object) null);
        }
    }

    @Override // defpackage.em3
    public final void c() {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                s0 s0Var = new s0("onRestart", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(s0Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            t0 t0Var = new t0("onRestart", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(t0Var, null), 2, (Object) null);
        }
    }

    @Override // defpackage.em3
    public final void d() {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                m0 m0Var = new m0("onCreate", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(m0Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            n0 n0Var = new n0("onCreate", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(n0Var, null), 2, (Object) null);
        }
    }

    @Override // defpackage.em3
    public final void onDestroy() {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                o0 o0Var = new o0("onDestroy", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(o0Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            p0 p0Var = new p0("onDestroy", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(p0Var, null), 2, (Object) null);
        }
    }

    @Override // defpackage.em3
    public final void onPause() {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                q0 q0Var = new q0("onPause", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(q0Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            r0 r0Var = new r0("onPause", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(r0Var, null), 2, (Object) null);
        }
    }

    @Override // defpackage.em3
    public final void onResume() {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                u0 u0Var = new u0("onResume", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(u0Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            v0 v0Var = new v0("onResume", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(v0Var, null), 2, (Object) null);
        }
    }

    @Override // defpackage.em3
    public final void onStop() {
        lo1 lo1Var = new lo1(dc1.i(), this.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                kz3 kz3Var = (kz3) entry.getValue();
                ub3 ub3Var = this.c;
                y0 y0Var = new y0("onStop", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(y0Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            kz3 kz3Var2 = (kz3) entry2.getValue();
            o20 o20Var = this.a;
            z0 z0Var = new z0("onStop", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(z0Var, null), 2, (Object) null);
        }
    }
}
