package com.google.common.collect;

import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class NullsFirstOrdering<T> extends Ordering<T> implements Serializable {
    private static final long serialVersionUID = 0;
    public final Ordering a;

    public NullsFirstOrdering(Ordering ordering) {
        this.a = ordering;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return -1;
        }
        if (obj2 == null) {
            return 1;
        }
        return this.a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NullsFirstOrdering) {
            return this.a.equals(((NullsFirstOrdering) obj).a);
        }
        return false;
    }

    @Override // com.google.common.collect.Ordering
    public Ordering g() {
        return this.a.g();
    }

    public int hashCode() {
        return this.a.hashCode() ^ 957692532;
    }

    @Override // com.google.common.collect.Ordering
    public Ordering j() {
        return this.a.j().g();
    }

    public String toString() {
        return this.a + ".nullsFirst()";
    }

    @Override // com.google.common.collect.Ordering
    public Ordering f() {
        return this;
    }
}
