package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.Multiset;
import com.google.common.primitives.Ints;
import java.util.Comparator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class RegularImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {
    public static final long[] i = {0};
    public static final ImmutableSortedMultiset j = new RegularImmutableSortedMultiset(Ordering.e());
    public final transient RegularImmutableSortedSet e;
    public final transient long[] f;
    public final transient int g;
    public final transient int h;

    public RegularImmutableSortedMultiset(Comparator comparator) {
        this.e = ImmutableSortedSet.R(comparator);
        this.f = i;
        this.g = 0;
        this.h = 0;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.SortedMultiset
    /* renamed from: C */
    public ImmutableSortedMultiset p0(Object obj, BoundType boundType) {
        return E(this.e.h0(obj, Preconditions.r(boundType) == BoundType.CLOSED), this.h);
    }

    public final int D(int i2) {
        long[] jArr = this.f;
        int i3 = this.g;
        return (int) (jArr[(i3 + i2) + 1] - jArr[i3 + i2]);
    }

    public ImmutableSortedMultiset E(int i2, int i3) {
        Preconditions.w(i2, i3, this.h);
        return i2 == i3 ? ImmutableSortedMultiset.y(comparator()) : (i2 == 0 && i3 == this.h) ? this : new RegularImmutableSortedMultiset(this.e.f0(i2, i3), this.f, this.g + i2, i3 - i2);
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return s(0);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean h() {
        return this.g > 0 || this.h < this.f.length - 1;
    }

    @Override // com.google.common.collect.Multiset
    public int j0(Object obj) {
        int iIndexOf = this.e.indexOf(obj);
        if (iIndexOf >= 0) {
            return D(iIndexOf);
        }
        return 0;
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return s(this.h - 1);
    }

    @Override // com.google.common.collect.ImmutableMultiset
    public Multiset.Entry s(int i2) {
        return Multisets.h(this.e.c().get(i2), D(i2));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public int size() {
        long[] jArr = this.f;
        int i2 = this.g;
        return Ints.k(jArr[this.h + i2] - jArr[i2]);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset
    /* renamed from: x */
    public ImmutableSortedSet n() {
        return this.e;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.SortedMultiset
    /* renamed from: z */
    public ImmutableSortedMultiset c0(Object obj, BoundType boundType) {
        return E(0, this.e.g0(obj, Preconditions.r(boundType) == BoundType.CLOSED));
    }

    public RegularImmutableSortedMultiset(RegularImmutableSortedSet regularImmutableSortedSet, long[] jArr, int i2, int i3) {
        this.e = regularImmutableSortedSet;
        this.f = jArr;
        this.g = i2;
        this.h = i3;
    }
}
