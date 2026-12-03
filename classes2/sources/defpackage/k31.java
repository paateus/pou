package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class k31 {
    public static final f41 a(Boolean bool) {
        return bool == null ? z31.c : new v31(bool, false);
    }

    public static final f41 b(Number number) {
        return number == null ? z31.c : new v31(number, false);
    }

    public static final f41 c(String str) {
        return str == null ? z31.c : new v31(str, true);
    }

    public static final Void d(i31 i31Var, String str) {
        throw new IllegalArgumentException("Element " + g12.b(i31Var.getClass()) + " is not a " + str);
    }

    public static final Boolean e(f41 f41Var) {
        f41Var.getClass();
        return mr2.d(f41Var.d());
    }

    public static final String f(f41 f41Var) {
        f41Var.getClass();
        if (f41Var instanceof z31) {
            return null;
        }
        return f41Var.d();
    }

    public static final double g(f41 f41Var) {
        f41Var.getClass();
        return Double.parseDouble(f41Var.d());
    }

    public static final Double h(f41 f41Var) {
        f41Var.getClass();
        return yr2.o(f41Var.d());
    }

    public static final float i(f41 f41Var) {
        f41Var.getClass();
        return Float.parseFloat(f41Var.d());
    }

    public static final int j(f41 f41Var) {
        f41Var.getClass();
        return Integer.parseInt(f41Var.d());
    }

    public static final b41 k(i31 i31Var) {
        i31Var.getClass();
        b41 b41Var = i31Var instanceof b41 ? (b41) i31Var : null;
        if (b41Var != null) {
            return b41Var;
        }
        d(i31Var, "JsonObject");
        jb4.a();
        return null;
    }

    public static final f41 l(i31 i31Var) {
        i31Var.getClass();
        f41 f41Var = i31Var instanceof f41 ? (f41) i31Var : null;
        if (f41Var != null) {
            return f41Var;
        }
        d(i31Var, "JsonPrimitive");
        jb4.a();
        return null;
    }

    public static final long m(f41 f41Var) {
        f41Var.getClass();
        return Long.parseLong(f41Var.d());
    }

    public static final Long n(f41 f41Var) {
        f41Var.getClass();
        return zr2.s(f41Var.d());
    }
}
