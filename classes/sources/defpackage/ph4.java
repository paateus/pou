package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ph4 {
    public static boolean a = false;
    public static long b = 3000;
    public static long c = 30000;
    public static int d = 3;
    public static volatile boolean e = true;

    public static int a() {
        return d;
    }

    public static long b() {
        return c;
    }

    public static long c() {
        return b;
    }

    public static void d(long j) {
        c = j;
    }

    public static void e(int i) {
        d = i;
    }

    public static void f(long j) {
        b = j;
    }

    public static void g(boolean z) {
        a = z;
    }

    public static void h(boolean z) {
        e = z;
    }

    public static boolean i() {
        return e;
    }

    public static boolean j() {
        return a;
    }
}
