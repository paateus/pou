package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class ed1 {
    public static double a(float f, float f2, float f3, float f4) {
        return Math.sqrt(Math.pow(f - f3, 2.0d) + Math.pow(f2 - f4, 2.0d));
    }

    public static float b(float f, float f2, float f3, float f4, float f5) {
        double d = (f3 * 2.0f) + (((-f2) + f4) * f);
        double d2 = f;
        return (float) ((d + (((((f2 * 2.0f) - (5.0f * f3)) + (4.0f * f4)) - f5) * Math.pow(d2, 2.0d)) + ((((r2 + (f3 * 3.0f)) - (f4 * 3.0f)) + f5) * Math.pow(d2, 3.0d))) * 0.5d);
    }

    public static float c(float f, float f2, float f3, float f4, float f5) {
        double d = (f3 * 2.0f) + (((-f2) + f4) * f);
        double d2 = f;
        return (float) ((d + (((((f2 * 2.0f) - (5.0f * f3)) + (4.0f * f4)) - f5) * Math.pow(d2, 2.0d)) + ((((r2 + (f3 * 3.0f)) - (f4 * 3.0f)) + f5) * Math.pow(d2, 3.0d))) * 0.5d);
    }

    public static double d(float f, float f2) {
        return Math.sqrt(Math.pow(f, 2.0d) + Math.pow(f2, 2.0d));
    }
}
