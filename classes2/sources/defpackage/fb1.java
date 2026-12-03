package defpackage;

import defpackage.s80;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class fb1 {
    public static final long a(long j, long j2, long j3) {
        if (!s80.K(j2) || (j ^ j3) >= 0) {
            return j;
        }
        kn.a("Summing infinities of different signs");
        return 0L;
    }

    public static final long b(long j) {
        return j < 0 ? s80.b.b() : s80.b.a();
    }

    public static final long c(long j, w80 w80Var, long j2) {
        w80Var.getClass();
        long jT = s80.T(j2, w80Var);
        if (((j - 1) | 1) == Long.MAX_VALUE) {
            return a(j, j2, jT);
        }
        if (((jT - 1) | 1) == Long.MAX_VALUE) {
            return d(j, w80Var, j2);
        }
        long j3 = j + jT;
        return ((j ^ j3) & (jT ^ j3)) < 0 ? j < 0 ? Long.MIN_VALUE : Long.MAX_VALUE : j3;
    }

    public static final long d(long j, w80 w80Var, long j2) {
        long jQ = s80.q(j2, 2);
        long jT = s80.T(jQ, w80Var);
        return (1 | (jT - 1)) == Long.MAX_VALUE ? jT : c(c(j, w80Var, jQ), w80Var, s80.N(j2, jQ));
    }

    public static final long e(long j, long j2, w80 w80Var) {
        w80Var.getClass();
        return (1 | (j2 - 1)) == Long.MAX_VALUE ? s80.V(b(j2)) : f(j, j2, w80Var);
    }

    public static final long f(long j, long j2, w80 w80Var) {
        long j3 = j - j2;
        if (((j3 ^ j) & (~(j3 ^ j2))) >= 0) {
            return u80.t(j3, w80Var);
        }
        w80 w80Var2 = w80.d;
        if (w80Var.compareTo(w80Var2) >= 0) {
            return s80.V(b(j3));
        }
        long jB = x80.b(1L, w80Var2, w80Var);
        long j4 = (j / jB) - (j2 / jB);
        long j5 = (j % jB) - (j2 % jB);
        s80.a aVar = s80.b;
        return s80.O(u80.t(j4, w80Var2), u80.t(j5, w80Var));
    }

    public static final long g(long j, long j2, w80 w80Var) {
        w80Var.getClass();
        return ((j2 - 1) | 1) == Long.MAX_VALUE ? j == j2 ? s80.b.c() : s80.V(b(j2)) : (1 | (j - 1)) == Long.MAX_VALUE ? b(j) : f(j, j2, w80Var);
    }
}
