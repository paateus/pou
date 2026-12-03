package defpackage;

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class g12 {
    public static final h12 a;
    public static final l61[] b;

    static {
        h12 h12Var = null;
        try {
            h12Var = (h12) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (h12Var == null) {
            h12Var = new h12();
        }
        a = h12Var;
        b = new l61[0];
    }

    public static o61 a(mn0 mn0Var) {
        return a.a(mn0Var);
    }

    public static l61 b(Class cls) {
        return a.b(cls);
    }

    public static n61 c(Class cls) {
        return a.c(cls, "");
    }

    public static z61 d(z61 z61Var) {
        return a.d(z61Var);
    }

    public static t61 e(dg1 dg1Var) {
        return a.e(dg1Var);
    }

    public static u61 f(fg1 fg1Var) {
        return a.f(fg1Var);
    }

    public static w61 g(hy1 hy1Var) {
        return a.g(hy1Var);
    }

    public static x61 h(jy1 jy1Var) {
        return a.h(jy1Var);
    }

    public static String i(ln0 ln0Var) {
        return a.i(ln0Var);
    }

    public static String j(t71 t71Var) {
        return a.j(t71Var);
    }

    public static z61 k(Class cls) {
        return a.k(b(cls), Collections.EMPTY_LIST, false);
    }

    public static z61 l(Class cls, a71 a71Var) {
        return a.k(b(cls), Collections.singletonList(a71Var), false);
    }

    public static z61 m(Class cls, a71 a71Var, a71 a71Var2) {
        return a.k(b(cls), Arrays.asList(a71Var, a71Var2), false);
    }
}
