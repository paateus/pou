package defpackage;

import android.text.TextUtils;

/* loaded from: /content/classes2.dex */
public abstract class cp3 {
    public static void a() {
        if (em1.c()) {
            return;
        }
        t72.a("Method called before OM SDK activation");
    }

    public static void b(ao1 ao1Var, c30 c30Var, by0 by0Var) {
        if (ao1Var == ao1.NONE) {
            kn.a("Impression owner is none");
            return;
        }
        if (c30Var == c30.DEFINED_BY_JAVASCRIPT && ao1Var == ao1.NATIVE) {
            kn.a("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        } else if (by0Var == by0.DEFINED_BY_JAVASCRIPT && ao1Var == ao1.NATIVE) {
            kn.a("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
    }

    public static void c(yc3 yc3Var) {
        h(yc3Var);
        g(yc3Var);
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

    public static void g(yc3 yc3Var) {
        if (yc3Var.n()) {
            t72.a("AdSession is finished");
        }
    }

    public static void h(yc3 yc3Var) {
        if (yc3Var.r()) {
            return;
        }
        t72.a("AdSession is not started");
    }

    public static void i(yc3 yc3Var) {
        if (yc3Var.q()) {
            return;
        }
        t72.a("Impression event is not expected from the Native AdSession");
    }

    public static void j(yc3 yc3Var) {
        if (yc3Var.p().n() == null) {
            return;
        }
        t72.a("AdEvents already exists for AdSession");
    }
}
