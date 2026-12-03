package ads_mobile_sdk;

import android.webkit.WebSettings;
import defpackage.la4;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class cx3 extends lt2 implements nm0 {
    public final /* synthetic */ dx3 a;
    public final /* synthetic */ o20 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx3(dx3 dx3Var, o20 o20Var, r10 r10Var) {
        super(1, r10Var);
        this.a = dx3Var;
        this.b = o20Var;
    }

    public final r10 create(r10 r10Var) {
        return new cx3(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj) {
        return new cx3(this.a, this.b, (r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        String defaultUserAgent;
        xz0.f();
        n32.b(obj);
        try {
            g83 g83Var = this.a.f;
            if (g83Var == null) {
                vz0.l("rootTraceCreator");
                g83Var = null;
            }
            s11 s11Var = s11.CUI_NAME_WEBVIEW_USER_AGENT;
            dx3 dx3Var = this.a;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    defaultUserAgent = WebSettings.getDefaultUserAgent(dx3Var.a);
                    fu.a(tu2VarA, (Throwable) null);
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
            } else {
                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    defaultUserAgent = WebSettings.getDefaultUserAgent(dx3Var.a);
                    fu.a(rr3VarA, (Throwable) null);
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
            }
            this.a.i.a();
            o20 o20Var = this.b;
            bx3 bx3Var = new bx3(this.a, defaultUserAgent, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(bx3Var, null), 2, (Object) null);
            return defaultUserAgent;
        } catch (Throwable th3) {
            this.a.i.a();
            throw th3;
        }
    }
}
