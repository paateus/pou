package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Multiset;
import com.google.common.collect.Sets;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import defpackage.nl3;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class Multisets {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.Multisets$1, reason: invalid class name */
    class AnonymousClass1 extends ViewMultiset<Object> {
        public final /* synthetic */ Multiset c;
        public final /* synthetic */ Multiset d;

        @Override // com.google.common.collect.AbstractMultiset
        public Set c() {
            return Sets.p(this.c.n(), this.d.n());
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public boolean contains(Object obj) {
            return this.c.contains(obj) || this.d.contains(obj);
        }

        @Override // com.google.common.collect.AbstractMultiset
        public Iterator f() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractMultiset
        public Iterator g() {
            final Iterator it = this.c.entrySet().iterator();
            final Iterator it2 = this.d.entrySet().iterator();
            return new AbstractIterator<Multiset.Entry<Object>>() { // from class: com.google.common.collect.Multisets.1.1
                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: e, reason: merged with bridge method [inline-methods] */
                public Multiset.Entry b() {
                    if (it.hasNext()) {
                        Multiset.Entry entry = (Multiset.Entry) it.next();
                        Object objA = entry.a();
                        return Multisets.h(objA, Math.max(entry.getCount(), AnonymousClass1.this.d.j0(objA)));
                    }
                    while (it2.hasNext()) {
                        Multiset.Entry entry2 = (Multiset.Entry) it2.next();
                        Object objA2 = entry2.a();
                        if (!AnonymousClass1.this.c.contains(objA2)) {
                            return Multisets.h(objA2, entry2.getCount());
                        }
                    }
                    return (Multiset.Entry) c();
                }
            };
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.c.isEmpty() && this.d.isEmpty();
        }

        @Override // com.google.common.collect.Multiset
        public int j0(Object obj) {
            return Math.max(this.c.j0(obj), this.d.j0(obj));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.Multisets$2, reason: invalid class name */
    class AnonymousClass2 extends ViewMultiset<Object> {
        public final /* synthetic */ Multiset c;
        public final /* synthetic */ Multiset d;

        @Override // com.google.common.collect.AbstractMultiset
        public Set c() {
            return Sets.g(this.c.n(), this.d.n());
        }

        @Override // com.google.common.collect.AbstractMultiset
        public Iterator f() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractMultiset
        public Iterator g() {
            final Iterator it = this.c.entrySet().iterator();
            return new AbstractIterator<Multiset.Entry<Object>>() { // from class: com.google.common.collect.Multisets.2.1
                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: e, reason: merged with bridge method [inline-methods] */
                public Multiset.Entry b() {
                    while (it.hasNext()) {
                        Multiset.Entry entry = (Multiset.Entry) it.next();
                        Object objA = entry.a();
                        int iMin = Math.min(entry.getCount(), AnonymousClass2.this.d.j0(objA));
                        if (iMin > 0) {
                            return Multisets.h(objA, iMin);
                        }
                    }
                    return (Multiset.Entry) c();
                }
            };
        }

        @Override // com.google.common.collect.Multiset
        public int j0(Object obj) {
            int iJ0 = this.c.j0(obj);
            if (iJ0 == 0) {
                return 0;
            }
            return Math.min(iJ0, this.d.j0(obj));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.Multisets$3, reason: invalid class name */
    class AnonymousClass3 extends ViewMultiset<Object> {
        public final /* synthetic */ Multiset c;
        public final /* synthetic */ Multiset d;

        @Override // com.google.common.collect.AbstractMultiset
        public Set c() {
            return Sets.p(this.c.n(), this.d.n());
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public boolean contains(Object obj) {
            return this.c.contains(obj) || this.d.contains(obj);
        }

        @Override // com.google.common.collect.AbstractMultiset
        public Iterator f() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractMultiset
        public Iterator g() {
            final Iterator it = this.c.entrySet().iterator();
            final Iterator it2 = this.d.entrySet().iterator();
            return new AbstractIterator<Multiset.Entry<Object>>() { // from class: com.google.common.collect.Multisets.3.1
                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: e, reason: merged with bridge method [inline-methods] */
                public Multiset.Entry b() {
                    if (it.hasNext()) {
                        Multiset.Entry entry = (Multiset.Entry) it.next();
                        Object objA = entry.a();
                        return Multisets.h(objA, entry.getCount() + AnonymousClass3.this.d.j0(objA));
                    }
                    while (it2.hasNext()) {
                        Multiset.Entry entry2 = (Multiset.Entry) it2.next();
                        Object objA2 = entry2.a();
                        if (!AnonymousClass3.this.c.contains(objA2)) {
                            return Multisets.h(objA2, entry2.getCount());
                        }
                    }
                    return (Multiset.Entry) c();
                }
            };
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.c.isEmpty() && this.d.isEmpty();
        }

        @Override // com.google.common.collect.Multiset
        public int j0(Object obj) {
            return this.c.j0(obj) + this.d.j0(obj);
        }

        @Override // com.google.common.collect.Multisets.ViewMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public int size() {
            return IntMath.i(this.c.size(), this.d.size());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.Multisets$4, reason: invalid class name */
    class AnonymousClass4 extends ViewMultiset<Object> {
        public final /* synthetic */ Multiset c;
        public final /* synthetic */ Multiset d;

        @Override // com.google.common.collect.Multisets.ViewMultiset, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multisets.ViewMultiset, com.google.common.collect.AbstractMultiset
        public int e() {
            return Iterators.H(g());
        }

        @Override // com.google.common.collect.AbstractMultiset
        public Iterator f() {
            final Iterator it = this.c.entrySet().iterator();
            return new AbstractIterator<Object>() { // from class: com.google.common.collect.Multisets.4.1
                @Override // com.google.common.collect.AbstractIterator
                public Object b() {
                    while (it.hasNext()) {
                        Multiset.Entry entry = (Multiset.Entry) it.next();
                        Object objA = entry.a();
                        if (entry.getCount() > AnonymousClass4.this.d.j0(objA)) {
                            return objA;
                        }
                    }
                    return c();
                }
            };
        }

        @Override // com.google.common.collect.AbstractMultiset
        public Iterator g() {
            final Iterator it = this.c.entrySet().iterator();
            return new AbstractIterator<Multiset.Entry<Object>>() { // from class: com.google.common.collect.Multisets.4.2
                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: e, reason: merged with bridge method [inline-methods] */
                public Multiset.Entry b() {
                    while (it.hasNext()) {
                        Multiset.Entry entry = (Multiset.Entry) it.next();
                        Object objA = entry.a();
                        int count = entry.getCount() - AnonymousClass4.this.d.j0(objA);
                        if (count > 0) {
                            return Multisets.h(objA, count);
                        }
                    }
                    return (Multiset.Entry) c();
                }
            };
        }

        @Override // com.google.common.collect.Multiset
        public int j0(Object obj) {
            int iJ0 = this.c.j0(obj);
            if (iJ0 == 0) {
                return 0;
            }
            return Math.max(0, iJ0 - this.d.j0(obj));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class AbstractEntry<E> implements Multiset.Entry<E> {
        public boolean equals(Object obj) {
            if (obj instanceof Multiset.Entry) {
                Multiset.Entry entry = (Multiset.Entry) obj;
                if (getCount() == entry.getCount() && Objects.a(a(), entry.a())) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Object objA = a();
            return getCount() ^ (objA == null ? 0 : objA.hashCode());
        }

        @Override // com.google.common.collect.Multiset.Entry
        public String toString() {
            String strValueOf = String.valueOf(a());
            int count = getCount();
            if (count == 1) {
                return strValueOf;
            }
            return strValueOf + " x " + count;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class DecreasingCount implements Comparator<Multiset.Entry<?>> {
        public static final DecreasingCount a = new DecreasingCount();

        private DecreasingCount() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Multiset.Entry entry, Multiset.Entry entry2) {
            return entry2.getCount() - entry.getCount();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class ElementSet<E> extends Sets.ImprovedAbstractSet<E> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            f().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return f().contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return f().containsAll(collection);
        }

        public abstract Multiset f();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return f().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return f().t(obj, Integer.MAX_VALUE) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return f().entrySet().size();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class EntrySet<E> extends Sets.ImprovedAbstractSet<Multiset.Entry<E>> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            f().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Multiset.Entry) {
                Multiset.Entry entry = (Multiset.Entry) obj;
                if (entry.getCount() > 0 && f().j0(entry.a()) == entry.getCount()) {
                    return true;
                }
            }
            return false;
        }

        public abstract Multiset f();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof Multiset.Entry) {
                Multiset.Entry entry = (Multiset.Entry) obj;
                Object objA = entry.a();
                int count = entry.getCount();
                if (count != 0) {
                    return f().Q(objA, count, 0);
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class FilteredMultiset<E> extends ViewMultiset<E> {
        public final Multiset c;
        public final Predicate d;

        public FilteredMultiset(Multiset multiset, Predicate predicate) {
            super(null);
            this.c = (Multiset) Preconditions.r(multiset);
            this.d = (Predicate) Preconditions.r(predicate);
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        public int A(Object obj, int i) {
            Preconditions.m(this.d.apply(obj), "Element %s does not match predicate %s", obj, this.d);
            return this.c.A(obj, i);
        }

        @Override // com.google.common.collect.AbstractMultiset
        public Set c() {
            return Sets.d(this.c.n(), this.d);
        }

        @Override // com.google.common.collect.AbstractMultiset
        public Set d() {
            return Sets.d(this.c.entrySet(), new Predicate<Multiset.Entry<E>>() { // from class: com.google.common.collect.Multisets.FilteredMultiset.1
                @Override // com.google.common.base.Predicate
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public boolean apply(Multiset.Entry entry) {
                    return FilteredMultiset.this.d.apply(entry.a());
                }
            });
        }

        @Override // com.google.common.collect.AbstractMultiset
        public Iterator f() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractMultiset
        public Iterator g() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.Multisets.ViewMultiset, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public UnmodifiableIterator iterator() {
            return Iterators.p(this.c.iterator(), this.d);
        }

        @Override // com.google.common.collect.Multiset
        public int j0(Object obj) {
            int iJ0 = this.c.j0(obj);
            if (iJ0 <= 0 || !this.d.apply(obj)) {
                return 0;
            }
            return iJ0;
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        public int t(Object obj, int i) {
            CollectPreconditions.b(i, "occurrences");
            if (i == 0) {
                return j0(obj);
            }
            if (contains(obj)) {
                return this.c.t(obj, i);
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class ImmutableEntry<E> extends AbstractEntry<E> implements Serializable {
        private static final long serialVersionUID = 0;
        public final Object a;
        public final int b;

        public ImmutableEntry(Object obj, int i) {
            this.a = obj;
            this.b = i;
            CollectPreconditions.b(i, "count");
        }

        @Override // com.google.common.collect.Multiset.Entry
        public final Object a() {
            return this.a;
        }

        @Override // com.google.common.collect.Multiset.Entry
        public final int getCount() {
            return this.b;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class MultisetIteratorImpl<E> implements Iterator<E> {
        public final Multiset a;
        public final Iterator b;
        public Multiset.Entry c;
        public int d;
        public int e;
        public boolean f;

        public MultisetIteratorImpl(Multiset multiset, Iterator it) {
            this.a = multiset;
            this.b = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.d > 0 || this.b.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                nl3.a();
                return null;
            }
            if (this.d == 0) {
                Multiset.Entry entry = (Multiset.Entry) this.b.next();
                this.c = entry;
                int count = entry.getCount();
                this.d = count;
                this.e = count;
            }
            this.d--;
            this.f = true;
            Multiset.Entry entry2 = this.c;
            java.util.Objects.requireNonNull(entry2);
            return entry2.a();
        }

        @Override // java.util.Iterator
        public void remove() {
            CollectPreconditions.e(this.f);
            if (this.e == 1) {
                this.b.remove();
            } else {
                Multiset multiset = this.a;
                Multiset.Entry entry = this.c;
                java.util.Objects.requireNonNull(entry);
                multiset.remove(entry.a());
            }
            this.e--;
            this.f = false;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class UnmodifiableMultiset<E> extends ForwardingMultiset<E> implements Serializable {
        private static final long serialVersionUID = 0;
        public final Multiset a;
        public transient Set b;
        public transient Set c;

        public UnmodifiableMultiset(Multiset multiset) {
            this.a = multiset;
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public int A(Object obj, int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public int M(Object obj, int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public boolean Q(Object obj, int i, int i2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.ForwardingCollection
        /* renamed from: Q0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Multiset P0() {
            return this.a;
        }

        public Set R0() {
            return Collections.unmodifiableSet(this.a.n());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public Set entrySet() {
            Set set = this.c;
            if (set != null) {
                return set;
            }
            Set setUnmodifiableSet = Collections.unmodifiableSet(this.a.entrySet());
            this.c = setUnmodifiableSet;
            return setUnmodifiableSet;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return Iterators.K(this.a.iterator());
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public Set n() {
            Set set = this.b;
            if (set != null) {
                return set;
            }
            Set setR0 = R0();
            this.b = setR0;
            return setR0;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public int t(Object obj, int i) {
            throw new UnsupportedOperationException();
        }
    }

    private Multisets() {
    }

    public static boolean a(Multiset multiset, AbstractMapBasedMultiset abstractMapBasedMultiset) {
        if (abstractMapBasedMultiset.isEmpty()) {
            return false;
        }
        abstractMapBasedMultiset.h(multiset);
        return true;
    }

    public static boolean b(Multiset multiset, Multiset multiset2) {
        if (multiset2 instanceof AbstractMapBasedMultiset) {
            return a(multiset, (AbstractMapBasedMultiset) multiset2);
        }
        if (multiset2.isEmpty()) {
            return false;
        }
        for (Multiset.Entry entry : multiset2.entrySet()) {
            multiset.A(entry.a(), entry.getCount());
        }
        return true;
    }

    public static boolean c(Multiset multiset, Collection collection) {
        Preconditions.r(multiset);
        Preconditions.r(collection);
        if (collection instanceof Multiset) {
            return b(multiset, d(collection));
        }
        if (collection.isEmpty()) {
            return false;
        }
        return Iterators.a(multiset, collection.iterator());
    }

    public static Multiset d(Iterable iterable) {
        return (Multiset) iterable;
    }

    public static Iterator e(Iterator it) {
        return new TransformedIterator<Multiset.Entry<Object>, Object>(it) { // from class: com.google.common.collect.Multisets.5
            @Override // com.google.common.collect.TransformedIterator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object a(Multiset.Entry entry) {
                return entry.a();
            }
        };
    }

    public static boolean f(Multiset multiset, Object obj) {
        if (obj == multiset) {
            return true;
        }
        if (obj instanceof Multiset) {
            Multiset multiset2 = (Multiset) obj;
            if (multiset.size() == multiset2.size() && multiset.entrySet().size() == multiset2.entrySet().size()) {
                for (Multiset.Entry entry : multiset2.entrySet()) {
                    if (multiset.j0(entry.a()) != entry.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static Multiset g(Multiset multiset, Predicate predicate) {
        if (!(multiset instanceof FilteredMultiset)) {
            return new FilteredMultiset(multiset, predicate);
        }
        FilteredMultiset filteredMultiset = (FilteredMultiset) multiset;
        return new FilteredMultiset(filteredMultiset.c, Predicates.c(filteredMultiset.d, predicate));
    }

    public static Multiset.Entry h(Object obj, int i) {
        return new ImmutableEntry(obj, i);
    }

    public static int i(Iterable iterable) {
        if (iterable instanceof Multiset) {
            return ((Multiset) iterable).n().size();
        }
        return 11;
    }

    public static Iterator j(Multiset multiset) {
        return new MultisetIteratorImpl(multiset, multiset.entrySet().iterator());
    }

    public static int k(Multiset multiset) {
        long count = 0;
        while (multiset.entrySet().iterator().hasNext()) {
            count += ((Multiset.Entry) r4.next()).getCount();
        }
        return Ints.k(count);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean l(Multiset multiset, Collection collection) {
        if (collection instanceof Multiset) {
            collection = ((Multiset) collection).n();
        }
        return multiset.n().removeAll(collection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean m(Multiset multiset, Collection collection) {
        Preconditions.r(collection);
        if (collection instanceof Multiset) {
            collection = ((Multiset) collection).n();
        }
        return multiset.n().retainAll(collection);
    }

    public static int n(Multiset multiset, Object obj, int i) {
        CollectPreconditions.b(i, "count");
        int iJ0 = multiset.j0(obj);
        int i2 = i - iJ0;
        if (i2 > 0) {
            multiset.A(obj, i2);
            return iJ0;
        }
        if (i2 < 0) {
            multiset.t(obj, -i2);
        }
        return iJ0;
    }

    public static boolean o(Multiset multiset, Object obj, int i, int i2) {
        CollectPreconditions.b(i, "oldCount");
        CollectPreconditions.b(i2, "newCount");
        if (multiset.j0(obj) != i) {
            return false;
        }
        multiset.M(obj, i2);
        return true;
    }

    public static Multiset p(Multiset multiset) {
        return ((multiset instanceof UnmodifiableMultiset) || (multiset instanceof ImmutableMultiset)) ? multiset : new UnmodifiableMultiset((Multiset) Preconditions.r(multiset));
    }

    public static SortedMultiset q(SortedMultiset sortedMultiset) {
        return new UnmodifiableSortedMultiset((SortedMultiset) Preconditions.r(sortedMultiset));
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class ViewMultiset<E> extends AbstractMultiset<E> {
        private ViewMultiset() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            n().clear();
        }

        @Override // com.google.common.collect.AbstractMultiset
        public int e() {
            return n().size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
        public Iterator iterator() {
            return Multisets.j(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public int size() {
            return Multisets.k(this);
        }

        public /* synthetic */ ViewMultiset(AnonymousClass1 anonymousClass1) {
            this();
        }
    }
}
