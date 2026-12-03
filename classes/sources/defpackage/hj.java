package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hj implements Collection, Set, q61 {
    public int[] a;
    public Object[] b;
    public int c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class a extends ky0 {
        public a() {
            super(hj.this.h());
        }

        @Override // defpackage.ky0
        public Object a(int i) {
            return hj.this.r(i);
        }

        @Override // defpackage.ky0
        public void b(int i) {
            hj.this.i(i);
        }
    }

    public hj(int i) {
        this.a = w00.a;
        this.b = w00.c;
        if (i > 0) {
            jj.a(this, i);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i;
        int iC;
        int iH = h();
        if (obj == null) {
            iC = jj.d(this);
            i = 0;
        } else {
            int iHashCode = obj.hashCode();
            i = iHashCode;
            iC = jj.c(this, obj, iHashCode);
        }
        if (iC >= 0) {
            return false;
        }
        int i2 = ~iC;
        if (iH >= f().length) {
            int i3 = 8;
            if (iH >= 8) {
                i3 = (iH >> 1) + iH;
            } else if (iH < 4) {
                i3 = 4;
            }
            int[] iArrF = f();
            Object[] objArrE = e();
            jj.a(this, i3);
            if (iH != h()) {
                gj.a();
                return false;
            }
            if (!(f().length == 0)) {
                mj.j(iArrF, f(), 0, 0, iArrF.length, 6, (Object) null);
                mj.k(objArrE, e(), 0, 0, objArrE.length, 6, (Object) null);
            }
        }
        if (i2 < iH) {
            int i4 = i2 + 1;
            mj.f(f(), f(), i4, i2, iH);
            mj.h(e(), e(), i4, i2, iH);
        }
        if (iH != h() || i2 >= f().length) {
            gj.a();
            return false;
        }
        f()[i2] = i;
        e()[i2] = obj;
        q(h() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        collection.getClass();
        d(h() + collection.size());
        Iterator it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (h() != 0) {
            o(w00.a);
            k(w00.c);
            q(0);
        }
        if (h() == 0) {
            return;
        }
        gj.a();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void d(int i) {
        int iH = h();
        if (f().length < i) {
            int[] iArrF = f();
            Object[] objArrE = e();
            jj.a(this, i);
            if (h() > 0) {
                mj.j(iArrF, f(), 0, 0, h(), 6, (Object) null);
                mj.k(objArrE, e(), 0, 0, h(), 6, (Object) null);
            }
        }
        if (h() == iH) {
            return;
        }
        gj.a();
    }

    public final Object[] e() {
        return this.b;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int iH = h();
            for (int i = 0; i < iH; i++) {
                if (!((Set) obj).contains(r(i))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public final int[] f() {
        return this.a;
    }

    public int g() {
        return this.c;
    }

    public final int h() {
        return this.c;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArrF = f();
        int iH = h();
        int i = 0;
        for (int i2 = 0; i2 < iH; i2++) {
            i += iArrF[i2];
        }
        return i;
    }

    public final Object i(int i) {
        int i2;
        Object[] objArr;
        int iH = h();
        Object obj = e()[i];
        if (iH <= 1) {
            clear();
            return obj;
        }
        int i3 = iH - 1;
        if (f().length <= 8 || h() >= f().length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                mj.f(f(), f(), i, i4, iH);
                mj.h(e(), e(), i, i4, iH);
            }
            e()[i3] = null;
        } else {
            int iH2 = h() > 8 ? h() + (h() >> 1) : 8;
            int[] iArrF = f();
            Object[] objArrE = e();
            jj.a(this, iH2);
            if (i > 0) {
                mj.j(iArrF, f(), 0, 0, i, 6, (Object) null);
                objArr = objArrE;
                mj.k(objArr, e(), 0, 0, i, 6, (Object) null);
                i2 = i;
            } else {
                i2 = i;
                objArr = objArrE;
            }
            if (i2 < i3) {
                int i5 = i2 + 1;
                mj.f(iArrF, f(), i2, i5, iH);
                mj.h(objArr, e(), i2, i5, iH);
            }
        }
        if (iH == h()) {
            q(i3);
            return obj;
        }
        gj.a();
        return null;
    }

    public final int indexOf(Object obj) {
        return obj == null ? jj.d(this) : jj.c(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return h() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new a();
    }

    public final void k(Object[] objArr) {
        objArr.getClass();
        this.b = objArr;
    }

    public final void o(int[] iArr) {
        iArr.getClass();
        this.a = iArr;
    }

    public final void q(int i) {
        this.c = i;
    }

    public final Object r(int i) {
        return e()[i];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        i(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        collection.getClass();
        boolean z = false;
        for (int iH = h() - 1; -1 < iH; iH--) {
            if (!bw.P(collection, e()[iH])) {
                i(iH);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return g();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        Object[] objArrA = ij.a(objArr, this.c);
        mj.h(this.b, objArrA, 0, 0, this.c);
        objArrA.getClass();
        return objArrA;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(h() * 14);
        sb.append('{');
        int iH = h();
        for (int i = 0; i < iH; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            Object objR = r(i);
            if (objR != this) {
                sb.append(objR);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public hj() {
        this(0, 1, null);
    }

    public /* synthetic */ hj(int i, int i2, d50 d50Var) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return mj.m(this.b, 0, this.c);
    }
}
