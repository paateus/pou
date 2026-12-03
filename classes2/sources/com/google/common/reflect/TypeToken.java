package com.google.common.reflect;

import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ForwardingSet;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.Ordering;
import com.google.common.reflect.Invokable;
import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes2.dex */
public abstract class TypeToken<T> extends TypeCapture<T> implements Serializable {
    private static final long serialVersionUID = 3637540370352322684L;
    public final Type a;
    public transient TypeResolver b;
    public transient TypeResolver c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.reflect.TypeToken$1, reason: invalid class name */
    class AnonymousClass1 extends Invokable.MethodInvokable<Object> {
        public final /* synthetic */ TypeToken d;

        @Override // com.google.common.reflect.Invokable
        public TypeToken a() {
            return this.d;
        }

        @Override // com.google.common.reflect.Invokable
        public String toString() {
            return a() + "." + super.toString();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.reflect.TypeToken$2, reason: invalid class name */
    class AnonymousClass2 extends Invokable.ConstructorInvokable<Object> {
        public final /* synthetic */ TypeToken e;

        @Override // com.google.common.reflect.Invokable
        public TypeToken a() {
            return this.e;
        }

        @Override // com.google.common.reflect.Invokable.ConstructorInvokable
        public Type[] c() {
            return this.e.j().l(super.c());
        }

        @Override // com.google.common.reflect.Invokable
        public String toString() {
            return a() + "(" + Joiner.i(", ").g(c()) + ")";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.reflect.TypeToken$3, reason: invalid class name */
    class AnonymousClass3 extends TypeVisitor {
        public final /* synthetic */ TypeToken b;

        @Override // com.google.common.reflect.TypeVisitor
        public void c(GenericArrayType genericArrayType) {
            a(genericArrayType.getGenericComponentType());
        }

        @Override // com.google.common.reflect.TypeVisitor
        public void d(ParameterizedType parameterizedType) {
            a(parameterizedType.getActualTypeArguments());
            a(parameterizedType.getOwnerType());
        }

        @Override // com.google.common.reflect.TypeVisitor
        public void e(TypeVariable typeVariable) {
            throw new IllegalArgumentException(this.b.a + "contains a type variable and is not safe for the operation");
        }

        @Override // com.google.common.reflect.TypeVisitor
        public void f(WildcardType wildcardType) {
            a(wildcardType.getLowerBounds());
            a(wildcardType.getUpperBounds());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Bounds {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SimpleTypeToken<T> extends TypeToken<T> {
        private static final long serialVersionUID = 0;

        public SimpleTypeToken(Type type) {
            super(type, null);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class TypeSet extends ForwardingSet<TypeToken<? super T>> implements Serializable {
        private static final long serialVersionUID = 0;
        public transient ImmutableSet a;

        public TypeSet() {
        }

        @Override // 
        /* renamed from: Q0 */
        public Set P0() {
            ImmutableSet immutableSet = this.a;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet immutableSetI = FluentIterable.f(TypeCollector.a.d(TypeToken.this)).c(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).i();
            this.a = immutableSetI;
            return immutableSetI;
        }

        public TypeSet S0() {
            return new ClassSet(TypeToken.this, null);
        }

        public TypeSet T0() {
            return new InterfaceSet(this);
        }

        public Set U0() {
            return ImmutableSet.w(TypeCollector.b.c(TypeToken.this.l()));
        }
    }

    public TypeToken() {
        Type typeA = a();
        this.a = typeA;
        Preconditions.C(!(typeA instanceof TypeVariable), "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", typeA);
    }

    public static TypeToken n(Class cls) {
        return new SimpleTypeToken(cls);
    }

    public static TypeToken o(Type type) {
        return new SimpleTypeToken(type);
    }

    public final TypeToken e(Type type) {
        TypeToken typeTokenO = o(type);
        if (typeTokenO.k().isInterface()) {
            return null;
        }
        return typeTokenO;
    }

    public boolean equals(Object obj) {
        if (obj instanceof TypeToken) {
            return this.a.equals(((TypeToken) obj).a);
        }
        return false;
    }

    public final ImmutableList f(Type[] typeArr) {
        ImmutableList.Builder builderQ = ImmutableList.q();
        for (Type type : typeArr) {
            TypeToken typeTokenO = o(type);
            if (typeTokenO.k().isInterface()) {
                builderQ.i(typeTokenO);
            }
        }
        return builderQ.k();
    }

    public final TypeResolver g() {
        TypeResolver typeResolver = this.c;
        if (typeResolver != null) {
            return typeResolver;
        }
        TypeResolver typeResolverD = TypeResolver.d(this.a);
        this.c = typeResolverD;
        return typeResolverD;
    }

    public final ImmutableList h() {
        Type type = this.a;
        if (type instanceof TypeVariable) {
            return f(((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return f(((WildcardType) type).getUpperBounds());
        }
        ImmutableList.Builder builderQ = ImmutableList.q();
        for (Type type2 : k().getGenericInterfaces()) {
            builderQ.i(p(type2));
        }
        return builderQ.k();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public final TypeToken i() {
        Type type = this.a;
        if (type instanceof TypeVariable) {
            return e(((TypeVariable) type).getBounds()[0]);
        }
        if (type instanceof WildcardType) {
            return e(((WildcardType) type).getUpperBounds()[0]);
        }
        Type genericSuperclass = k().getGenericSuperclass();
        if (genericSuperclass == null) {
            return null;
        }
        return p(genericSuperclass);
    }

    public final TypeResolver j() {
        TypeResolver typeResolver = this.b;
        if (typeResolver != null) {
            return typeResolver;
        }
        TypeResolver typeResolverF = TypeResolver.f(this.a);
        this.b = typeResolverF;
        return typeResolverF;
    }

    public final Class k() {
        return (Class) l().i().next();
    }

    public final ImmutableSet l() {
        final ImmutableSet.Builder builderQ = ImmutableSet.q();
        new TypeVisitor(this) { // from class: com.google.common.reflect.TypeToken.4
            @Override // com.google.common.reflect.TypeVisitor
            public void b(Class cls) {
                builderQ.i(cls);
            }

            @Override // com.google.common.reflect.TypeVisitor
            public void c(GenericArrayType genericArrayType) {
                builderQ.i(Types.h(TypeToken.o(genericArrayType.getGenericComponentType()).k()));
            }

            @Override // com.google.common.reflect.TypeVisitor
            public void d(ParameterizedType parameterizedType) {
                builderQ.i((Class) parameterizedType.getRawType());
            }

            @Override // com.google.common.reflect.TypeVisitor
            public void e(TypeVariable typeVariable) {
                a(typeVariable.getBounds());
            }

            @Override // com.google.common.reflect.TypeVisitor
            public void f(WildcardType wildcardType) {
                a(wildcardType.getUpperBounds());
            }
        }.a(this.a);
        return builderQ.m();
    }

    public final TypeSet m() {
        return new TypeSet();
    }

    public final TypeToken p(Type type) {
        TypeToken typeTokenO = o(g().j(type));
        typeTokenO.c = this.c;
        typeTokenO.b = this.b;
        return typeTokenO;
    }

    public String toString() {
        return Types.s(this.a);
    }

    public Object writeReplace() {
        return o(new TypeResolver().j(this.a));
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class TypeCollector<K> {
        public static final TypeCollector a = new TypeCollector<TypeToken<?>>() { // from class: com.google.common.reflect.TypeToken.TypeCollector.1
            @Override // com.google.common.reflect.TypeToken.TypeCollector
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public Iterable e(TypeToken typeToken) {
                return typeToken.h();
            }

            @Override // com.google.common.reflect.TypeToken.TypeCollector
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Class f(TypeToken typeToken) {
                return typeToken.k();
            }

            @Override // com.google.common.reflect.TypeToken.TypeCollector
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public TypeToken g(TypeToken typeToken) {
                return typeToken.i();
            }
        };
        public static final TypeCollector b = new TypeCollector<Class<?>>() { // from class: com.google.common.reflect.TypeToken.TypeCollector.2
            @Override // com.google.common.reflect.TypeToken.TypeCollector
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public Iterable e(Class cls) {
                return Arrays.asList(cls.getInterfaces());
            }

            @Override // com.google.common.reflect.TypeToken.TypeCollector
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public Class g(Class cls) {
                return cls.getSuperclass();
            }

            @Override // com.google.common.reflect.TypeToken.TypeCollector
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public Class f(Class cls) {
                return cls;
            }
        };

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static class ForwardingTypeCollector<K> extends TypeCollector<K> {
            public final TypeCollector c;

            public ForwardingTypeCollector(TypeCollector typeCollector) {
                super(null);
                this.c = typeCollector;
            }

            @Override // com.google.common.reflect.TypeToken.TypeCollector
            public Iterable e(Object obj) {
                return this.c.e(obj);
            }

            @Override // com.google.common.reflect.TypeToken.TypeCollector
            public Class f(Object obj) {
                return this.c.f(obj);
            }

            @Override // com.google.common.reflect.TypeToken.TypeCollector
            public Object g(Object obj) {
                return this.c.g(obj);
            }
        }

        private TypeCollector() {
        }

        public static ImmutableList h(final Map map, final Comparator comparator) {
            return new Ordering<Object>() { // from class: com.google.common.reflect.TypeToken.TypeCollector.4
                /* JADX WARN: Multi-variable type inference failed */
                public int compare(Object obj, Object obj2) {
                    Comparator comparator2 = comparator;
                    Object obj3 = map.get(obj);
                    Objects.requireNonNull(obj3);
                    Object obj4 = map.get(obj2);
                    Objects.requireNonNull(obj4);
                    return comparator2.compare(obj3, obj4);
                }
            }.b(map.keySet());
        }

        public final TypeCollector a() {
            return new ForwardingTypeCollector<K>(this, this) { // from class: com.google.common.reflect.TypeToken.TypeCollector.3
                @Override // com.google.common.reflect.TypeToken.TypeCollector
                public ImmutableList c(Iterable iterable) {
                    ImmutableList.Builder builderQ = ImmutableList.q();
                    for (T t : iterable) {
                        if (!f(t).isInterface()) {
                            builderQ.i(t);
                        }
                    }
                    return super.c(builderQ.k());
                }

                @Override // com.google.common.reflect.TypeToken.TypeCollector.ForwardingTypeCollector, com.google.common.reflect.TypeToken.TypeCollector
                public Iterable e(Object obj) {
                    return ImmutableSet.C();
                }
            };
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final int b(Object obj, Map map) {
            Integer num = (Integer) map.get(obj);
            if (num != null) {
                return num.intValue();
            }
            boolean zIsInterface = f(obj).isInterface();
            Iterator<T> it = e(obj).iterator();
            int iMax = zIsInterface;
            while (it.hasNext()) {
                iMax = Math.max(iMax, b(it.next(), map));
            }
            Object objG = g(obj);
            int iMax2 = iMax;
            if (objG != null) {
                iMax2 = Math.max(iMax, b(objG, map));
            }
            int i = iMax2 + 1;
            map.put(obj, Integer.valueOf(i));
            return i;
        }

        public ImmutableList c(Iterable iterable) {
            HashMap mapA = Maps.A();
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                b(it.next(), mapA);
            }
            return h(mapA, Ordering.e().j());
        }

        public final ImmutableList d(Object obj) {
            return c(ImmutableList.C(obj));
        }

        public abstract Iterable e(Object obj);

        public abstract Class f(Object obj);

        public abstract Object g(Object obj);

        public /* synthetic */ TypeCollector(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum TypeFilter implements Predicate<TypeToken<?>> {
        IGNORE_TYPE_VARIABLE_OR_WILDCARD { // from class: com.google.common.reflect.TypeToken.TypeFilter.1
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public boolean apply(TypeToken typeToken) {
                return ((typeToken.a instanceof TypeVariable) || (typeToken.a instanceof WildcardType)) ? false : true;
            }
        },
        INTERFACE_ONLY { // from class: com.google.common.reflect.TypeToken.TypeFilter.2
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public boolean apply(TypeToken typeToken) {
                return typeToken.k().isInterface();
            }
        };

        /* synthetic */ TypeFilter(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class ClassSet extends TypeToken<T>.TypeSet {
        private static final long serialVersionUID = 0;
        public transient ImmutableSet c;

        public ClassSet() {
            super();
        }

        private Object readResolve() {
            return TypeToken.this.m().S0();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        /* renamed from: Q0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Set P0() {
            ImmutableSet immutableSet = this.c;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet immutableSetI = FluentIterable.f(TypeCollector.a.a().d(TypeToken.this)).c(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).i();
            this.c = immutableSetI;
            return immutableSetI;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeSet T0() {
            throw new UnsupportedOperationException("classes().interfaces() not supported.");
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public Set U0() {
            return ImmutableSet.w(TypeCollector.b.a().c(TypeToken.this.l()));
        }

        public /* synthetic */ ClassSet(TypeToken typeToken, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeSet S0() {
            return this;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class InterfaceSet extends TypeToken<T>.TypeSet {
        private static final long serialVersionUID = 0;
        public final transient TypeSet c;
        public transient ImmutableSet d;

        public InterfaceSet(TypeSet typeSet) {
            super();
            this.c = typeSet;
        }

        private Object readResolve() {
            return TypeToken.this.m().T0();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        /* renamed from: Q0, reason: merged with bridge method [inline-methods] */
        public Set P0() {
            ImmutableSet immutableSet = this.d;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet immutableSetI = FluentIterable.f(this.c).c(TypeFilter.INTERFACE_ONLY).i();
            this.d = immutableSetI;
            return immutableSetI;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeSet S0() {
            throw new UnsupportedOperationException("interfaces().classes() not supported.");
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public Set U0() {
            return FluentIterable.f(TypeCollector.b.c(TypeToken.this.l())).c(new Predicate() { // from class: iy2
                public final boolean apply(Object obj) {
                    return ((Class) obj).isInterface();
                }
            }).i();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeSet T0() {
            return this;
        }
    }

    public /* synthetic */ TypeToken(Type type, AnonymousClass1 anonymousClass1) {
        this(type);
    }

    public TypeToken(Type type) {
        this.a = (Type) Preconditions.r(type);
    }
}
