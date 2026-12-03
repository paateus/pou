package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimaps;
import com.google.common.collect.Multisets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
class FilteredEntryMultimap<K, V> extends AbstractMultimap<K, V> implements FilteredMultimap<K, V> {
    public final Multimap f;
    public final Predicate g;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class AsMap extends Maps.ViewCachingAbstractMap<K, Collection<V>> {
        public AsMap() {
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        public Set a() {
            return new Maps.EntrySet<K, Collection<V>>() { // from class: com.google.common.collect.FilteredEntryMultimap.AsMap.1EntrySetImpl
                @Override // com.google.common.collect.Maps.EntrySet
                public Map f() {
                    return AsMap.this;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator iterator() {
                    return new AbstractIterator<Map.Entry<K, Collection<V>>>() { // from class: com.google.common.collect.FilteredEntryMultimap.AsMap.1EntrySetImpl.1
                        public final Iterator c;

                        {
                            this.c = FilteredEntryMultimap.this.f.z0().entrySet().iterator();
                        }

                        @Override // com.google.common.collect.AbstractIterator
                        /* renamed from: e, reason: merged with bridge method [inline-methods] */
                        public Map.Entry b() {
                            while (this.c.hasNext()) {
                                Map.Entry entry = (Map.Entry) this.c.next();
                                Object key = entry.getKey();
                                Collection collectionM = FilteredEntryMultimap.m((Collection) entry.getValue(), new ValuePredicate(key));
                                if (!collectionM.isEmpty()) {
                                    return Maps.t(key, collectionM);
                                }
                            }
                            return (Map.Entry) c();
                        }
                    };
                }

                @Override // com.google.common.collect.Maps.EntrySet, com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean removeAll(Collection collection) {
                    return FilteredEntryMultimap.this.n(Predicates.g(collection));
                }

                @Override // com.google.common.collect.Maps.EntrySet, com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean retainAll(Collection collection) {
                    return FilteredEntryMultimap.this.n(Predicates.j(Predicates.g(collection)));
                }

                @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return Iterators.H(iterator());
                }
            };
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: b */
        public Set h() {
            return new Maps.KeySet<K, Collection<V>>() { // from class: com.google.common.collect.FilteredEntryMultimap.AsMap.1KeySetImpl
                @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean remove(Object obj) {
                    return AsMap.this.remove(obj) != null;
                }

                @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean removeAll(Collection collection) {
                    return FilteredEntryMultimap.this.n(Maps.y(Predicates.g(collection)));
                }

                @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean retainAll(Collection collection) {
                    return FilteredEntryMultimap.this.n(Maps.y(Predicates.j(Predicates.g(collection))));
                }
            };
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            FilteredEntryMultimap.this.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        public Collection d() {
            return new Maps.Values<K, Collection<V>>() { // from class: com.google.common.collect.FilteredEntryMultimap.AsMap.1ValuesImpl
                @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                public boolean remove(Object obj) {
                    if (!(obj instanceof Collection)) {
                        return false;
                    }
                    Collection collection = (Collection) obj;
                    Iterator<Map.Entry<K, V>> it = FilteredEntryMultimap.this.f.z0().entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<K, V> next = it.next();
                        Collection collectionM = FilteredEntryMultimap.m((Collection) next.getValue(), new ValuePredicate(next.getKey()));
                        if (!collectionM.isEmpty() && collection.equals(collectionM)) {
                            if (collectionM.size() == ((Collection) next.getValue()).size()) {
                                it.remove();
                                return true;
                            }
                            collectionM.clear();
                            return true;
                        }
                    }
                    return false;
                }

                @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                public boolean removeAll(Collection collection) {
                    return FilteredEntryMultimap.this.n(Maps.b0(Predicates.g(collection)));
                }

                @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                public boolean retainAll(Collection collection) {
                    return FilteredEntryMultimap.this.n(Maps.b0(Predicates.j(Predicates.g(collection))));
                }
            };
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection get(Object obj) {
            Collection collection = (Collection) FilteredEntryMultimap.this.f.z0().get(obj);
            if (collection == null) {
                return null;
            }
            Collection collectionM = FilteredEntryMultimap.m(collection, new ValuePredicate(obj));
            if (collectionM.isEmpty()) {
                return null;
            }
            return collectionM;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Collection remove(Object obj) {
            Collection collection = (Collection) FilteredEntryMultimap.this.f.z0().get(obj);
            if (collection == null) {
                return null;
            }
            ArrayList arrayListH = Lists.h();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (FilteredEntryMultimap.this.o(obj, next)) {
                    it.remove();
                    arrayListH.add(next);
                }
            }
            if (arrayListH.isEmpty()) {
                return null;
            }
            return FilteredEntryMultimap.this.f instanceof SetMultimap ? Collections.unmodifiableSet(Sets.m(arrayListH)) : Collections.unmodifiableList(arrayListH);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class Keys extends Multimaps.Keys<K, V> {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: com.google.common.collect.FilteredEntryMultimap$Keys$1, reason: invalid class name */
        public class AnonymousClass1 extends Multisets.EntrySet<K> {
            public AnonymousClass1() {
            }

            @Override // com.google.common.collect.Multisets.EntrySet
            public Multiset f() {
                return Keys.this;
            }

            public final boolean h(final Predicate predicate) {
                return FilteredEntryMultimap.this.n(new Predicate() { // from class: com.google.common.collect.a
                    @Override // com.google.common.base.Predicate
                    public final boolean apply(Object obj) {
                        Map.Entry entry = (Map.Entry) obj;
                        return predicate.apply(Multisets.h(entry.getKey(), ((Collection) entry.getValue()).size()));
                    }
                });
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return Keys.this.g();
            }

            @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection collection) {
                return h(Predicates.g(collection));
            }

            @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection collection) {
                return h(Predicates.j(Predicates.g(collection)));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return FilteredEntryMultimap.this.keySet().size();
            }
        }

        public Keys() {
            super(FilteredEntryMultimap.this);
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        public Set entrySet() {
            return new AnonymousClass1();
        }

        @Override // com.google.common.collect.Multimaps.Keys, com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        public int t(Object obj, int i) {
            CollectPreconditions.b(i, "occurrences");
            if (i == 0) {
                return j0(obj);
            }
            Collection collection = (Collection) FilteredEntryMultimap.this.f.z0().get(obj);
            int i2 = 0;
            if (collection == null) {
                return 0;
            }
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (FilteredEntryMultimap.this.o(obj, it.next()) && (i2 = i2 + 1) <= i) {
                    it.remove();
                }
            }
            return i2;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class ValuePredicate implements Predicate<V> {
        public final Object a;

        public ValuePredicate(Object obj) {
            this.a = obj;
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object obj) {
            return FilteredEntryMultimap.this.o(this.a, obj);
        }
    }

    public static Collection m(Collection collection, Predicate predicate) {
        return collection instanceof Set ? Sets.d((Set) collection, predicate) : Collections2.d(collection, predicate);
    }

    @Override // com.google.common.collect.FilteredMultimap
    public Predicate L() {
        return this.g;
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public Collection a(Object obj) {
        return (Collection) MoreObjects.a((Collection) z0().remove(obj), p());
    }

    @Override // com.google.common.collect.AbstractMultimap
    public Map b() {
        return new AsMap();
    }

    @Override // com.google.common.collect.AbstractMultimap
    public Collection c() {
        return m(this.f.d(), this.g);
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        d().clear();
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(Object obj) {
        return z0().get(obj) != null;
    }

    @Override // com.google.common.collect.FilteredMultimap
    public Multimap e() {
        return this.f;
    }

    @Override // com.google.common.collect.AbstractMultimap
    public Set f() {
        return z0().keySet();
    }

    @Override // com.google.common.collect.AbstractMultimap
    public Multiset g() {
        return new Keys();
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public Collection get(Object obj) {
        return m(this.f.get(obj), new ValuePredicate(obj));
    }

    @Override // com.google.common.collect.AbstractMultimap
    public Collection h() {
        return new FilteredMultimapValues(this);
    }

    @Override // com.google.common.collect.AbstractMultimap
    public Iterator i() {
        throw new AssertionError("should never be called");
    }

    public boolean n(Predicate predicate) {
        Iterator<Map.Entry<K, V>> it = this.f.z0().entrySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            K key = next.getKey();
            Collection collectionM = m((Collection) next.getValue(), new ValuePredicate(key));
            if (!collectionM.isEmpty() && predicate.apply(Maps.t(key, collectionM))) {
                if (collectionM.size() == ((Collection) next.getValue()).size()) {
                    it.remove();
                } else {
                    collectionM.clear();
                }
                z = true;
            }
        }
        return z;
    }

    public final boolean o(Object obj, Object obj2) {
        return this.g.apply(Maps.t(obj, obj2));
    }

    public Collection p() {
        return this.f instanceof SetMultimap ? Collections.EMPTY_SET : Collections.EMPTY_LIST;
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        return d().size();
    }
}
