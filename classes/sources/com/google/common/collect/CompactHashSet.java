package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import defpackage.nl3;
import defpackage.ww;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
class CompactHashSet<E> extends AbstractSet<E> implements Serializable {
    public transient Object a;
    public transient int[] b;
    public transient Object[] c;
    public transient int d;
    public transient int e;

    public CompactHashSet() {
        w(3);
    }

    public static CompactHashSet f() {
        return new CompactHashSet();
    }

    public static CompactHashSet h(int i) {
        return new CompactHashSet(i);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            ww.a("Invalid size: ", i);
            return;
        }
        w(i);
        for (int i2 = 0; i2 < i; i2++) {
            add(objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    public final Object[] B() {
        Object[] objArr = this.c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int[] C() {
        int[] iArr = this.b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object D() {
        Object obj = this.a;
        Objects.requireNonNull(obj);
        return obj;
    }

    public void E(int i) {
        this.b = Arrays.copyOf(C(), i);
        this.c = Arrays.copyOf(B(), i);
    }

    public final void F(int i) {
        int iMin;
        int length = C().length;
        if (i <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        E(iMin);
    }

    public final int H(int i, int i2, int i3, int i4) {
        Object objA = CompactHashing.a(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            CompactHashing.i(objA, i3 & i5, i4 + 1);
        }
        Object objD = D();
        int[] iArrC = C();
        for (int i6 = 0; i6 <= i; i6++) {
            int iH = CompactHashing.h(objD, i6);
            while (iH != 0) {
                int i7 = iH - 1;
                int i8 = iArrC[i7];
                int iB = CompactHashing.b(i8, i) | i6;
                int i9 = iB & i5;
                int iH2 = CompactHashing.h(objA, i9);
                CompactHashing.i(objA, i9, iH);
                iArrC[i7] = CompactHashing.d(iB, iH2, i5);
                iH = CompactHashing.c(i8, i);
            }
        }
        this.a = objA;
        K(i5);
        return i5;
    }

    public final void I(int i, Object obj) {
        B()[i] = obj;
    }

    public final void J(int i, int i2) {
        C()[i] = i2;
    }

    public final void K(int i) {
        this.d = CompactHashing.d(this.d, 32 - Integer.numberOfLeadingZeros(i), 31);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        if (z()) {
            d();
        }
        Set setI = i();
        if (setI != null) {
            return setI.add(obj);
        }
        int[] iArrC = C();
        Object[] objArrB = B();
        int i = this.e;
        int i2 = i + 1;
        int iD = Hashing.d(obj);
        int iS = s();
        int i3 = iD & iS;
        int iH = CompactHashing.h(D(), i3);
        if (iH != 0) {
            int iB = CompactHashing.b(iD, iS);
            int i4 = 0;
            while (true) {
                int i5 = iH - 1;
                int i6 = iArrC[i5];
                if (CompactHashing.b(i6, iS) == iB && com.google.common.base.Objects.a(obj, objArrB[i5])) {
                    return false;
                }
                int iC = CompactHashing.c(i6, iS);
                i4++;
                if (iC != 0) {
                    iH = iC;
                } else {
                    if (i4 >= 9) {
                        return e().add(obj);
                    }
                    if (i2 > iS) {
                        iS = H(iS, CompactHashing.e(iS), iD, i);
                    } else {
                        iArrC[i5] = CompactHashing.d(i6, i2, iS);
                    }
                }
            }
        } else if (i2 > iS) {
            iS = H(iS, CompactHashing.e(iS), iD, i);
        } else {
            CompactHashing.i(D(), i3, i2);
        }
        F(i2);
        x(i, obj, iD, iS);
        this.e = i2;
        v();
        return true;
    }

    public int c(int i, int i2) {
        return i - 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (z()) {
            return;
        }
        v();
        Set setI = i();
        if (setI != null) {
            this.d = Ints.e(size(), 3, 1073741823);
            setI.clear();
            this.a = null;
            this.e = 0;
            return;
        }
        Arrays.fill(B(), 0, this.e, (Object) null);
        CompactHashing.g(D());
        Arrays.fill(C(), 0, this.e, 0);
        this.e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (z()) {
            return false;
        }
        Set setI = i();
        if (setI != null) {
            return setI.contains(obj);
        }
        int iD = Hashing.d(obj);
        int iS = s();
        int iH = CompactHashing.h(D(), iD & iS);
        if (iH == 0) {
            return false;
        }
        int iB = CompactHashing.b(iD, iS);
        do {
            int i = iH - 1;
            int iO = o(i);
            if (CompactHashing.b(iO, iS) == iB && com.google.common.base.Objects.a(obj, k(i))) {
                return true;
            }
            iH = CompactHashing.c(iO, iS);
        } while (iH != 0);
        return false;
    }

    public int d() {
        Preconditions.y(z(), "Arrays already allocated");
        int i = this.d;
        int iJ = CompactHashing.j(i);
        this.a = CompactHashing.a(iJ);
        K(iJ - 1);
        this.b = new int[i];
        this.c = new Object[i];
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Set e() {
        Set setG = g(s() + 1);
        int iQ = q();
        while (iQ >= 0) {
            setG.add(k(iQ));
            iQ = r(iQ);
        }
        this.a = setG;
        this.b = null;
        this.c = null;
        v();
        return setG;
    }

    public final Set g(int i) {
        return new LinkedHashSet(i, 1.0f);
    }

    public Set i() {
        Object obj = this.a;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        Set setI = i();
        return setI != null ? setI.iterator() : new Iterator<E>() { // from class: com.google.common.collect.CompactHashSet.1
            public int a;
            public int b;
            public int c = -1;

            {
                this.a = CompactHashSet.this.d;
                this.b = CompactHashSet.this.q();
            }

            public final void b() {
                if (CompactHashSet.this.d == this.a) {
                    return;
                }
                gj.a();
            }

            public void c() {
                this.a += 32;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.b >= 0;
            }

            @Override // java.util.Iterator
            public Object next() {
                b();
                if (!hasNext()) {
                    nl3.a();
                    return null;
                }
                int i = this.b;
                this.c = i;
                Object objK = CompactHashSet.this.k(i);
                this.b = CompactHashSet.this.r(this.b);
                return objK;
            }

            @Override // java.util.Iterator
            public void remove() {
                b();
                CollectPreconditions.e(this.c >= 0);
                c();
                CompactHashSet compactHashSet = CompactHashSet.this;
                compactHashSet.remove(compactHashSet.k(this.c));
                this.b = CompactHashSet.this.c(this.b, this.c);
                this.c = -1;
            }
        };
    }

    public final Object k(int i) {
        return B()[i];
    }

    public final int o(int i) {
        return C()[i];
    }

    public int q() {
        return isEmpty() ? -1 : 0;
    }

    public int r(int i) {
        int i2 = i + 1;
        if (i2 < this.e) {
            return i2;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (z()) {
            return false;
        }
        Set setI = i();
        if (setI != null) {
            return setI.remove(obj);
        }
        int iS = s();
        int iF = CompactHashing.f(obj, null, iS, D(), C(), B(), null);
        if (iF == -1) {
            return false;
        }
        y(iF, iS);
        this.e--;
        v();
        return true;
    }

    public final int s() {
        return (1 << (this.d & 31)) - 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set setI = i();
        return setI != null ? setI.size() : this.e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        if (!z()) {
            Set setI = i();
            return setI != null ? setI.toArray(objArr) : ObjectArrays.j(B(), 0, this.e, objArr);
        }
        if (objArr.length > 0) {
            objArr[0] = null;
        }
        return objArr;
    }

    public void v() {
        this.d += 32;
    }

    public void w(int i) {
        Preconditions.e(i >= 0, "Expected size must be >= 0");
        this.d = Ints.e(i, 1, 1073741823);
    }

    public void x(int i, Object obj, int i2, int i3) {
        J(i, CompactHashing.d(i2, 0, i3));
        I(i, obj);
    }

    public void y(int i, int i2) {
        Object objD = D();
        int[] iArrC = C();
        Object[] objArrB = B();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrB[i] = null;
            iArrC[i] = 0;
            return;
        }
        Object obj = objArrB[i3];
        objArrB[i] = obj;
        objArrB[i3] = null;
        iArrC[i] = iArrC[i3];
        iArrC[i3] = 0;
        int iD = Hashing.d(obj) & i2;
        int iH = CompactHashing.h(objD, iD);
        if (iH == size) {
            CompactHashing.i(objD, iD, i + 1);
            return;
        }
        while (true) {
            int i4 = iH - 1;
            int i5 = iArrC[i4];
            int iC = CompactHashing.c(i5, i2);
            if (iC == size) {
                iArrC[i4] = CompactHashing.d(i5, i + 1, i2);
                return;
            }
            iH = iC;
        }
    }

    public boolean z() {
        return this.a == null;
    }

    public CompactHashSet(int i) {
        w(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (z()) {
            return new Object[0];
        }
        Set setI = i();
        return setI != null ? setI.toArray() : Arrays.copyOf(B(), this.e);
    }
}
