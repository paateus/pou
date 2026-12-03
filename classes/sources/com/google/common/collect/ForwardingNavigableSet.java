package com.google.common.collect;

import com.google.common.collect.Sets;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ForwardingNavigableSet<E> extends ForwardingSortedSet<E> implements NavigableSet<E> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class StandardDescendingSet extends Sets.DescendingSet<E> {
    }

    @Override // com.google.common.collect.ForwardingSortedSet
    /* renamed from: T0, reason: merged with bridge method [inline-methods] */
    public abstract NavigableSet P0();

    public SortedSet U0(Object obj) {
        return headSet(obj, false);
    }

    public SortedSet V0(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    public SortedSet W0(Object obj) {
        return tailSet(obj, true);
    }

    @Override // java.util.NavigableSet
    public Object ceiling(Object obj) {
        return O0().ceiling(obj);
    }

    @Override // java.util.NavigableSet
    public Iterator descendingIterator() {
        return O0().descendingIterator();
    }

    @Override // java.util.NavigableSet
    public NavigableSet descendingSet() {
        return O0().descendingSet();
    }

    @Override // java.util.NavigableSet
    public Object floor(Object obj) {
        return O0().floor(obj);
    }

    @Override // java.util.NavigableSet
    public NavigableSet headSet(Object obj, boolean z) {
        return O0().headSet(obj, z);
    }

    @Override // java.util.NavigableSet
    public Object higher(Object obj) {
        return O0().higher(obj);
    }

    @Override // java.util.NavigableSet
    public Object lower(Object obj) {
        return O0().lower(obj);
    }

    @Override // java.util.NavigableSet
    public Object pollFirst() {
        return O0().pollFirst();
    }

    @Override // java.util.NavigableSet
    public Object pollLast() {
        return O0().pollLast();
    }

    @Override // java.util.NavigableSet
    public NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return O0().subSet(obj, z, obj2, z2);
    }

    @Override // java.util.NavigableSet
    public NavigableSet tailSet(Object obj, boolean z) {
        return O0().tailSet(obj, z);
    }
}
