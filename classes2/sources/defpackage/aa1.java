package defpackage;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class aa1 extends b0 implements List, RandomAccess, Serializable, q61 {
    public static final b d = new b(null);
    public static final aa1 e;
    public Object[] a;
    public int b;
    public boolean c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c implements ListIterator, p61 {
        public final aa1 a;
        public int b;
        public int c;
        public int d;

        public c(aa1 aa1Var, int i) {
            aa1Var.getClass();
            this.a = aa1Var;
            this.b = i;
            this.c = -1;
            this.d = ((AbstractList) aa1Var).modCount;
        }

        private final void b() {
            if (((AbstractList) this.a).modCount == this.d) {
                return;
            }
            gj.a();
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            b();
            aa1 aa1Var = this.a;
            int i = this.b;
            this.b = i + 1;
            aa1Var.add(i, obj);
            this.c = -1;
            this.d = ((AbstractList) this.a).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.b < this.a.b;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            b();
            if (this.b >= this.a.b) {
                nl3.a();
                return null;
            }
            int i = this.b;
            this.b = i + 1;
            this.c = i;
            return this.a.a[this.c];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.b;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            b();
            int i = this.b;
            if (i <= 0) {
                nl3.a();
                return null;
            }
            int i2 = i - 1;
            this.b = i2;
            this.c = i2;
            return this.a.a[this.c];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            b();
            int i = this.c;
            if (i == -1) {
                t72.a("Call next() or previous() before removing element from the iterator.");
                return;
            }
            this.a.e(i);
            this.b = this.c;
            this.c = -1;
            this.d = ((AbstractList) this.a).modCount;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            b();
            int i = this.c;
            if (i != -1) {
                this.a.set(i, obj);
            } else {
                t72.a("Call next() or previous() before replacing element from the iterator.");
            }
        }
    }

    static {
        aa1 aa1Var = new aa1(0);
        aa1Var.c = true;
        e = aa1Var;
    }

    public aa1(int i) {
        this.a = ba1.d(i);
    }

    private final void C(int i) {
        B(this.b + i);
    }

    private final void E() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object F(int i) {
        E();
        Object[] objArr = this.a;
        Object obj = objArr[i];
        mj.h(objArr, objArr, i, i + 1, this.b);
        ba1.f(this.a, this.b - 1);
        this.b--;
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(int i, int i2) {
        if (i2 > 0) {
            E();
        }
        Object[] objArr = this.a;
        mj.h(objArr, objArr, i, i + i2, this.b);
        Object[] objArr2 = this.a;
        int i3 = this.b;
        ba1.g(objArr2, i3 - i2, i3);
        this.b -= i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int I(int i, int i2, Collection collection, boolean z) {
        Object[] objArr;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            objArr = this.a;
            if (i3 >= i2) {
                break;
            }
            int i5 = i + i3;
            if (collection.contains(objArr[i5]) == z) {
                Object[] objArr2 = this.a;
                i3++;
                objArr2[i4 + i] = objArr2[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        mj.h(objArr, objArr, i + i4, i2 + i, this.b);
        Object[] objArr3 = this.a;
        int i7 = this.b;
        ba1.g(objArr3, i7 - i6, i7);
        if (i6 > 0) {
            E();
        }
        this.b -= i6;
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(int i, Collection collection, int i2) {
        E();
        D(i, i2);
        Iterator it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.a[i + i3] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(int i, Object obj) {
        E();
        D(i, 1);
        this.a[i] = obj;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.c) {
            return new m92(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    private final void y() {
        if (this.c) {
            pg3.a();
        }
    }

    private final boolean z(List list) {
        return ba1.h(this.a, 0, this.b, list);
    }

    public final void B(int i) {
        if (i < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.a;
        if (i > objArr.length) {
            this.a = ba1.e(this.a, x.a.e(objArr.length, i));
        }
    }

    public final void D(int i, int i2) {
        C(i2);
        Object[] objArr = this.a;
        mj.h(objArr, objArr, i + i2, i, this.b);
        this.b += i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        y();
        x.a.c(i, this.b);
        w(i, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection collection) {
        collection.getClass();
        y();
        x.a.c(i, this.b);
        int size = collection.size();
        v(i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        y();
        H(0, this.b);
    }

    @Override // defpackage.b0
    public int d() {
        return this.b;
    }

    @Override // defpackage.b0
    public Object e(int i) {
        y();
        x.a.b(i, this.b);
        return F(i);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof List) && z((List) obj);
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        x.a.b(i, this.b);
        return this.a[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return ba1.i(this.a, 0, this.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i = 0; i < this.b; i++) {
            if (vz0.a(this.a[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i = this.b - 1; i >= 0; i--) {
            if (vz0.a(this.a[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i) {
        x.a.c(i, this.b);
        return new c(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        y();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            e(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        collection.getClass();
        y();
        return I(0, this.b, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        collection.getClass();
        y();
        return I(0, this.b, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        y();
        x.a.b(i, this.b);
        Object[] objArr = this.a;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int i, int i2) {
        x.a.d(i, i2, this.b);
        return new a(this.a, i, i2 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.b;
        Object[] objArr2 = this.a;
        if (length >= i) {
            mj.h(objArr2, objArr, 0, 0, i);
            return sv.f(this.b, objArr);
        }
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, 0, i, objArr.getClass());
        objArrCopyOfRange.getClass();
        return objArrCopyOfRange;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return ba1.j(this.a, 0, this.b, this);
    }

    public final List x() {
        y();
        this.c = true;
        return this.b > 0 ? this : e;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public /* synthetic */ b(d50 d50Var) {
            this();
        }

        public b() {
        }
    }

    public /* synthetic */ aa1(int i, int i2, d50 d50Var) {
        this((i2 & 1) != 0 ? 10 : i);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        y();
        w(this.b, obj);
        return true;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends b0 implements List, RandomAccess, Serializable, q61 {
        public Object[] a;
        public final int b;
        public int c;
        public final a d;
        public final aa1 e;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: aa1$a$a, reason: collision with other inner class name */
        public static final class C0000a implements ListIterator, p61 {
            public final a a;
            public int b;
            public int c;
            public int d;

            public C0000a(a aVar, int i) {
                aVar.getClass();
                this.a = aVar;
                this.b = i;
                this.c = -1;
                this.d = ((AbstractList) aVar).modCount;
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                b();
                a aVar = this.a;
                int i = this.b;
                this.b = i + 1;
                aVar.add(i, obj);
                this.c = -1;
                this.d = ((AbstractList) this.a).modCount;
            }

            public final void b() {
                if (((AbstractList) this.a.e).modCount == this.d) {
                    return;
                }
                gj.a();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.b < this.a.c;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.b > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public Object next() {
                b();
                if (this.b >= this.a.c) {
                    nl3.a();
                    return null;
                }
                int i = this.b;
                this.b = i + 1;
                this.c = i;
                return this.a.a[this.a.b + this.c];
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.b;
            }

            @Override // java.util.ListIterator
            public Object previous() {
                b();
                int i = this.b;
                if (i <= 0) {
                    nl3.a();
                    return null;
                }
                int i2 = i - 1;
                this.b = i2;
                this.c = i2;
                return this.a.a[this.a.b + this.c];
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.b - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                b();
                int i = this.c;
                if (i == -1) {
                    t72.a("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                this.a.e(i);
                this.b = this.c;
                this.c = -1;
                this.d = ((AbstractList) this.a).modCount;
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                b();
                int i = this.c;
                if (i != -1) {
                    this.a.set(i, obj);
                } else {
                    t72.a("Call next() or previous() before replacing element from the iterator.");
                }
            }
        }

        public a(Object[] objArr, int i, int i2, a aVar, aa1 aa1Var) {
            objArr.getClass();
            aa1Var.getClass();
            this.a = objArr;
            this.b = i;
            this.c = i2;
            this.d = aVar;
            this.e = aa1Var;
            ((AbstractList) this).modCount = ((AbstractList) aa1Var).modCount;
        }

        private final void r() {
            if (((AbstractList) this.e).modCount == ((AbstractList) this).modCount) {
                return;
            }
            gj.a();
        }

        private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Deserialization is supported via proxy only");
        }

        private final Object writeReplace() throws NotSerializableException {
            if (w()) {
                return new m92(this, 0);
            }
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }

        private final void x() {
            ((AbstractList) this).modCount++;
        }

        public final int B(int i, int i2, Collection collection, boolean z) {
            a aVar = this.d;
            int iB = aVar != null ? aVar.B(i, i2, collection, z) : this.e.I(i, i2, collection, z);
            if (iB > 0) {
                x();
            }
            this.c -= iB;
            return iB;
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i, Object obj) {
            s();
            r();
            x.a.c(i, this.c);
            q(this.b + i, obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i, Collection collection) {
            collection.getClass();
            s();
            r();
            x.a.c(i, this.c);
            int size = collection.size();
            o(this.b + i, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            s();
            r();
            z(this.b, this.c);
        }

        @Override // defpackage.b0
        public int d() {
            r();
            return this.c;
        }

        @Override // defpackage.b0
        public Object e(int i) {
            s();
            r();
            x.a.b(i, this.c);
            return y(this.b + i);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            r();
            if (obj != this) {
                return (obj instanceof List) && v((List) obj);
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i) {
            r();
            x.a.b(i, this.c);
            return this.a[this.b + i];
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            r();
            return ba1.i(this.a, this.b, this.c);
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            r();
            for (int i = 0; i < this.c; i++) {
                if (vz0.a(this.a[this.b + i], obj)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            r();
            return this.c == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            r();
            for (int i = this.c - 1; i >= 0; i--) {
                if (vz0.a(this.a[this.b + i], obj)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i) {
            r();
            x.a.c(i, this.c);
            return new C0000a(this, i);
        }

        public final void o(int i, Collection collection, int i2) {
            x();
            a aVar = this.d;
            if (aVar != null) {
                aVar.o(i, collection, i2);
            } else {
                this.e.v(i, collection, i2);
            }
            this.a = this.e.a;
            this.c += i2;
        }

        public final void q(int i, Object obj) {
            x();
            a aVar = this.d;
            if (aVar != null) {
                aVar.q(i, obj);
            } else {
                this.e.w(i, obj);
            }
            this.a = this.e.a;
            this.c++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            s();
            r();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                e(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection collection) {
            collection.getClass();
            s();
            r();
            return B(this.b, this.c, collection, false) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection collection) {
            collection.getClass();
            s();
            r();
            return B(this.b, this.c, collection, true) > 0;
        }

        public final void s() {
            if (w()) {
                pg3.a();
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int i, Object obj) {
            s();
            r();
            x.a.b(i, this.c);
            Object[] objArr = this.a;
            int i2 = this.b;
            Object obj2 = objArr[i2 + i];
            objArr[i2 + i] = obj;
            return obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i, int i2) {
            x.a.d(i, i2, this.c);
            return new a(this.a, this.b + i, i2 - i, this, this.e);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray(Object[] objArr) {
            objArr.getClass();
            r();
            int length = objArr.length;
            int i = this.c;
            Object[] objArr2 = this.a;
            if (length >= i) {
                int i2 = this.b;
                mj.h(objArr2, objArr, 0, i2, i + i2);
                return sv.f(this.c, objArr);
            }
            int i3 = this.b;
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i3, i + i3, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            r();
            return ba1.j(this.a, this.b, this.c, this);
        }

        public final boolean v(List list) {
            return ba1.h(this.a, this.b, this.c, list);
        }

        public final boolean w() {
            return this.e.c;
        }

        public final Object y(int i) {
            x();
            a aVar = this.d;
            this.c--;
            return aVar != null ? aVar.y(i) : this.e.F(i);
        }

        public final void z(int i, int i2) {
            if (i2 > 0) {
                x();
            }
            a aVar = this.d;
            if (aVar != null) {
                aVar.z(i, i2);
            } else {
                this.e.H(i, i2);
            }
            this.c -= i2;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(Object obj) {
            s();
            r();
            q(this.b + this.c, obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection collection) {
            collection.getClass();
            s();
            r();
            int size = collection.size();
            o(this.b + this.c, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray() {
            r();
            Object[] objArr = this.a;
            int i = this.b;
            return mj.m(objArr, i, this.c + i);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        collection.getClass();
        y();
        int size = collection.size();
        v(this.b, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return mj.m(this.a, 0, this.b);
    }
}
