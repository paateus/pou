package defpackage;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class aj extends b0 {
    public static final a d = new a(null);
    public static final Object[] e = new Object[0];
    public int a;
    public Object[] b = e;
    public int c;

    private final void i(int i) {
        if (i < 0) {
            t72.a("Deque is too big.");
            return;
        }
        Object[] objArr = this.b;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == e) {
            this.b = new Object[h02.c(i, 10)];
        } else {
            g(x.a.e(objArr.length, i));
        }
    }

    private final void s() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        x.a.c(i, size());
        if (i == size()) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        s();
        i(size() + 1);
        int iR = r(this.a + i);
        if (i < ((size() + 1) >> 1)) {
            int iH = h(iR);
            int iH2 = h(this.a);
            int i2 = this.a;
            Object[] objArr = this.b;
            if (iH >= i2) {
                objArr[iH2] = objArr[i2];
                mj.h(objArr, objArr, i2, i2 + 1, iH + 1);
            } else {
                mj.h(objArr, objArr, i2 - 1, i2, objArr.length);
                Object[] objArr2 = this.b;
                objArr2[objArr2.length - 1] = objArr2[0];
                mj.h(objArr2, objArr2, 0, 1, iH + 1);
            }
            this.b[iH] = obj;
            this.a = iH2;
        } else {
            int iR2 = r(this.a + size());
            Object[] objArr3 = this.b;
            if (iR < iR2) {
                mj.h(objArr3, objArr3, iR + 1, iR, iR2);
            } else {
                mj.h(objArr3, objArr3, 1, 0, iR2);
                Object[] objArr4 = this.b;
                objArr4[0] = objArr4[objArr4.length - 1];
                mj.h(objArr4, objArr4, iR + 1, iR, objArr4.length - 1);
            }
            this.b[iR] = obj;
        }
        this.c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection collection) {
        collection.getClass();
        x.a.c(i, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i == size()) {
            return addAll(collection);
        }
        s();
        i(size() + collection.size());
        int iR = r(this.a + size());
        int iR2 = r(this.a + i);
        int size = collection.size();
        if (i < ((size() + 1) >> 1)) {
            int i2 = this.a;
            int length = i2 - size;
            if (iR2 >= i2) {
                Object[] objArr = this.b;
                if (length >= 0) {
                    mj.h(objArr, objArr, length, i2, iR2);
                } else {
                    length += objArr.length;
                    int i3 = iR2 - i2;
                    int length2 = objArr.length - length;
                    if (length2 >= i3) {
                        mj.h(objArr, objArr, length, i2, iR2);
                    } else {
                        mj.h(objArr, objArr, length, i2, i2 + length2);
                        Object[] objArr2 = this.b;
                        mj.h(objArr2, objArr2, 0, this.a + length2, iR2);
                    }
                }
            } else {
                Object[] objArr3 = this.b;
                mj.h(objArr3, objArr3, length, i2, objArr3.length);
                Object[] objArr4 = this.b;
                if (size >= iR2) {
                    mj.h(objArr4, objArr4, objArr4.length - size, 0, iR2);
                } else {
                    mj.h(objArr4, objArr4, objArr4.length - size, 0, size);
                    Object[] objArr5 = this.b;
                    mj.h(objArr5, objArr5, 0, size, iR2);
                }
            }
            this.a = length;
            f(o(iR2 - size), collection);
        } else {
            int i4 = iR2 + size;
            Object[] objArr6 = this.b;
            if (iR2 < iR) {
                int i5 = size + iR;
                if (i5 <= objArr6.length) {
                    mj.h(objArr6, objArr6, i4, iR2, iR);
                } else if (i4 >= objArr6.length) {
                    mj.h(objArr6, objArr6, i4 - objArr6.length, iR2, iR);
                } else {
                    int length3 = iR - (i5 - objArr6.length);
                    mj.h(objArr6, objArr6, 0, length3, iR);
                    Object[] objArr7 = this.b;
                    mj.h(objArr7, objArr7, i4, iR2, length3);
                }
            } else {
                mj.h(objArr6, objArr6, size, 0, iR);
                Object[] objArr8 = this.b;
                if (i4 >= objArr8.length) {
                    mj.h(objArr8, objArr8, i4 - objArr8.length, iR2, objArr8.length);
                } else {
                    mj.h(objArr8, objArr8, 0, objArr8.length - size, objArr8.length);
                    Object[] objArr9 = this.b;
                    mj.h(objArr9, objArr9, i4, iR2, objArr9.length - size);
                }
            }
            f(iR2, collection);
        }
        return true;
    }

    public final void addFirst(Object obj) {
        s();
        i(size() + 1);
        int iH = h(this.a);
        this.a = iH;
        this.b[iH] = obj;
        this.c = size() + 1;
    }

    public final void addLast(Object obj) {
        s();
        i(size() + 1);
        this.b[r(this.a + size())] = obj;
        this.c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            s();
            q(this.a, r(this.a + size()));
        }
        this.a = 0;
        this.c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.b0
    public int d() {
        return this.c;
    }

    @Override // defpackage.b0
    public Object e(int i) {
        x.a.b(i, size());
        if (i == tv.n(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        s();
        int iR = r(this.a + i);
        Object obj = this.b[iR];
        int size = size() >> 1;
        int i2 = this.a;
        if (i < size) {
            Object[] objArr = this.b;
            if (iR >= i2) {
                mj.h(objArr, objArr, i2 + 1, i2, iR);
            } else {
                mj.h(objArr, objArr, 1, 0, iR);
                Object[] objArr2 = this.b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i3 = this.a;
                mj.h(objArr2, objArr2, i3 + 1, i3, objArr2.length - 1);
            }
            Object[] objArr3 = this.b;
            int i4 = this.a;
            objArr3[i4] = null;
            this.a = k(i4);
        } else {
            int iR2 = r(i2 + tv.n(this));
            Object[] objArr4 = this.b;
            if (iR <= iR2) {
                mj.h(objArr4, objArr4, iR, iR + 1, iR2 + 1);
            } else {
                mj.h(objArr4, objArr4, iR, iR + 1, objArr4.length);
                Object[] objArr5 = this.b;
                objArr5[objArr5.length - 1] = objArr5[0];
                mj.h(objArr5, objArr5, 0, 1, iR2 + 1);
            }
            this.b[iR2] = null;
        }
        this.c = size() - 1;
        return obj;
    }

    public final void f(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.b.length;
        while (i < length && it.hasNext()) {
            this.b[i] = it.next();
            i++;
        }
        int i2 = this.a;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.b[i3] = it.next();
        }
        this.c = size() + collection.size();
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.b[this.a];
    }

    public final void g(int i) {
        Object[] objArr = new Object[i];
        Object[] objArr2 = this.b;
        mj.h(objArr2, objArr, 0, this.a, objArr2.length);
        Object[] objArr3 = this.b;
        int length = objArr3.length;
        int i2 = this.a;
        mj.h(objArr3, objArr, length - i2, 0, i2);
        this.a = 0;
        this.b = objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        x.a.b(i, size());
        return this.b[r(this.a + i)];
    }

    public final int h(int i) {
        return i == 0 ? oj.M(this.b) : i - 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i;
        int iR = r(this.a + size());
        int length = this.a;
        if (length < iR) {
            while (length < iR) {
                if (vz0.a(obj, this.b[length])) {
                    i = this.a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iR) {
            return -1;
        }
        int length2 = this.b.length;
        while (true) {
            if (length >= length2) {
                for (int i2 = 0; i2 < iR; i2++) {
                    if (vz0.a(obj, this.b[i2])) {
                        length = i2 + this.b.length;
                        i = this.a;
                    }
                }
                return -1;
            }
            if (vz0.a(obj, this.b[length])) {
                i = this.a;
                break;
            }
            length++;
        }
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final int k(int i) {
        if (i == oj.M(this.b)) {
            return 0;
        }
        return i + 1;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.b[r(this.a + tv.n(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iM;
        int i;
        int iR = r(this.a + size());
        int i2 = this.a;
        if (i2 < iR) {
            iM = iR - 1;
            if (i2 <= iM) {
                while (!vz0.a(obj, this.b[iM])) {
                    if (iM != i2) {
                        iM--;
                    }
                }
                i = this.a;
                return iM - i;
            }
            return -1;
        }
        if (i2 > iR) {
            while (true) {
                iR--;
                Object[] objArr = this.b;
                if (-1 >= iR) {
                    iM = oj.M(objArr);
                    int i3 = this.a;
                    if (i3 <= iM) {
                        while (!vz0.a(obj, this.b[iM])) {
                            if (iM != i3) {
                                iM--;
                            }
                        }
                        i = this.a;
                    }
                } else if (vz0.a(obj, objArr[iR])) {
                    iM = iR + this.b.length;
                    i = this.a;
                    break;
                }
            }
            return iM - i;
        }
        return -1;
    }

    public final int o(int i) {
        return i < 0 ? i + this.b.length : i;
    }

    public final void q(int i, int i2) {
        Object[] objArr = this.b;
        if (i < i2) {
            mj.n(objArr, null, i, i2);
        } else {
            mj.n(objArr, null, i, objArr.length);
            mj.n(this.b, null, 0, i2);
        }
    }

    public final int r(int i) {
        Object[] objArr = this.b;
        return i >= objArr.length ? i - objArr.length : i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        e(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        int iR;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iR2 = r(this.a + size());
            int i = this.a;
            if (i < iR2) {
                iR = i;
                while (true) {
                    objArr = this.b;
                    if (i >= iR2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.b[iR] = obj;
                        iR++;
                    }
                    i++;
                }
                mj.n(objArr, null, iR, iR2);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.b;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.b[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iR = r(i2);
                for (int i3 = 0; i3 < iR2; i3++) {
                    Object[] objArr3 = this.b;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.b[iR] = obj3;
                        iR = k(iR);
                    }
                }
                z = z2;
            }
            if (z) {
                s();
                this.c = o(iR - this.a);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        s();
        Object[] objArr = this.b;
        int i = this.a;
        Object obj = objArr[i];
        objArr[i] = null;
        this.a = k(i);
        this.c = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        s();
        int iR = r(this.a + tv.n(this));
        Object[] objArr = this.b;
        Object obj = objArr[iR];
        objArr[iR] = null;
        this.c = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        x.a.d(i, i2, size());
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == size()) {
            clear();
            return;
        }
        if (i3 == 1) {
            e(i);
            return;
        }
        s();
        if (i < size() - i2) {
            x(i, i2);
            int iR = r(this.a + i3);
            q(this.a, iR);
            this.a = iR;
        } else {
            y(i, i2);
            int iR2 = r(this.a + size());
            q(o(iR2 - i3), iR2);
        }
        this.c = size() - i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        int iR;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iR2 = r(this.a + size());
            int i = this.a;
            if (i < iR2) {
                iR = i;
                while (true) {
                    objArr = this.b;
                    if (i >= iR2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.b[iR] = obj;
                        iR++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                mj.n(objArr, null, iR, iR2);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.b;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.b[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iR = r(i2);
                for (int i3 = 0; i3 < iR2; i3++) {
                    Object[] objArr3 = this.b;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.b[iR] = obj3;
                        iR = k(iR);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                s();
                this.c = o(iR - this.a);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        x.a.b(i, size());
        int iR = r(this.a + i);
        Object[] objArr = this.b;
        Object obj2 = objArr[iR];
        objArr[iR] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) throws NegativeArraySizeException {
        objArr.getClass();
        if (objArr.length < size()) {
            objArr = kj.a(objArr, size());
        }
        Object[] objArr2 = objArr;
        int iR = r(this.a + size());
        int i = this.a;
        if (i < iR) {
            mj.k(this.b, objArr2, 0, i, iR, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr3 = this.b;
            mj.h(objArr3, objArr2, 0, this.a, objArr3.length);
            Object[] objArr4 = this.b;
            mj.h(objArr4, objArr2, objArr4.length - this.a, 0, iR);
        }
        return sv.f(size(), objArr2);
    }

    public final Object v() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    public final Object w() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    public final void x(int i, int i2) {
        int iR = r(this.a + (i - 1));
        int iR2 = r(this.a + (i2 - 1));
        while (i > 0) {
            int i3 = iR + 1;
            int iMin = Math.min(i, Math.min(i3, iR2 + 1));
            Object[] objArr = this.b;
            int i4 = iR2 - iMin;
            int i5 = iR - iMin;
            mj.h(objArr, objArr, i4 + 1, i5 + 1, i3);
            iR = o(i5);
            iR2 = o(i4);
            i -= iMin;
        }
    }

    public final void y(int i, int i2) {
        int iR = r(this.a + i2);
        int iR2 = r(this.a + i);
        int size = size();
        while (true) {
            size -= i2;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.b;
            i2 = Math.min(size, Math.min(objArr.length - iR, objArr.length - iR2));
            Object[] objArr2 = this.b;
            int i3 = iR + i2;
            mj.h(objArr2, objArr2, iR2, iR, i3);
            iR = r(i3);
            iR2 = r(iR2 + i2);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public a() {
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        s();
        i(size() + collection.size());
        f(r(this.a + size()), collection);
        return true;
    }
}
