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
public final class ImmutableIntArray implements Serializable {
    public static final ImmutableIntArray d = new ImmutableIntArray(new int[0]);
    public final int[] a;
    public final transient int b;
    public final int c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class AsList extends AbstractList<Integer> implements RandomAccess, Serializable {
        public final ImmutableIntArray a;

        public AsList(ImmutableIntArray immutableIntArray) {
            this.a = immutableIntArray;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return indexOf(obj) >= 0;
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Integer get(int i) {
            return Integer.valueOf(this.a.d(i));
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
                if (obj2 instanceof Integer) {
                    int i2 = i + 1;
                    if (this.a.a[i] == ((Integer) obj2).intValue()) {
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
            if (obj instanceof Integer) {
                return this.a.e(((Integer) obj).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Integer) {
                return this.a.h(((Integer) obj).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.i();
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i, int i2) {
            return this.a.j(i, i2).c();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.a.toString();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
    }

    public ImmutableIntArray(int[] iArr, int i, int i2) {
        this.a = iArr;
        this.b = i;
        this.c = i2;
    }

    public List c() {
        return new AsList();
    }

    public int d(int i) {
        Preconditions.p(i, i());
        return this.a[this.b + i];
    }

    public int e(int i) {
        for (int i2 = this.b; i2 < this.c; i2++) {
            if (this.a[i2] == i) {
                return i2 - this.b;
            }
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableIntArray)) {
            return false;
        }
        ImmutableIntArray immutableIntArray = (ImmutableIntArray) obj;
        if (i() != immutableIntArray.i()) {
            return false;
        }
        for (int i = 0; i < i(); i++) {
            if (d(i) != immutableIntArray.d(i)) {
                return false;
            }
        }
        return true;
    }

    public boolean f() {
        return this.c == this.b;
    }

    public final boolean g() {
        return this.b > 0 || this.c < this.a.length;
    }

    public int h(int i) {
        int i2;
        int i3 = this.c;
        do {
            i3--;
            i2 = this.b;
            if (i3 < i2) {
                return -1;
            }
        } while (this.a[i3] != i);
        return i3 - i2;
    }

    public int hashCode() {
        int iG = 1;
        for (int i = this.b; i < this.c; i++) {
            iG = (iG * 31) + Ints.g(this.a[i]);
        }
        return iG;
    }

    public int i() {
        return this.c - this.b;
    }

    public ImmutableIntArray j(int i, int i2) {
        Preconditions.w(i, i2, i());
        if (i == i2) {
            return d;
        }
        int[] iArr = this.a;
        int i3 = this.b;
        return new ImmutableIntArray(iArr, i + i3, i3 + i2);
    }

    public int[] k() {
        return Arrays.copyOfRange(this.a, this.b, this.c);
    }

    public ImmutableIntArray l() {
        return g() ? new ImmutableIntArray(k()) : this;
    }

    public Object readResolve() {
        return f() ? d : this;
    }

    public String toString() {
        if (f()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(i() * 5);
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
        return l();
    }

    public ImmutableIntArray(int[] iArr) {
        this(iArr, 0, iArr.length);
    }
}
