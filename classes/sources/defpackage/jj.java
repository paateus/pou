package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class jj {
    public static final void a(hj hjVar, int i) {
        hjVar.getClass();
        hjVar.o(new int[i]);
        hjVar.k(new Object[i]);
    }

    public static final int b(hj hjVar, int i) {
        hjVar.getClass();
        try {
            return w00.a(hjVar.f(), hjVar.h(), i);
        } catch (IndexOutOfBoundsException unused) {
            gj.a();
            return 0;
        }
    }

    public static final int c(hj hjVar, Object obj, int i) {
        hjVar.getClass();
        int iH = hjVar.h();
        if (iH == 0) {
            return -1;
        }
        int iB = b(hjVar, i);
        if (iB < 0 || vz0.a(obj, hjVar.e()[iB])) {
            return iB;
        }
        int i2 = iB + 1;
        while (i2 < iH && hjVar.f()[i2] == i) {
            if (vz0.a(obj, hjVar.e()[i2])) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iB - 1; i3 >= 0 && hjVar.f()[i3] == i; i3--) {
            if (vz0.a(obj, hjVar.e()[i3])) {
                return i3;
            }
        }
        return ~i2;
    }

    public static final int d(hj hjVar) {
        hjVar.getClass();
        return c(hjVar, null, 0);
    }
}
