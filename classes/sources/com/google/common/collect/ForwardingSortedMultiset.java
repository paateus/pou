package com.google.common.collect;

import com.google.common.collect.Multiset;
import com.google.common.collect.SortedMultisets;
import java.util.Comparator;
import java.util.NavigableSet;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ForwardingSortedMultiset<E> extends ForwardingMultiset<E> implements SortedMultiset<E> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public abstract class StandardDescendingMultiset extends DescendingMultiset<E> {
        public final /* synthetic */ ForwardingSortedMultiset d;

        @Override // com.google.common.collect.DescendingMultiset
        public SortedMultiset T0() {
            return this.d;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class StandardElementSet extends SortedMultisets.NavigableElementSet<E> {
    }

    @Override // com.google.common.collect.SortedMultiset
    public SortedMultiset G() {
        return O0().G();
    }

    @Override // com.google.common.collect.SortedMultiset
    public SortedMultiset I0(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return O0().I0(obj, boundType, obj2, boundType2);
    }

    @Override // com.google.common.collect.ForwardingMultiset
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public abstract SortedMultiset O0();

    @Override // com.google.common.collect.SortedMultiset
    public SortedMultiset c0(Object obj, BoundType boundType) {
        return O0().c0(obj, boundType);
    }

    @Override // com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public Comparator comparator() {
        return O0().comparator();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry firstEntry() {
        return O0().firstEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry lastEntry() {
        return O0().lastEntry();
    }

    @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
    public NavigableSet n() {
        return O0().n();
    }

    @Override // com.google.common.collect.SortedMultiset
    public SortedMultiset p0(Object obj, BoundType boundType) {
        return O0().p0(obj, boundType);
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry pollFirstEntry() {
        return O0().pollFirstEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry pollLastEntry() {
        return O0().pollLastEntry();
    }
}
