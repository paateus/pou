package ads_mobile_sdk;

import android.net.Uri;
import android.webkit.JavascriptInterface;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.la4;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class uk1 {
    public final r31 a;
    public final ks3 b;
    public final eo2 c;
    public final t91 d;
    public final g83 e;
    public final rb f;
    public final ex0 g;

    public uk1(r31 r31Var, ks3 ks3Var, eo2 eo2Var, t91 t91Var, g83 g83Var, rb rbVar, ex0 ex0Var) {
        r31Var.getClass();
        ks3Var.getClass();
        g83Var.getClass();
        rbVar.getClass();
        ex0Var.getClass();
        this.a = r31Var;
        this.b = ks3Var;
        this.c = eo2Var;
        this.d = t91Var;
        this.e = g83Var;
        this.f = rbVar;
        this.g = ex0Var;
    }

    @JavascriptInterface
    public final String getClickSignals(String str) {
        str.getClass();
        if (str.length() == 0) {
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        g83 g83Var = this.e;
        s11 s11Var = s11.CUI_NAME_CLICK_SIGNALS;
        ks3 ks3Var = this.b;
        List listL = tv.l();
        if (hs3.b().a == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
            try {
                String strA = this.f.a(this.a, str);
                fu.a(tu2VarA, (Throwable) null);
                return strA;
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
                String strA2 = this.f.a(this.a, str);
                fu.a(rr3VarA, (Throwable) null);
                return strA2;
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
    }

    @JavascriptInterface
    public final String getViewSignals() {
        g83 g83Var = this.e;
        s11 s11Var = s11.CUI_NAME_VIEW_SIGNALS;
        ks3 ks3Var = this.b;
        List listL = tv.l();
        if (hs3.b().a == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
            try {
                String strA = this.f.a(this.a);
                fu.a(tu2VarA, (Throwable) null);
                return strA;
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
                String strA2 = this.f.a(this.a);
                fu.a(rr3VarA, (Throwable) null);
                return strA2;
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
    }

    @JavascriptInterface
    public final String getViewSignalsJson() {
        g83 g83Var = this.e;
        s11 s11Var = s11.CUI_NAME_VIEW_SIGNALS;
        ks3 ks3Var = this.b;
        List listL = tv.l();
        if (hs3.b().a == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
            try {
                ex0 ex0Var = this.g;
                ex0Var.getClass();
                boolean zBooleanValue = ((Boolean) ex0Var.a("gads:add_placement_id_in_view_signals:enabled", Boolean.TRUE, yr.b)).booleanValue();
                rb rbVar = this.f;
                if (zBooleanValue) {
                    String strA = rbVar.a(this.a, this.c, this.d);
                    fu.a(tu2VarA, (Throwable) null);
                    return strA;
                }
                String strA2 = rbVar.a(this.a);
                fu.a(tu2VarA, (Throwable) null);
                return strA2;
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
                ex0 ex0Var2 = this.g;
                ex0Var2.getClass();
                boolean zBooleanValue2 = ((Boolean) ex0Var2.a("gads:add_placement_id_in_view_signals:enabled", Boolean.TRUE, yr.b)).booleanValue();
                rb rbVar2 = this.f;
                if (zBooleanValue2) {
                    String strA3 = rbVar2.a(this.a, this.c, this.d);
                    fu.a(rr3VarA, (Throwable) null);
                    return strA3;
                }
                String strA4 = rbVar2.a(this.a);
                fu.a(rr3VarA, (Throwable) null);
                return strA4;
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
    }

    @JavascriptInterface
    public final void notify(String str) {
        str.getClass();
        if (str.length() == 0) {
            return;
        }
        g41 g41VarB = this.a.b();
        Uri uri = Uri.parse(str);
        g41VarB.getClass();
        uri.getClass();
        zn.f((a20) null, new w31(g41VarB, uri, null), 1, (Object) null);
    }

    @JavascriptInterface
    public final void notifyResult(String str) {
        str.getClass();
        g41 g41VarB = this.a.b();
        g41VarB.getClass();
        str.getClass();
        zn.f((a20) null, new x31(g41VarB, str, null), 1, (Object) null);
    }
}
