package androidx.lifecycle;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ae3;
import defpackage.d91;
import defpackage.h50;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h {
    public static final h a = new h();
    public static final Map b = new HashMap();
    public static final Map c = new HashMap();

    public static final String c(String str) {
        str.getClass();
        return as2.H(str, ".", "_", false, 4, (Object) null) + "_LifecycleAdapter";
    }

    public static final f f(Object obj) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        obj.getClass();
        boolean z = obj instanceof f;
        boolean z2 = obj instanceof h50;
        if (z && z2) {
            return new DefaultLifecycleObserverAdapter((h50) obj, (f) obj);
        }
        if (z2) {
            return new DefaultLifecycleObserverAdapter((h50) obj, null);
        }
        if (z) {
            return (f) obj;
        }
        Class<?> cls = obj.getClass();
        h hVar = a;
        if (hVar.d(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(obj);
        }
        Object obj2 = c.get(cls);
        obj2.getClass();
        List list = (List) obj2;
        if (list.size() == 1) {
            hVar.a((Constructor) list.get(0), obj);
            return new SingleGeneratedAdapterObserver(null);
        }
        int size = list.size();
        b[] bVarArr = new b[size];
        for (int i = 0; i < size; i++) {
            a.a((Constructor) list.get(i), obj);
            bVarArr[i] = null;
        }
        return new CompositeGeneratedAdaptersObserver(bVarArr);
    }

    public final b a(Constructor constructor, Object obj) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objNewInstance = constructor.newInstance(obj);
            objNewInstance.getClass();
            ae3.a(objNewInstance);
            return null;
        } catch (IllegalAccessException e) {
            cx0.a(e);
            return null;
        } catch (InstantiationException e2) {
            cx0.a(e2);
            return null;
        } catch (InvocationTargetException e3) {
            cx0.a(e3);
            return null;
        }
    }

    public final Constructor b(Class cls) throws NoSuchMethodException, SecurityException {
        try {
            Package r0 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r0 != null ? r0.getName() : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            name.getClass();
            if (name.length() != 0) {
                canonicalName.getClass();
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            canonicalName.getClass();
            String strC = c(canonicalName);
            if (name.length() != 0) {
                strC = name + '.' + strC;
            }
            Constructor<?> declaredConstructor = Class.forName(strC).getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e) {
            cx0.a(e);
            return null;
        }
    }

    public final int d(Class cls) throws NoSuchMethodException, SecurityException {
        Map map = b;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iG = g(cls);
        map.put(cls, Integer.valueOf(iG));
        return iG;
    }

    public final boolean e(Class cls) {
        return cls != null && d91.class.isAssignableFrom(cls);
    }

    public final int g(Class cls) throws NoSuchMethodException, SecurityException {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor constructorB = b(cls);
        if (constructorB != null) {
            c.put(cls, sv.e(constructorB));
            return 2;
        }
        if (a.c.d(cls)) {
            return 1;
        }
        Class superclass = cls.getSuperclass();
        if (e(superclass)) {
            superclass.getClass();
            if (d(superclass) == 1) {
                return 1;
            }
            Object obj = c.get(superclass);
            obj.getClass();
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        interfaces.getClass();
        for (Class<?> cls2 : interfaces) {
            if (e(cls2)) {
                cls2.getClass();
                if (d(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = c.get(cls2);
                obj2.getClass();
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        c.put(cls, arrayList);
        return 2;
    }
}
