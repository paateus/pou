package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.SortedLists;
import com.google.common.primitives.Ints;
import defpackage.nl3;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class ImmutableRangeSet<C extends Comparable> extends AbstractRangeSet<C> implements Serializable {
    public static final ImmutableRangeSet b = new ImmutableRangeSet(ImmutableList.B());
    public static final ImmutableRangeSet c = new ImmutableRangeSet(ImmutableList.C(Range.a()));
    public final transient ImmutableList a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class AsSet extends ImmutableSortedSet<C> {
        public final DiscreteDomain e;
        public transient Integer f;

        public AsSet(DiscreteDomain discreteDomain) {
            super(Ordering.e());
            this.e = discreteDomain;
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use SerializedForm");
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        public ImmutableSortedSet L() {
            return new DescendingImmutableSortedSet(this);
        }

        @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
        /* renamed from: N */
        public UnmodifiableIterator descendingIterator() {
            return new AbstractIterator<C>() { // from class: com.google.common.collect.ImmutableRangeSet.AsSet.2
                public final Iterator c;
                public Iterator d = Iterators.m();

                {
                    this.c = ImmutableRangeSet.this.a.F().iterator();
                }

                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: e, reason: merged with bridge method [inline-methods] */
                public Comparable b() {
                    while (!this.d.hasNext()) {
                        if (!this.c.hasNext()) {
                            return (Comparable) c();
                        }
                        this.d = ContiguousSet.f0((Range) this.c.next(), AsSet.this.e).descendingIterator();
                    }
                    return (Comparable) this.d.next();
                }
            };
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                return ImmutableRangeSet.this.b((Comparable) obj);
            } catch (ClassCastException unused) {
                return false;
            }
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        /* renamed from: g0, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedSet U(Comparable comparable, boolean z) {
            return h0(Range.y(comparable, BoundType.e(z)));
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean h() {
            return ImmutableRangeSet.this.a.h();
        }

        public ImmutableSortedSet h0(Range range) {
            return ImmutableRangeSet.this.l(range).g(this.e);
        }

        @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        /* renamed from: i */
        public UnmodifiableIterator iterator() {
            return new AbstractIterator<C>() { // from class: com.google.common.collect.ImmutableRangeSet.AsSet.1
                public final Iterator c;
                public Iterator d = Iterators.m();

                {
                    this.c = ImmutableRangeSet.this.a.iterator();
                }

                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: e, reason: merged with bridge method [inline-methods] */
                public Comparable b() {
                    while (!this.d.hasNext()) {
                        if (!this.c.hasNext()) {
                            return (Comparable) c();
                        }
                        this.d = ContiguousSet.f0((Range) this.c.next(), AsSet.this.e).iterator();
                    }
                    return (Comparable) this.d.next();
                }
            };
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        /* renamed from: i0, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedSet Y(Comparable comparable, boolean z, Comparable comparable2, boolean z2) {
            return (z || z2 || Range.f(comparable, comparable2) != 0) ? h0(Range.v(comparable, BoundType.e(z), comparable2, BoundType.e(z2))) : ImmutableSortedSet.V();
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        /* renamed from: k0, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedSet b0(Comparable comparable, boolean z) {
            return h0(Range.i(comparable, BoundType.e(z)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Integer numValueOf = this.f;
            if (numValueOf == null) {
                UnmodifiableIterator it = ImmutableRangeSet.this.a.iterator();
                long size = 0;
                while (it.hasNext()) {
                    size += ContiguousSet.f0((Range) it.next(), this.e).size();
                    if (size >= 2147483647L) {
                        break;
                    }
                }
                numValueOf = Integer.valueOf(Ints.k(size));
                this.f = numValueOf;
            }
            return numValueOf.intValue();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return ImmutableRangeSet.this.a.toString();
        }

        @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return new AsSetSerializedForm(ImmutableRangeSet.this.a, this.e);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class AsSetSerializedForm<C extends Comparable> implements Serializable {
        public final ImmutableList a;
        public final DiscreteDomain b;

        public AsSetSerializedForm(ImmutableList immutableList, DiscreteDomain discreteDomain) {
            this.a = immutableList;
            this.b = discreteDomain;
        }

        public Object readResolve() {
            return new ImmutableRangeSet(this.a).g(this.b);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder<C extends Comparable<?>> {
        public final List a = Lists.h();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class ComplementRanges extends ImmutableList<Range<C>> {
        public final boolean c;
        public final boolean d;
        public final int e;
        public final /* synthetic */ ImmutableRangeSet f;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        /* renamed from: K, reason: merged with bridge method [inline-methods] */
        public Range get(int i) {
            Preconditions.p(i, this.e);
            return Range.h(this.c ? i == 0 ? Cut.f() : ((Range) this.f.a.get(i - 1)).b : ((Range) this.f.a.get(i)).b, (this.d && i == this.e + (-1)) ? Cut.d() : ((Range) this.f.a.get(i + (!this.c ? 1 : 0))).a);
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean h() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.e;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SerializedForm<C extends Comparable> implements Serializable {
        public final ImmutableList a;

        public SerializedForm(ImmutableList immutableList) {
            this.a = immutableList;
        }

        public Object readResolve() {
            return this.a.isEmpty() ? ImmutableRangeSet.j() : this.a.equals(ImmutableList.C(Range.a())) ? ImmutableRangeSet.e() : new ImmutableRangeSet(this.a);
        }
    }

    public ImmutableRangeSet(ImmutableList immutableList) {
        this.a = immutableList;
    }

    public static ImmutableRangeSet e() {
        return c;
    }

    public static ImmutableRangeSet j() {
        return b;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.AbstractRangeSet
    public /* bridge */ /* synthetic */ boolean b(Comparable comparable) {
        return super.b(comparable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractRangeSet
    public Range c(Comparable comparable) {
        int iB = SortedLists.b(this.a, Range.r(), Cut.i(comparable), Ordering.e(), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if (iB != -1) {
            Range range = (Range) this.a.get(iB);
            if (range.g(comparable)) {
                return range;
            }
        }
        return null;
    }

    @Override // com.google.common.collect.AbstractRangeSet
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.RangeSet
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public ImmutableSet a() {
        return this.a.isEmpty() ? ImmutableSet.C() : new RegularImmutableSortedSet(this.a, Range.w());
    }

    public ImmutableSortedSet g(DiscreteDomain discreteDomain) {
        Preconditions.r(discreteDomain);
        if (i()) {
            return ImmutableSortedSet.V();
        }
        Range rangeE = k().e(discreteDomain);
        if (!rangeE.l()) {
            kn.a("Neither the DiscreteDomain nor this range set are bounded below");
            return null;
        }
        if (!rangeE.m()) {
            try {
                discreteDomain.b();
            } catch (NoSuchElementException unused) {
                kn.a("Neither the DiscreteDomain nor this range set are bounded above");
                return null;
            }
        }
        return new AsSet(discreteDomain);
    }

    public final ImmutableList h(final Range range) {
        if (this.a.isEmpty() || range.p()) {
            return ImmutableList.B();
        }
        if (range.j(k())) {
            return this.a;
        }
        final int iA = range.l() ? SortedLists.a(this.a, Range.z(), range.a, SortedLists.KeyPresentBehavior.FIRST_AFTER, SortedLists.KeyAbsentBehavior.NEXT_HIGHER) : 0;
        boolean zM = range.m();
        ImmutableList immutableList = this.a;
        final int iA2 = (zM ? SortedLists.a(immutableList, Range.r(), range.b, SortedLists.KeyPresentBehavior.FIRST_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_HIGHER) : immutableList.size()) - iA;
        return iA2 == 0 ? ImmutableList.B() : new ImmutableList<Range<C>>() { // from class: com.google.common.collect.ImmutableRangeSet.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.List
            /* renamed from: K, reason: merged with bridge method [inline-methods] */
            public Range get(int i) {
                Preconditions.p(i, iA2);
                return (i == 0 || i == iA2 + (-1)) ? ((Range) ImmutableRangeSet.this.a.get(i + iA)).n(range) : (Range) ImmutableRangeSet.this.a.get(i + iA);
            }

            @Override // com.google.common.collect.ImmutableCollection
            public boolean h() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return iA2;
            }
        };
    }

    public boolean i() {
        return this.a.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Range k() {
        if (this.a.isEmpty()) {
            nl3.a();
            return null;
        }
        return Range.h(((Range) this.a.get(0)).a, ((Range) this.a.get(r2.size() - 1)).b);
    }

    public ImmutableRangeSet l(Range range) {
        if (!i()) {
            Range rangeK = k();
            if (range.j(rangeK)) {
                return this;
            }
            if (range.o(rangeK)) {
                return new ImmutableRangeSet(h(range));
            }
        }
        return j();
    }

    public Object writeReplace() {
        return new SerializedForm(this.a);
    }
}
