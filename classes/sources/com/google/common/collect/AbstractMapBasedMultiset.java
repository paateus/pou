package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.Multiset;
import com.google.common.primitives.Ints;
import defpackage.nl3;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
abstract class AbstractMapBasedMultiset<E> extends AbstractMultiset<E> implements Serializable {
    private static final long serialVersionUID = 0;
    public transient ObjectCountHashMap c;
    public transient long d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public abstract class Itr<T> implements Iterator<T> {
        public int a;
        public int b = -1;
        public int c;

        public Itr() {
            this.a = AbstractMapBasedMultiset.this.c.e();
            this.c = AbstractMapBasedMultiset.this.c.d;
        }

        public final void b() {
            if (AbstractMapBasedMultiset.this.c.d == this.c) {
                return;
            }
            gj.a();
        }

        public abstract Object c(int i);

        @Override // java.util.Iterator
        public boolean hasNext() {
            b();
            return this.a >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                nl3.a();
                return null;
            }
            Object objC = c(this.a);
            int i = this.a;
            this.b = i;
            this.a = AbstractMapBasedMultiset.this.c.s(i);
            return objC;
        }

        @Override // java.util.Iterator
        public void remove() {
            b();
            CollectPreconditions.e(this.b != -1);
            AbstractMapBasedMultiset.this.d -= r0.c.x(this.b);
            this.a = AbstractMapBasedMultiset.this.c.t(this.a, this.b);
            this.b = -1;
            this.c = AbstractMapBasedMultiset.this.c.d;
        }
    }

    public AbstractMapBasedMultiset(int i) {
        this.c = i(i);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iH = Serialization.h(objectInputStream);
        this.c = i(3);
        Serialization.g(this, objectInputStream, iH);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        Serialization.k(this, objectOutputStream);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public final int A(Object obj, int i) {
        if (i == 0) {
            return j0(obj);
        }
        Preconditions.g(i > 0, "occurrences cannot be negative: %s", i);
        int iM = this.c.m(obj);
        ObjectCountHashMap objectCountHashMap = this.c;
        if (iM == -1) {
            objectCountHashMap.u(obj, i);
            this.d += i;
            return 0;
        }
        int iK = objectCountHashMap.k(iM);
        long j = i;
        long j2 = iK + j;
        Preconditions.i(j2 <= 2147483647L, "too many occurrences: %s", j2);
        this.c.B(iM, (int) j2);
        this.d += j;
        return iK;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public final int M(Object obj, int i) {
        CollectPreconditions.b(i, "count");
        ObjectCountHashMap objectCountHashMap = this.c;
        int iV = i == 0 ? objectCountHashMap.v(obj) : objectCountHashMap.u(obj, i);
        this.d += i - iV;
        return iV;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public final boolean Q(Object obj, int i, int i2) {
        CollectPreconditions.b(i, "oldCount");
        CollectPreconditions.b(i2, "newCount");
        int iM = this.c.m(obj);
        if (iM == -1) {
            if (i != 0) {
                return false;
            }
            if (i2 > 0) {
                this.c.u(obj, i2);
                this.d += i2;
            }
            return true;
        }
        if (this.c.k(iM) != i) {
            return false;
        }
        ObjectCountHashMap objectCountHashMap = this.c;
        if (i2 == 0) {
            objectCountHashMap.x(iM);
            this.d -= i;
        } else {
            objectCountHashMap.B(iM, i2);
            this.d += i2 - i;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.c.a();
        this.d = 0L;
    }

    @Override // com.google.common.collect.AbstractMultiset
    public final int e() {
        return this.c.C();
    }

    @Override // com.google.common.collect.AbstractMultiset
    public final Iterator f() {
        return new AbstractMapBasedMultiset<E>.Itr<E>() { // from class: com.google.common.collect.AbstractMapBasedMultiset.1
            @Override // com.google.common.collect.AbstractMapBasedMultiset.Itr
            public Object c(int i) {
                return AbstractMapBasedMultiset.this.c.i(i);
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultiset
    public final Iterator g() {
        return new AbstractMapBasedMultiset<E>.Itr<Multiset.Entry<E>>() { // from class: com.google.common.collect.AbstractMapBasedMultiset.2
            @Override // com.google.common.collect.AbstractMapBasedMultiset.Itr
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Multiset.Entry c(int i) {
                return AbstractMapBasedMultiset.this.c.g(i);
            }
        };
    }

    public void h(Multiset multiset) {
        Preconditions.r(multiset);
        int iE = this.c.e();
        while (iE >= 0) {
            multiset.A(this.c.i(iE), this.c.k(iE));
            iE = this.c.s(iE);
        }
    }

    public abstract ObjectCountHashMap i(int i);

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
    public final Iterator iterator() {
        return Multisets.j(this);
    }

    @Override // com.google.common.collect.Multiset
    public final int j0(Object obj) {
        return this.c.f(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public final int size() {
        return Ints.k(this.d);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public final int t(Object obj, int i) {
        if (i == 0) {
            return j0(obj);
        }
        Preconditions.g(i > 0, "occurrences cannot be negative: %s", i);
        int iM = this.c.m(obj);
        if (iM == -1) {
            return 0;
        }
        int iK = this.c.k(iM);
        ObjectCountHashMap objectCountHashMap = this.c;
        if (iK > i) {
            objectCountHashMap.B(iM, iK - i);
        } else {
            objectCountHashMap.x(iM);
            i = iK;
        }
        this.d -= i;
        return iK;
    }
}
