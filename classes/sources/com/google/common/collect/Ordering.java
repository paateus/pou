package com.google.common.collect;

import com.google.common.base.Function;
import defpackage.cl3;
import java.util.Comparator;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class Ordering<T> implements Comparator<T> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class ArbitraryOrdering extends Ordering<Object> {
        public final AtomicInteger a = new AtomicInteger(0);
        public final ConcurrentMap b = Platform.i(new MapMaker()).i();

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
            int iL = l(obj);
            int iL2 = l(obj2);
            if (iL != iL2) {
                return iL < iL2 ? -1 : 1;
            }
            int iCompareTo = k(obj).compareTo(k(obj2));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            cl3.a();
            return 0;
        }

        public final Integer k(Object obj) {
            Integer numValueOf = (Integer) this.b.get(obj);
            if (numValueOf == null) {
                numValueOf = Integer.valueOf(this.a.getAndIncrement());
                Integer num = (Integer) this.b.putIfAbsent(obj, numValueOf);
                if (num != null) {
                    return num;
                }
            }
            return numValueOf;
        }

        public int l(Object obj) {
            return System.identityHashCode(obj);
        }

        public String toString() {
            return "Ordering.arbitrary()";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class ArbitraryOrderingHolder {
        public static final Ordering a = new ArbitraryOrdering();

        private ArbitraryOrderingHolder() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class IncomparableValueException extends ClassCastException {
        private static final long serialVersionUID = 0;
        public final Object a;

        public IncomparableValueException(Object obj) {
            super("Cannot compare value: " + obj);
            this.a = obj;
        }
    }

    public static Ordering a(Comparator comparator) {
        return comparator instanceof Ordering ? (Ordering) comparator : new ComparatorOrdering(comparator);
    }

    public static Ordering e() {
        return NaturalOrdering.c;
    }

    public ImmutableList b(Iterable iterable) {
        return ImmutableList.H(this, iterable);
    }

    public Object c(Object obj, Object obj2) {
        return compare(obj, obj2) >= 0 ? obj : obj2;
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);

    public Object d(Object obj, Object obj2) {
        return compare(obj, obj2) <= 0 ? obj : obj2;
    }

    public Ordering f() {
        return new NullsFirstOrdering(this);
    }

    public Ordering g() {
        return new NullsLastOrdering(this);
    }

    public Ordering h() {
        return i(Maps.v());
    }

    public Ordering i(Function function) {
        return new ByFunctionOrdering(function, this);
    }

    public Ordering j() {
        return new ReverseOrdering(this);
    }
}
