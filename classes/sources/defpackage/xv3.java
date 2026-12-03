package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class xv3 {
    public static Object a(Object obj) {
        obj.getClass();
        return obj;
    }

    public static void b(Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        kg3.a(cls.getCanonicalName(), " must be set");
    }

    public static Object c(Object obj) {
        if (obj != null) {
            return obj;
        }
        vo.a("Cannot return null from a non- @Provides method");
        return null;
    }
}
