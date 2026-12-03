package com.google.common.collect;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
class CompactLinkedHashMap<K, V> extends CompactHashMap<K, V> {
    public transient long[] k;
    public transient int l;
    public transient int m;
    public final boolean n;

    public CompactLinkedHashMap(int i, boolean z) {
        super(i);
        this.n = z;
    }

    public static CompactLinkedHashMap c0() {
        return new CompactLinkedHashMap();
    }

    public static CompactLinkedHashMap d0(int i) {
        return new CompactLinkedHashMap(i);
    }

    @Override // com.google.common.collect.CompactHashMap
    public int C() {
        return this.l;
    }

    @Override // com.google.common.collect.CompactHashMap
    public int D(int i) {
        return ((int) f0(i)) - 1;
    }

    @Override // com.google.common.collect.CompactHashMap
    public void H(int i) {
        super.H(i);
        this.l = -2;
        this.m = -2;
    }

    @Override // com.google.common.collect.CompactHashMap
    public void I(int i, Object obj, Object obj2, int i2, int i3) {
        super.I(i, obj, obj2, i2, i3);
        j0(this.m, i);
        j0(i, -2);
    }

    @Override // com.google.common.collect.CompactHashMap
    public void L(int i, int i2) {
        int size = size() - 1;
        super.L(i, i2);
        j0(e0(i), D(i));
        if (i < size) {
            j0(e0(size), i);
            j0(i, D(size));
        }
        h0(size, 0L);
    }

    @Override // com.google.common.collect.CompactHashMap
    public void T(int i) {
        super.T(i);
        this.k = Arrays.copyOf(g0(), i);
    }

    @Override // com.google.common.collect.CompactHashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        if (M()) {
            return;
        }
        this.l = -2;
        this.m = -2;
        long[] jArr = this.k;
        if (jArr != null) {
            Arrays.fill(jArr, 0, size(), 0L);
        }
        super.clear();
    }

    public final int e0(int i) {
        return ((int) (f0(i) >>> 32)) - 1;
    }

    public final long f0(int i) {
        return g0()[i];
    }

    public final long[] g0() {
        long[] jArr = this.k;
        Objects.requireNonNull(jArr);
        return jArr;
    }

    public final void h0(int i, long j) {
        g0()[i] = j;
    }

    public final void i0(int i, int i2) {
        h0(i, (f0(i) & 4294967295L) | ((i2 + 1) << 32));
    }

    public final void j0(int i, int i2) {
        if (i == -2) {
            this.l = i2;
        } else {
            k0(i, i2);
        }
        if (i2 == -2) {
            this.m = i;
        } else {
            i0(i2, i);
        }
    }

    public final void k0(int i, int i2) {
        h0(i, (f0(i) & (-4294967296L)) | ((i2 + 1) & 4294967295L));
    }

    @Override // com.google.common.collect.CompactHashMap
    public void o(int i) {
        if (this.n) {
            j0(e0(i), D(i));
            j0(this.m, i);
            j0(i, -2);
            F();
        }
    }

    @Override // com.google.common.collect.CompactHashMap
    public int p(int i, int i2) {
        return i >= size() ? i2 : i;
    }

    @Override // com.google.common.collect.CompactHashMap
    public int q() {
        int iQ = super.q();
        this.k = new long[iQ];
        return iQ;
    }

    @Override // com.google.common.collect.CompactHashMap
    public Map r() {
        Map mapR = super.r();
        this.k = null;
        return mapR;
    }

    @Override // com.google.common.collect.CompactHashMap
    public Map v(int i) {
        return new LinkedHashMap(i, 1.0f, this.n);
    }

    public CompactLinkedHashMap(int i) {
        this(i, false);
    }

    public CompactLinkedHashMap() {
        this(3);
    }
}
