package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.Multiset;
import com.google.common.collect.SortedMultisets;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
abstract class AbstractSortedMultiset<E> extends AbstractMultiset<E> implements SortedMultiset<E> {
    public final Comparator c;
    public transient SortedMultiset d;

    public AbstractSortedMultiset(Comparator comparator) {
        this.c = (Comparator) Preconditions.r(comparator);
    }

    @Override // com.google.common.collect.SortedMultiset
    public SortedMultiset G() {
        SortedMultiset sortedMultiset = this.d;
        if (sortedMultiset != null) {
            return sortedMultiset;
        }
        SortedMultiset sortedMultisetH = h();
        this.d = sortedMultisetH;
        return sortedMultisetH;
    }

    @Override // com.google.common.collect.SortedMultiset
    public SortedMultiset I0(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        Preconditions.r(boundType);
        Preconditions.r(boundType2);
        return p0(obj, boundType).c0(obj2, boundType2);
    }

    @Override // com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public Comparator comparator() {
        return this.c;
    }

    public Iterator descendingIterator() {
        return Multisets.j(G());
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry firstEntry() {
        Iterator itG = g();
        if (itG.hasNext()) {
            return (Multiset.Entry) itG.next();
        }
        return null;
    }

    public SortedMultiset h() {
        return new DescendingMultiset<E>() { // from class: com.google.common.collect.AbstractSortedMultiset.1DescendingMultisetImpl
            @Override // com.google.common.collect.DescendingMultiset
            public Iterator S0() {
                return AbstractSortedMultiset.this.k();
            }

            @Override // com.google.common.collect.DescendingMultiset
            public SortedMultiset T0() {
                return AbstractSortedMultiset.this;
            }

            @Override // com.google.common.collect.DescendingMultiset, com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return AbstractSortedMultiset.this.descendingIterator();
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultiset
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public NavigableSet c() {
        return new SortedMultisets.NavigableElementSet(this);
    }

    public abstract Iterator k();

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry lastEntry() {
        Iterator itK = k();
        if (itK.hasNext()) {
            return (Multiset.Entry) itK.next();
        }
        return null;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public NavigableSet n() {
        return (NavigableSet) super.n();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry pollFirstEntry() {
        Iterator itG = g();
        if (!itG.hasNext()) {
            return null;
        }
        Multiset.Entry entry = (Multiset.Entry) itG.next();
        Multiset.Entry entryH = Multisets.h(entry.a(), entry.getCount());
        itG.remove();
        return entryH;
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry pollLastEntry() {
        Iterator itK = k();
        if (!itK.hasNext()) {
            return null;
        }
        Multiset.Entry entry = (Multiset.Entry) itK.next();
        Multiset.Entry entryH = Multisets.h(entry.a(), entry.getCount());
        itK.remove();
        return entryH;
    }

    public AbstractSortedMultiset() {
        this(Ordering.e());
    }
}
