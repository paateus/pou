package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class ReverseNaturalOrdering extends Ordering<Comparable<?>> implements Serializable {
    public static final ReverseNaturalOrdering a = new ReverseNaturalOrdering();
    private static final long serialVersionUID = 0;

    private ReverseNaturalOrdering() {
    }

    private Object readResolve() {
        return a;
    }

    @Override // com.google.common.collect.Ordering
    public Ordering j() {
        return Ordering.e();
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        Preconditions.r(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public Comparable c(Comparable comparable, Comparable comparable2) {
        return (Comparable) NaturalOrdering.c.d(comparable, comparable2);
    }

    @Override // com.google.common.collect.Ordering
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public Comparable d(Comparable comparable, Comparable comparable2) {
        return (Comparable) NaturalOrdering.c.c(comparable, comparable2);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
