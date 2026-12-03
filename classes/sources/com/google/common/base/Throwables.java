package com.google.common.base;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.AbstractList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class Throwables {
    public static final Object a;
    public static final Method b;
    public static final Method c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.base.Throwables$1, reason: invalid class name */
    class AnonymousClass1 extends AbstractList<StackTraceElement> {
        public final /* synthetic */ Throwable a;

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public StackTraceElement get(int i) {
            Method method = Throwables.b;
            java.util.Objects.requireNonNull(method);
            Object obj = Throwables.a;
            java.util.Objects.requireNonNull(obj);
            return (StackTraceElement) Throwables.i(method, obj, this.a, Integer.valueOf(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            Method method = Throwables.c;
            java.util.Objects.requireNonNull(method);
            Object obj = Throwables.a;
            java.util.Objects.requireNonNull(obj);
            return ((Integer) Throwables.i(method, obj, this.a)).intValue();
        }
    }

    static {
        Object objF = f();
        a = objF;
        b = objF == null ? null : e();
        c = objF != null ? h(objF) : null;
    }

    private Throwables() {
    }

    public static Method e() {
        return g("getStackTraceElement", Throwable.class, Integer.TYPE);
    }

    public static Object f() {
        try {
            return Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", null).invoke(null, null);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Method g(String str, Class... clsArr) {
        try {
            return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(str, clsArr);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Method h(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Method methodG = g("getStackTraceDepth", Throwable.class);
            if (methodG == null) {
                return null;
            }
            methodG.invoke(obj, new Throwable());
            return methodG;
        } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused) {
            return null;
        }
    }

    public static Object i(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            cx0.a(e);
            return null;
        } catch (InvocationTargetException e2) {
            throw j(e2.getCause());
        }
    }

    public static RuntimeException j(Throwable th) {
        o(th);
        throw new RuntimeException(th);
    }

    public static void k(Throwable th, Class cls) throws Throwable {
        if (th != null) {
            n(th, cls);
        }
    }

    public static void l(Throwable th) {
        if (th != null) {
            o(th);
        }
    }

    public static void m(Throwable th, Class cls) throws Throwable {
        k(th, cls);
        l(th);
    }

    public static void n(Throwable th, Class cls) throws Throwable {
        Preconditions.r(th);
        if (cls.isInstance(th)) {
            throw ((Throwable) cls.cast(th));
        }
    }

    public static void o(Throwable th) {
        Preconditions.r(th);
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
    }
}
