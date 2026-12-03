package defpackage;

import android.text.TextUtils;

/* loaded from: /content/classes2.dex */
public abstract class zo3 {
    public static void a() {
        if (fm1.c()) {
            return;
        }
        t72.a("Method called before OM SDK activation");
    }

    public static void b(bo1 bo1Var, d30 d30Var, cy0 cy0Var) {
        if (bo1Var == bo1.d) {
            kn.a("Impression owner is none");
            return;
        }
        if (d30Var == d30.b && bo1Var == bo1.b) {
            kn.a("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        } else if (cy0Var == cy0.DEFINED_BY_JAVASCRIPT && bo1Var == bo1.b) {
            kn.a("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
    }

    public static void c(nc3 nc3Var) {
        i(nc3Var);
        g(nc3Var);
    }

    public static void d(Object obj, String str) {
        if (obj != null) {
            return;
        }
        kn.a(str);
    }

    public static void e(String str, int i, String str2) {
        if (str.length() <= i) {
            return;
        }
        kn.a(str2);
    }

    public static void f(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            kn.a(str2);
        }
    }

    public static void g(nc3 nc3Var) {
        if (nc3Var.s()) {
            t72.a("AdSession is finished");
        }
    }

    public static void h(nc3 nc3Var) {
        if (nc3Var.v()) {
            t72.a("AdSession is started");
        }
    }

    public static void i(nc3 nc3Var) {
        if (nc3Var.v()) {
            return;
        }
        t72.a("AdSession is not started");
    }

    public static void j(nc3 nc3Var) {
        if (nc3Var.t()) {
            return;
        }
        t72.a("Impression event is not expected from the Native AdSession");
    }

    public static void k(nc3 nc3Var) {
        if (nc3Var.u()) {
            return;
        }
        t72.a("Cannot create MediaEvents for JavaScript AdSession");
    }

    public static void l(nc3 nc3Var) {
        if (nc3Var.n().r() == null) {
            return;
        }
        t72.a("AdEvents already exists for AdSession");
    }

    public static void m(nc3 nc3Var) {
        if (nc3Var.n().s() == null) {
            return;
        }
        t72.a("MediaEvents already exists for AdSession");
    }
}
