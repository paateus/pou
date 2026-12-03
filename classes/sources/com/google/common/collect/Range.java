package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.errorprone.annotations.Immutable;
import defpackage.cl3;
import java.io.Serializable;
import java.lang.Comparable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class Range<C extends Comparable> extends RangeGwtSerializationDependencies implements Predicate<C>, Serializable {
    public static final Range c = new Range(Cut.f(), Cut.d());
    private static final long serialVersionUID = 0;
    public final Cut a;
    public final Cut b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.collect.Range$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BoundType.values().length];
            a = iArr;
            try {
                iArr[BoundType.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[BoundType.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class LowerBoundFn implements Function<Range, Cut> {
        public static final LowerBoundFn a = new LowerBoundFn();

        @Override // com.google.common.base.Function
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cut apply(Range range) {
            return range.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class RangeLexOrdering extends Ordering<Range<?>> implements Serializable {
        public static final Ordering a = new RangeLexOrdering();
        private static final long serialVersionUID = 0;

        private RangeLexOrdering() {
        }

        @Override // com.google.common.collect.Ordering, java.util.Comparator
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public int compare(Range range, Range range2) {
            return ComparisonChain.f().d(range.a, range2.a).d(range.b, range2.b).e();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class UpperBoundFn implements Function<Range, Cut> {
        public static final UpperBoundFn a = new UpperBoundFn();

        @Override // com.google.common.base.Function
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cut apply(Range range) {
            return range.b;
        }
    }

    public Range(Cut cut, Cut cut2) {
        this.a = (Cut) Preconditions.r(cut);
        this.b = (Cut) Preconditions.r(cut2);
        if (cut.compareTo(cut2) > 0 || cut == Cut.d() || cut2 == Cut.f()) {
            on.a("Invalid range: ", x(cut, cut2));
            throw null;
        }
    }

    public static Range a() {
        return c;
    }

    public static Range c(Comparable comparable) {
        return h(Cut.i(comparable), Cut.d());
    }

    public static Range d(Comparable comparable) {
        return h(Cut.f(), Cut.e(comparable));
    }

    public static int f(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    public static Range h(Cut cut, Cut cut2) {
        return new Range(cut, cut2);
    }

    public static Range i(Comparable comparable, BoundType boundType) {
        int i = AnonymousClass1.a[boundType.ordinal()];
        if (i == 1) {
            return k(comparable);
        }
        if (i == 2) {
            return c(comparable);
        }
        cl3.a();
        return null;
    }

    public static Range k(Comparable comparable) {
        return h(Cut.e(comparable), Cut.d());
    }

    public static Range q(Comparable comparable) {
        return h(Cut.f(), Cut.i(comparable));
    }

    public static Function r() {
        return LowerBoundFn.a;
    }

    public static Range v(Comparable comparable, BoundType boundType, Comparable comparable2, BoundType boundType2) {
        Preconditions.r(boundType);
        Preconditions.r(boundType2);
        BoundType boundType3 = BoundType.OPEN;
        return h(boundType == boundType3 ? Cut.e(comparable) : Cut.i(comparable), boundType2 == boundType3 ? Cut.i(comparable2) : Cut.e(comparable2));
    }

    public static Ordering w() {
        return RangeLexOrdering.a;
    }

    public static String x(Cut cut, Cut cut2) {
        StringBuilder sb = new StringBuilder(16);
        cut.n(sb);
        sb.append("..");
        cut2.o(sb);
        return sb.toString();
    }

    public static Range y(Comparable comparable, BoundType boundType) {
        int i = AnonymousClass1.a[boundType.ordinal()];
        if (i == 1) {
            return q(comparable);
        }
        if (i == 2) {
            return d(comparable);
        }
        cl3.a();
        return null;
    }

    public static Function z() {
        return UpperBoundFn.a;
    }

    public BoundType A() {
        return this.b.v();
    }

    public Comparable B() {
        return this.b.p();
    }

    @Override // com.google.common.base.Predicate
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean apply(Comparable comparable) {
        return g(comparable);
    }

    public Range e(DiscreteDomain discreteDomain) {
        Preconditions.r(discreteDomain);
        Cut cutJ = this.a.j(discreteDomain);
        Cut cutJ2 = this.b.j(discreteDomain);
        return (cutJ == this.a && cutJ2 == this.b) ? this : h(cutJ, cutJ2);
    }

    @Override // com.google.common.base.Predicate
    public boolean equals(Object obj) {
        if (obj instanceof Range) {
            Range range = (Range) obj;
            if (this.a.equals(range.a) && this.b.equals(range.b)) {
                return true;
            }
        }
        return false;
    }

    public boolean g(Comparable comparable) {
        Preconditions.r(comparable);
        return this.a.r(comparable) && !this.b.r(comparable);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public boolean j(Range range) {
        return this.a.compareTo(range.a) <= 0 && this.b.compareTo(range.b) >= 0;
    }

    public boolean l() {
        return this.a != Cut.f();
    }

    public boolean m() {
        return this.b != Cut.d();
    }

    public Range n(Range range) {
        int iCompareTo = this.a.compareTo(range.a);
        int iCompareTo2 = this.b.compareTo(range.b);
        if (iCompareTo >= 0 && iCompareTo2 <= 0) {
            return this;
        }
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return range;
        }
        Cut cut = iCompareTo >= 0 ? this.a : range.a;
        Cut cut2 = iCompareTo2 <= 0 ? this.b : range.b;
        Preconditions.m(cut.compareTo(cut2) <= 0, "intersection is undefined for disconnected ranges %s and %s", this, range);
        return h(cut, cut2);
    }

    public boolean o(Range range) {
        return this.a.compareTo(range.b) <= 0 && range.a.compareTo(this.b) <= 0;
    }

    public boolean p() {
        return this.a.equals(this.b);
    }

    public Object readResolve() {
        return equals(c) ? a() : this;
    }

    public BoundType s() {
        return this.a.t();
    }

    public Comparable t() {
        return this.a.p();
    }

    public String toString() {
        return x(this.a, this.b);
    }
}
