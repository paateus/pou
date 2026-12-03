package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import com.google.common.primitives.Ints;
import defpackage.nl3;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class EnumMultiset<E extends Enum<E>> extends AbstractMultiset<E> implements Serializable {
    private static final long serialVersionUID = 0;
    public transient Class c;
    public transient Enum[] d;
    public transient int[] e;
    public transient int f;
    public transient long g;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public abstract class Itr<T> implements Iterator<T> {
        public int a = 0;
        public int b = -1;

        public Itr() {
        }

        public abstract Object a(int i);

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (this.a < EnumMultiset.this.d.length) {
                int[] iArr = EnumMultiset.this.e;
                int i = this.a;
                if (iArr[i] > 0) {
                    return true;
                }
                this.a = i + 1;
            }
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                nl3.a();
                return null;
            }
            Object objA = a(this.a);
            int i = this.a;
            this.b = i;
            this.a = i + 1;
            return objA;
        }

        @Override // java.util.Iterator
        public void remove() {
            CollectPreconditions.e(this.b >= 0);
            if (EnumMultiset.this.e[this.b] > 0) {
                EnumMultiset.k(EnumMultiset.this);
                EnumMultiset.o(EnumMultiset.this, r0.e[this.b]);
                EnumMultiset.this.e[this.b] = 0;
            }
            this.b = -1;
        }
    }

    public static /* synthetic */ int k(EnumMultiset enumMultiset) {
        int i = enumMultiset.f;
        enumMultiset.f = i - 1;
        return i;
    }

    public static /* synthetic */ long o(EnumMultiset enumMultiset, long j) {
        long j2 = enumMultiset.g - j;
        enumMultiset.g = j2;
        return j2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Class cls = (Class) objectInputStream.readObject();
        this.c = cls;
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        this.d = enumArr;
        this.e = new int[enumArr.length];
        Serialization.f(this, objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.c);
        Serialization.k(this, objectOutputStream);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ boolean Q(Object obj, int i, int i2) {
        return super.Q(obj, i, i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        Arrays.fill(this.e, 0);
        this.g = 0L;
        this.f = 0;
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.AbstractMultiset
    public int e() {
        return this.f;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.AbstractMultiset
    public Iterator f() {
        return new EnumMultiset<E>.Itr<E>() { // from class: com.google.common.collect.EnumMultiset.1
            @Override // com.google.common.collect.EnumMultiset.Itr
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Enum a(int i) {
                return EnumMultiset.this.d[i];
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultiset
    public Iterator g() {
        return new EnumMultiset<E>.Itr<Multiset.Entry<E>>() { // from class: com.google.common.collect.EnumMultiset.2
            @Override // com.google.common.collect.EnumMultiset.Itr
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Multiset.Entry a(final int i) {
                return new Multisets.AbstractEntry<E>() { // from class: com.google.common.collect.EnumMultiset.2.1
                    @Override // com.google.common.collect.Multiset.Entry
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public Enum a() {
                        return EnumMultiset.this.d[i];
                    }

                    @Override // com.google.common.collect.Multiset.Entry
                    public int getCount() {
                        return EnumMultiset.this.e[i];
                    }
                };
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
    public Iterator iterator() {
        return Multisets.j(this);
    }

    @Override // com.google.common.collect.Multiset
    public int j0(Object obj) {
        if (obj == null || !s(obj)) {
            return 0;
        }
        return this.e[((Enum) obj).ordinal()];
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ Set n() {
        return super.n();
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public int A(Enum r8, int i) {
        r(r8);
        CollectPreconditions.b(i, "occurrences");
        if (i == 0) {
            return j0(r8);
        }
        int iOrdinal = r8.ordinal();
        int i2 = this.e[iOrdinal];
        long j = i;
        long j2 = i2 + j;
        Preconditions.i(j2 <= 2147483647L, "too many occurrences: %s", j2);
        this.e[iOrdinal] = (int) j2;
        if (i2 == 0) {
            this.f++;
        }
        this.g += j;
        return i2;
    }

    public final void r(Object obj) {
        Preconditions.r(obj);
        if (s(obj)) {
            return;
        }
        throw new ClassCastException("Expected an " + this.c + " but got " + obj);
    }

    public final boolean s(Object obj) {
        if (obj instanceof Enum) {
            Enum r4 = (Enum) obj;
            int iOrdinal = r4.ordinal();
            Enum[] enumArr = this.d;
            if (iOrdinal < enumArr.length && enumArr[iOrdinal] == r4) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public int size() {
        return Ints.k(this.g);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public int t(Object obj, int i) {
        if (obj == null || !s(obj)) {
            return 0;
        }
        Enum r1 = (Enum) obj;
        CollectPreconditions.b(i, "occurrences");
        if (i == 0) {
            return j0(obj);
        }
        int iOrdinal = r1.ordinal();
        int[] iArr = this.e;
        int i2 = iArr[iOrdinal];
        if (i2 == 0) {
            return 0;
        }
        if (i2 > i) {
            iArr[iOrdinal] = i2 - i;
            this.g -= i;
            return i2;
        }
        iArr[iOrdinal] = 0;
        this.f--;
        this.g -= i2;
        return i2;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public int M(Enum r7, int i) {
        r(r7);
        CollectPreconditions.b(i, "count");
        int iOrdinal = r7.ordinal();
        int[] iArr = this.e;
        int i2 = iArr[iOrdinal];
        iArr[iOrdinal] = i;
        this.g += i - i2;
        if (i2 == 0 && i > 0) {
            this.f++;
            return i2;
        }
        if (i2 > 0 && i == 0) {
            this.f--;
        }
        return i2;
    }
}
