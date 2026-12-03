package com.google.common.collect;

import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import defpackage.nl3;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class SortedMultisets {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class ElementSet<E> extends Multisets.ElementSet<E> implements SortedSet<E> {
        public final SortedMultiset a;

        public ElementSet(SortedMultiset sortedMultiset) {
            this.a = sortedMultiset;
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return f().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return SortedMultisets.d(f().firstEntry());
        }

        @Override // com.google.common.collect.Multisets.ElementSet
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final SortedMultiset f() {
            return this.a;
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object obj) {
            return f().c0(obj, BoundType.OPEN).n();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return Multisets.e(f().entrySet().iterator());
        }

        @Override // java.util.SortedSet
        public Object last() {
            return SortedMultisets.d(f().lastEntry());
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            return f().I0(obj, BoundType.CLOSED, obj2, BoundType.OPEN).n();
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            return f().p0(obj, BoundType.CLOSED).n();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class NavigableElementSet<E> extends ElementSet<E> implements NavigableSet<E> {
        public NavigableElementSet(SortedMultiset sortedMultiset) {
            super(sortedMultiset);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return SortedMultisets.c(f().p0(obj, BoundType.CLOSED).firstEntry());
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return new NavigableElementSet(f().G());
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return SortedMultisets.c(f().c0(obj, BoundType.CLOSED).lastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z) {
            return new NavigableElementSet(f().c0(obj, BoundType.e(z)));
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return SortedMultisets.c(f().p0(obj, BoundType.OPEN).firstEntry());
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return SortedMultisets.c(f().c0(obj, BoundType.OPEN).lastEntry());
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return SortedMultisets.c(f().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return SortedMultisets.c(f().pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
            return new NavigableElementSet(f().I0(obj, BoundType.e(z), obj2, BoundType.e(z2)));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z) {
            return new NavigableElementSet(f().p0(obj, BoundType.e(z)));
        }
    }

    private SortedMultisets() {
    }

    public static Object c(Multiset.Entry entry) {
        if (entry == null) {
            return null;
        }
        return entry.a();
    }

    public static Object d(Multiset.Entry entry) {
        if (entry != null) {
            return entry.a();
        }
        nl3.a();
        return null;
    }
}
