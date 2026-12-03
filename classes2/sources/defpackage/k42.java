package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class k42 {
    public static int[] a;
    public static int[] b;

    public static void a() {
        a = new int[]{xz1.J2, xz1.m1, xz1.g1, xz1.o, xz1.L2, xz1.f2, xz1.r, xz1.t2, xz1.w6, xz1.r1};
        b = new int[]{xz1.K2, xz1.n1, xz1.h1, xz1.p, xz1.M2, xz1.g2, xz1.s, xz1.u2, xz1.x6, xz1.t1};
    }

    public static int b(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = b;
            if (i2 >= iArr.length) {
                return iArr[0];
            }
            if (iArr[i2] == i) {
                return i2 < iArr.length + (-1) ? iArr[i2 + 1] : iArr[0];
            }
            i2++;
        }
    }

    public static int c(int i) {
        if (a == null) {
            a();
        }
        int i2 = 0;
        while (true) {
            int[] iArr = a;
            if (i2 >= iArr.length) {
                return iArr[0];
            }
            if (iArr[i2] == i) {
                return i2 < iArr.length - (App.D0 ? 2 : 1) ? a[i2 + 1] : a[0];
            }
            i2++;
        }
    }

    public static int d(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = b;
            if (i2 >= iArr.length) {
                return iArr[0];
            }
            if (iArr[i2] == i) {
                return i2 > 0 ? iArr[i2 - 1] : iArr[iArr.length - 1];
            }
            i2++;
        }
    }

    public static int e(int i) {
        if (a == null) {
            a();
        }
        int i2 = 0;
        while (true) {
            int[] iArr = a;
            if (i2 >= iArr.length) {
                return iArr[0];
            }
            if (iArr[i2] == i) {
                if (i2 > 0) {
                    return iArr[i2 - 1];
                }
                return iArr[iArr.length - (App.D0 ? 2 : 1)];
            }
            i2++;
        }
    }

    public static int f(int i) {
        if (i == xz1.J2) {
            return 1;
        }
        if (i == xz1.o) {
            return 2;
        }
        if (i == xz1.L2) {
            return 3;
        }
        if (i == xz1.f2) {
            return 4;
        }
        if (i == xz1.r) {
            return 5;
        }
        return i == xz1.t2 ? 6 : 0;
    }
}
