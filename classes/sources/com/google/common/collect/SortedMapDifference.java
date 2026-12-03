package com.google.common.collect;

import java.util.SortedMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public interface SortedMapDifference<K, V> extends MapDifference<K, V> {
    @Override // com.google.common.collect.MapDifference
    SortedMap a();

    @Override // com.google.common.collect.MapDifference
    SortedMap b();

    @Override // com.google.common.collect.MapDifference
    SortedMap c();

    @Override // com.google.common.collect.MapDifference
    SortedMap d();
}
