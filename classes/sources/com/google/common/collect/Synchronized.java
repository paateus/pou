package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class Synchronized {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedAsMap<K, V> extends SynchronizedMap<K, Collection<V>> {
        private static final long serialVersionUID = 0;
        public transient Set f;
        public transient Collection g;

        public SynchronizedAsMap(Map map, Object obj) {
            super(map, obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public boolean containsValue(Object obj) {
            return values().contains(obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Set entrySet() {
            Set set;
            synchronized (this.b) {
                try {
                    if (this.f == null) {
                        this.f = new SynchronizedAsMapEntries(i().entrySet(), this.b);
                    }
                    set = this.f;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Collection get(Object obj) {
            Collection collectionQ;
            synchronized (this.b) {
                Collection collection = (Collection) super.get(obj);
                collectionQ = collection == null ? null : Synchronized.q(collection, this.b);
            }
            return collectionQ;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Collection values() {
            Collection collection;
            synchronized (this.b) {
                try {
                    if (this.g == null) {
                        this.g = new SynchronizedAsMapValues(i().values(), this.b);
                    }
                    collection = this.g;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedAsMapValues<V> extends SynchronizedCollection<Collection<V>> {
        private static final long serialVersionUID = 0;

        public SynchronizedAsMapValues(Collection collection, Object obj) {
            super(collection, obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new TransformedIterator<Collection<V>, Collection<V>>(super.iterator()) { // from class: com.google.common.collect.Synchronized.SynchronizedAsMapValues.1
                @Override // com.google.common.collect.TransformedIterator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public Collection a(Collection collection) {
                    return Synchronized.q(collection, SynchronizedAsMapValues.this.b);
                }
            };
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedBiMap<K, V> extends SynchronizedMap<K, V> implements BiMap<K, V>, Serializable {
        private static final long serialVersionUID = 0;
        public transient Set f;
        public transient BiMap g;

        public SynchronizedBiMap(BiMap biMap, Object obj, BiMap biMap2) {
            super(biMap, obj);
            this.g = biMap2;
        }

        @Override // com.google.common.collect.BiMap
        public BiMap B0() {
            BiMap biMap;
            synchronized (this.b) {
                try {
                    if (this.g == null) {
                        this.g = new SynchronizedBiMap(h().B0(), this.b, this);
                    }
                    biMap = this.g;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return biMap;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public BiMap i() {
            return (BiMap) super.i();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Set values() {
            Set set;
            synchronized (this.b) {
                try {
                    if (this.f == null) {
                        this.f = Synchronized.n(h().values(), this.b);
                    }
                    set = this.f;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SynchronizedDeque<E> extends SynchronizedQueue<E> implements Deque<E> {
        private static final long serialVersionUID = 0;

        @Override // java.util.Deque
        public void addFirst(Object obj) {
            synchronized (this.b) {
                h().addFirst(obj);
            }
        }

        @Override // java.util.Deque
        public void addLast(Object obj) {
            synchronized (this.b) {
                h().addLast(obj);
            }
        }

        @Override // java.util.Deque
        public Iterator descendingIterator() {
            Iterator<E> itDescendingIterator;
            synchronized (this.b) {
                itDescendingIterator = h().descendingIterator();
            }
            return itDescendingIterator;
        }

        @Override // java.util.Deque
        public Object getFirst() {
            Object first;
            synchronized (this.b) {
                first = h().getFirst();
            }
            return first;
        }

        @Override // java.util.Deque
        public Object getLast() {
            Object last;
            synchronized (this.b) {
                last = h().getLast();
            }
            return last;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedQueue
        /* renamed from: k, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Deque i() {
            return (Deque) super.i();
        }

        @Override // java.util.Deque
        public boolean offerFirst(Object obj) {
            boolean zOfferFirst;
            synchronized (this.b) {
                zOfferFirst = h().offerFirst(obj);
            }
            return zOfferFirst;
        }

        @Override // java.util.Deque
        public boolean offerLast(Object obj) {
            boolean zOfferLast;
            synchronized (this.b) {
                zOfferLast = h().offerLast(obj);
            }
            return zOfferLast;
        }

        @Override // java.util.Deque
        public Object peekFirst() {
            Object objPeekFirst;
            synchronized (this.b) {
                objPeekFirst = h().peekFirst();
            }
            return objPeekFirst;
        }

        @Override // java.util.Deque
        public Object peekLast() {
            Object objPeekLast;
            synchronized (this.b) {
                objPeekLast = h().peekLast();
            }
            return objPeekLast;
        }

        @Override // java.util.Deque
        public Object pollFirst() {
            Object objPollFirst;
            synchronized (this.b) {
                objPollFirst = h().pollFirst();
            }
            return objPollFirst;
        }

        @Override // java.util.Deque
        public Object pollLast() {
            Object objPollLast;
            synchronized (this.b) {
                objPollLast = h().pollLast();
            }
            return objPollLast;
        }

        @Override // java.util.Deque
        public Object pop() {
            Object objPop;
            synchronized (this.b) {
                objPop = h().pop();
            }
            return objPop;
        }

        @Override // java.util.Deque
        public void push(Object obj) {
            synchronized (this.b) {
                h().push(obj);
            }
        }

        @Override // java.util.Deque
        public Object removeFirst() {
            Object objRemoveFirst;
            synchronized (this.b) {
                objRemoveFirst = h().removeFirst();
            }
            return objRemoveFirst;
        }

        @Override // java.util.Deque
        public boolean removeFirstOccurrence(Object obj) {
            boolean zRemoveFirstOccurrence;
            synchronized (this.b) {
                zRemoveFirstOccurrence = h().removeFirstOccurrence(obj);
            }
            return zRemoveFirstOccurrence;
        }

        @Override // java.util.Deque
        public Object removeLast() {
            Object objRemoveLast;
            synchronized (this.b) {
                objRemoveLast = h().removeLast();
            }
            return objRemoveLast;
        }

        @Override // java.util.Deque
        public boolean removeLastOccurrence(Object obj) {
            boolean zRemoveLastOccurrence;
            synchronized (this.b) {
                zRemoveLastOccurrence = h().removeLastOccurrence(obj);
            }
            return zRemoveLastOccurrence;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedEntry<K, V> extends SynchronizedObject implements Map.Entry<K, V> {
        private static final long serialVersionUID = 0;

        public SynchronizedEntry(Map.Entry entry, Object obj) {
            super(entry, obj);
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            boolean zEquals;
            synchronized (this.b) {
                zEquals = h().equals(obj);
            }
            return zEquals;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            Object key;
            synchronized (this.b) {
                key = h().getKey();
            }
            return key;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            Object value;
            synchronized (this.b) {
                value = h().getValue();
            }
            return value;
        }

        public Map.Entry h() {
            return (Map.Entry) super.g();
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int iHashCode;
            synchronized (this.b) {
                iHashCode = h().hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object value;
            synchronized (this.b) {
                value = h().setValue(obj);
            }
            return value;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedListMultimap<K, V> extends SynchronizedMultimap<K, V> implements ListMultimap<K, V> {
        private static final long serialVersionUID = 0;

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public List a(Object obj) {
            List listA;
            synchronized (this.b) {
                listA = h().a(obj);
            }
            return listA;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public List get(Object obj) {
            List listH;
            synchronized (this.b) {
                listH = Synchronized.h(h().get(obj), this.b);
            }
            return listH;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public ListMultimap h() {
            return (ListMultimap) super.h();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedMap<K, V> extends SynchronizedObject implements Map<K, V> {
        private static final long serialVersionUID = 0;
        public transient Set c;
        public transient Collection d;
        public transient Set e;

        public SynchronizedMap(Map map, Object obj) {
            super(map, obj);
        }

        @Override // java.util.Map
        public void clear() {
            synchronized (this.b) {
                i().clear();
            }
        }

        @Override // java.util.Map
        public boolean containsKey(Object obj) {
            boolean zContainsKey;
            synchronized (this.b) {
                zContainsKey = i().containsKey(obj);
            }
            return zContainsKey;
        }

        public boolean containsValue(Object obj) {
            boolean zContainsValue;
            synchronized (this.b) {
                zContainsValue = i().containsValue(obj);
            }
            return zContainsValue;
        }

        public Set entrySet() {
            Set set;
            synchronized (this.b) {
                try {
                    if (this.e == null) {
                        this.e = Synchronized.n(i().entrySet(), this.b);
                    }
                    set = this.e;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.b) {
                zEquals = i().equals(obj);
            }
            return zEquals;
        }

        public Object get(Object obj) {
            Object obj2;
            synchronized (this.b) {
                obj2 = i().get(obj);
            }
            return obj2;
        }

        /* renamed from: h */
        public Map i() {
            return (Map) super.g();
        }

        @Override // java.util.Map
        public int hashCode() {
            int iHashCode;
            synchronized (this.b) {
                iHashCode = i().hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.b) {
                zIsEmpty = i().isEmpty();
            }
            return zIsEmpty;
        }

        @Override // java.util.Map
        public Set keySet() {
            Set set;
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        this.c = Synchronized.n(i().keySet(), this.b);
                    }
                    set = this.c;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // java.util.Map
        public Object put(Object obj, Object obj2) {
            Object objPut;
            synchronized (this.b) {
                objPut = i().put(obj, obj2);
            }
            return objPut;
        }

        @Override // java.util.Map
        public void putAll(Map map) {
            synchronized (this.b) {
                i().putAll(map);
            }
        }

        @Override // java.util.Map
        public Object remove(Object obj) {
            Object objRemove;
            synchronized (this.b) {
                objRemove = i().remove(obj);
            }
            return objRemove;
        }

        @Override // java.util.Map
        public int size() {
            int size;
            synchronized (this.b) {
                size = i().size();
            }
            return size;
        }

        public Collection values() {
            Collection collection;
            synchronized (this.b) {
                try {
                    if (this.d == null) {
                        this.d = Synchronized.g(i().values(), this.b);
                    }
                    collection = this.d;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedMultimap<K, V> extends SynchronizedObject implements Multimap<K, V> {
        private static final long serialVersionUID = 0;
        public transient Set c;
        public transient Collection d;
        public transient Map e;
        public transient Multiset f;

        @Override // com.google.common.collect.Multimap
        public boolean C0(Object obj, Object obj2) {
            boolean zC0;
            synchronized (this.b) {
                zC0 = h().C0(obj, obj2);
            }
            return zC0;
        }

        public Collection a(Object obj) {
            Collection collectionA;
            synchronized (this.b) {
                collectionA = h().a(obj);
            }
            return collectionA;
        }

        @Override // com.google.common.collect.Multimap
        public void clear() {
            synchronized (this.b) {
                h().clear();
            }
        }

        @Override // com.google.common.collect.Multimap
        public boolean containsKey(Object obj) {
            boolean zContainsKey;
            synchronized (this.b) {
                zContainsKey = h().containsKey(obj);
            }
            return zContainsKey;
        }

        @Override // com.google.common.collect.Multimap
        public Collection d() {
            Collection collection;
            synchronized (this.b) {
                try {
                    if (this.d == null) {
                        this.d = Synchronized.q(h().d(), this.b);
                    }
                    collection = this.d;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }

        @Override // com.google.common.collect.Multimap
        public boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.b) {
                zEquals = h().equals(obj);
            }
            return zEquals;
        }

        public Collection get(Object obj) {
            Collection collectionQ;
            synchronized (this.b) {
                collectionQ = Synchronized.q(h().get(obj), this.b);
            }
            return collectionQ;
        }

        public Multimap h() {
            return (Multimap) super.g();
        }

        @Override // com.google.common.collect.Multimap
        public Multiset h0() {
            Multiset multiset;
            synchronized (this.b) {
                try {
                    if (this.f == null) {
                        this.f = Synchronized.j(h().h0(), this.b);
                    }
                    multiset = this.f;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return multiset;
        }

        @Override // com.google.common.collect.Multimap
        public int hashCode() {
            int iHashCode;
            synchronized (this.b) {
                iHashCode = h().hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.Multimap
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.b) {
                zIsEmpty = h().isEmpty();
            }
            return zIsEmpty;
        }

        @Override // com.google.common.collect.Multimap
        public Set keySet() {
            Set set;
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        this.c = Synchronized.r(h().keySet(), this.b);
                    }
                    set = this.c;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.Multimap
        public boolean put(Object obj, Object obj2) {
            boolean zPut;
            synchronized (this.b) {
                zPut = h().put(obj, obj2);
            }
            return zPut;
        }

        @Override // com.google.common.collect.Multimap
        public boolean remove(Object obj, Object obj2) {
            boolean zRemove;
            synchronized (this.b) {
                zRemove = h().remove(obj, obj2);
            }
            return zRemove;
        }

        @Override // com.google.common.collect.Multimap
        public int size() {
            int size;
            synchronized (this.b) {
                size = h().size();
            }
            return size;
        }

        @Override // com.google.common.collect.Multimap
        public Map z0() {
            Map map;
            synchronized (this.b) {
                try {
                    if (this.e == null) {
                        this.e = new SynchronizedAsMap(h().z0(), this.b);
                    }
                    map = this.e;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return map;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedMultiset<E> extends SynchronizedCollection<E> implements Multiset<E> {
        private static final long serialVersionUID = 0;
        public transient Set c;
        public transient Set d;

        public SynchronizedMultiset(Multiset multiset, Object obj) {
            super(multiset, obj);
        }

        @Override // com.google.common.collect.Multiset
        public int A(Object obj, int i) {
            int iA;
            synchronized (this.b) {
                iA = i().A(obj, i);
            }
            return iA;
        }

        @Override // com.google.common.collect.Multiset
        public int M(Object obj, int i) {
            int iM;
            synchronized (this.b) {
                iM = i().M(obj, i);
            }
            return iM;
        }

        @Override // com.google.common.collect.Multiset
        public boolean Q(Object obj, int i, int i2) {
            boolean zQ;
            synchronized (this.b) {
                zQ = i().Q(obj, i, i2);
            }
            return zQ;
        }

        @Override // com.google.common.collect.Multiset
        public Set entrySet() {
            Set set;
            synchronized (this.b) {
                try {
                    if (this.d == null) {
                        this.d = Synchronized.r(i().entrySet(), this.b);
                    }
                    set = this.d;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // java.util.Collection, com.google.common.collect.Multiset
        public boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.b) {
                zEquals = i().equals(obj);
            }
            return zEquals;
        }

        @Override // java.util.Collection, com.google.common.collect.Multiset
        public int hashCode() {
            int iHashCode;
            synchronized (this.b) {
                iHashCode = i().hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection
        public Multiset i() {
            return (Multiset) super.i();
        }

        @Override // com.google.common.collect.Multiset
        public int j0(Object obj) {
            int iJ0;
            synchronized (this.b) {
                iJ0 = i().j0(obj);
            }
            return iJ0;
        }

        @Override // com.google.common.collect.Multiset
        public Set n() {
            Set set;
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        this.c = Synchronized.r(i().n(), this.b);
                    }
                    set = this.c;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.Multiset
        public int t(Object obj, int i) {
            int iT;
            synchronized (this.b) {
                iT = i().t(obj, i);
            }
            return iT;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedObject implements Serializable {
        private static final long serialVersionUID = 0;
        public final Object a;
        public final Object b;

        public SynchronizedObject(Object obj, Object obj2) {
            this.a = Preconditions.r(obj);
            this.b = obj2 == null ? this : obj2;
        }

        private void writeObject(ObjectOutputStream objectOutputStream) {
            synchronized (this.b) {
                objectOutputStream.defaultWriteObject();
            }
        }

        public Object g() {
            return this.a;
        }

        public String toString() {
            String string;
            synchronized (this.b) {
                string = this.a.toString();
            }
            return string;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedQueue<E> extends SynchronizedCollection<E> implements Queue<E> {
        private static final long serialVersionUID = 0;

        @Override // java.util.Queue
        public Object element() {
            Object objElement;
            synchronized (this.b) {
                objElement = i().element();
            }
            return objElement;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection
        public Queue i() {
            return (Queue) super.i();
        }

        @Override // java.util.Queue
        public boolean offer(Object obj) {
            boolean zOffer;
            synchronized (this.b) {
                zOffer = i().offer(obj);
            }
            return zOffer;
        }

        @Override // java.util.Queue
        public Object peek() {
            Object objPeek;
            synchronized (this.b) {
                objPeek = i().peek();
            }
            return objPeek;
        }

        @Override // java.util.Queue
        public Object poll() {
            Object objPoll;
            synchronized (this.b) {
                objPoll = i().poll();
            }
            return objPoll;
        }

        @Override // java.util.Queue
        public Object remove() {
            Object objRemove;
            synchronized (this.b) {
                objRemove = i().remove();
            }
            return objRemove;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedRandomAccessList<E> extends SynchronizedList<E> implements RandomAccess {
        private static final long serialVersionUID = 0;

        public SynchronizedRandomAccessList(List list, Object obj) {
            super(list, obj);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedSet<E> extends SynchronizedCollection<E> implements Set<E> {
        private static final long serialVersionUID = 0;

        public SynchronizedSet(Set set, Object obj) {
            super(set, obj);
        }

        public boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.b) {
                zEquals = i().equals(obj);
            }
            return zEquals;
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            int iHashCode;
            synchronized (this.b) {
                iHashCode = i().hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection
        public Set i() {
            return (Set) super.i();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedSetMultimap<K, V> extends SynchronizedMultimap<K, V> implements SetMultimap<K, V> {
        private static final long serialVersionUID = 0;
        public transient Set g;

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public Set a(Object obj) {
            Set setA;
            synchronized (this.b) {
                setA = h().a(obj);
            }
            return setA;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap
        public Set d() {
            Set set;
            synchronized (this.b) {
                try {
                    if (this.g == null) {
                        this.g = Synchronized.n(h().d(), this.b);
                    }
                    set = this.g;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public Set get(Object obj) {
            Set setN;
            synchronized (this.b) {
                setN = Synchronized.n(h().get(obj), this.b);
            }
            return setN;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public SetMultimap h() {
            return (SetMultimap) super.h();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedSortedMap<K, V> extends SynchronizedMap<K, V> implements SortedMap<K, V> {
        private static final long serialVersionUID = 0;

        public SynchronizedSortedMap(SortedMap sortedMap, Object obj) {
            super(sortedMap, obj);
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            Comparator<? super K> comparator;
            synchronized (this.b) {
                comparator = i().comparator();
            }
            return comparator;
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            Object objFirstKey;
            synchronized (this.b) {
                objFirstKey = i().firstKey();
            }
            return objFirstKey;
        }

        public SortedMap headMap(Object obj) {
            SortedMap sortedMapO;
            synchronized (this.b) {
                sortedMapO = Synchronized.o(i().headMap(obj), this.b);
            }
            return sortedMapO;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap
        public SortedMap i() {
            return (SortedMap) super.i();
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            Object objLastKey;
            synchronized (this.b) {
                objLastKey = i().lastKey();
            }
            return objLastKey;
        }

        public SortedMap subMap(Object obj, Object obj2) {
            SortedMap sortedMapO;
            synchronized (this.b) {
                sortedMapO = Synchronized.o(i().subMap(obj, obj2), this.b);
            }
            return sortedMapO;
        }

        public SortedMap tailMap(Object obj) {
            SortedMap sortedMapO;
            synchronized (this.b) {
                sortedMapO = Synchronized.o(i().tailMap(obj), this.b);
            }
            return sortedMapO;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedSortedSet<E> extends SynchronizedSet<E> implements SortedSet<E> {
        private static final long serialVersionUID = 0;

        public SynchronizedSortedSet(SortedSet sortedSet, Object obj) {
            super(sortedSet, obj);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            Comparator<? super E> comparator;
            synchronized (this.b) {
                comparator = i().comparator();
            }
            return comparator;
        }

        @Override // java.util.SortedSet
        public Object first() {
            Object objFirst;
            synchronized (this.b) {
                objFirst = i().first();
            }
            return objFirst;
        }

        public SortedSet headSet(Object obj) {
            SortedSet sortedSetP;
            synchronized (this.b) {
                sortedSetP = Synchronized.p(i().headSet(obj), this.b);
            }
            return sortedSetP;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSet
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public SortedSet i() {
            return (SortedSet) super.i();
        }

        @Override // java.util.SortedSet
        public Object last() {
            Object objLast;
            synchronized (this.b) {
                objLast = i().last();
            }
            return objLast;
        }

        public SortedSet subSet(Object obj, Object obj2) {
            SortedSet sortedSetP;
            synchronized (this.b) {
                sortedSetP = Synchronized.p(i().subSet(obj, obj2), this.b);
            }
            return sortedSetP;
        }

        public SortedSet tailSet(Object obj) {
            SortedSet sortedSetP;
            synchronized (this.b) {
                sortedSetP = Synchronized.p(i().tailSet(obj), this.b);
            }
            return sortedSetP;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedSortedSetMultimap<K, V> extends SynchronizedSetMultimap<K, V> implements SortedSetMultimap<K, V> {
        private static final long serialVersionUID = 0;

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public SortedSet a(Object obj) {
            SortedSet sortedSetA;
            synchronized (this.b) {
                sortedSetA = h().a(obj);
            }
            return sortedSetA;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public SortedSet get(Object obj) {
            SortedSet sortedSetP;
            synchronized (this.b) {
                sortedSetP = Synchronized.p(h().get(obj), this.b);
            }
            return sortedSetP;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public SortedSetMultimap h() {
            return (SortedSetMultimap) super.h();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SynchronizedTable<R, C, V> extends SynchronizedObject implements Table<R, C, V> {
        @Override // com.google.common.collect.Table
        public void clear() {
            synchronized (this.b) {
                h().clear();
            }
        }

        @Override // com.google.common.collect.Table
        public boolean containsValue(Object obj) {
            boolean zContainsValue;
            synchronized (this.b) {
                zContainsValue = h().containsValue(obj);
            }
            return zContainsValue;
        }

        @Override // com.google.common.collect.Table
        public boolean equals(Object obj) {
            boolean zEquals;
            if (this == obj) {
                return true;
            }
            synchronized (this.b) {
                zEquals = h().equals(obj);
            }
            return zEquals;
        }

        @Override // com.google.common.collect.Table
        public Map f() {
            Map mapI;
            synchronized (this.b) {
                mapI = Synchronized.i(Maps.R(h().f(), new Function<Map<C, V>, Map<C, V>>() { // from class: com.google.common.collect.Synchronized.SynchronizedTable.1
                    @Override // com.google.common.base.Function
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Map apply(Map map) {
                        return Synchronized.i(map, SynchronizedTable.this.b);
                    }
                }), this.b);
            }
            return mapI;
        }

        public Table h() {
            return (Table) super.g();
        }

        @Override // com.google.common.collect.Table
        public int hashCode() {
            int iHashCode;
            synchronized (this.b) {
                iHashCode = h().hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.Table
        public Set o() {
            Set setN;
            synchronized (this.b) {
                setN = Synchronized.n(h().o(), this.b);
            }
            return setN;
        }

        @Override // com.google.common.collect.Table
        public int size() {
            int size;
            synchronized (this.b) {
                size = h().size();
            }
            return size;
        }

        @Override // com.google.common.collect.Table
        public Collection values() {
            Collection collectionG;
            synchronized (this.b) {
                collectionG = Synchronized.g(h().values(), this.b);
            }
            return collectionG;
        }

        @Override // com.google.common.collect.Table
        public Map y0() {
            Map mapI;
            synchronized (this.b) {
                mapI = Synchronized.i(Maps.R(h().y0(), new Function<Map<R, V>, Map<R, V>>() { // from class: com.google.common.collect.Synchronized.SynchronizedTable.2
                    @Override // com.google.common.base.Function
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Map apply(Map map) {
                        return Synchronized.i(map, SynchronizedTable.this.b);
                    }
                }), this.b);
            }
            return mapI;
        }
    }

    private Synchronized() {
    }

    public static Collection g(Collection collection, Object obj) {
        return new SynchronizedCollection(collection, obj);
    }

    public static List h(List list, Object obj) {
        return list instanceof RandomAccess ? new SynchronizedRandomAccessList(list, obj) : new SynchronizedList(list, obj);
    }

    public static Map i(Map map, Object obj) {
        return new SynchronizedMap(map, obj);
    }

    public static Multiset j(Multiset multiset, Object obj) {
        return ((multiset instanceof SynchronizedMultiset) || (multiset instanceof ImmutableMultiset)) ? multiset : new SynchronizedMultiset(multiset, obj);
    }

    public static NavigableMap k(NavigableMap navigableMap, Object obj) {
        return new SynchronizedNavigableMap(navigableMap, obj);
    }

    public static NavigableSet l(NavigableSet navigableSet, Object obj) {
        return new SynchronizedNavigableSet(navigableSet, obj);
    }

    public static Map.Entry m(Map.Entry entry, Object obj) {
        if (entry == null) {
            return null;
        }
        return new SynchronizedEntry(entry, obj);
    }

    public static Set n(Set set, Object obj) {
        return new SynchronizedSet(set, obj);
    }

    public static SortedMap o(SortedMap sortedMap, Object obj) {
        return new SynchronizedSortedMap(sortedMap, obj);
    }

    public static SortedSet p(SortedSet sortedSet, Object obj) {
        return new SynchronizedSortedSet(sortedSet, obj);
    }

    public static Collection q(Collection collection, Object obj) {
        return collection instanceof SortedSet ? p((SortedSet) collection, obj) : collection instanceof Set ? n((Set) collection, obj) : collection instanceof List ? h((List) collection, obj) : g(collection, obj);
    }

    public static Set r(Set set, Object obj) {
        return set instanceof SortedSet ? p((SortedSet) set, obj) : n(set, obj);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedCollection<E> extends SynchronizedObject implements Collection<E> {
        private static final long serialVersionUID = 0;

        @Override // java.util.Collection
        public boolean add(Object obj) {
            boolean zAdd;
            synchronized (this.b) {
                zAdd = i().add(obj);
            }
            return zAdd;
        }

        @Override // java.util.Collection
        public boolean addAll(Collection collection) {
            boolean zAddAll;
            synchronized (this.b) {
                zAddAll = i().addAll(collection);
            }
            return zAddAll;
        }

        @Override // java.util.Collection
        public void clear() {
            synchronized (this.b) {
                i().clear();
            }
        }

        public boolean contains(Object obj) {
            boolean zContains;
            synchronized (this.b) {
                zContains = i().contains(obj);
            }
            return zContains;
        }

        public boolean containsAll(Collection collection) {
            boolean zContainsAll;
            synchronized (this.b) {
                zContainsAll = i().containsAll(collection);
            }
            return zContainsAll;
        }

        /* renamed from: h */
        public Collection i() {
            return (Collection) super.g();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.b) {
                zIsEmpty = i().isEmpty();
            }
            return zIsEmpty;
        }

        public Iterator iterator() {
            return i().iterator();
        }

        public boolean remove(Object obj) {
            boolean zRemove;
            synchronized (this.b) {
                zRemove = i().remove(obj);
            }
            return zRemove;
        }

        public boolean removeAll(Collection collection) {
            boolean zRemoveAll;
            synchronized (this.b) {
                zRemoveAll = i().removeAll(collection);
            }
            return zRemoveAll;
        }

        public boolean retainAll(Collection collection) {
            boolean zRetainAll;
            synchronized (this.b) {
                zRetainAll = i().retainAll(collection);
            }
            return zRetainAll;
        }

        @Override // java.util.Collection
        public int size() {
            int size;
            synchronized (this.b) {
                size = i().size();
            }
            return size;
        }

        public Object[] toArray() {
            Object[] array;
            synchronized (this.b) {
                array = i().toArray();
            }
            return array;
        }

        public SynchronizedCollection(Collection collection, Object obj) {
            super(collection, obj);
        }

        public Object[] toArray(Object[] objArr) {
            Object[] array;
            synchronized (this.b) {
                array = i().toArray(objArr);
            }
            return array;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedList<E> extends SynchronizedCollection<E> implements List<E> {
        private static final long serialVersionUID = 0;

        public SynchronizedList(List list, Object obj) {
            super(list, obj);
        }

        @Override // java.util.List
        public void add(int i, Object obj) {
            synchronized (this.b) {
                i().add(i, obj);
            }
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection collection) {
            boolean zAddAll;
            synchronized (this.b) {
                zAddAll = i().addAll(i, collection);
            }
            return zAddAll;
        }

        @Override // java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.b) {
                zEquals = i().equals(obj);
            }
            return zEquals;
        }

        @Override // java.util.List
        public Object get(int i) {
            Object obj;
            synchronized (this.b) {
                obj = i().get(i);
            }
            return obj;
        }

        @Override // java.util.Collection, java.util.List
        public int hashCode() {
            int iHashCode;
            synchronized (this.b) {
                iHashCode = i().hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection
        public List i() {
            return (List) super.i();
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            int iIndexOf;
            synchronized (this.b) {
                iIndexOf = i().indexOf(obj);
            }
            return iIndexOf;
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            int iLastIndexOf;
            synchronized (this.b) {
                iLastIndexOf = i().lastIndexOf(obj);
            }
            return iLastIndexOf;
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            return i().listIterator();
        }

        @Override // java.util.List
        public Object remove(int i) {
            Object objRemove;
            synchronized (this.b) {
                objRemove = i().remove(i);
            }
            return objRemove;
        }

        @Override // java.util.List
        public Object set(int i, Object obj) {
            Object obj2;
            synchronized (this.b) {
                obj2 = i().set(i, obj);
            }
            return obj2;
        }

        @Override // java.util.List
        public List subList(int i, int i2) {
            List listH;
            synchronized (this.b) {
                listH = Synchronized.h(i().subList(i, i2), this.b);
            }
            return listH;
        }

        @Override // java.util.List
        public ListIterator listIterator(int i) {
            return i().listIterator(i);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedAsMapEntries<K, V> extends SynchronizedSet<Map.Entry<K, Collection<V>>> {
        private static final long serialVersionUID = 0;

        public SynchronizedAsMapEntries(Set set, Object obj) {
            super(set, obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            boolean zN;
            synchronized (this.b) {
                zN = Maps.n(i(), obj);
            }
            return zN;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            boolean zB;
            synchronized (this.b) {
                zB = Collections2.b(i(), collection);
            }
            return zB;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            boolean zB;
            if (obj == this) {
                return true;
            }
            synchronized (this.b) {
                zB = Sets.b(i(), obj);
            }
            return zB;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new TransformedIterator<Map.Entry<K, Collection<V>>, Map.Entry<K, Collection<V>>>(super.iterator()) { // from class: com.google.common.collect.Synchronized.SynchronizedAsMapEntries.1
                @Override // com.google.common.collect.TransformedIterator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public Map.Entry a(final Map.Entry entry) {
                    return new ForwardingMapEntry<K, Collection<V>>() { // from class: com.google.common.collect.Synchronized.SynchronizedAsMapEntries.1.1
                        @Override // com.google.common.collect.ForwardingMapEntry, com.google.common.collect.ForwardingObject
                        public Map.Entry P0() {
                            return entry;
                        }

                        @Override // com.google.common.collect.ForwardingMapEntry, java.util.Map.Entry
                        /* renamed from: R0, reason: merged with bridge method [inline-methods] */
                        public Collection getValue() {
                            return Synchronized.q((Collection) entry.getValue(), SynchronizedAsMapEntries.this.b);
                        }
                    };
                }
            };
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            boolean zF;
            synchronized (this.b) {
                zF = Maps.F(i(), obj);
            }
            return zF;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            boolean zD;
            synchronized (this.b) {
                zD = Iterators.D(i().iterator(), collection);
            }
            return zD;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            boolean zF;
            synchronized (this.b) {
                zF = Iterators.F(i().iterator(), collection);
            }
            return zF;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            Object[] objArrH;
            synchronized (this.b) {
                objArrH = ObjectArrays.h(i());
            }
            return objArrH;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            Object[] objArrI;
            synchronized (this.b) {
                objArrI = ObjectArrays.i(i(), objArr);
            }
            return objArrI;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedNavigableMap<K, V> extends SynchronizedSortedMap<K, V> implements NavigableMap<K, V> {
        private static final long serialVersionUID = 0;
        public transient NavigableSet f;
        public transient NavigableMap g;
        public transient NavigableSet h;

        public SynchronizedNavigableMap(NavigableMap navigableMap, Object obj) {
            super(navigableMap, obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object obj) {
            Map.Entry entryM;
            synchronized (this.b) {
                entryM = Synchronized.m(h().ceilingEntry(obj), this.b);
            }
            return entryM;
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            Object objCeilingKey;
            synchronized (this.b) {
                objCeilingKey = h().ceilingKey(obj);
            }
            return objCeilingKey;
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            synchronized (this.b) {
                try {
                    NavigableSet navigableSet = this.f;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    NavigableSet navigableSetL = Synchronized.l(h().descendingKeySet(), this.b);
                    this.f = navigableSetL;
                    return navigableSetL;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            synchronized (this.b) {
                try {
                    NavigableMap navigableMap = this.g;
                    if (navigableMap != null) {
                        return navigableMap;
                    }
                    NavigableMap navigableMapK = Synchronized.k(h().descendingMap(), this.b);
                    this.g = navigableMapK;
                    return navigableMapK;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            Map.Entry entryM;
            synchronized (this.b) {
                entryM = Synchronized.m(h().firstEntry(), this.b);
            }
            return entryM;
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object obj) {
            Map.Entry entryM;
            synchronized (this.b) {
                entryM = Synchronized.m(h().floorEntry(obj), this.b);
            }
            return entryM;
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            Object objFloorKey;
            synchronized (this.b) {
                objFloorKey = h().floorKey(obj);
            }
            return objFloorKey;
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z) {
            NavigableMap navigableMapK;
            synchronized (this.b) {
                navigableMapK = Synchronized.k(h().headMap(obj, z), this.b);
            }
            return navigableMapK;
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object obj) {
            Map.Entry entryM;
            synchronized (this.b) {
                entryM = Synchronized.m(h().higherEntry(obj), this.b);
            }
            return entryM;
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            Object objHigherKey;
            synchronized (this.b) {
                objHigherKey = h().higherKey(obj);
            }
            return objHigherKey;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap
        /* renamed from: k, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableMap i() {
            return (NavigableMap) super.i();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Set keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            Map.Entry entryM;
            synchronized (this.b) {
                entryM = Synchronized.m(h().lastEntry(), this.b);
            }
            return entryM;
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object obj) {
            Map.Entry entryM;
            synchronized (this.b) {
                entryM = Synchronized.m(h().lowerEntry(obj), this.b);
            }
            return entryM;
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            Object objLowerKey;
            synchronized (this.b) {
                objLowerKey = h().lowerKey(obj);
            }
            return objLowerKey;
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            synchronized (this.b) {
                try {
                    NavigableSet navigableSet = this.h;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    NavigableSet navigableSetL = Synchronized.l(h().navigableKeySet(), this.b);
                    this.h = navigableSetL;
                    return navigableSetL;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            Map.Entry entryM;
            synchronized (this.b) {
                entryM = Synchronized.m(h().pollFirstEntry(), this.b);
            }
            return entryM;
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            Map.Entry entryM;
            synchronized (this.b) {
                entryM = Synchronized.m(h().pollLastEntry(), this.b);
            }
            return entryM;
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
            NavigableMap navigableMapK;
            synchronized (this.b) {
                navigableMapK = Synchronized.k(h().subMap(obj, z, obj2, z2), this.b);
            }
            return navigableMapK;
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z) {
            NavigableMap navigableMapK;
            synchronized (this.b) {
                navigableMapK = Synchronized.k(h().tailMap(obj, z), this.b);
            }
            return navigableMapK;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public SortedMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public SortedMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public SortedMap tailMap(Object obj) {
            return tailMap(obj, true);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SynchronizedNavigableSet<E> extends SynchronizedSortedSet<E> implements NavigableSet<E> {
        private static final long serialVersionUID = 0;
        public transient NavigableSet c;

        public SynchronizedNavigableSet(NavigableSet navigableSet, Object obj) {
            super(navigableSet, obj);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            Object objCeiling;
            synchronized (this.b) {
                objCeiling = i().ceiling(obj);
            }
            return objCeiling;
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return i().descendingIterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            synchronized (this.b) {
                try {
                    NavigableSet navigableSet = this.c;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    NavigableSet navigableSetL = Synchronized.l(i().descendingSet(), this.b);
                    this.c = navigableSetL;
                    return navigableSetL;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            Object objFloor;
            synchronized (this.b) {
                objFloor = i().floor(obj);
            }
            return objFloor;
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z) {
            NavigableSet navigableSetL;
            synchronized (this.b) {
                navigableSetL = Synchronized.l(i().headSet(obj, z), this.b);
            }
            return navigableSetL;
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            Object objHigher;
            synchronized (this.b) {
                objHigher = i().higher(obj);
            }
            return objHigher;
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            Object objLower;
            synchronized (this.b) {
                objLower = i().lower(obj);
            }
            return objLower;
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            Object objPollFirst;
            synchronized (this.b) {
                objPollFirst = i().pollFirst();
            }
            return objPollFirst;
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            Object objPollLast;
            synchronized (this.b) {
                objPollLast = i().pollLast();
            }
            return objPollLast;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet
        /* renamed from: q, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet i() {
            return (NavigableSet) super.i();
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
            NavigableSet navigableSetL;
            synchronized (this.b) {
                navigableSetL = Synchronized.l(i().subSet(obj, z, obj2, z2), this.b);
            }
            return navigableSetL;
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z) {
            NavigableSet navigableSetL;
            synchronized (this.b) {
                navigableSetL = Synchronized.l(i().tailSet(obj, z), this.b);
            }
            return navigableSetL;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet tailSet(Object obj) {
            return tailSet(obj, true);
        }
    }
}
