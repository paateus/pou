package ads_mobile_sdk;

import defpackage.bd3;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xs3 {
    public static final xs3 a = new xs3();

    public static void a(i01 i01Var, boolean z) {
        String strC;
        i01Var.getClass();
        if (i01Var instanceof m01) {
            strC = ((m01) i01Var).c();
        } else if (i01Var instanceof j01) {
            j01 j01Var = (j01) i01Var;
            String strD = j01Var.d();
            strC = strD == null ? j01Var.c().getClass().getName() : strD;
        } else if (i01Var instanceof u01) {
            strC = "WebView destroyed when method invoked.";
        } else if (i01Var instanceof s01) {
            s01 s01Var = (s01) i01Var;
            strC = s01Var.d() + ": " + s01Var.c() + " on url: " + s01Var.e();
        } else if (i01Var instanceof l01) {
            l01 l01Var = (l01) i01Var;
            strC = l01Var.c().a() + ": " + l01Var.c().c();
        } else if (i01Var instanceof k01) {
            k01 k01Var = (k01) i01Var;
            strC = "Code: " + k01Var.c() + ", Message: " + k01Var.d();
        } else if (i01Var instanceof p01) {
            strC = ((p01) i01Var).c();
        } else if (i01Var instanceof n01) {
            strC = ((n01) i01Var).c();
        } else if (i01Var instanceof r01) {
            strC = ((r01) i01Var).c();
        } else if (i01Var instanceof t01) {
            strC = "Live WebView cap reached. Too many WebViews are currently open in the application.";
        } else {
            if (!(i01Var instanceof o01)) {
                defpackage.iq3.a();
                return;
            }
            strC = ((o01) i01Var).c();
        }
        a(false, strC, i01Var.b(), z);
    }

    public static void a(String str) {
        str.getClass();
        rr3 rr3VarA = hs3.a();
        rr3VarA.e().m = false;
        rr3VarA.e().s.add(str);
    }

    public static b21 a(o20 o20Var, bn0 bn0Var) {
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        bn0Var.getClass();
        return zn.d(o20Var, sb0Var, (s20) null, new ws3(bn0Var, null), 2, (Object) null);
    }

    public static void a(Exception exc) {
        List list = bd3.a(exc, "t", exc).s;
        String message = exc.getMessage();
        if (message == null) {
            message = exc.getClass().getName();
        }
        list.add(message);
    }

    public static void a(xs3 xs3Var, Exception exc) {
        xs3Var.getClass();
        exc.getClass();
        a(true, null, exc, false);
    }

    public static void a(String str, Throwable th, int i) {
        if ((i & 2) != 0) {
            th = null;
        }
        str.getClass();
        a(true, str, th, false);
    }

    public static void a(boolean z, String str, Throwable th, boolean z2) {
        rr3 rr3VarA;
        if (z2) {
            rr3VarA = hs3.b().a;
            if (rr3VarA == null) {
                return;
            }
        } else {
            rr3VarA = hs3.a();
        }
        if (str != null) {
            rr3VarA.e().s.add(str);
        }
        rr3VarA.e().m = false;
        if (th != null) {
            if (z) {
                rr3VarA.a(th);
            } else {
                rr3VarA.b(th);
            }
        }
    }
}
