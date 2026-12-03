package ads_mobile_sdk;

import defpackage.b34;
import defpackage.ja4;
import defpackage.vg4;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yz3 extends nc1 {
    public final defpackage.zl3 c;
    public final sz d;
    public final ex0 e;
    public final o20 f;
    public final o20 g;
    public final g83 h;
    public final defpackage.kj3 i;
    public final vg4 j;
    public final defpackage.dx k;
    public final defpackage.g81 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz3(defpackage.zl3 zl3Var, sz szVar, ex0 ex0Var, o20 o20Var, o20 o20Var2, g83 g83Var, defpackage.vl3 vl3Var, vg4 vg4Var) {
        super((s11) null, 1);
        zl3Var.getClass();
        szVar.getClass();
        ex0Var.getClass();
        o20Var.getClass();
        o20Var2.getClass();
        g83Var.getClass();
        vl3Var.getClass();
        vg4Var.getClass();
        this.c = zl3Var;
        this.d = szVar;
        this.e = ex0Var;
        this.f = o20Var;
        this.g = o20Var2;
        this.h = g83Var;
        this.i = vl3Var;
        this.j = vg4Var;
        this.k = j21.b((b21) null, 1, (Object) null);
        this.l = i81.a(new xz3(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(yz3 yz3Var, r10 r10Var) {
        vz3 vz3Var;
        yz3Var.getClass();
        if (r10Var instanceof vz3) {
            vz3Var = (vz3) r10Var;
            int i = vz3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                vz3Var.d = i - Integer.MIN_VALUE;
            } else {
                vz3Var = new vz3(yz3Var, r10Var);
            }
        }
        Object objA = vz3Var.b;
        Object objF = xz0.f();
        int i2 = vz3Var.d;
        if (i2 == 0) {
            n32.b(objA);
            vz3Var.a = yz3Var;
            vz3Var.d = 1;
            zp zpVar = new zp(wz0.c(vz3Var), 1);
            zpVar.G();
            try {
                defpackage.zl3 zl3Var = yz3Var.c;
                ex0 ex0Var = yz3Var.e;
                ex0Var.getClass();
                Boolean bool = Boolean.FALSE;
                ir irVar = yr.b;
                boolean zBooleanValue = ((Boolean) ex0Var.a("gads:webview_initialization_executor:enabled", bool, irVar)).booleanValue();
                sz szVar = yz3Var.d;
                rz rzVar = zBooleanValue ? szVar.i : szVar.d;
                ex0 ex0Var2 = yz3Var.e;
                ex0Var2.getClass();
                zl3Var.a(rzVar, ((Boolean) ex0Var2.a("gads:run_ui_thread_webview_startup_tasks", Boolean.TRUE, irVar)).booleanValue(), new wz3(zpVar));
            } catch (Exception e) {
                a aVar = l32.b;
                zpVar.resumeWith(l32.b(new j01(e, null, null, 6)));
            }
            objA = zpVar.A();
            if (objA == xz0.f()) {
                t40.c(vz3Var);
            }
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    n32.b(objA);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yz3Var = vz3Var.a;
            n32.b(objA);
        }
        ja4 ja4Var = (ja4) objA;
        if (ja4Var instanceof q01) {
            defpackage.wt3 wt3Var = (defpackage.wt3) ((q01) ja4Var).b;
            uj2 uj2VarE = hs3.a().e();
            v7 v7VarV = hz3.v();
            v7VarV.getClass();
            v7VarV.getClass();
            Long totalTimeInUiThreadMillis = wt3Var.getTotalTimeInUiThreadMillis();
            if (totalTimeInUiThreadMillis != null) {
                v7VarV.j(totalTimeInUiThreadMillis.longValue());
            }
            Long maxTimePerTaskInUiThreadMillis = wt3Var.getMaxTimePerTaskInUiThreadMillis();
            if (maxTimePerTaskInUiThreadMillis != null) {
                v7VarV.h(maxTimePerTaskInUiThreadMillis.longValue());
            }
            List listB = wt3Var.b();
            if (listB != null) {
                List listN = v7VarV.n();
                listN.getClass();
                new lo0(listN);
                v7VarV.l(listB);
            }
            List listA = wt3Var.a();
            if (listA != null) {
                List listM = v7VarV.m();
                listM.getClass();
                new lo0(listM);
                v7VarV.i(listA);
            }
            vz0 vz0VarB = v7VarV.b();
            vz0VarB.getClass();
            uj2VarE.G = (hz3) vz0VarB;
            ex0 ex0Var3 = yz3Var.e;
            ex0Var3.getClass();
            if (((Boolean) ex0Var3.a("init_profile_after_webview_startup:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                b34 b34Var = (b34) yz3Var.i.get();
                vz3Var.a = null;
                vz3Var.d = 2;
                r14 r14Var = (r14) b34Var;
                r14Var.getClass();
                if (r14.d(r14Var, vz3Var) == objF) {
                    return objF;
                }
            }
        } else if (ja4Var instanceof i01) {
            Throwable thB = ((i01) ja4Var).b();
            if (thB == null) {
                thB = new Exception("WebView Startup Failed");
            }
            rr3 rr3VarA = hs3.a();
            rr3VarA.e().m = false;
            rr3VarA.a(thB);
        }
        return j03.a;
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        if (((Boolean) this.l.getValue()).booleanValue()) {
            ex0 ex0Var = this.e;
            ex0Var.getClass();
            o20 o20Var = ((Boolean) ex0Var.a("gads:webview_initialization_executor:enabled", Boolean.FALSE, yr.b)).booleanValue() ? this.g : this.f;
            uz3 uz3Var = new uz3(this, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(uz3Var, null), 2, (Object) null);
        } else {
            this.k.a();
        }
        return new q01(j03.a);
    }

    public final Object a(s10 s10Var) {
        if (((Boolean) this.l.getValue()).booleanValue()) {
            Object objH0 = this.k.h0(s10Var);
            return objH0 == xz0.f() ? objH0 : j03.a;
        }
        Object objB = this.j.b(s10Var);
        return objB == xz0.f() ? objB : j03.a;
    }
}
