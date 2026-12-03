package defpackage;

import defpackage.s80;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class u80 {
    public static final long i(long j, int i) {
        return s80.p((j << 1) + i);
    }

    public static final long j(long j) {
        return s80.p((j << 1) + 1);
    }

    public static final long k(long j) {
        return (-4611686018426L > j || j >= 4611686018427L) ? j(h02.j(j, -4611686018427387903L, 4611686018427387903L)) : l(n(j));
    }

    public static final long l(long j) {
        return s80.p(j << 1);
    }

    public static final long m(long j) {
        return (-4611686018426999999L > j || j >= 4611686018427000000L) ? j(o(j)) : l(j);
    }

    public static final long n(long j) {
        return j * 1000000;
    }

    public static final long o(long j) {
        return j / 1000000;
    }

    public static final long p(String str, boolean z) {
        boolean z2;
        char cCharAt;
        char cCharAt2;
        boolean z3;
        char cCharAt3;
        int length = str.length();
        if (length == 0) {
            kn.a("The string is empty");
            return 0L;
        }
        s80.a aVar = s80.b;
        long jC = aVar.c();
        char cCharAt4 = str.charAt(0);
        int length2 = (cCharAt4 == '+' || cCharAt4 == '-') ? 1 : 0;
        boolean z4 = length2 > 0;
        int i = 2;
        Enum r15 = null;
        boolean z5 = z4 && es2.I0(str, '-', false, 2, null);
        if (length <= length2) {
            kn.a("No components");
            return 0L;
        }
        if (str.charAt(length2) == 'P') {
            int i2 = length2 + 1;
            if (i2 == length) {
                s72.a();
                return 0L;
            }
            boolean z6 = false;
            Enum r4 = null;
            while (i2 < length) {
                if (str.charAt(i2) != 'T') {
                    int i3 = i2;
                    while (i3 < str.length() && (('0' <= (cCharAt3 = str.charAt(i3)) && cCharAt3 < ':') || es2.Q("+-.", cCharAt3, false, i, null))) {
                        i3++;
                    }
                    String strSubstring = str.substring(i2, i3);
                    if (strSubstring.length() == 0) {
                        s72.a();
                        return 0L;
                    }
                    int length3 = i2 + strSubstring.length();
                    if (length3 < 0 || length3 >= str.length()) {
                        kn.a("Missing unit for value ".concat(strSubstring));
                        return 0L;
                    }
                    char cCharAt5 = str.charAt(length3);
                    i2 = length3 + 1;
                    Enum enumD = y80.d(cCharAt5, z6);
                    if (r4 != null && r4.compareTo(enumD) <= 0) {
                        kn.a("Unexpected order of duration components");
                        return 0L;
                    }
                    int iC0 = es2.c0(strSubstring, '.', 0, false, 6, null);
                    if (enumD != w80.e || iC0 <= 0) {
                        z3 = z6;
                        jC = s80.O(jC, t(q(strSubstring), enumD));
                    } else {
                        z3 = z6;
                        jC = s80.O(s80.O(jC, t(q(strSubstring.substring(0, iC0)), enumD)), r(Double.parseDouble(strSubstring.substring(iC0)), enumD));
                    }
                    z6 = z3;
                    r4 = enumD;
                    i = 2;
                } else {
                    if (z6 || (i2 = i2 + 1) == length) {
                        s72.a();
                        return 0L;
                    }
                    z6 = true;
                }
            }
        } else {
            if (z) {
                s72.a();
                return 0L;
            }
            if (as2.C(str, length2, "Infinity", 0, Math.max(length - length2, 8), true)) {
                jC = aVar.a();
            } else {
                boolean z7 = !z4;
                if (z4 && str.charAt(length2) == '(' && hs2.d1(str) == ')') {
                    length2++;
                    length--;
                    if (length2 == length) {
                        kn.a("No components");
                        return 0L;
                    }
                    z2 = false;
                    z7 = true;
                } else {
                    z2 = false;
                }
                while (length2 < length) {
                    if (z2 && z7) {
                        while (length2 < str.length() && str.charAt(length2) == ' ') {
                            length2++;
                        }
                    }
                    int i4 = length2;
                    while (i4 < str.length() && (('0' <= (cCharAt2 = str.charAt(i4)) && cCharAt2 < ':') || cCharAt2 == '.')) {
                        i4++;
                    }
                    String strSubstring2 = str.substring(length2, i4);
                    if (strSubstring2.length() == 0) {
                        s72.a();
                        return 0L;
                    }
                    int length4 = length2 + strSubstring2.length();
                    int i5 = length4;
                    while (i5 < str.length() && 'a' <= (cCharAt = str.charAt(i5)) && cCharAt < '{') {
                        i5++;
                    }
                    String strSubstring3 = str.substring(length4, i5);
                    length2 = length4 + strSubstring3.length();
                    Enum enumE = y80.e(strSubstring3);
                    if (r15 != null && r15.compareTo(enumE) <= 0) {
                        kn.a("Unexpected order of duration components");
                        return 0L;
                    }
                    int iC02 = es2.c0(strSubstring2, '.', 0, false, 6, null);
                    if (iC02 > 0) {
                        jC = s80.O(s80.O(jC, t(Long.parseLong(strSubstring2.substring(0, iC02)), enumE)), r(Double.parseDouble(strSubstring2.substring(iC02)), enumE));
                        if (length2 < length) {
                            kn.a("Fractional component must be last");
                            return 0L;
                        }
                    } else {
                        jC = s80.O(jC, t(Long.parseLong(strSubstring2), enumE));
                    }
                    r15 = enumE;
                    z2 = true;
                }
            }
        }
        return z5 ? s80.V(jC) : jC;
    }

    public static final long q(String str) {
        char cCharAt;
        int length = str.length();
        int i = (length <= 0 || !es2.Q("+-", str.charAt(0), false, 2, null)) ? 0 : 1;
        if (length - i > 16) {
            int i2 = i;
            while (true) {
                if (i < length) {
                    char cCharAt2 = str.charAt(i);
                    if (cCharAt2 == '0') {
                        if (i2 == i) {
                            i2++;
                        }
                    } else if ('1' > cCharAt2 || cCharAt2 >= ':') {
                        break;
                    }
                    i++;
                } else if (length - i2 > 16) {
                    return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
            }
        }
        return (!as2.L(str, "+", false, 2, null) || length <= 1 || '0' > (cCharAt = str.charAt(1)) || cCharAt >= ':') ? Long.parseLong(str) : Long.parseLong(hs2.c1(str, 1));
    }

    public static final long r(double d, w80 w80Var) {
        w80Var.getClass();
        double dA = x80.a(d, w80Var, w80.b);
        if (Double.isNaN(dA)) {
            kn.a("Duration value cannot be NaN.");
            return 0L;
        }
        long jE = dd1.e(dA);
        return (-4611686018426999999L > jE || jE >= 4611686018427000000L) ? k(dd1.e(x80.a(d, w80Var, w80.d))) : l(jE);
    }

    public static final long s(int i, w80 w80Var) {
        w80Var.getClass();
        return w80Var.compareTo(w80.e) <= 0 ? l(x80.c(i, w80Var, w80.b)) : t(i, w80Var);
    }

    public static final long t(long j, w80 w80Var) {
        w80Var.getClass();
        w80 w80Var2 = w80.b;
        long jC = x80.c(4611686018426999999L, w80Var2, w80Var);
        return ((-jC) > j || j > jC) ? j(h02.j(x80.b(j, w80Var, w80.d), -4611686018427387903L, 4611686018427387903L)) : l(x80.c(j, w80Var, w80Var2));
    }
}
