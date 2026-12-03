package defpackage;

import java.util.Collection;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class ey2 {
    public static Collection a(Object obj) {
        if ((obj instanceof p61) && !(obj instanceof q61)) {
            j(obj, "kotlin.collections.MutableCollection");
        }
        return d(obj);
    }

    public static Iterable b(Object obj) {
        if ((obj instanceof p61) && !(obj instanceof r61)) {
            j(obj, "kotlin.collections.MutableIterable");
        }
        return e(obj);
    }

    public static Object c(Object obj, int i) {
        if (obj != null && !g(obj, i)) {
            j(obj, "kotlin.jvm.functions.Function" + i);
        }
        return obj;
    }

    public static Collection d(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            throw i(e);
        }
    }

    public static Iterable e(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e) {
            throw i(e);
        }
    }

    public static int f(Object obj) {
        if (obj instanceof ln0) {
            return ((ln0) obj).getArity();
        }
        if (obj instanceof lm0) {
            return 0;
        }
        if (obj instanceof nm0) {
            return 1;
        }
        if (obj instanceof bn0) {
            return 2;
        }
        if (obj instanceof cn0) {
            return 3;
        }
        return obj instanceof fn0 ? 6 : -1;
    }

    public static boolean g(Object obj, int i) {
        return (obj instanceof xm0) && f(obj) == i;
    }

    public static Throwable h(Throwable th) {
        return vz0.g(th, ey2.class.getName());
    }

    public static ClassCastException i(ClassCastException classCastException) {
        throw ((ClassCastException) h(classCastException));
    }

    public static void j(Object obj, String str) {
        k((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void k(String str) {
        throw i(new ClassCastException(str));
    }
}
