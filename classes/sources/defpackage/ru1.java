package defpackage;

import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ru1 {
    public static void a(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static int b(int i, int i2, int i3, String str) {
        if (i < i2) {
            kn.a(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", str, Integer.valueOf(i2), Integer.valueOf(i3)));
            return 0;
        }
        if (i <= i3) {
            return i;
        }
        kn.a(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", str, Integer.valueOf(i2), Integer.valueOf(i3)));
        return 0;
    }

    public static int c(int i) {
        if (i >= 0) {
            return i;
        }
        s72.a();
        return 0;
    }

    public static int d(int i, String str) {
        if (i >= 0) {
            return i;
        }
        kn.a(str);
        return 0;
    }

    public static int e(int i, int i2) {
        if ((i & i2) == i) {
            return i;
        }
        pu1.a("Requested flags 0x", Integer.toHexString(i), ", but only 0x", Integer.toHexString(i2), " are allowed");
        return 0;
    }

    public static Object f(Object obj) {
        obj.getClass();
        return obj;
    }

    public static Object g(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    public static void h(boolean z, String str) {
        if (z) {
            return;
        }
        t72.a(str);
    }
}
