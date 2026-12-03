package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class NaturalOrdering extends Ordering<Comparable<?>> implements Serializable {
    public static final NaturalOrdering c = new NaturalOrdering();
    private static final long serialVersionUID = 0;
    public transient Ordering a;
    public transient Ordering b;

    private NaturalOrdering() {
    }

    private Object readResolve() {
        return c;
    }

    @Override // com.google.common.collect.Ordering
    public Ordering f() {
        Ordering ordering = this.a;
        if (ordering != null) {
            return ordering;
        }
        Ordering orderingF = super.f();
        this.a = orderingF;
        return orderingF;
    }

    @Override // com.google.common.collect.Ordering
    public Ordering g() {
        Ordering ordering = this.b;
        if (ordering != null) {
            return ordering;
        }
        Ordering orderingG = super.g();
        this.b = orderingG;
        return orderingG;
    }

    @Override // com.google.common.collect.Ordering
    public Ordering j() {
        return ReverseNaturalOrdering.a;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        Preconditions.r(comparable);
        Preconditions.r(comparable2);
        return comparable.compareTo(comparable2);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
