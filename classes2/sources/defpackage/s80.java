package defpackage;

import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class s80 implements Comparable {
    public static final a b = new a(null);
    public static final long c = p(0);
    public static final long d = u80.j(4611686018427387903L);
    public static final long e = u80.j(-4611686018427387903L);
    public final long a;

    public /* synthetic */ s80(long j) {
        this.a = j;
    }

    public static final long A(long j) {
        return T(j, w80.e);
    }

    public static final int B(long j) {
        if (K(j)) {
            return 0;
        }
        return (int) (z(j) % 60);
    }

    public static final int C(long j) {
        if (K(j)) {
            return 0;
        }
        return (int) (I(j) ? u80.n(F(j) % 1000) : F(j) % 1000000000);
    }

    public static final int D(long j) {
        if (K(j)) {
            return 0;
        }
        return (int) (A(j) % 60);
    }

    public static final w80 E(long j) {
        return J(j) ? w80.b : w80.d;
    }

    public static final long F(long j) {
        return j >> 1;
    }

    public static int G(long j) {
        return Long.hashCode(j);
    }

    public static final boolean H(long j) {
        return !K(j);
    }

    public static final boolean I(long j) {
        return (((int) j) & 1) == 1;
    }

    public static final boolean J(long j) {
        return (((int) j) & 1) == 0;
    }

    public static final boolean K(long j) {
        return j == d || j == e;
    }

    public static final boolean L(long j) {
        return j < 0;
    }

    public static final boolean M(long j) {
        return j > 0;
    }

    public static final long N(long j, long j2) {
        return O(j, V(j2));
    }

    public static final long O(long j, long j2) {
        if (K(j)) {
            if (H(j2) || (j2 ^ j) >= 0) {
                return j;
            }
            kn.a("Summing infinite durations of different signs yields an undefined result.");
            return 0L;
        }
        if (K(j2)) {
            return j2;
        }
        if ((((int) j) & 1) != (((int) j2) & 1)) {
            return I(j) ? i(j, F(j), F(j2)) : i(j, F(j2), F(j));
        }
        long jF = F(j) + F(j2);
        return J(j) ? u80.m(jF) : u80.k(jF);
    }

    public static final long P(long j, double d2) {
        int iC = dd1.c(d2);
        if (iC == d2) {
            return Q(j, iC);
        }
        w80 w80VarE = E(j);
        return u80.r(R(j, w80VarE) * d2, w80VarE);
    }

    public static final long Q(long j, int i) {
        if (K(j)) {
            if (i != 0) {
                return i > 0 ? j : V(j);
            }
            kn.a("Multiplying infinite duration by zero yields an undefined result.");
            return 0L;
        }
        if (i == 0) {
            return c;
        }
        long jF = F(j);
        long j2 = i;
        long j3 = jF * j2;
        if (!J(j)) {
            return j3 / j2 == jF ? u80.j(h02.k(j3, new eb1(-4611686018427387903L, 4611686018427387903L))) : dd1.b(jF) * dd1.a(i) > 0 ? d : e;
        }
        if (-2147483647L <= jF && jF < 2147483648L) {
            return u80.l(j3);
        }
        if (j3 / j2 == jF) {
            return u80.m(j3);
        }
        long jO = u80.o(jF);
        long j4 = jO * j2;
        long jO2 = u80.o((jF - u80.n(jO)) * j2) + j4;
        return (j4 / j2 != jO || (jO2 ^ j4) < 0) ? dd1.b(jF) * dd1.a(i) > 0 ? d : e : u80.j(h02.k(jO2, new eb1(-4611686018427387903L, 4611686018427387903L)));
    }

    public static final double R(long j, w80 w80Var) {
        w80Var.getClass();
        if (j == d) {
            return Double.POSITIVE_INFINITY;
        }
        if (j == e) {
            return Double.NEGATIVE_INFINITY;
        }
        return x80.a(F(j), E(j), w80Var);
    }

    public static final String S(long j) {
        StringBuilder sb = new StringBuilder();
        if (L(j)) {
            sb.append('-');
        }
        sb.append("PT");
        long jT = t(j);
        long jW = w(jT);
        int iB = B(jT);
        int iD = D(jT);
        int iC = C(jT);
        long j2 = K(j) ? 9999999999999L : jW;
        boolean z = false;
        boolean z2 = j2 != 0;
        boolean z3 = (iD == 0 && iC == 0) ? false : true;
        if (iB != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(j2);
            sb.append('H');
        }
        if (z) {
            sb.append(iB);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            j(j, sb, iD, iC, 9, "S", true);
        }
        return sb.toString();
    }

    public static final long T(long j, w80 w80Var) {
        w80Var.getClass();
        if (j == d) {
            return Long.MAX_VALUE;
        }
        if (j == e) {
            return Long.MIN_VALUE;
        }
        return x80.b(F(j), E(j), w80Var);
    }

    public static String U(long j) {
        if (j == 0) {
            return "0s";
        }
        if (j == d) {
            return "Infinity";
        }
        if (j == e) {
            return "-Infinity";
        }
        boolean zL = L(j);
        StringBuilder sb = new StringBuilder();
        if (zL) {
            sb.append('-');
        }
        long jT = t(j);
        long jV = v(jT);
        int iU = u(jT);
        int iB = B(jT);
        int iD = D(jT);
        int iC = C(jT);
        int i = 0;
        boolean z = jV != 0;
        boolean z2 = iU != 0;
        boolean z3 = iB != 0;
        boolean z4 = (iD == 0 && iC == 0) ? false : true;
        if (z) {
            sb.append(jV);
            sb.append('d');
            i = 1;
        }
        if (z2 || (z && (z3 || z4))) {
            int i2 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iU);
            sb.append('h');
            i = i2;
        }
        if (z3 || (z4 && (z2 || z))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iB);
            sb.append('m');
            i = i3;
        }
        if (z4) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (iD != 0 || z || z2 || z3) {
                j(j, sb, iD, iC, 9, "s", false);
            } else if (iC >= 1000000) {
                j(j, sb, iC / 1000000, iC % 1000000, 6, "ms", false);
            } else if (iC >= 1000) {
                j(j, sb, iC / UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, iC % UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, 3, "us", false);
            } else {
                sb.append(iC);
                sb.append("ns");
            }
            i = i4;
        }
        if (zL && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    public static final long V(long j) {
        return u80.i(-F(j), ((int) j) & 1);
    }

    public static final long i(long j, long j2, long j3) {
        long jO = u80.o(j3);
        long j4 = j2 + jO;
        if (-4611686018426L > j4 || j4 >= 4611686018427L) {
            return u80.j(h02.j(j4, -4611686018427387903L, 4611686018427387903L));
        }
        return u80.l(u80.n(j4) + (j3 - u80.n(jO)));
    }

    public static final void j(long j, StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strO0 = es2.o0(String.valueOf(i2), i3, '0');
            int i4 = -1;
            int length = strO0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strO0.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append((CharSequence) strO0, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) strO0, 0, i6);
            }
        }
        sb.append(str);
    }

    public static final /* synthetic */ s80 k(long j) {
        return new s80(j);
    }

    public static int o(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return vz0.c(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return L(j) ? -i : i;
    }

    public static long p(long j) {
        if (!t80.a()) {
            return j;
        }
        if (J(j)) {
            long jF = F(j);
            if (-4611686018426999999L <= jF && jF < 4611686018427000000L) {
                return j;
            }
            throw new AssertionError(F(j) + " ns is out of nanoseconds range");
        }
        long jF2 = F(j);
        if (-4611686018427387903L > jF2 || jF2 >= 4611686018427387904L) {
            throw new AssertionError(F(j) + " ms is out of milliseconds range");
        }
        long jF3 = F(j);
        if (-4611686018426L > jF3 || jF3 >= 4611686018427L) {
            return j;
        }
        throw new AssertionError(F(j) + " ms is denormalized");
    }

    public static final long q(long j, int i) {
        if (i == 0) {
            if (M(j)) {
                return d;
            }
            if (L(j)) {
                return e;
            }
            kn.a("Dividing zero duration by zero yields an undefined result.");
            return 0L;
        }
        if (J(j)) {
            return u80.l(F(j) / i);
        }
        if (K(j)) {
            return Q(j, dd1.a(i));
        }
        long j2 = i;
        long jF = F(j) / j2;
        if (-4611686018426L > jF || jF >= 4611686018427L) {
            return u80.j(jF);
        }
        return u80.l(u80.n(jF) + (u80.n(F(j) - (jF * j2)) / j2));
    }

    public static boolean r(long j, Object obj) {
        return (obj instanceof s80) && j == ((s80) obj).W();
    }

    public static final boolean s(long j, long j2) {
        return j == j2;
    }

    public static final long t(long j) {
        return L(j) ? V(j) : j;
    }

    public static final int u(long j) {
        if (K(j)) {
            return 0;
        }
        return (int) (w(j) % 24);
    }

    public static final long v(long j) {
        return T(j, w80.h);
    }

    public static final long w(long j) {
        return T(j, w80.g);
    }

    public static final long x(long j) {
        return T(j, w80.c);
    }

    public static final long y(long j) {
        return (I(j) && H(j)) ? F(j) : T(j, w80.d);
    }

    public static final long z(long j) {
        return T(j, w80.f);
    }

    public final /* synthetic */ long W() {
        return this.a;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return n(((s80) obj).W());
    }

    public boolean equals(Object obj) {
        return r(this.a, obj);
    }

    public int hashCode() {
        return G(this.a);
    }

    public int n(long j) {
        return o(this.a, j);
    }

    public String toString() {
        return U(this.a);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final long a() {
            return s80.d;
        }

        public final long b() {
            return s80.e;
        }

        public final long c() {
            return s80.c;
        }

        public final long d(String str) {
            str.getClass();
            try {
                return u80.p(str, true);
            } catch (IllegalArgumentException e) {
                kq0.a("Invalid ISO duration string format: '", str, "'.", e);
                return 0L;
            }
        }

        public a() {
        }
    }
}
