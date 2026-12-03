package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class yn1 {
    public static int[] a;
    public static int[] b;

    public static void a() {
        a = new int[]{xz1.B2, xz1.e4, xz1.k2, xz1.t4, xz1.i2};
        b = new int[]{xz1.C2, xz1.j4, xz1.l2, xz1.u4, xz1.j2};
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
                return i2 < iArr.length + (-1) ? iArr[i2 + 1] : iArr[0];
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
                return i2 > 0 ? iArr[i2 - 1] : iArr[iArr.length - 1];
            }
            i2++;
        }
    }

    public static int f(int i) {
        if (i == xz1.B2) {
            return 1;
        }
        if (i == xz1.e4) {
            return 2;
        }
        if (i == xz1.k2) {
            return 3;
        }
        if (i == xz1.t4) {
            return 4;
        }
        return i == xz1.i2 ? 5 : 0;
    }

    public static int g(int i) {
        if (i == xz1.t4) {
            return App.n2().w;
        }
        if (i == xz1.i2) {
            return App.n2().x;
        }
        return 0;
    }
}
