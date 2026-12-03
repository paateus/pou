package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
abstract class gi {
    private static boolean a = false;
    static boolean b = false;
    private static final Class<?> c;
    private static final boolean d;

    static {
        c = a ? defpackage.b14.class : a("libcore.io.Memory");
        d = (a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static <T> Class<T> a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean b() {
        if (a) {
            return true;
        }
        return (c == null || d) ? false : true;
    }

    public static Class<?> a() {
        return c;
    }
}
