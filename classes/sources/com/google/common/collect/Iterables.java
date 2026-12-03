package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import defpackage.si0;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class Iterables {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.Iterables$1, reason: invalid class name */
    class AnonymousClass1 extends FluentIterable<Object> {
        public final /* synthetic */ Iterable b;

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return Iterators.k(this.b);
        }

        @Override // com.google.common.collect.FluentIterable
        public String toString() {
            return this.b.toString() + " (cycled)";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.Iterables$2, reason: invalid class name */
    class AnonymousClass2 extends FluentIterable<List<Object>> {
        public final /* synthetic */ Iterable b;
        public final /* synthetic */ int c;

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return Iterators.z(this.b.iterator(), this.c);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.Iterables$3, reason: invalid class name */
    class AnonymousClass3 extends FluentIterable<List<Object>> {
        public final /* synthetic */ Iterable b;
        public final /* synthetic */ int c;

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return Iterators.y(this.b.iterator(), this.c);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.Iterables$7, reason: invalid class name */
    class AnonymousClass7 extends FluentIterable<Object> {
        public final /* synthetic */ Iterable b;
        public final /* synthetic */ int c;

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return Iterators.w(this.b.iterator(), this.c);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.Iterables$8, reason: invalid class name */
    class AnonymousClass8 extends FluentIterable<Object> {
        public final /* synthetic */ Iterable b;

        @Override // java.lang.Iterable
        public Iterator iterator() {
            Iterable iterable = this.b;
            return iterable instanceof Queue ? new ConsumingQueueIterator((Queue) iterable) : Iterators.i(iterable.iterator());
        }

        @Override // com.google.common.collect.FluentIterable
        public String toString() {
            return "Iterables.consumingIterable(...)";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.Iterables$9, reason: invalid class name */
    class AnonymousClass9 extends FluentIterable<Object> {
        public final /* synthetic */ Iterable b;
        public final /* synthetic */ Comparator c;

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return Iterators.x(Iterables.r(this.b, new si0()), this.c);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class UnmodifiableIterable<T> extends FluentIterable<T> {
        public final Iterable b;

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return Iterators.K(this.b.iterator());
        }

        @Override // com.google.common.collect.FluentIterable
        public String toString() {
            return this.b.toString();
        }
    }

    private Iterables() {
    }

    public static boolean a(Collection collection, Iterable iterable) {
        return iterable instanceof Collection ? collection.addAll((Collection) iterable) : Iterators.a(collection, ((Iterable) Preconditions.r(iterable)).iterator());
    }

    public static boolean b(Iterable iterable, Predicate predicate) {
        return Iterators.c(iterable.iterator(), predicate);
    }

    public static Collection c(Iterable iterable) {
        return iterable instanceof Collection ? (Collection) iterable : Lists.j(iterable.iterator());
    }

    public static Iterable d(Iterable iterable, Iterable iterable2) {
        return FluentIterable.a(iterable, iterable2);
    }

    public static Iterable e(final Iterable iterable, final Predicate predicate) {
        Preconditions.r(iterable);
        Preconditions.r(predicate);
        return new FluentIterable<Object>() { // from class: com.google.common.collect.Iterables.4
            @Override // java.lang.Iterable
            public Iterator iterator() {
                return Iterators.p(iterable.iterator(), predicate);
            }
        };
    }

    public static Iterable f(Iterable iterable, Class cls) {
        Preconditions.r(iterable);
        Preconditions.r(cls);
        return e(iterable, Predicates.h(cls));
    }

    public static Object g(Iterable iterable, Predicate predicate, Object obj) {
        return Iterators.r(iterable.iterator(), predicate, obj);
    }

    public static Object h(Iterable iterable, Object obj) {
        return Iterators.u(iterable.iterator(), obj);
    }

    public static Object i(Iterable iterable, Predicate predicate) {
        Preconditions.r(predicate);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (predicate.apply(next)) {
                it.remove();
                return next;
            }
        }
        return null;
    }

    public static boolean j(Iterable iterable, Predicate predicate) {
        return ((iterable instanceof RandomAccess) && (iterable instanceof List)) ? k((List) iterable, (Predicate) Preconditions.r(predicate)) : Iterators.E(iterable.iterator(), predicate);
    }

    public static boolean k(List list, Predicate predicate) {
        int i = 0;
        int i2 = 0;
        while (i < list.size()) {
            Object obj = list.get(i);
            if (!predicate.apply(obj)) {
                if (i > i2) {
                    try {
                        list.set(i2, obj);
                    } catch (IllegalArgumentException unused) {
                        m(list, predicate, i2, i);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        m(list, predicate, i2, i);
                        return true;
                    }
                }
                i2++;
            }
            i++;
        }
        list.subList(i2, list.size()).clear();
        return i != i2;
    }

    public static Iterable l(final Iterable iterable, final int i) {
        Preconditions.r(iterable);
        Preconditions.e(i >= 0, "number to skip cannot be negative");
        return new FluentIterable<Object>() { // from class: com.google.common.collect.Iterables.6
            @Override // java.lang.Iterable
            public Iterator iterator() {
                Iterable iterable2 = iterable;
                if (iterable2 instanceof List) {
                    List list = (List) iterable2;
                    return list.subList(Math.min(list.size(), i), list.size()).iterator();
                }
                final Iterator it = iterable2.iterator();
                Iterators.b(it, i);
                return new Iterator<Object>(this) { // from class: com.google.common.collect.Iterables.6.1
                    public boolean a = true;

                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return it.hasNext();
                    }

                    @Override // java.util.Iterator
                    public Object next() {
                        Object next = it.next();
                        this.a = false;
                        return next;
                    }

                    @Override // java.util.Iterator
                    public void remove() {
                        CollectPreconditions.e(!this.a);
                        it.remove();
                    }
                };
            }
        };
    }

    public static void m(List list, Predicate predicate, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (predicate.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }

    public static Object[] n(Iterable iterable) {
        return c(iterable).toArray();
    }

    public static Object[] o(Iterable iterable, Class cls) {
        return p(iterable, ObjectArrays.f(cls, 0));
    }

    public static Object[] p(Iterable iterable, Object[] objArr) {
        return c(iterable).toArray(objArr);
    }

    public static String q(Iterable iterable) {
        return Iterators.I(iterable.iterator());
    }

    public static Iterable r(final Iterable iterable, final Function function) {
        Preconditions.r(iterable);
        Preconditions.r(function);
        return new FluentIterable<Object>() { // from class: com.google.common.collect.Iterables.5
            @Override // java.lang.Iterable
            public Iterator iterator() {
                return Iterators.J(iterable.iterator(), function);
            }
        };
    }
}
