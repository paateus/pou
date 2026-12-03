package com.google.common.base;

import defpackage.je3;
import defpackage.oz3;
import defpackage.s72;
import defpackage.zr3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class Preconditions {
    private Preconditions() {
    }

    public static void A(boolean z, String str, int i) {
        if (z) {
            return;
        }
        t72.a(Strings.c(str, Integer.valueOf(i)));
    }

    public static void B(boolean z, String str, long j) {
        if (z) {
            return;
        }
        t72.a(Strings.c(str, Long.valueOf(j)));
    }

    public static void C(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        t72.a(Strings.c(str, obj));
    }

    public static void D(boolean z, String str, Object obj, Object obj2) {
        if (z) {
            return;
        }
        t72.a(Strings.c(str, obj, obj2));
    }

    public static String a(int i, int i2, String str) {
        if (i < 0) {
            return Strings.c("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return Strings.c("%s (%s) must be less than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        oz3.a("negative size: ", i2);
        return null;
    }

    public static String b(int i, int i2, String str) {
        if (i < 0) {
            return Strings.c("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return Strings.c("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        oz3.a("negative size: ", i2);
        return null;
    }

    public static String c(int i, int i2, int i3) {
        return (i < 0 || i > i3) ? b(i, i3, "start index") : (i2 < 0 || i2 > i3) ? b(i2, i3, "end index") : Strings.c("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
    }

    public static void d(boolean z) {
        if (z) {
            return;
        }
        s72.a();
    }

    public static void e(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void f(boolean z, String str, char c) {
        if (z) {
            return;
        }
        kn.a(Strings.c(str, Character.valueOf(c)));
    }

    public static void g(boolean z, String str, int i) {
        if (z) {
            return;
        }
        kn.a(Strings.c(str, Integer.valueOf(i)));
    }

    public static void h(boolean z, String str, int i, int i2) {
        if (z) {
            return;
        }
        kn.a(Strings.c(str, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static void i(boolean z, String str, long j) {
        if (z) {
            return;
        }
        kn.a(Strings.c(str, Long.valueOf(j)));
    }

    public static void j(boolean z, String str, long j, Object obj) {
        if (z) {
            return;
        }
        kn.a(Strings.c(str, Long.valueOf(j), obj));
    }

    public static void k(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        kn.a(Strings.c(str, obj));
    }

    public static void l(boolean z, String str, Object obj, int i) {
        if (z) {
            return;
        }
        kn.a(Strings.c(str, obj, Integer.valueOf(i)));
    }

    public static void m(boolean z, String str, Object obj, Object obj2) {
        if (z) {
            return;
        }
        kn.a(Strings.c(str, obj, obj2));
    }

    public static void n(boolean z, String str, Object obj, Object obj2, Object obj3) {
        if (z) {
            return;
        }
        kn.a(Strings.c(str, obj, obj2, obj3));
    }

    public static void o(boolean z, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (z) {
            return;
        }
        kn.a(Strings.c(str, obj, obj2, obj3, obj4));
    }

    public static int p(int i, int i2) {
        return q(i, i2, "index");
    }

    public static int q(int i, int i2, String str) {
        if (i >= 0 && i < i2) {
            return i;
        }
        je3.a(a(i, i2, str));
        return 0;
    }

    public static Object r(Object obj) {
        obj.getClass();
        return obj;
    }

    public static Object s(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    public static Object t(Object obj, String str, Object obj2) {
        if (obj != null) {
            return obj;
        }
        vo.a(Strings.c(str, obj2));
        return null;
    }

    public static int u(int i, int i2) {
        return v(i, i2, "index");
    }

    public static int v(int i, int i2, String str) {
        if (i >= 0 && i <= i2) {
            return i;
        }
        je3.a(b(i, i2, str));
        return 0;
    }

    public static void w(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            je3.a(c(i, i2, i3));
        }
    }

    public static void x(boolean z) {
        if (z) {
            return;
        }
        zr3.a();
    }

    public static void y(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void z(boolean z, String str, char c, char c2) {
        if (z) {
            return;
        }
        t72.a(Strings.c(str, Character.valueOf(c), Character.valueOf(c2)));
    }
}
