package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public class TreeRangeSet<C extends Comparable<?>> extends AbstractRangeSet<C> implements Serializable {
    public final NavigableMap a;
    public transient Set b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class AsRanges extends ForwardingCollection<Range<C>> implements Set<Range<C>> {
        public final Collection a;

        public AsRanges(TreeRangeSet treeRangeSet, Collection collection) {
            this.a = collection;
        }

        @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* renamed from: P0 */
        public Collection O0() {
            return this.a;
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return Sets.b(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return Sets.f(this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class Complement extends TreeRangeSet<C> {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ComplementRangesByLowerBound<C extends Comparable<?>> extends AbstractNavigableMap<Cut<C>, Range<C>> {
        public final NavigableMap a;
        public final NavigableMap b;
        public final Range c;

        public ComplementRangesByLowerBound(NavigableMap navigableMap, Range range) {
            this.a = navigableMap;
            this.b = new RangesByUpperBound(navigableMap);
            this.c = range;
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        public Iterator a() {
            Collection collectionValues;
            Cut cutF;
            boolean zL = this.c.l();
            NavigableMap navigableMap = this.b;
            if (zL) {
                collectionValues = navigableMap.tailMap((Cut) this.c.t(), this.c.s() == BoundType.CLOSED).values();
            } else {
                collectionValues = navigableMap.values();
            }
            PeekingIterator peekingIteratorB = Iterators.B(collectionValues.iterator());
            if (this.c.g(Cut.f()) && (!peekingIteratorB.hasNext() || ((Range) peekingIteratorB.peek()).a != Cut.f())) {
                cutF = Cut.f();
            } else {
                if (!peekingIteratorB.hasNext()) {
                    return Iterators.m();
                }
                cutF = ((Range) peekingIteratorB.next()).b;
            }
            return new AbstractIterator<Map.Entry<Cut<C>, Range<C>>>(cutF, peekingIteratorB) { // from class: com.google.common.collect.TreeRangeSet.ComplementRangesByLowerBound.1
                public Cut c;
                public final /* synthetic */ Cut d;
                public final /* synthetic */ PeekingIterator e;

                {
                    this.d = cutF;
                    this.e = peekingIteratorB;
                    this.c = cutF;
                }

                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: e, reason: merged with bridge method [inline-methods] */
                public Map.Entry b() {
                    Range rangeH;
                    if (ComplementRangesByLowerBound.this.c.b.r(this.c) || this.c == Cut.d()) {
                        return (Map.Entry) c();
                    }
                    if (this.e.hasNext()) {
                        Range range = (Range) this.e.next();
                        rangeH = Range.h(this.c, range.a);
                        this.c = range.b;
                    } else {
                        rangeH = Range.h(this.c, Cut.d());
                        this.c = Cut.d();
                    }
                    return Maps.t(rangeH.a, rangeH);
                }
            };
        }

        @Override // com.google.common.collect.AbstractNavigableMap
        public Iterator b() {
            Cut cut;
            PeekingIterator peekingIteratorB = Iterators.B(this.b.headMap(this.c.m() ? (Cut) this.c.B() : Cut.d(), this.c.m() && this.c.A() == BoundType.CLOSED).descendingMap().values().iterator());
            if (peekingIteratorB.hasNext()) {
                cut = ((Range) peekingIteratorB.peek()).b == Cut.d() ? ((Range) peekingIteratorB.next()).a : (Cut) this.a.higherKey(((Range) peekingIteratorB.peek()).b);
            } else {
                if (!this.c.g(Cut.f()) || this.a.containsKey(Cut.f())) {
                    return Iterators.m();
                }
                cut = (Cut) this.a.higherKey(Cut.f());
            }
            return new AbstractIterator<Map.Entry<Cut<C>, Range<C>>>((Cut) MoreObjects.a(cut, Cut.d()), peekingIteratorB) { // from class: com.google.common.collect.TreeRangeSet.ComplementRangesByLowerBound.2
                public Cut c;
                public final /* synthetic */ Cut d;
                public final /* synthetic */ PeekingIterator e;

                {
                    this.d = cut;
                    this.e = peekingIteratorB;
                    this.c = cut;
                }

                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: e, reason: merged with bridge method [inline-methods] */
                public Map.Entry b() {
                    if (this.c == Cut.f()) {
                        return (Map.Entry) c();
                    }
                    if (this.e.hasNext()) {
                        Range range = (Range) this.e.next();
                        Range rangeH = Range.h(range.b, this.c);
                        this.c = range.a;
                        if (ComplementRangesByLowerBound.this.c.a.r(rangeH.a)) {
                            return Maps.t(rangeH.a, rangeH);
                        }
                    } else if (ComplementRangesByLowerBound.this.c.a.r(Cut.f())) {
                        Range rangeH2 = Range.h(Cut.f(), this.c);
                        this.c = Cut.f();
                        return Maps.t(Cut.f(), rangeH2);
                    }
                    return (Map.Entry) c();
                }
            };
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return Ordering.e();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Range get(Object obj) {
            if (obj instanceof Cut) {
                try {
                    Cut cut = (Cut) obj;
                    Map.Entry entryFirstEntry = tailMap(cut, true).firstEntry();
                    if (entryFirstEntry != null && ((Cut) entryFirstEntry.getKey()).equals(cut)) {
                        return (Range) entryFirstEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(Cut cut, boolean z) {
            return h(Range.y(cut, BoundType.e(z)));
        }

        @Override // java.util.NavigableMap
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(Cut cut, boolean z, Cut cut2, boolean z2) {
            return h(Range.v(cut, BoundType.e(z), cut2, BoundType.e(z2)));
        }

        public final NavigableMap h(Range range) {
            if (!this.c.o(range)) {
                return ImmutableSortedMap.D();
            }
            return new ComplementRangesByLowerBound(this.a, range.n(this.c));
        }

        @Override // java.util.NavigableMap
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Cut cut, boolean z) {
            return h(Range.i(cut, BoundType.e(z)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return Iterators.H(a());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class SubRangeSet extends TreeRangeSet<C> {
        public final Range c;
        public final /* synthetic */ TreeRangeSet d;

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractRangeSet
        public Range c(Comparable comparable) {
            Range rangeC;
            if (this.c.g(comparable) && (rangeC = this.d.c(comparable)) != null) {
                return rangeC.n(this.c);
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SubRangeSetRangesByLowerBound<C extends Comparable<?>> extends AbstractNavigableMap<Cut<C>, Range<C>> {
        public final Range a;
        public final Range b;
        public final NavigableMap c;
        public final NavigableMap d;

        public SubRangeSetRangesByLowerBound(Range range, Range range2, NavigableMap navigableMap) {
            this.a = (Range) Preconditions.r(range);
            this.b = (Range) Preconditions.r(range2);
            this.c = (NavigableMap) Preconditions.r(navigableMap);
            this.d = new RangesByUpperBound(navigableMap);
        }

        private NavigableMap i(Range range) {
            return !range.o(this.a) ? ImmutableSortedMap.D() : new SubRangeSetRangesByLowerBound(this.a.n(range), this.b, this.c);
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        public Iterator a() {
            final Iterator it;
            if (this.b.p()) {
                return Iterators.m();
            }
            if (this.a.b.r(this.b.a)) {
                return Iterators.m();
            }
            if (this.a.a.r(this.b.a)) {
                it = this.d.tailMap(this.b.a, false).values().iterator();
            } else {
                it = this.c.tailMap((Cut) this.a.a.p(), this.a.s() == BoundType.CLOSED).values().iterator();
            }
            final Cut cut = (Cut) Ordering.e().d(this.a.b, Cut.i(this.b.b));
            return new AbstractIterator<Map.Entry<Cut<C>, Range<C>>>() { // from class: com.google.common.collect.TreeRangeSet.SubRangeSetRangesByLowerBound.1
                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: e, reason: merged with bridge method [inline-methods] */
                public Map.Entry b() {
                    if (!it.hasNext()) {
                        return (Map.Entry) c();
                    }
                    Range range = (Range) it.next();
                    if (cut.r(range.a)) {
                        return (Map.Entry) c();
                    }
                    Range rangeN = range.n(SubRangeSetRangesByLowerBound.this.b);
                    return Maps.t(rangeN.a, rangeN);
                }
            };
        }

        @Override // com.google.common.collect.AbstractNavigableMap
        public Iterator b() {
            if (this.b.p()) {
                return Iterators.m();
            }
            Cut cut = (Cut) Ordering.e().d(this.a.b, Cut.i(this.b.b));
            final Iterator it = this.c.headMap((Cut) cut.p(), cut.v() == BoundType.CLOSED).descendingMap().values().iterator();
            return new AbstractIterator<Map.Entry<Cut<C>, Range<C>>>() { // from class: com.google.common.collect.TreeRangeSet.SubRangeSetRangesByLowerBound.2
                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: e, reason: merged with bridge method [inline-methods] */
                public Map.Entry b() {
                    if (!it.hasNext()) {
                        return (Map.Entry) c();
                    }
                    Range range = (Range) it.next();
                    if (SubRangeSetRangesByLowerBound.this.b.a.compareTo(range.b) >= 0) {
                        return (Map.Entry) c();
                    }
                    Range rangeN = range.n(SubRangeSetRangesByLowerBound.this.b);
                    return SubRangeSetRangesByLowerBound.this.a.g(rangeN.a) ? Maps.t(rangeN.a, rangeN) : (Map.Entry) c();
                }
            };
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return Ordering.e();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Range get(Object obj) {
            if (obj instanceof Cut) {
                try {
                    Cut cut = (Cut) obj;
                    if (this.a.g(cut) && cut.compareTo(this.b.a) >= 0 && cut.compareTo(this.b.b) < 0) {
                        boolean zEquals = cut.equals(this.b.a);
                        NavigableMap navigableMap = this.c;
                        if (zEquals) {
                            Range range = (Range) Maps.a0(navigableMap.floorEntry(cut));
                            if (range != null && range.b.compareTo(this.b.a) > 0) {
                                return range.n(this.b);
                            }
                        } else {
                            Range range2 = (Range) navigableMap.get(cut);
                            if (range2 != null) {
                                return range2.n(this.b);
                            }
                        }
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(Cut cut, boolean z) {
            return i(Range.y(cut, BoundType.e(z)));
        }

        @Override // java.util.NavigableMap
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(Cut cut, boolean z, Cut cut2, boolean z2) {
            return i(Range.v(cut, BoundType.e(z), cut2, BoundType.e(z2)));
        }

        @Override // java.util.NavigableMap
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Cut cut, boolean z) {
            return i(Range.i(cut, BoundType.e(z)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return Iterators.H(a());
        }
    }

    @Override // com.google.common.collect.RangeSet
    public Set a() {
        Set set = this.b;
        if (set != null) {
            return set;
        }
        AsRanges asRanges = new AsRanges(this, this.a.values());
        this.b = asRanges;
        return asRanges;
    }

    @Override // com.google.common.collect.AbstractRangeSet
    public Range c(Comparable comparable) {
        Preconditions.r(comparable);
        Map.Entry entryFloorEntry = this.a.floorEntry(Cut.i(comparable));
        if (entryFloorEntry == null || !((Range) entryFloorEntry.getValue()).g(comparable)) {
            return null;
        }
        return (Range) entryFloorEntry.getValue();
    }

    @Override // com.google.common.collect.AbstractRangeSet
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class RangesByUpperBound<C extends Comparable<?>> extends AbstractNavigableMap<Cut<C>, Range<C>> {
        public final NavigableMap a;
        public final Range b;

        public RangesByUpperBound(NavigableMap navigableMap) {
            this.a = navigableMap;
            this.b = Range.a();
        }

        private NavigableMap h(Range range) {
            return range.o(this.b) ? new RangesByUpperBound(this.a, range.n(this.b)) : ImmutableSortedMap.D();
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        public Iterator a() {
            final Iterator it;
            boolean zL = this.b.l();
            NavigableMap navigableMap = this.a;
            if (zL) {
                Map.Entry entryLowerEntry = navigableMap.lowerEntry((Cut) this.b.t());
                if (entryLowerEntry == null) {
                    it = this.a.values().iterator();
                } else {
                    boolean zR = this.b.a.r(((Range) entryLowerEntry.getValue()).b);
                    NavigableMap navigableMap2 = this.a;
                    it = zR ? navigableMap2.tailMap((Cut) entryLowerEntry.getKey(), true).values().iterator() : navigableMap2.tailMap((Cut) this.b.t(), true).values().iterator();
                }
            } else {
                it = navigableMap.values().iterator();
            }
            return new AbstractIterator<Map.Entry<Cut<C>, Range<C>>>() { // from class: com.google.common.collect.TreeRangeSet.RangesByUpperBound.1
                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: e, reason: merged with bridge method [inline-methods] */
                public Map.Entry b() {
                    if (!it.hasNext()) {
                        return (Map.Entry) c();
                    }
                    Range range = (Range) it.next();
                    return RangesByUpperBound.this.b.b.r(range.b) ? (Map.Entry) c() : Maps.t(range.b, range);
                }
            };
        }

        @Override // com.google.common.collect.AbstractNavigableMap
        public Iterator b() {
            boolean zM = this.b.m();
            NavigableMap navigableMap = this.a;
            final PeekingIterator peekingIteratorB = Iterators.B((zM ? navigableMap.headMap((Cut) this.b.B(), false).descendingMap().values() : navigableMap.descendingMap().values()).iterator());
            if (peekingIteratorB.hasNext() && this.b.b.r(((Range) peekingIteratorB.peek()).b)) {
                peekingIteratorB.next();
            }
            return new AbstractIterator<Map.Entry<Cut<C>, Range<C>>>() { // from class: com.google.common.collect.TreeRangeSet.RangesByUpperBound.2
                @Override // com.google.common.collect.AbstractIterator
                /* renamed from: e, reason: merged with bridge method [inline-methods] */
                public Map.Entry b() {
                    if (!peekingIteratorB.hasNext()) {
                        return (Map.Entry) c();
                    }
                    Range range = (Range) peekingIteratorB.next();
                    return RangesByUpperBound.this.b.a.r(range.b) ? Maps.t(range.b, range) : (Map.Entry) c();
                }
            };
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return Ordering.e();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Range get(Object obj) {
            Map.Entry entryLowerEntry;
            if (obj instanceof Cut) {
                try {
                    Cut cut = (Cut) obj;
                    if (this.b.g(cut) && (entryLowerEntry = this.a.lowerEntry(cut)) != null && ((Range) entryLowerEntry.getValue()).b.equals(cut)) {
                        return (Range) entryLowerEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(Cut cut, boolean z) {
            return h(Range.y(cut, BoundType.e(z)));
        }

        @Override // java.util.NavigableMap
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(Cut cut, boolean z, Cut cut2, boolean z2) {
            return h(Range.v(cut, BoundType.e(z), cut2, BoundType.e(z2)));
        }

        @Override // java.util.NavigableMap
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Cut cut, boolean z) {
            return h(Range.i(cut, BoundType.e(z)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.b.equals(Range.a()) ? this.a.isEmpty() : !a().hasNext();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.b.equals(Range.a()) ? this.a.size() : Iterators.H(a());
        }

        public RangesByUpperBound(NavigableMap navigableMap, Range range) {
            this.a = navigableMap;
            this.b = range;
        }
    }
}
