package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ImmutableSet<E> extends ImmutableCollection<E> implements Set<E> {
    public transient ImmutableList b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder<E> extends ImmutableCollection.ArrayBasedBuilder<E> {
        public Object[] d;
        public int e;

        public Builder() {
            super(4);
        }

        @Override // com.google.common.collect.ImmutableCollection.ArrayBasedBuilder
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Builder e(Object obj) {
            Preconditions.r(obj);
            if (this.d != null && ImmutableSet.r(this.b) <= this.d.length) {
                l(obj);
                return this;
            }
            this.d = null;
            super.e(obj);
            return this;
        }

        public Builder j(Object... objArr) {
            if (this.d == null) {
                super.f(objArr);
                return this;
            }
            for (Object obj : objArr) {
                e(obj);
            }
            return this;
        }

        public Builder k(Iterator it) {
            Preconditions.r(it);
            while (it.hasNext()) {
                e(it.next());
            }
            return this;
        }

        public final void l(Object obj) {
            Objects.requireNonNull(this.d);
            int length = this.d.length - 1;
            int iHashCode = obj.hashCode();
            int iC = Hashing.c(iHashCode);
            while (true) {
                int i = iC & length;
                Object[] objArr = this.d;
                Object obj2 = objArr[i];
                if (obj2 == null) {
                    objArr[i] = obj;
                    this.e += iHashCode;
                    super.e(obj);
                    return;
                } else if (obj2.equals(obj)) {
                    return;
                } else {
                    iC = i + 1;
                }
            }
        }

        public ImmutableSet m() {
            ImmutableSet immutableSetS;
            int i = this.b;
            if (i == 0) {
                return ImmutableSet.C();
            }
            if (i == 1) {
                Object obj = this.a[0];
                Objects.requireNonNull(obj);
                return ImmutableSet.D(obj);
            }
            if (this.d == null || ImmutableSet.r(i) != this.d.length) {
                immutableSetS = ImmutableSet.s(this.b, this.a);
                this.b = immutableSetS.size();
            } else {
                boolean zH = ImmutableSet.H(this.b, this.a.length);
                Object[] objArrCopyOf = this.a;
                if (zH) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, this.b);
                }
                immutableSetS = new RegularImmutableSet(objArrCopyOf, this.e, this.d, r6.length - 1, this.b);
            }
            this.c = true;
            this.d = null;
            return immutableSetS;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        public final Object[] a;

        public SerializedForm(Object[] objArr) {
            this.a = objArr;
        }

        public Object readResolve() {
            return ImmutableSet.y(this.a);
        }
    }

    public static ImmutableSet C() {
        return RegularImmutableSet.i;
    }

    public static ImmutableSet D(Object obj) {
        return new SingletonImmutableSet(obj);
    }

    public static ImmutableSet E(Object obj, Object obj2, Object obj3) {
        return s(3, obj, obj2, obj3);
    }

    public static ImmutableSet F(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        Preconditions.e(objArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return s(length, objArr2);
    }

    public static boolean H(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    public static Builder q() {
        return new Builder();
    }

    public static int r(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            Preconditions.e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (iHighestOneBit * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static ImmutableSet s(int i, Object... objArr) {
        if (i == 0) {
            return C();
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return D(obj);
        }
        int iR = r(i);
        Object[] objArr2 = new Object[iR];
        int i2 = iR - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object objA = ObjectArrays.a(objArr[i5], i5);
            int iHashCode = objA.hashCode();
            int iC = Hashing.c(iHashCode);
            while (true) {
                int i6 = iC & i2;
                Object obj2 = objArr2[i6];
                if (obj2 == null) {
                    objArr[i4] = objA;
                    objArr2[i6] = objA;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj2.equals(objA)) {
                    break;
                }
                iC++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new SingletonImmutableSet(obj3);
        }
        if (r(i4) < iR / 2) {
            return s(i4, objArr);
        }
        if (H(i4, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new RegularImmutableSet(objArr, i3, objArr2, i2, i4);
    }

    public static ImmutableSet v(Iterable iterable) {
        return iterable instanceof Collection ? w((Collection) iterable) : x(iterable.iterator());
    }

    public static ImmutableSet w(Collection collection) {
        if ((collection instanceof ImmutableSet) && !(collection instanceof SortedSet)) {
            ImmutableSet immutableSet = (ImmutableSet) collection;
            if (!immutableSet.h()) {
                return immutableSet;
            }
        }
        Object[] array = collection.toArray();
        return s(array.length, array);
    }

    public static ImmutableSet x(Iterator it) {
        if (!it.hasNext()) {
            return C();
        }
        Object next = it.next();
        return !it.hasNext() ? D(next) : new Builder().e(next).k(it).m();
    }

    public static ImmutableSet y(Object[] objArr) {
        int length = objArr.length;
        return length != 0 ? length != 1 ? s(objArr.length, (Object[]) objArr.clone()) : D(objArr[0]) : C();
    }

    public boolean B() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList c() {
        ImmutableList immutableList = this.b;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList immutableListZ = z();
        this.b = immutableListZ;
        return immutableListZ;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ImmutableSet) && B() && ((ImmutableSet) obj).B() && hashCode() != obj.hashCode()) {
            return false;
        }
        return Sets.b(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return Sets.f(this);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* renamed from: i */
    public abstract UnmodifiableIterator iterator();

    @Override // com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new SerializedForm(toArray());
    }

    public ImmutableList z() {
        return ImmutableList.k(toArray());
    }
}
