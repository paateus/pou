package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class a03 {
    public static final byte a(String str) {
        str.getClass();
        xy2 xy2VarB = b(str);
        if (xy2VarB != null) {
            return xy2VarB.i();
        }
        zr2.p(str);
        jb4.a();
        return (byte) 0;
    }

    public static final xy2 b(String str) {
        str.getClass();
        return c(str, 10);
    }

    public static final xy2 c(String str, int i) {
        str.getClass();
        gz2 gz2VarF = f(str, i);
        if (gz2VarF == null) {
            return null;
        }
        int i2 = gz2VarF.i();
        if (Integer.compare(i2 ^ Integer.MIN_VALUE, gz2.c(255) ^ Integer.MIN_VALUE) > 0) {
            return null;
        }
        return xy2.a(xy2.c((byte) i2));
    }

    public static final int d(String str) {
        str.getClass();
        gz2 gz2VarE = e(str);
        if (gz2VarE != null) {
            return gz2VarE.i();
        }
        zr2.p(str);
        jb4.a();
        return 0;
    }

    public static final gz2 e(String str) {
        str.getClass();
        return f(str, 10);
    }

    public static final gz2 f(String str, int i) {
        int i2;
        str.getClass();
        xs.a(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        if (vz0.b(cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i2 = 0;
        }
        int iC = gz2.c(i);
        int iA = 119304647;
        while (i2 < length) {
            int iB = xs.b(str.charAt(i2), i);
            if (iB < 0) {
                return null;
            }
            if (Integer.compare(i3 ^ Integer.MIN_VALUE, iA ^ Integer.MIN_VALUE) > 0) {
                if (iA == 119304647) {
                    iA = zz2.a(-1, iC);
                    if (Integer.compare(i3 ^ Integer.MIN_VALUE, iA ^ Integer.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            int iC2 = gz2.c(i3 * iC);
            int iC3 = gz2.c(gz2.c(iB) + iC2);
            if (Integer.compare(iC3 ^ Integer.MIN_VALUE, iC2 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i2++;
            i3 = iC3;
        }
        return gz2.a(i3);
    }

    public static final long g(String str) {
        str.getClass();
        lz2 lz2VarH = h(str);
        if (lz2VarH != null) {
            return lz2VarH.i();
        }
        zr2.p(str);
        jb4.a();
        return 0L;
    }

    public static final lz2 h(String str) {
        str.getClass();
        return i(str, 10);
    }

    public static final lz2 i(String str, int i) {
        str.getClass();
        xs.a(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (vz0.b(cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long jC = lz2.c(i);
        long j = 0;
        long jA = 512409557603043100L;
        while (i2 < length) {
            if (xs.b(str.charAt(i2), i) < 0) {
                return null;
            }
            if (Long.compare(j ^ Long.MIN_VALUE, jA ^ Long.MIN_VALUE) > 0) {
                if (jA == 512409557603043100L) {
                    jA = xz2.a(-1L, jC);
                    if (Long.compare(j ^ Long.MIN_VALUE, jA ^ Long.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            long jC2 = lz2.c(j * jC);
            long jC3 = lz2.c(lz2.c(gz2.c(r13) & 4294967295L) + jC2);
            if (Long.compare(jC3 ^ Long.MIN_VALUE, jC2 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i2++;
            j = jC3;
        }
        return lz2.a(j);
    }

    public static final short j(String str) {
        str.getClass();
        rz2 rz2VarK = k(str);
        if (rz2VarK != null) {
            return rz2VarK.i();
        }
        zr2.p(str);
        jb4.a();
        return (short) 0;
    }

    public static final rz2 k(String str) {
        str.getClass();
        return l(str, 10);
    }

    public static final rz2 l(String str, int i) {
        str.getClass();
        gz2 gz2VarF = f(str, i);
        if (gz2VarF == null) {
            return null;
        }
        int i2 = gz2VarF.i();
        if (Integer.compare(i2 ^ Integer.MIN_VALUE, gz2.c(65535) ^ Integer.MIN_VALUE) > 0) {
            return null;
        }
        return rz2.a(rz2.c((short) i2));
    }
}
