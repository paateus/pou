package com.google.common.graph;

import com.google.common.base.Preconditions;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class MapRetrievalCache<K, V> extends MapIteratorCache<K, V> {
    public volatile transient CacheEntry c;
    public volatile transient CacheEntry d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class CacheEntry<K, V> {
        public final Object a;
        public final Object b;

        public CacheEntry(Object obj, Object obj2) {
            this.a = obj;
            this.b = obj2;
        }
    }

    @Override // com.google.common.graph.MapIteratorCache
    public Object d(Object obj) {
        Preconditions.r(obj);
        Object objE = e(obj);
        if (objE != null) {
            return objE;
        }
        Object objF = f(obj);
        if (objF != null) {
            i(obj, objF);
        }
        return objF;
    }

    @Override // com.google.common.graph.MapIteratorCache
    public Object e(Object obj) {
        Object objE = super.e(obj);
        if (objE != null) {
            return objE;
        }
        CacheEntry cacheEntry = this.c;
        if (cacheEntry != null && cacheEntry.a == obj) {
            return cacheEntry.b;
        }
        CacheEntry cacheEntry2 = this.d;
        if (cacheEntry2 == null || cacheEntry2.a != obj) {
            return null;
        }
        h(cacheEntry2);
        return cacheEntry2.b;
    }

    public final void h(CacheEntry cacheEntry) {
        this.d = this.c;
        this.c = cacheEntry;
    }

    public final void i(Object obj, Object obj2) {
        h(new CacheEntry(obj, obj2));
    }
}
