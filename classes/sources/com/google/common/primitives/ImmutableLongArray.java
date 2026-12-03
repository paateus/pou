package com.google.common.primitives;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
@Immutable
/* loaded from: /content/classes.dex */
public final class ImmutableLongArray implements Serializable {
    public static final ImmutableLongArray d = new ImmutableLongArray(new long[0]);
    public final long[] a;
    public final transient int b;
    public final int c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class AsList extends AbstractList<Long> implements RandomAccess, Serializable {
        public final ImmutableLongArray a;

        public AsList(ImmutableLongArray immutableLongArray) {
            this.a = immutableLongArray;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return indexOf(obj) >= 0;
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Long get(int i) {
            return Long.valueOf(this.a.f(i));
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj instanceof AsList) {
                return this.a.equals(((AsList) obj).a);
            }
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            if (size() != list.size()) {
                return false;
            }
            int i = this.a.b;
            for (Object obj2 : list) {
                if (obj2 instanceof Long) {
                    int i2 = i + 1;
                    if (this.a.a[i] == ((Long) obj2).longValue()) {
                        i = i2;
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.a.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            if (obj instanceof Long) {
                return this.a.g(((Long) obj).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Long) {
                return this.a.j(((Long) obj).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.k();
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i, int i2) {
            return this.a.l(i, i2).d();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.a.toString();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public long[] a;
        public int b = 0;

        public Builder(int i) {
            this.a = new long[i];
        }

        public static int d(int i, int i2) {
            if (i2 < 0) {
                mn.a("cannot store more than MAX_VALUE elements");
                return 0;
            }
            int iHighestOneBit = i + (i >> 1) + 1;
            if (iHighestOneBit < i2) {
                iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        public Builder a(long j) {
            c(1);
            long[] jArr = this.a;
            int i = this.b;
            jArr[i] = j;
            this.b = i + 1;
            return this;
        }

        public ImmutableLongArray b() {
            if (this.b == 0) {
                return ImmutableLongArray.d;
            }
            return new ImmutableLongArray(this.a, 0, this.b);
        }

        public final void c(int i) {
            int i2 = this.b + i;
            long[] jArr = this.a;
            if (i2 > jArr.length) {
                this.a = Arrays.copyOf(jArr, d(jArr.length, i2));
            }
        }
    }

    public ImmutableLongArray(long[] jArr, int i, int i2) {
        this.a = jArr;
        this.b = i;
        this.c = i2;
    }

    public static Builder e() {
        return new Builder(10);
    }

    public List d() {
        return new AsList();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableLongArray)) {
            return false;
        }
        ImmutableLongArray immutableLongArray = (ImmutableLongArray) obj;
        if (k() != immutableLongArray.k()) {
            return false;
        }
        for (int i = 0; i < k(); i++) {
            if (f(i) != immutableLongArray.f(i)) {
                return false;
            }
        }
        return true;
    }

    public long f(int i) {
        Preconditions.p(i, k());
        return this.a[this.b + i];
    }

    public int g(long j) {
        for (int i = this.b; i < this.c; i++) {
            if (this.a[i] == j) {
                return i - this.b;
            }
        }
        return -1;
    }

    public boolean h() {
        return this.c == this.b;
    }

    public int hashCode() {
        int iE = 1;
        for (int i = this.b; i < this.c; i++) {
            iE = (iE * 31) + Longs.e(this.a[i]);
        }
        return iE;
    }

    public final boolean i() {
        return this.b > 0 || this.c < this.a.length;
    }

    public int j(long j) {
        int i;
        int i2 = this.c;
        do {
            i2--;
            i = this.b;
            if (i2 < i) {
                return -1;
            }
        } while (this.a[i2] != j);
        return i2 - i;
    }

    public int k() {
        return this.c - this.b;
    }

    public ImmutableLongArray l(int i, int i2) {
        Preconditions.w(i, i2, k());
        if (i == i2) {
            return d;
        }
        long[] jArr = this.a;
        int i3 = this.b;
        return new ImmutableLongArray(jArr, i + i3, i3 + i2);
    }

    public long[] m() {
        return Arrays.copyOfRange(this.a, this.b, this.c);
    }

    public ImmutableLongArray n() {
        return i() ? new ImmutableLongArray(m()) : this;
    }

    public Object readResolve() {
        return h() ? d : this;
    }

    public String toString() {
        if (h()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(k() * 5);
        sb.append('[');
        sb.append(this.a[this.b]);
        int i = this.b;
        while (true) {
            i++;
            if (i >= this.c) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(this.a[i]);
        }
    }

    public Object writeReplace() {
        return n();
    }

    public ImmutableLongArray(long[] jArr) {
        this(jArr, 0, jArr.length);
    }
}
