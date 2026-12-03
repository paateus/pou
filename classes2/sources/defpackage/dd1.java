package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class dd1 extends cd1 {
    public static int a(int i) {
        return Integer.signum(i);
    }

    public static int b(long j) {
        return Long.signum(j);
    }

    public static int c(double d) {
        if (Double.isNaN(d)) {
            kn.a("Cannot round NaN value.");
            return 0;
        }
        if (d > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d);
    }

    public static int d(float f) {
        if (!Float.isNaN(f)) {
            return Math.round(f);
        }
        kn.a("Cannot round NaN value.");
        return 0;
    }

    public static long e(double d) {
        if (!Double.isNaN(d)) {
            return Math.round(d);
        }
        kn.a("Cannot round NaN value.");
        return 0L;
    }
}
