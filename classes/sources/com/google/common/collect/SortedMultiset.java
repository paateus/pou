package com.google.common.collect;

import com.google.common.collect.Multiset;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public interface SortedMultiset<E> extends SortedMultisetBridge<E>, SortedIterable<E> {
    SortedMultiset G();

    SortedMultiset I0(Object obj, BoundType boundType, Object obj2, BoundType boundType2);

    SortedMultiset c0(Object obj, BoundType boundType);

    Comparator comparator();

    @Override // com.google.common.collect.Multiset
    Set entrySet();

    Multiset.Entry firstEntry();

    Multiset.Entry lastEntry();

    @Override // com.google.common.collect.SortedMultisetBridge, com.google.common.collect.Multiset
    NavigableSet n();

    SortedMultiset p0(Object obj, BoundType boundType);

    Multiset.Entry pollFirstEntry();

    Multiset.Entry pollLastEntry();
}
