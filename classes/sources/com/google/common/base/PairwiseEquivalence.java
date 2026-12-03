package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class PairwiseEquivalence<E, T extends E> extends Equivalence<Iterable<T>> implements Serializable {
    private static final long serialVersionUID = 1;
    public final Equivalence a;

    public boolean equals(Object obj) {
        if (obj instanceof PairwiseEquivalence) {
            return this.a.equals(((PairwiseEquivalence) obj).a);
        }
        return false;
    }

    @Override // com.google.common.base.Equivalence
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean a(Iterable iterable, Iterable iterable2) {
        Iterator it = iterable.iterator();
        Iterator it2 = iterable2.iterator();
        while (it.hasNext() && it2.hasNext()) {
            if (!this.a.d(it.next(), it2.next())) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    @Override // com.google.common.base.Equivalence
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public int b(Iterable iterable) {
        Iterator it = iterable.iterator();
        int iE = 78721;
        while (it.hasNext()) {
            iE = (iE * 24943) + this.a.e(it.next());
        }
        return iE;
    }

    public int hashCode() {
        return this.a.hashCode() ^ 1185147655;
    }

    public String toString() {
        return this.a + ".pairwise()";
    }
}
