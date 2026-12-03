package com.google.common.collect;

import com.google.common.collect.Multimaps;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
abstract class AbstractMultimap<K, V> implements Multimap<K, V> {
    public transient Collection a;
    public transient Set b;
    public transient Multiset c;
    public transient Collection d;
    public transient Map e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class Entries extends Multimaps.Entries<K, V> {
        public Entries() {
        }

        @Override // com.google.common.collect.Multimaps.Entries
        public Multimap c() {
            return AbstractMultimap.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractMultimap.this.i();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class EntrySet extends AbstractMultimap<K, V>.Entries implements Set<Map.Entry<K, V>> {
        public EntrySet(AbstractMultimap abstractMultimap) {
            super();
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
    public class Values extends AbstractCollection<V> {
        public Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractMultimap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractMultimap.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractMultimap.this.j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractMultimap.this.size();
        }
    }

    @Override // com.google.common.collect.Multimap
    public boolean C0(Object obj, Object obj2) {
        Collection collection = (Collection) z0().get(obj);
        return collection != null && collection.contains(obj2);
    }

    public abstract Map b();

    public abstract Collection c();

    @Override // com.google.common.collect.Multimap
    public boolean containsValue(Object obj) {
        Iterator<V> it = z0().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.Multimap
    public Collection d() {
        Collection collection = this.a;
        if (collection != null) {
            return collection;
        }
        Collection collectionC = c();
        this.a = collectionC;
        return collectionC;
    }

    @Override // com.google.common.collect.Multimap
    public boolean equals(Object obj) {
        return Multimaps.c(this, obj);
    }

    public abstract Set f();

    public abstract Multiset g();

    public abstract Collection h();

    @Override // com.google.common.collect.Multimap
    public Multiset h0() {
        Multiset multiset = this.c;
        if (multiset != null) {
            return multiset;
        }
        Multiset multisetG = g();
        this.c = multisetG;
        return multisetG;
    }

    @Override // com.google.common.collect.Multimap
    public int hashCode() {
        return z0().hashCode();
    }

    public abstract Iterator i();

    @Override // com.google.common.collect.Multimap
    public boolean isEmpty() {
        return size() == 0;
    }

    public Iterator j() {
        return Maps.Z(d().iterator());
    }

    public Collection k() {
        Collection collection = this.d;
        if (collection != null) {
            return collection;
        }
        Collection collectionH = h();
        this.d = collectionH;
        return collectionH;
    }

    @Override // com.google.common.collect.Multimap
    public Set keySet() {
        Set set = this.b;
        if (set != null) {
            return set;
        }
        Set setF = f();
        this.b = setF;
        return setF;
    }

    @Override // com.google.common.collect.Multimap
    public boolean put(Object obj, Object obj2) {
        return get(obj).add(obj2);
    }

    @Override // com.google.common.collect.Multimap
    public boolean remove(Object obj, Object obj2) {
        Collection collection = (Collection) z0().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return z0().toString();
    }

    @Override // com.google.common.collect.Multimap
    public Map z0() {
        Map map = this.e;
        if (map != null) {
            return map;
        }
        Map mapB = b();
        this.e = mapB;
        return mapB;
    }
}
