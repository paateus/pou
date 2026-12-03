package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class ImmutableList<E> extends ImmutableCollection<E> implements List<E>, RandomAccess {
    public static final UnmodifiableListIterator b = new Itr(RegularImmutableList.e, 0);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Itr<E> extends AbstractIndexedListIterator<E> {
        public final ImmutableList c;

        public Itr(ImmutableList immutableList, int i) {
            super(immutableList.size(), i);
            this.c = immutableList;
        }

        @Override // com.google.common.collect.AbstractIndexedListIterator
        public Object a(int i) {
            return this.c.get(i);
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
            return ImmutableList.x(this.a);
        }
    }

    public static ImmutableList B() {
        return RegularImmutableList.e;
    }

    public static ImmutableList C(Object obj) {
        return r(obj);
    }

    public static ImmutableList D(Object obj, Object obj2) {
        return r(obj, obj2);
    }

    public static ImmutableList E(Object obj, Object obj2, Object obj3) {
        return r(obj, obj2, obj3);
    }

    public static ImmutableList H(Comparator comparator, Iterable iterable) {
        Preconditions.r(comparator);
        Object[] objArrN = Iterables.n(iterable);
        ObjectArrays.b(objArrN);
        Arrays.sort(objArrN, comparator);
        return k(objArrN);
    }

    public static ImmutableList k(Object[] objArr) {
        return o(objArr, objArr.length);
    }

    public static ImmutableList o(Object[] objArr, int i) {
        return i == 0 ? B() : new RegularImmutableList(objArr, i);
    }

    public static Builder q() {
        return new Builder();
    }

    public static ImmutableList r(Object... objArr) {
        return k(ObjectArrays.b(objArr));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static ImmutableList s(Iterable iterable) {
        Preconditions.r(iterable);
        return iterable instanceof Collection ? v((Collection) iterable) : w(iterable.iterator());
    }

    public static ImmutableList v(Collection collection) {
        if (!(collection instanceof ImmutableCollection)) {
            return r(collection.toArray());
        }
        ImmutableList immutableListC = ((ImmutableCollection) collection).c();
        return immutableListC.h() ? k(immutableListC.toArray()) : immutableListC;
    }

    public static ImmutableList w(Iterator it) {
        if (!it.hasNext()) {
            return B();
        }
        Object next = it.next();
        return !it.hasNext() ? C(next) : new Builder().a(next).j(it).k();
    }

    public static ImmutableList x(Object[] objArr) {
        return objArr.length == 0 ? B() : r((Object[]) objArr.clone());
    }

    public ImmutableList F() {
        return size() <= 1 ? this : new ReverseImmutableList(this);
    }

    @Override // java.util.List
    /* renamed from: I */
    public ImmutableList subList(int i, int i2) {
        Preconditions.w(i, i2, size());
        int i3 = i2 - i;
        return i3 == size() ? this : i3 == 0 ? B() : J(i, i2);
    }

    public ImmutableList J(int i, int i2) {
        return new SubList(i, i2 - i);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int d(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return Lists.c(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~((i * 31) + get(i2).hashCode()));
        }
        return i;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public UnmodifiableIterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return Lists.d(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return Lists.f(this, obj);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new SerializedForm(toArray());
    }

    @Override // java.util.List
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public UnmodifiableListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public UnmodifiableListIterator listIterator(int i) {
        Preconditions.u(i, size());
        return isEmpty() ? b : new Itr(this, i);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder<E> extends ImmutableCollection.ArrayBasedBuilder<E> {
        public Builder() {
            this(4);
        }

        @Override // com.google.common.collect.ImmutableCollection.ArrayBasedBuilder
        /* renamed from: i, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder e(Object obj) {
            super.e(obj);
            return this;
        }

        public Builder j(Iterator it) {
            super.c(it);
            return this;
        }

        public ImmutableList k() {
            this.c = true;
            return ImmutableList.o(this.a, this.b);
        }

        public Builder(int i) {
            super(i);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class ReverseImmutableList<E> extends ImmutableList<E> {
        public final transient ImmutableList c;

        public ReverseImmutableList(ImmutableList immutableList) {
            this.c = immutableList;
        }

        @Override // com.google.common.collect.ImmutableList
        public ImmutableList F() {
            return this.c;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        /* renamed from: I, reason: merged with bridge method [inline-methods] */
        public ImmutableList subList(int i, int i2) {
            Preconditions.w(i, i2, size());
            return this.c.subList(L(i2), L(i)).F();
        }

        public final int K(int i) {
            return (size() - 1) - i;
        }

        public final int L(int i) {
            return size() - i;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.c.contains(obj);
        }

        @Override // java.util.List
        public Object get(int i) {
            Preconditions.p(i, size());
            return this.c.get(K(i));
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean h() {
            return this.c.h();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int indexOf(Object obj) {
            int iLastIndexOf = this.c.lastIndexOf(obj);
            if (iLastIndexOf >= 0) {
                return K(iLastIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int lastIndexOf(Object obj) {
            int iIndexOf = this.c.indexOf(obj);
            if (iIndexOf >= 0) {
                return K(iIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.c.size();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return super.listIterator(i);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class SubList extends ImmutableList<E> {
        public final transient int c;
        public final transient int d;

        public SubList(int i, int i2) {
            this.c = i;
            this.d = i2;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        /* renamed from: I */
        public ImmutableList subList(int i, int i2) {
            Preconditions.w(i, i2, this.d);
            ImmutableList immutableList = ImmutableList.this;
            int i3 = this.c;
            return immutableList.subList(i + i3, i2 + i3);
        }

        @Override // com.google.common.collect.ImmutableCollection
        public Object[] e() {
            return ImmutableList.this.e();
        }

        @Override // com.google.common.collect.ImmutableCollection
        public int f() {
            return ImmutableList.this.g() + this.c + this.d;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public int g() {
            return ImmutableList.this.g() + this.c;
        }

        @Override // java.util.List
        public Object get(int i) {
            Preconditions.p(i, this.d);
            return ImmutableList.this.get(i + this.c);
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean h() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.d;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return super.listIterator(i);
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final ImmutableList c() {
        return this;
    }
}
