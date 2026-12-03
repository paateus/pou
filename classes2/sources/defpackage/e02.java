package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class e02 {
    public static final String a(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        return "Random range is empty: [" + obj + ", " + obj2 + ").";
    }

    public static final void b(double d, double d2) {
        if (d2 > d) {
            return;
        }
        i23.a(a(Double.valueOf(d), Double.valueOf(d2)));
    }

    public static final void c(long j, long j2) {
        if (j2 > j) {
            return;
        }
        i23.a(a(Long.valueOf(j), Long.valueOf(j2)));
    }

    public static final int d(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    public static final int e(int i, int i2) {
        return (i >>> (32 - i2)) & ((-i2) >> 31);
    }
}
