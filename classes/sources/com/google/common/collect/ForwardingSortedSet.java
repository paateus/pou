package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ForwardingSortedSet<E> extends ForwardingSet<E> implements SortedSet<E> {
    @Override // com.google.common.collect.ForwardingSet
    /* renamed from: S0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public abstract SortedSet O0();

    @Override // java.util.SortedSet
    public Comparator comparator() {
        return P0().comparator();
    }

    @Override // java.util.SortedSet
    public Object first() {
        return P0().first();
    }

    @Override // java.util.SortedSet
    public SortedSet headSet(Object obj) {
        return P0().headSet(obj);
    }

    @Override // java.util.SortedSet
    public Object last() {
        return P0().last();
    }

    @Override // java.util.SortedSet
    public SortedSet subSet(Object obj, Object obj2) {
        return P0().subSet(obj, obj2);
    }

    @Override // java.util.SortedSet
    public SortedSet tailSet(Object obj) {
        return P0().tailSet(obj);
    }
}
