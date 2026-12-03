package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Comparator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class Comparators {
    private Comparators() {
    }

    public static Comparator a(Comparator comparator) {
        return new LexicographicalOrdering((Comparator) Preconditions.r(comparator));
    }

    public static Comparable b(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2) >= 0 ? comparable : comparable2;
    }
}
