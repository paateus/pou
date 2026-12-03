package com.google.common.collect;

import com.google.common.collect.Table;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
abstract class AbstractTable<R, C, V> implements Table<R, C, V> {
    public transient Set a;
    public transient Collection b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class CellSet extends AbstractSet<Table.Cell<R, C, V>> {
        public CellSet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractTable.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Table.Cell) {
                Table.Cell cell = (Table.Cell) obj;
                Map map = (Map) Maps.K(AbstractTable.this.f(), cell.b());
                if (map != null && Collections2.g(map.entrySet(), Maps.t(cell.a(), cell.getValue()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return AbstractTable.this.a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof Table.Cell) {
                Table.Cell cell = (Table.Cell) obj;
                Map map = (Map) Maps.K(AbstractTable.this.f(), cell.b());
                if (map != null && Collections2.h(map.entrySet(), Maps.t(cell.a(), cell.getValue()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return AbstractTable.this.size();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class Values extends AbstractCollection<V> {
        public Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractTable.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractTable.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractTable.this.h();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractTable.this.size();
        }
    }

    public abstract Iterator a();

    public boolean b(Object obj, Object obj2) {
        Map map = (Map) Maps.K(f(), obj);
        return map != null && Maps.J(map, obj2);
    }

    public Set c() {
        return new CellSet();
    }

    @Override // com.google.common.collect.Table
    public void clear() {
        Iterators.e(o().iterator());
    }

    @Override // com.google.common.collect.Table
    public boolean containsValue(Object obj) {
        Iterator<V> it = f().values().iterator();
        while (it.hasNext()) {
            if (((Map) it.next()).containsValue(obj)) {
                return true;
            }
        }
        return false;
    }

    public Collection d() {
        return new Values();
    }

    public Object e(Object obj, Object obj2) {
        Map map = (Map) Maps.K(f(), obj);
        if (map == null) {
            return null;
        }
        return Maps.K(map, obj2);
    }

    @Override // com.google.common.collect.Table
    public boolean equals(Object obj) {
        return Tables.b(this, obj);
    }

    public boolean g() {
        return size() == 0;
    }

    public Iterator h() {
        return new TransformedIterator<Table.Cell<R, C, V>, V>(this, o().iterator()) { // from class: com.google.common.collect.AbstractTable.1
            @Override // com.google.common.collect.TransformedIterator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object a(Table.Cell cell) {
                return cell.getValue();
            }
        };
    }

    @Override // com.google.common.collect.Table
    public int hashCode() {
        return o().hashCode();
    }

    @Override // com.google.common.collect.Table
    public Set o() {
        Set set = this.a;
        if (set != null) {
            return set;
        }
        Set setC = c();
        this.a = setC;
        return setC;
    }

    public String toString() {
        return f().toString();
    }

    @Override // com.google.common.collect.Table
    public Collection values() {
        Collection collection = this.b;
        if (collection != null) {
            return collection;
        }
        Collection collectionD = d();
        this.b = collectionD;
        return collectionD;
    }
}
