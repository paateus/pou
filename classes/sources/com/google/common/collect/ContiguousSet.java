package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.lang.Comparable;
import java.util.NoSuchElementException;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ContiguousSet<C extends Comparable> extends ImmutableSortedSet<C> {
    public final DiscreteDomain e;

    public ContiguousSet(DiscreteDomain discreteDomain) {
        super(Ordering.e());
        this.e = discreteDomain;
    }

    public static ContiguousSet f0(Range range, DiscreteDomain discreteDomain) {
        Preconditions.r(range);
        Preconditions.r(discreteDomain);
        try {
            Range rangeN = !range.l() ? range.n(Range.c(discreteDomain.c())) : range;
            if (!range.m()) {
                rangeN = rangeN.n(Range.d(discreteDomain.b()));
            }
            if (!rangeN.p()) {
                Comparable comparableS = range.a.s(discreteDomain);
                Objects.requireNonNull(comparableS);
                Comparable comparableQ = range.b.q(discreteDomain);
                Objects.requireNonNull(comparableQ);
                if (Range.f(comparableS, comparableQ) <= 0) {
                    return new RegularContiguousSet(rangeN, discreteDomain);
                }
            }
            return new EmptyContiguousSet(discreteDomain);
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet L() {
        return new DescendingImmutableSortedSet(this);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet, java.util.SortedSet
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public ContiguousSet headSet(Comparable comparable) {
        return U((Comparable) Preconditions.r(comparable), false);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    /* renamed from: h0, reason: merged with bridge method [inline-methods] */
    public ContiguousSet headSet(Comparable comparable, boolean z) {
        return U((Comparable) Preconditions.r(comparable), z);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* renamed from: i0 */
    public abstract ContiguousSet U(Comparable comparable, boolean z);

    public abstract Range k0();

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet, java.util.SortedSet
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public ContiguousSet subSet(Comparable comparable, Comparable comparable2) {
        Preconditions.r(comparable);
        Preconditions.r(comparable2);
        Preconditions.d(comparator().compare(comparable, comparable2) <= 0);
        return Y(comparable, true, comparable2, false);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public ContiguousSet subSet(Comparable comparable, boolean z, Comparable comparable2, boolean z2) {
        Preconditions.r(comparable);
        Preconditions.r(comparable2);
        Preconditions.d(comparator().compare(comparable, comparable2) <= 0);
        return Y(comparable, z, comparable2, z2);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* renamed from: n0 */
    public abstract ContiguousSet Y(Comparable comparable, boolean z, Comparable comparable2, boolean z2);

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet, java.util.SortedSet
    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public ContiguousSet tailSet(Comparable comparable) {
        return b0((Comparable) Preconditions.r(comparable), true);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    /* renamed from: r0, reason: merged with bridge method [inline-methods] */
    public ContiguousSet tailSet(Comparable comparable, boolean z) {
        return b0((Comparable) Preconditions.r(comparable), z);
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    /* renamed from: s0 */
    public abstract ContiguousSet b0(Comparable comparable, boolean z);

    @Override // java.util.AbstractCollection
    public String toString() {
        return k0().toString();
    }
}
