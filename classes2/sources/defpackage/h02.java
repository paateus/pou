package defpackage;

import defpackage.oz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class h02 extends g02 {
    public static float b(float f, float f2) {
        return f < f2 ? f2 : f;
    }

    public static int c(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    public static long d(long j, long j2) {
        return j < j2 ? j2 : j;
    }

    public static int e(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    public static long f(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    public static Comparable g(Comparable comparable, Comparable comparable2) {
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2) > 0 ? comparable2 : comparable;
    }

    public static float h(float f, float f2, float f3) {
        if (f2 <= f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static int i(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static long j(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum " + j2 + '.');
    }

    public static long k(long j, gu guVar) {
        guVar.getClass();
        if (!guVar.isEmpty()) {
            return j < ((Number) guVar.d()).longValue() ? ((Number) guVar.d()).longValue() : j > ((Number) guVar.e()).longValue() ? ((Number) guVar.e()).longValue() : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + guVar + '.');
    }

    public static oz0 l(int i, int i2) {
        return oz0.d.a(i, i2, -1);
    }

    public static oz0 m(oz0 oz0Var, int i) {
        oz0Var.getClass();
        g02.a(i > 0, Integer.valueOf(i));
        oz0.a aVar = oz0.d;
        int iF = oz0Var.f();
        int iG = oz0Var.g();
        if (oz0Var.h() <= 0) {
            i = -i;
        }
        return aVar.a(iF, iG, i);
    }

    public static qz0 n(int i, int i2) {
        return i2 <= Integer.MIN_VALUE ? qz0.e.a() : new qz0(i, i2 - 1);
    }
}
