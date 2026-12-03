package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.collect.MapMaker;
import com.google.common.collect.MapMakerInternalMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class Interners {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class InternerBuilder {
        public final MapMaker a = new MapMaker();
        public boolean b = true;

        private InternerBuilder() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class InternerFunction<E> implements Function<E, E> {
        public final Interner a;

        @Override // com.google.common.base.Function
        public Object apply(Object obj) {
            return this.a.a(obj);
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof InternerFunction) {
                return this.a.equals(((InternerFunction) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class InternerImpl<E> implements Interner<E> {
        public final MapMakerInternalMap a;

        @Override // com.google.common.collect.Interner
        public Object a(Object obj) {
            Object key;
            do {
                MapMakerInternalMap.InternalEntry internalEntryE = this.a.e(obj);
                if (internalEntryE != null && (key = internalEntryE.getKey()) != null) {
                    return key;
                }
            } while (((MapMaker.Dummy) this.a.putIfAbsent(obj, MapMaker.Dummy.VALUE)) != null);
            return obj;
        }
    }

    private Interners() {
    }
}
