package com.google.common.primitives;

import com.google.common.base.Preconditions;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class UnsignedInteger extends Number implements Comparable<UnsignedInteger> {
    public static final UnsignedInteger b = c(0);
    public static final UnsignedInteger c = c(1);
    public static final UnsignedInteger d = c(-1);
    public final int a;

    public UnsignedInteger(int i) {
        this.a = i;
    }

    public static UnsignedInteger c(int i) {
        return new UnsignedInteger(i);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(UnsignedInteger unsignedInteger) {
        Preconditions.r(unsignedInteger);
        return UnsignedInts.a(this.a, unsignedInteger.a);
    }

    public String d(int i) {
        return UnsignedInts.d(this.a, i);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return longValue();
    }

    public boolean equals(Object obj) {
        return (obj instanceof UnsignedInteger) && this.a == ((UnsignedInteger) obj).a;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return longValue();
    }

    public int hashCode() {
        return this.a;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.a;
    }

    @Override // java.lang.Number
    public long longValue() {
        return UnsignedInts.c(this.a);
    }

    public String toString() {
        return d(10);
    }
}
