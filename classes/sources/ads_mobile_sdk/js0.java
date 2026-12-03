package ads_mobile_sdk;

import android.content.Context;
import defpackage.la4;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class js0 extends t71 implements lm0 {
    public final /* synthetic */ ls0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js0(ls0 ls0Var) {
        super(0);
        this.a = ls0Var;
    }

    public final Object invoke() {
        Object objInvoke;
        ex0 ex0Var;
        ex0 ex0Var2;
        ls0 ls0Var = this.a;
        g83 g83Var = ls0Var.c;
        s11 s11Var = s11.CUI_NAME_INIT_FIREBASE_ANALYTICS;
        List listL = tv.l();
        ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
        if (hs3.b().a == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
            try {
                try {
                    ex0Var2 = ls0Var.d;
                    ex0Var2.getClass();
                } catch (Throwable th) {
                    try {
                        tu2VarA.b(th);
                        if (th instanceof la4) {
                            throw th;
                        }
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            tu2VarA.a(th);
                        }
                        if (th instanceof dw2) {
                            throw new i21((dw2) th);
                        }
                        if (th instanceof CancellationException) {
                            throw new wz0(th);
                        }
                        if (th instanceof w01) {
                            throw th;
                        }
                        throw new b01(th);
                    } finally {
                    }
                }
            } catch (Exception e) {
                xs3.a("Exception while getting Firebase Analytics SDK instance", e, 4);
                objInvoke = null;
            }
            if (!((Boolean) ex0Var2.a("gads:firebase_analytics_integration:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                fu.a(tu2VarA, (Throwable) null);
                return null;
            }
            objInvoke = Class.forName(ls0Var.d.Q()).getMethod("getInstance", Context.class).invoke(null, ls0Var.a);
            if (objInvoke instanceof i01) {
                xs3.a((i01) objInvoke, false);
            }
            fu.a(tu2VarA, (Throwable) null);
        } else {
            rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                try {
                    ex0Var = ls0Var.d;
                    ex0Var.getClass();
                } catch (Throwable th2) {
                    try {
                        rr3VarA.b(th2);
                        if (th2 instanceof la4) {
                            throw th2;
                        }
                        if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                            rr3VarA.a(th2);
                        }
                        if (th2 instanceof dw2) {
                            throw new i21((dw2) th2);
                        }
                        if (th2 instanceof CancellationException) {
                            throw new wz0(th2);
                        }
                        if (th2 instanceof w01) {
                            throw th2;
                        }
                        throw new b01(th2);
                    } finally {
                    }
                }
            } catch (Exception e2) {
                xs3.a("Exception while getting Firebase Analytics SDK instance", e2, 4);
                objInvoke = null;
            }
            if (!((Boolean) ex0Var.a("gads:firebase_analytics_integration:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                fu.a(rr3VarA, (Throwable) null);
                return null;
            }
            objInvoke = Class.forName(ls0Var.d.Q()).getMethod("getInstance", Context.class).invoke(null, ls0Var.a);
            if (objInvoke instanceof i01) {
                xs3.a((i01) objInvoke, false);
            }
            fu.a(rr3VarA, (Throwable) null);
        }
        return objInvoke;
    }
}
