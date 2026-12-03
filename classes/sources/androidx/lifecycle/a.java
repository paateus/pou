package androidx.lifecycle;

import androidx.lifecycle.d;
import defpackage.e91;
import defpackage.en3;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a {
    public static a c = new a();
    public final Map a = new HashMap();
    public final Map b = new HashMap();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: androidx.lifecycle.a$a, reason: collision with other inner class name */
    public static class C0016a {
        public final Map a = new HashMap();
        public final Map b;

        public C0016a(Map map) {
            this.b = map;
            for (Map.Entry entry : map.entrySet()) {
                d.a aVar = (d.a) entry.getValue();
                List arrayList = (List) this.a.get(aVar);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.a.put(aVar, arrayList);
                }
                arrayList.add((b) entry.getKey());
            }
        }

        public static void b(List list, e91 e91Var, d.a aVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((b) list.get(size)).a(e91Var, aVar, obj);
                }
            }
        }

        public void a(e91 e91Var, d.a aVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            b((List) this.a.get(aVar), e91Var, aVar, obj);
            b((List) this.a.get(d.a.ON_ANY), e91Var, aVar, obj);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public final int a;
        public final Method b;

        public b(int i, Method method) throws SecurityException {
            this.a = i;
            this.b = method;
            method.setAccessible(true);
        }

        public void a(e91 e91Var, d.a aVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                int i = this.a;
                if (i == 0) {
                    this.b.invoke(obj, null);
                } else if (i == 1) {
                    this.b.invoke(obj, e91Var);
                } else {
                    if (i != 2) {
                        return;
                    }
                    this.b.invoke(obj, e91Var, aVar);
                }
            } catch (IllegalAccessException e) {
                cx0.a(e);
            } catch (InvocationTargetException e2) {
                en3.a("Failed to call observer method", e2.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.b.getName().equals(bVar.b.getName());
        }

        public int hashCode() {
            return (this.a * 31) + this.b.getName().hashCode();
        }
    }

    public final C0016a a(Class cls, Method[] methodArr) {
        int i;
        C0016a c0016aC;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (c0016aC = c(superclass)) != null) {
            map.putAll(c0016aC.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : c(cls2).b.entrySet()) {
                e(map, (b) entry.getKey(), (d.a) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            i iVar = (i) method.getAnnotation(i.class);
            if (iVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!e91.class.isAssignableFrom(parameterTypes[0])) {
                        kn.a("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                d.a aVarValue = iVar.value();
                if (parameterTypes.length > 1) {
                    if (!d.a.class.isAssignableFrom(parameterTypes[1])) {
                        kn.a("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (aVarValue != d.a.ON_ANY) {
                        kn.a("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    kn.a("cannot have more than 2 params");
                    return null;
                }
                e(map, new b(i, method), aVarValue, cls);
                z = true;
            }
        }
        C0016a c0016a = new C0016a(map);
        this.a.put(cls, c0016a);
        this.b.put(cls, Boolean.valueOf(z));
        return c0016a;
    }

    public final Method[] b(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
        }
    }

    public C0016a c(Class cls) {
        C0016a c0016a = (C0016a) this.a.get(cls);
        return c0016a != null ? c0016a : a(cls, null);
    }

    public boolean d(Class cls) {
        Boolean bool = (Boolean) this.b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrB = b(cls);
        for (Method method : methodArrB) {
            if (((i) method.getAnnotation(i.class)) != null) {
                a(cls, methodArrB);
                return true;
            }
        }
        this.b.put(cls, Boolean.FALSE);
        return false;
    }

    public final void e(Map map, b bVar, d.a aVar, Class cls) {
        d.a aVar2 = (d.a) map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }
}
