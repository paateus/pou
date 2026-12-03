package com.google.common.base;

import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class FunctionalEquivalence<F, T> extends Equivalence<F> implements Serializable {
    private static final long serialVersionUID = 0;
    public final Function a;
    public final Equivalence b;

    @Override // com.google.common.base.Equivalence
    public boolean a(Object obj, Object obj2) {
        return this.b.d(this.a.apply(obj), this.a.apply(obj2));
    }

    @Override // com.google.common.base.Equivalence
    public int b(Object obj) {
        return this.b.e(this.a.apply(obj));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FunctionalEquivalence) {
            FunctionalEquivalence functionalEquivalence = (FunctionalEquivalence) obj;
            if (this.a.equals(functionalEquivalence.a) && this.b.equals(functionalEquivalence.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.b(this.a, this.b);
    }

    public String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
