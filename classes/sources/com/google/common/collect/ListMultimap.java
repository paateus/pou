package com.google.common.collect;

import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public interface ListMultimap<K, V> extends Multimap<K, V> {
    @Override // 
    List a(Object obj);

    @Override // 
    List get(Object obj);
}
