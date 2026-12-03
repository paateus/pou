package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import defpackage.si0;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class FluentIterable<E> implements Iterable<E> {
    public final Optional a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.FluentIterable$2, reason: invalid class name */
    class AnonymousClass2 extends FluentIterable<Object> {
        public final /* synthetic */ Iterable b;

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return Iterators.f(Iterators.J(this.b.iterator(), new si0()));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class FromIterableFunction<E> implements Function<Iterable<E>, FluentIterable<E>> {
        private FromIterableFunction() {
        }

        @Override // com.google.common.base.Function
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FluentIterable apply(Iterable iterable) {
            return FluentIterable.f(iterable);
        }
    }

    public FluentIterable() {
        this.a = Optional.a();
    }

    public static FluentIterable a(Iterable iterable, Iterable iterable2) {
        return b(iterable, iterable2);
    }

    public static FluentIterable b(final Iterable... iterableArr) {
        for (Iterable iterable : iterableArr) {
            Preconditions.r(iterable);
        }
        return new FluentIterable<Object>() { // from class: com.google.common.collect.FluentIterable.3
            @Override // java.lang.Iterable
            public Iterator iterator() {
                return Iterators.f(new AbstractIndexedListIterator<Iterator<Object>>(iterableArr.length) { // from class: com.google.common.collect.FluentIterable.3.1
                    @Override // com.google.common.collect.AbstractIndexedListIterator
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public Iterator a(int i) {
                        return iterableArr[i].iterator();
                    }
                });
            }
        };
    }

    public static FluentIterable f(final Iterable iterable) {
        return iterable instanceof FluentIterable ? (FluentIterable) iterable : new FluentIterable<Object>(iterable) { // from class: com.google.common.collect.FluentIterable.1
            @Override // java.lang.Iterable
            public Iterator iterator() {
                return iterable.iterator();
            }
        };
    }

    public final FluentIterable c(Predicate predicate) {
        return f(Iterables.e(g(), predicate));
    }

    public final FluentIterable d(Class cls) {
        return f(Iterables.f(g(), cls));
    }

    public final Optional e() {
        Iterator it = g().iterator();
        return it.hasNext() ? Optional.d(it.next()) : Optional.a();
    }

    public final Iterable g() {
        return (Iterable) this.a.e(this);
    }

    public final Object[] h(Class cls) {
        return Iterables.o(g(), cls);
    }

    public final ImmutableSet i() {
        return ImmutableSet.v(g());
    }

    public String toString() {
        return Iterables.q(g());
    }

    public FluentIterable(Iterable iterable) {
        this.a = Optional.d(iterable);
    }
}
