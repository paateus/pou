package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class ReverseOrdering<T> extends Ordering<T> implements Serializable {
    private static final long serialVersionUID = 0;
    public final Ordering a;

    public ReverseOrdering(Ordering ordering) {
        this.a = (Ordering) Preconditions.r(ordering);
    }

    @Override // com.google.common.collect.Ordering
    public Object c(Object obj, Object obj2) {
        return this.a.d(obj, obj2);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.a.compare(obj2, obj);
    }

    @Override // com.google.common.collect.Ordering
    public Object d(Object obj, Object obj2) {
        return this.a.c(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReverseOrdering) {
            return this.a.equals(((ReverseOrdering) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return -this.a.hashCode();
    }

    @Override // com.google.common.collect.Ordering
    public Ordering j() {
        return this.a;
    }

    public String toString() {
        return this.a + ".reverse()";
    }
}
