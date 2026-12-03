package com.google.common.collect;

import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class AllEqualOrdering extends Ordering<Object> implements Serializable {
    public static final AllEqualOrdering a = new AllEqualOrdering();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return a;
    }

    @Override // com.google.common.collect.Ordering
    public ImmutableList b(Iterable iterable) {
        return ImmutableList.s(iterable);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return 0;
    }

    public String toString() {
        return "Ordering.allEqual()";
    }

    @Override // com.google.common.collect.Ordering
    public Ordering j() {
        return this;
    }
}
