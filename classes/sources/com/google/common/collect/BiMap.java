package com.google.common.collect;

import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public interface BiMap<K, V> extends Map<K, V> {
    BiMap B0();

    @Override // com.google.common.collect.BiMap
    Set values();
}
