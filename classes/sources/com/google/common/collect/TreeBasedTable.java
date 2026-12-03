package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.collect.Maps;
import defpackage.nl3;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public class TreeBasedTable<R, C, V> extends StandardRowSortedTable<R, C, V> {
    private static final long serialVersionUID = 0;
    public final Comparator h;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Factory<C, V> implements Supplier<TreeMap<C, V>>, Serializable {
        private static final long serialVersionUID = 0;
        public final Comparator a;

        @Override // com.google.common.base.Supplier
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TreeMap get() {
            return new TreeMap(this.a);
        }
    }

    public Comparator E() {
        return this.h;
    }

    @Override // com.google.common.collect.StandardTable
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public SortedMap z(Object obj) {
        return new TreeRow(this, obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable
    public /* bridge */ /* synthetic */ boolean b(Object obj, Object obj2) {
        return super.b(obj, obj2);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable
    public /* bridge */ /* synthetic */ Object e(Object obj, Object obj2) {
        return super.e(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.StandardTable
    public /* bridge */ /* synthetic */ Map l(Object obj) {
        return super.l(obj);
    }

    @Override // com.google.common.collect.StandardTable
    public /* bridge */ /* synthetic */ Set m() {
        return super.m();
    }

    @Override // com.google.common.collect.StandardTable
    public /* bridge */ /* synthetic */ boolean n(Object obj) {
        return super.n(obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ Set o() {
        return super.o();
    }

    @Override // com.google.common.collect.StandardTable
    public /* bridge */ /* synthetic */ boolean q(Object obj) {
        return super.q(obj);
    }

    @Override // com.google.common.collect.StandardTable
    public Iterator r() {
        final Comparator comparatorE = E();
        final UnmodifiableIterator unmodifiableIteratorX = Iterators.x(Iterables.r(this.c.values(), new Function() { // from class: fx2
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return ((Map) obj).keySet().iterator();
            }
        }), comparatorE);
        return new AbstractIterator<C>(this) { // from class: com.google.common.collect.TreeBasedTable.1
            public Object c;

            @Override // com.google.common.collect.AbstractIterator
            public Object b() {
                while (unmodifiableIteratorX.hasNext()) {
                    Object next = unmodifiableIteratorX.next();
                    Object obj = this.c;
                    if (obj == null || comparatorE.compare(next, obj) != 0) {
                        this.c = next;
                        return next;
                    }
                }
                this.c = null;
                return c();
            }
        };
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.AbstractTable
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.StandardTable
    public /* bridge */ /* synthetic */ Object v(Object obj, Object obj2, Object obj3) {
        return super.v(obj, obj2, obj3);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    @Override // com.google.common.collect.StandardTable
    public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
        return super.w(obj, obj2);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ Map y0() {
        return super.y0();
    }

    @Override // com.google.common.collect.StandardRowSortedTable, com.google.common.collect.StandardTable, com.google.common.collect.Table
    public SortedMap f() {
        return super.f();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class TreeRow extends StandardTable<R, C, V>.Row implements SortedMap<C, V> {
        public final Object d;
        public final Object e;
        public transient SortedMap f;

        public TreeRow(Object obj, Object obj2, Object obj3) {
            super(obj);
            this.d = obj2;
            this.e = obj3;
            Preconditions.d(obj2 == null || obj3 == null || g(obj2, obj3) <= 0);
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return TreeBasedTable.this.E();
        }

        @Override // com.google.common.collect.StandardTable.Row, java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return j(obj) && super.containsKey(obj);
        }

        @Override // com.google.common.collect.StandardTable.Row
        public void d() {
            k();
            SortedMap sortedMap = this.f;
            if (sortedMap == null || !sortedMap.isEmpty()) {
                return;
            }
            TreeBasedTable.this.c.remove(this.a);
            this.f = null;
            this.b = null;
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            e();
            Map map = this.b;
            if (map != null) {
                return ((SortedMap) map).firstKey();
            }
            nl3.a();
            return null;
        }

        public int g(Object obj, Object obj2) {
            return comparator().compare(obj, obj2);
        }

        @Override // com.google.common.collect.StandardTable.Row
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public SortedMap b() {
            k();
            SortedMap sortedMapTailMap = this.f;
            if (sortedMapTailMap == null) {
                return null;
            }
            Object obj = this.d;
            if (obj != null) {
                sortedMapTailMap = sortedMapTailMap.tailMap(obj);
            }
            Object obj2 = this.e;
            return obj2 != null ? sortedMapTailMap.headMap(obj2) : sortedMapTailMap;
        }

        @Override // java.util.SortedMap
        public SortedMap headMap(Object obj) {
            Preconditions.d(j(Preconditions.r(obj)));
            return new TreeRow(this.a, this.d, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public SortedSet keySet() {
            return new Maps.SortedKeySet(this);
        }

        public boolean j(Object obj) {
            if (obj == null) {
                return false;
            }
            Object obj2 = this.d;
            if (obj2 != null && g(obj2, obj) > 0) {
                return false;
            }
            Object obj3 = this.e;
            return obj3 == null || g(obj3, obj) > 0;
        }

        public void k() {
            SortedMap sortedMap = this.f;
            if (sortedMap == null || (sortedMap.isEmpty() && TreeBasedTable.this.c.containsKey(this.a))) {
                this.f = (SortedMap) TreeBasedTable.this.c.get(this.a);
            }
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            e();
            Map map = this.b;
            if (map != null) {
                return ((SortedMap) map).lastKey();
            }
            nl3.a();
            return null;
        }

        @Override // com.google.common.collect.StandardTable.Row, java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            Preconditions.d(j(Preconditions.r(obj)));
            return super.put(obj, obj2);
        }

        @Override // java.util.SortedMap
        public SortedMap subMap(Object obj, Object obj2) {
            Preconditions.d(j(Preconditions.r(obj)) && j(Preconditions.r(obj2)));
            return new TreeRow(this.a, obj, obj2);
        }

        @Override // java.util.SortedMap
        public SortedMap tailMap(Object obj) {
            Preconditions.d(j(Preconditions.r(obj)));
            return new TreeRow(this.a, obj, this.e);
        }

        public TreeRow(TreeBasedTable treeBasedTable, Object obj) {
            this(obj, null, null);
        }
    }
}
