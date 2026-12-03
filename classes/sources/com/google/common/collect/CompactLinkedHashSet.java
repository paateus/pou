package com.google.common.collect;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
class CompactLinkedHashSet<E> extends CompactHashSet<E> {
    public transient int[] f;
    public transient int[] g;
    public transient int h;
    public transient int i;

    public CompactLinkedHashSet() {
    }

    public static CompactLinkedHashSet L(int i) {
        return new CompactLinkedHashSet(i);
    }

    @Override // com.google.common.collect.CompactHashSet
    public void E(int i) {
        super.E(i);
        this.f = Arrays.copyOf(P(), i);
        this.g = Arrays.copyOf(R(), i);
    }

    public final int N(int i) {
        return P()[i] - 1;
    }

    public final int[] P() {
        int[] iArr = this.f;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final int[] R() {
        int[] iArr = this.g;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final void S(int i, int i2) {
        P()[i] = i2 + 1;
    }

    public final void T(int i, int i2) {
        if (i == -2) {
            this.h = i2;
        } else {
            U(i, i2);
        }
        if (i2 == -2) {
            this.i = i;
        } else {
            S(i2, i);
        }
    }

    public final void U(int i, int i2) {
        R()[i] = i2 + 1;
    }

    @Override // com.google.common.collect.CompactHashSet
    public int c(int i, int i2) {
        return i >= size() ? i2 : i;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (z()) {
            return;
        }
        this.h = -2;
        this.i = -2;
        int[] iArr = this.f;
        if (iArr != null && this.g != null) {
            Arrays.fill(iArr, 0, size(), 0);
            Arrays.fill(this.g, 0, size(), 0);
        }
        super.clear();
    }

    @Override // com.google.common.collect.CompactHashSet
    public int d() {
        int iD = super.d();
        this.f = new int[iD];
        this.g = new int[iD];
        return iD;
    }

    @Override // com.google.common.collect.CompactHashSet
    public Set e() {
        Set setE = super.e();
        this.f = null;
        this.g = null;
        return setE;
    }

    @Override // com.google.common.collect.CompactHashSet
    public int q() {
        return this.h;
    }

    @Override // com.google.common.collect.CompactHashSet
    public int r(int i) {
        return R()[i] - 1;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return ObjectArrays.h(this);
    }

    @Override // com.google.common.collect.CompactHashSet
    public void w(int i) {
        super.w(i);
        this.h = -2;
        this.i = -2;
    }

    @Override // com.google.common.collect.CompactHashSet
    public void x(int i, Object obj, int i2, int i3) {
        super.x(i, obj, i2, i3);
        T(this.i, i);
        T(i, -2);
    }

    @Override // com.google.common.collect.CompactHashSet
    public void y(int i, int i2) {
        int size = size() - 1;
        super.y(i, i2);
        T(N(i), r(i));
        if (i < size) {
            T(N(size), i);
            T(i, r(size));
        }
        P()[size] = 0;
        R()[size] = 0;
    }

    public CompactLinkedHashSet(int i) {
        super(i);
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        return ObjectArrays.i(this, objArr);
    }
}
