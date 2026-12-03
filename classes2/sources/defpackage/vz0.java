package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class vz0 {
    public static boolean a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static int b(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public static int c(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public static void d() {
        i();
    }

    public static void e(int i, String str) {
        i();
    }

    public static Throwable f(Throwable th) {
        return g(th, vz0.class.getName());
    }

    public static Throwable g(Throwable th, String str) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        th.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
        return th;
    }

    public static String h(String str, Object obj) {
        return str + obj;
    }

    public static void i() {
        j("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public static void j(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static void k(String str) {
        throw ((i03) f(new i03(str)));
    }

    public static void l(String str) {
        k("lateinit property " + str + " has not been initialized");
    }
}
