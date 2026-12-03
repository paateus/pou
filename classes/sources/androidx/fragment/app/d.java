package androidx.fragment.app;

import defpackage.ek0;
import defpackage.gm2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class d {
    public static final gm2 a = new gm2();

    public static boolean b(ClassLoader classLoader, String str) {
        try {
            return Fragment.class.isAssignableFrom(c(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static Class c(ClassLoader classLoader, String str) throws ClassNotFoundException {
        gm2 gm2Var = a;
        gm2 gm2Var2 = (gm2) gm2Var.get(classLoader);
        if (gm2Var2 == null) {
            gm2Var2 = new gm2();
            gm2Var.put(classLoader, gm2Var2);
        }
        Class cls = (Class) gm2Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        gm2Var2.put(str, cls2);
        return cls2;
    }

    public static Class d(ClassLoader classLoader, String str) {
        try {
            return c(classLoader, str);
        } catch (ClassCastException e) {
            ek0.a(str, ": make sure class is a valid subclass of Fragment", e);
            return null;
        } catch (ClassNotFoundException e2) {
            ek0.a(str, ": make sure class name exists", e2);
            return null;
        }
    }

    public abstract Fragment a(ClassLoader classLoader, String str);
}
