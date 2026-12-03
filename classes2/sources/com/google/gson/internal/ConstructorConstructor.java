package com.google.gson.internal;

import com.google.gson.InstanceCreator;
import com.google.gson.JsonIOException;
import com.google.gson.ReflectionAccessFilter;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.reflect.TypeToken;
import defpackage.oz;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ConstructorConstructor {
    public final Map a;
    public final boolean b;
    public final List c;

    public ConstructorConstructor(Map map, boolean z, List list) {
        this.a = map;
        this.b = z;
        this.c = list;
    }

    public static ObjectConstructor A(Type type, Class cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return y(cls);
        }
        if (Map.class.isAssignableFrom(cls)) {
            return B(type, cls);
        }
        return null;
    }

    public static ObjectConstructor B(Type type, Class cls) {
        if (cls.isAssignableFrom(LinkedTreeMap.class) && x(type)) {
            return new ObjectConstructor() { // from class: tz
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return ConstructorConstructor.p();
                }
            };
        }
        if (cls.isAssignableFrom(LinkedHashMap.class)) {
            return new ObjectConstructor() { // from class: uz
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return ConstructorConstructor.c();
                }
            };
        }
        if (cls.isAssignableFrom(TreeMap.class)) {
            return new ObjectConstructor() { // from class: vz
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return ConstructorConstructor.j();
                }
            };
        }
        if (cls.isAssignableFrom(ConcurrentHashMap.class)) {
            return new ObjectConstructor() { // from class: wz
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return ConstructorConstructor.a();
                }
            };
        }
        if (cls.isAssignableFrom(ConcurrentSkipListMap.class)) {
            return new ObjectConstructor() { // from class: xz
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return ConstructorConstructor.h();
                }
            };
        }
        return null;
    }

    public static ObjectConstructor C(final Type type, Class cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new ObjectConstructor() { // from class: rz
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return ConstructorConstructor.m(type);
                }
            };
        }
        if (cls == EnumMap.class) {
            return new ObjectConstructor() { // from class: sz
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return ConstructorConstructor.f(type);
                }
            };
        }
        return null;
    }

    public static /* synthetic */ Map a() {
        return new ConcurrentHashMap();
    }

    public static /* synthetic */ Collection b() {
        return new ArrayList();
    }

    public static /* synthetic */ Map c() {
        return new LinkedHashMap();
    }

    public static /* synthetic */ Object d(String str) {
        throw new JsonIOException(str);
    }

    public static /* synthetic */ Object e(Class cls) {
        try {
            return UnsafeAllocator.a.d(cls);
        } catch (Exception e) {
            throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e);
        }
    }

    public static /* synthetic */ Object f(Type type) {
        if (!(type instanceof ParameterizedType)) {
            oz.a("Invalid EnumMap type: ", type);
            return null;
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return new EnumMap((Class) type2);
        }
        oz.a("Invalid EnumMap type: ", type);
        return null;
    }

    public static /* synthetic */ Map h() {
        return new ConcurrentSkipListMap();
    }

    public static /* synthetic */ Map j() {
        return new TreeMap();
    }

    public static /* synthetic */ Object k(String str) {
        throw new JsonIOException(str);
    }

    public static /* synthetic */ Collection l() {
        return new LinkedHashSet();
    }

    public static /* synthetic */ Object m(Type type) {
        if (!(type instanceof ParameterizedType)) {
            oz.a("Invalid EnumSet type: ", type);
            return null;
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return EnumSet.noneOf((Class) type2);
        }
        oz.a("Invalid EnumSet type: ", type);
        return null;
    }

    public static /* synthetic */ Object n(String str) {
        throw new JsonIOException(str);
    }

    public static /* synthetic */ Object o(String str) {
        throw new JsonIOException(str);
    }

    public static /* synthetic */ Map p() {
        return new LinkedTreeMap();
    }

    public static /* synthetic */ Object q(String str) {
        throw new JsonIOException(str);
    }

    public static /* synthetic */ Collection r() {
        return new TreeSet();
    }

    public static /* synthetic */ Object s(Constructor constructor) {
        try {
            return constructor.newInstance(null);
        } catch (IllegalAccessException e) {
            throw ReflectionHelper.e(e);
        } catch (InstantiationException e2) {
            se3.a("Failed to invoke constructor '", ReflectionHelper.c(constructor), "' with no args", e2);
            return null;
        } catch (InvocationTargetException e3) {
            en3.a("Failed to invoke constructor '" + ReflectionHelper.c(constructor) + "' with no args", e3.getCause());
            return null;
        }
    }

    public static /* synthetic */ Collection t() {
        return new ArrayDeque();
    }

    public static /* synthetic */ Object u(String str) {
        throw new JsonIOException(str);
    }

    public static String v(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName() + "\nSee " + TroubleshootingGuide.a("r8-abstract-class");
    }

    public static boolean x(Type type) {
        if (!(type instanceof ParameterizedType)) {
            return true;
        }
        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
        return actualTypeArguments.length != 0 && GsonTypes.k(actualTypeArguments[0]) == String.class;
    }

    public static ObjectConstructor y(Class cls) {
        if (cls.isAssignableFrom(ArrayList.class)) {
            return new ObjectConstructor() { // from class: g00
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return ConstructorConstructor.b();
                }
            };
        }
        if (cls.isAssignableFrom(LinkedHashSet.class)) {
            return new ObjectConstructor() { // from class: h00
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return ConstructorConstructor.l();
                }
            };
        }
        if (cls.isAssignableFrom(TreeSet.class)) {
            return new ObjectConstructor() { // from class: i00
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return ConstructorConstructor.r();
                }
            };
        }
        if (cls.isAssignableFrom(ArrayDeque.class)) {
            return new ObjectConstructor() { // from class: j00
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return ConstructorConstructor.t();
                }
            };
        }
        return null;
    }

    public static ObjectConstructor z(Class cls, ReflectionAccessFilter.FilterResult filterResult) throws NoSuchMethodException, SecurityException {
        final String strP;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            final Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            ReflectionAccessFilter.FilterResult filterResult2 = ReflectionAccessFilter.FilterResult.ALLOW;
            if (filterResult == filterResult2 || (ReflectionAccessFilterHelper.a(declaredConstructor, null) && (filterResult != ReflectionAccessFilter.FilterResult.BLOCK_ALL || Modifier.isPublic(declaredConstructor.getModifiers())))) {
                return (filterResult != filterResult2 || (strP = ReflectionHelper.p(declaredConstructor)) == null) ? new ObjectConstructor() { // from class: b00
                    @Override // com.google.gson.internal.ObjectConstructor
                    public final Object a() {
                        return ConstructorConstructor.s(declaredConstructor);
                    }
                } : new ObjectConstructor() { // from class: a00
                    @Override // com.google.gson.internal.ObjectConstructor
                    public final Object a() {
                        return ConstructorConstructor.k(strP);
                    }
                };
            }
            final String str = "Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.";
            return new ObjectConstructor() { // from class: yz
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return ConstructorConstructor.n(str);
                }
            };
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final ObjectConstructor D(final Class cls) {
        if (this.b) {
            return new ObjectConstructor() { // from class: pz
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return ConstructorConstructor.e(cls);
                }
            };
        }
        final String strConcat = "Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.";
        if (cls.getDeclaredConstructors().length == 0) {
            strConcat = strConcat.concat(" Or adjust your R8 configuration to keep the no-args constructor of the class.");
        }
        return new ObjectConstructor() { // from class: qz
            @Override // com.google.gson.internal.ObjectConstructor
            public final Object a() {
                return ConstructorConstructor.o(strConcat);
            }
        };
    }

    public String toString() {
        return this.a.toString();
    }

    public ObjectConstructor w(TypeToken typeToken, boolean z) throws NoSuchMethodException, SecurityException {
        final Type typeD = typeToken.d();
        Class clsC = typeToken.c();
        final InstanceCreator instanceCreator = (InstanceCreator) this.a.get(typeD);
        if (instanceCreator != null) {
            return new ObjectConstructor() { // from class: zz
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return instanceCreator.a(typeD);
                }
            };
        }
        final InstanceCreator instanceCreator2 = (InstanceCreator) this.a.get(clsC);
        if (instanceCreator2 != null) {
            return new ObjectConstructor() { // from class: c00
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return instanceCreator2.a(typeD);
                }
            };
        }
        ObjectConstructor objectConstructorC = C(typeD, clsC);
        if (objectConstructorC != null) {
            return objectConstructorC;
        }
        ReflectionAccessFilter.FilterResult filterResultB = ReflectionAccessFilterHelper.b(this.c, clsC);
        ObjectConstructor objectConstructorZ = z(clsC, filterResultB);
        if (objectConstructorZ != null) {
            return objectConstructorZ;
        }
        ObjectConstructor objectConstructorA = A(typeD, clsC);
        if (objectConstructorA != null) {
            return objectConstructorA;
        }
        final String strV = v(clsC);
        if (strV != null) {
            return new ObjectConstructor() { // from class: d00
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return ConstructorConstructor.q(strV);
                }
            };
        }
        if (!z) {
            final String str = "Unable to create instance of " + clsC + "; Register an InstanceCreator or a TypeAdapter for this type.";
            return new ObjectConstructor() { // from class: e00
                @Override // com.google.gson.internal.ObjectConstructor
                public final Object a() {
                    return ConstructorConstructor.d(str);
                }
            };
        }
        if (filterResultB == ReflectionAccessFilter.FilterResult.ALLOW) {
            return D(clsC);
        }
        final String str2 = "Unable to create instance of " + clsC + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.";
        return new ObjectConstructor() { // from class: f00
            @Override // com.google.gson.internal.ObjectConstructor
            public final Object a() {
                return ConstructorConstructor.u(str2);
            }
        };
    }
}
