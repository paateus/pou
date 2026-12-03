package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Maps;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class TreeRangeMap<K extends Comparable, V> implements RangeMap<K, V> {
    public static final RangeMap b = new RangeMap<Comparable<?>, Object>() { // from class: com.google.common.collect.TreeRangeMap.1
        @Override // com.google.common.collect.RangeMap
        public Map a() {
            return Collections.EMPTY_MAP;
        }
    };
    public final NavigableMap a = Maps.E();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class AsMapOfRanges extends Maps.IteratorBasedAbstractMap<Range<K>, V> {
        public final Iterable a;

        public AsMapOfRanges(Iterable iterable) {
            this.a = iterable;
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        public Iterator a() {
            return this.a.iterator();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            if (!(obj instanceof Range)) {
                return null;
            }
            Range range = (Range) obj;
            RangeMapEntry rangeMapEntry = (RangeMapEntry) TreeRangeMap.this.a.get(range.a);
            if (rangeMapEntry == null || !rangeMapEntry.getKey().equals(range)) {
                return null;
            }
            return rangeMapEntry.getValue();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return TreeRangeMap.this.a.size();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class SubRangeMap implements RangeMap<K, V> {
        public final Range a;
        public final /* synthetic */ TreeRangeMap b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: com.google.common.collect.TreeRangeMap$SubRangeMap$1, reason: invalid class name */
        class AnonymousClass1 extends TreeRangeMap<Comparable, Object>.SubRangeMap.SubRangeMapAsMap {
            public final /* synthetic */ SubRangeMap b;

            @Override // com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap
            public Iterator b() {
                if (this.b.a.p()) {
                    return Iterators.m();
                }
                final Iterator<V> it = this.b.b.a.headMap(this.b.a.b, false).descendingMap().values().iterator();
                return new AbstractIterator<Map.Entry<Range<Comparable>, Object>>() { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.1.1
                    @Override // com.google.common.collect.AbstractIterator
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public Map.Entry b() {
                        if (!it.hasNext()) {
                            return (Map.Entry) c();
                        }
                        RangeMapEntry rangeMapEntry = (RangeMapEntry) it.next();
                        return rangeMapEntry.g().compareTo(AnonymousClass1.this.b.a.a) <= 0 ? (Map.Entry) c() : Maps.t(rangeMapEntry.getKey().n(AnonymousClass1.this.b.a), rangeMapEntry.getValue());
                    }
                };
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class SubRangeMapAsMap extends AbstractMap<Range<K>, V> {
            public SubRangeMapAsMap() {
            }

            public Iterator b() {
                if (SubRangeMap.this.a.p()) {
                    return Iterators.m();
                }
                final Iterator<V> it = SubRangeMap.this.b.a.tailMap((Cut) MoreObjects.a((Cut) SubRangeMap.this.b.a.floorKey(SubRangeMap.this.a.a), SubRangeMap.this.a.a), true).values().iterator();
                return new AbstractIterator<Map.Entry<Range<K>, V>>() { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.3
                    @Override // com.google.common.collect.AbstractIterator
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public Map.Entry b() {
                        while (it.hasNext()) {
                            RangeMapEntry rangeMapEntry = (RangeMapEntry) it.next();
                            if (rangeMapEntry.f().compareTo(SubRangeMap.this.a.b) >= 0) {
                                return (Map.Entry) c();
                            }
                            if (rangeMapEntry.g().compareTo(SubRangeMap.this.a.a) > 0) {
                                return Maps.t(rangeMapEntry.getKey().n(SubRangeMap.this.a), rangeMapEntry.getValue());
                            }
                        }
                        return (Map.Entry) c();
                    }
                };
            }

            @Override // java.util.AbstractMap, java.util.Map
            public void clear() {
                SubRangeMap.this.c();
            }

            @Override // java.util.AbstractMap, java.util.Map
            public boolean containsKey(Object obj) {
                return get(obj) != null;
            }

            public final boolean d(Predicate predicate) {
                ArrayList arrayListH = Lists.h();
                for (Map.Entry entry : entrySet()) {
                    if (predicate.apply(entry)) {
                        arrayListH.add((Range) entry.getKey());
                    }
                }
                int size = arrayListH.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListH.get(i);
                    i++;
                    SubRangeMap.this.b.d((Range) obj);
                }
                return !arrayListH.isEmpty();
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Set entrySet() {
                return new Maps.EntrySet<Range<K>, V>() { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.2
                    @Override // com.google.common.collect.Maps.EntrySet
                    public Map f() {
                        return SubRangeMapAsMap.this;
                    }

                    @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean isEmpty() {
                        return !iterator().hasNext();
                    }

                    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                    public Iterator iterator() {
                        return SubRangeMapAsMap.this.b();
                    }

                    @Override // com.google.common.collect.Maps.EntrySet, com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean retainAll(Collection collection) {
                        return SubRangeMapAsMap.this.d(Predicates.j(Predicates.g(collection)));
                    }

                    @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public int size() {
                        return Iterators.H(iterator());
                    }
                };
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Object get(Object obj) {
                RangeMapEntry rangeMapEntry;
                try {
                    if (obj instanceof Range) {
                        Range range = (Range) obj;
                        if (SubRangeMap.this.a.j(range) && !range.p()) {
                            int iCompareTo = range.a.compareTo(SubRangeMap.this.a.a);
                            SubRangeMap subRangeMap = SubRangeMap.this;
                            if (iCompareTo == 0) {
                                Map.Entry entryFloorEntry = subRangeMap.b.a.floorEntry(range.a);
                                rangeMapEntry = entryFloorEntry != null ? (RangeMapEntry) entryFloorEntry.getValue() : null;
                            } else {
                                rangeMapEntry = (RangeMapEntry) subRangeMap.b.a.get(range.a);
                            }
                            if (rangeMapEntry != null && rangeMapEntry.getKey().o(SubRangeMap.this.a) && rangeMapEntry.getKey().n(SubRangeMap.this.a).equals(range)) {
                                return rangeMapEntry.getValue();
                            }
                        }
                    }
                } catch (ClassCastException unused) {
                }
                return null;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Set keySet() {
                return new Maps.KeySet<Range<K>, V>(this) { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.1
                    @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean remove(Object obj) {
                        return SubRangeMapAsMap.this.remove(obj) != null;
                    }

                    @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean retainAll(Collection collection) {
                        return SubRangeMapAsMap.this.d(Predicates.e(Predicates.j(Predicates.g(collection)), Maps.v()));
                    }
                };
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Object remove(Object obj) {
                Object obj2 = get(obj);
                if (obj2 == null) {
                    return null;
                }
                Objects.requireNonNull(obj);
                SubRangeMap.this.b.d((Range) obj);
                return obj2;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Collection values() {
                return new Maps.Values<Range<K>, V>(this) { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.4
                    @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                    public boolean removeAll(Collection collection) {
                        return SubRangeMapAsMap.this.d(Predicates.e(Predicates.g(collection), Maps.Y()));
                    }

                    @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                    public boolean retainAll(Collection collection) {
                        return SubRangeMapAsMap.this.d(Predicates.e(Predicates.j(Predicates.g(collection)), Maps.Y()));
                    }
                };
            }
        }

        @Override // com.google.common.collect.RangeMap
        public Map a() {
            return new SubRangeMapAsMap();
        }

        public void c() {
            this.b.d(this.a);
        }

        public boolean equals(Object obj) {
            if (obj instanceof RangeMap) {
                return a().equals(((RangeMap) obj).a());
            }
            return false;
        }

        public int hashCode() {
            return a().hashCode();
        }

        public String toString() {
            return a().toString();
        }
    }

    private TreeRangeMap() {
    }

    @Override // com.google.common.collect.RangeMap
    public Map a() {
        return new AsMapOfRanges(this.a.values());
    }

    public final void c(Cut cut, Cut cut2, Object obj) {
        this.a.put(cut, new RangeMapEntry(cut, cut2, obj));
    }

    public void d(Range range) {
        if (range.p()) {
            return;
        }
        Map.Entry entryLowerEntry = this.a.lowerEntry(range.a);
        if (entryLowerEntry != null) {
            RangeMapEntry rangeMapEntry = (RangeMapEntry) entryLowerEntry.getValue();
            if (rangeMapEntry.g().compareTo(range.a) > 0) {
                if (rangeMapEntry.g().compareTo(range.b) > 0) {
                    c(range.b, rangeMapEntry.g(), ((RangeMapEntry) entryLowerEntry.getValue()).getValue());
                }
                c(rangeMapEntry.f(), range.a, ((RangeMapEntry) entryLowerEntry.getValue()).getValue());
            }
        }
        Map.Entry entryLowerEntry2 = this.a.lowerEntry(range.b);
        if (entryLowerEntry2 != null) {
            RangeMapEntry rangeMapEntry2 = (RangeMapEntry) entryLowerEntry2.getValue();
            if (rangeMapEntry2.g().compareTo(range.b) > 0) {
                c(range.b, rangeMapEntry2.g(), ((RangeMapEntry) entryLowerEntry2.getValue()).getValue());
            }
        }
        this.a.subMap(range.a, range.b).clear();
    }

    public boolean equals(Object obj) {
        if (obj instanceof RangeMap) {
            return a().equals(((RangeMap) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return a().hashCode();
    }

    public String toString() {
        return this.a.values().toString();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class RangeMapEntry<K extends Comparable, V> extends AbstractMapEntry<Range<K>, V> {
        public final Range a;
        public final Object b;

        public RangeMapEntry(Cut cut, Cut cut2, Object obj) {
            this(Range.h(cut, cut2), obj);
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Range getKey() {
            return this.a;
        }

        public Cut f() {
            return this.a.a;
        }

        public Cut g() {
            return this.a.b;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getValue() {
            return this.b;
        }

        public RangeMapEntry(Range range, Object obj) {
            this.a = range;
            this.b = obj;
        }
    }
}
