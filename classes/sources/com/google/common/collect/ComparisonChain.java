package com.google.common.collect;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ComparisonChain {
    public static final ComparisonChain a = new ComparisonChain() { // from class: com.google.common.collect.ComparisonChain.1
        @Override // com.google.common.collect.ComparisonChain
        public ComparisonChain d(Comparable comparable, Comparable comparable2) {
            return g(comparable.compareTo(comparable2));
        }

        @Override // com.google.common.collect.ComparisonChain
        public int e() {
            return 0;
        }

        public ComparisonChain g(int i) {
            return i < 0 ? ComparisonChain.b : i > 0 ? ComparisonChain.c : ComparisonChain.a;
        }
    };
    public static final ComparisonChain b = new InactiveComparisonChain(-1);
    public static final ComparisonChain c = new InactiveComparisonChain(1);

    public static ComparisonChain f() {
        return a;
    }

    public abstract ComparisonChain d(Comparable comparable, Comparable comparable2);

    public abstract int e();

    private ComparisonChain() {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class InactiveComparisonChain extends ComparisonChain {
        public final int d;

        public InactiveComparisonChain(int i) {
            super();
            this.d = i;
        }

        @Override // com.google.common.collect.ComparisonChain
        public int e() {
            return this.d;
        }

        @Override // com.google.common.collect.ComparisonChain
        public ComparisonChain d(Comparable comparable, Comparable comparable2) {
            return this;
        }
    }
}
