package com.google.common.cache;

import com.google.common.collect.ForwardingObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ForwardingCache<K, V> extends ForwardingObject implements Cache<K, V> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class SimpleForwardingCache<K, V> extends ForwardingCache<K, V> {
        public final Cache a;

        @Override // com.google.common.cache.ForwardingCache, com.google.common.collect.ForwardingObject
        /* renamed from: P0, reason: merged with bridge method [inline-methods] */
        public final Cache O0() {
            return this.a;
        }
    }

    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: P0 */
    public abstract Cache O0();
}
