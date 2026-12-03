package defpackage;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class sb1 implements Map, Serializable, p61 {
    public static final a n = new a(null);
    public static final sb1 o;
    public Object[] a;
    public Object[] b;
    public int[] c;
    public int[] d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public ub1 j;
    public vb1 k;
    public tb1 l;
    public boolean m;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends d implements Iterator, p61 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(sb1 sb1Var) {
            super(sb1Var);
            sb1Var.getClass();
        }

        @Override // java.util.Iterator
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public c next() {
            b();
            if (d() >= f().f) {
                nl3.a();
                return null;
            }
            int iD = d();
            h(iD + 1);
            i(iD);
            c cVar = new c(f(), e());
            g();
            return cVar;
        }

        public final void k(StringBuilder sb) {
            sb.getClass();
            if (d() >= f().f) {
                nl3.a();
                return;
            }
            int iD = d();
            h(iD + 1);
            i(iD);
            Object obj = f().a[e()];
            if (obj == f()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = f().b;
            objArr.getClass();
            Object obj2 = objArr[e()];
            if (obj2 == f()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            g();
        }

        public final int l() {
            if (d() >= f().f) {
                nl3.a();
                return 0;
            }
            int iD = d();
            h(iD + 1);
            i(iD);
            Object obj = f().a[e()];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = f().b;
            objArr.getClass();
            Object obj2 = objArr[e()];
            int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
            g();
            return iHashCode2;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c implements Map.Entry, p61 {
        public final sb1 a;
        public final int b;
        public final int c;

        public c(sb1 sb1Var, int i) {
            sb1Var.getClass();
            this.a = sb1Var;
            this.b = i;
            this.c = sb1Var.h;
        }

        private final void a() {
            if (this.a.h != this.c) {
                throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return vz0.a(entry.getKey(), getKey()) && vz0.a(entry.getValue(), getValue());
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            a();
            return this.a.a[this.b];
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            a();
            Object[] objArr = this.a.b;
            objArr.getClass();
            return objArr[this.b];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            Object value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            a();
            this.a.m();
            Object[] objArrK = this.a.k();
            int i = this.b;
            Object obj2 = objArrK[i];
            objArrK[i] = obj;
            return obj2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getKey());
            sb.append('=');
            sb.append(getValue());
            return sb.toString();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class d {
        public final sb1 a;
        public int b;
        public int c;
        public int d;

        public d(sb1 sb1Var) {
            sb1Var.getClass();
            this.a = sb1Var;
            this.c = -1;
            this.d = sb1Var.h;
            g();
        }

        public final void b() {
            if (this.a.h == this.d) {
                return;
            }
            gj.a();
        }

        public final int d() {
            return this.b;
        }

        public final int e() {
            return this.c;
        }

        public final sb1 f() {
            return this.a;
        }

        public final void g() {
            while (this.b < this.a.f) {
                int[] iArr = this.a.c;
                int i = this.b;
                if (iArr[i] >= 0) {
                    return;
                } else {
                    this.b = i + 1;
                }
            }
        }

        public final void h(int i) {
            this.b = i;
        }

        public final boolean hasNext() {
            return this.b < this.a.f;
        }

        public final void i(int i) {
            this.c = i;
        }

        public final void remove() {
            b();
            if (this.c == -1) {
                t72.a("Call next() before removing element from the iterator.");
                return;
            }
            this.a.m();
            this.a.M(this.c);
            this.c = -1;
            this.d = this.a.h;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class e extends d implements Iterator, p61 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(sb1 sb1Var) {
            super(sb1Var);
            sb1Var.getClass();
        }

        @Override // java.util.Iterator
        public Object next() {
            b();
            if (d() >= f().f) {
                nl3.a();
                return null;
            }
            int iD = d();
            h(iD + 1);
            i(iD);
            Object obj = f().a[e()];
            g();
            return obj;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class f extends d implements Iterator, p61 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(sb1 sb1Var) {
            super(sb1Var);
            sb1Var.getClass();
        }

        @Override // java.util.Iterator
        public Object next() {
            b();
            if (d() >= f().f) {
                nl3.a();
                return null;
            }
            int iD = d();
            h(iD + 1);
            i(iD);
            Object[] objArr = f().b;
            objArr.getClass();
            Object obj = objArr[e()];
            g();
            return obj;
        }
    }

    static {
        sb1 sb1Var = new sb1(0);
        sb1Var.m = true;
        o = sb1Var;
    }

    public sb1(Object[] objArr, Object[] objArr2, int[] iArr, int[] iArr2, int i, int i2) {
        this.a = objArr;
        this.b = objArr2;
        this.c = iArr;
        this.d = iArr2;
        this.e = i;
        this.f = i2;
        this.g = n.d(z());
    }

    private final void r(int i) {
        if (i < 0) {
            throw new OutOfMemoryError();
        }
        if (i > x()) {
            int iE = x.a.e(x(), i);
            this.a = ba1.e(this.a, iE);
            Object[] objArr = this.b;
            this.b = objArr != null ? ba1.e(objArr, iE) : null;
            this.c = Arrays.copyOf(this.c, iE);
            int iC = n.c(iE);
            if (iC > z()) {
                K(iC);
            }
        }
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.m) {
            return new o92(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    public Set A() {
        ub1 ub1Var = this.j;
        if (ub1Var != null) {
            return ub1Var;
        }
        ub1 ub1Var2 = new ub1(this);
        this.j = ub1Var2;
        return ub1Var2;
    }

    public int B() {
        return this.i;
    }

    public Collection C() {
        vb1 vb1Var = this.k;
        if (vb1Var != null) {
            return vb1Var;
        }
        vb1 vb1Var2 = new vb1(this);
        this.k = vb1Var2;
        return vb1Var2;
    }

    public final int D(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.g;
    }

    public final boolean E() {
        return this.m;
    }

    public final e F() {
        return new e(this);
    }

    public final boolean G(Collection collection) {
        boolean z = false;
        if (collection.isEmpty()) {
            return false;
        }
        s(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (H((Map.Entry) it.next())) {
                z = true;
            }
        }
        return z;
    }

    public final boolean H(Map.Entry entry) {
        int iJ = j(entry.getKey());
        Object[] objArrK = k();
        if (iJ >= 0) {
            objArrK[iJ] = entry.getValue();
            return true;
        }
        int i = (-iJ) - 1;
        if (vz0.a(entry.getValue(), objArrK[i])) {
            return false;
        }
        objArrK[i] = entry.getValue();
        return true;
    }

    public final boolean I(int i) {
        int iD = D(this.a[i]);
        int i2 = this.e;
        while (true) {
            int[] iArr = this.d;
            if (iArr[iD] == 0) {
                iArr[iD] = i + 1;
                this.c[i] = iD;
                return true;
            }
            i2--;
            if (i2 < 0) {
                return false;
            }
            iD = iD == 0 ? z() - 1 : iD - 1;
        }
    }

    public final void J() {
        this.h++;
    }

    public final void K(int i) {
        J();
        int i2 = 0;
        if (this.f > size()) {
            n(false);
        }
        this.d = new int[i];
        this.g = n.d(i);
        while (i2 < this.f) {
            int i3 = i2 + 1;
            if (!I(i2)) {
                t72.a("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                return;
            }
            i2 = i3;
        }
    }

    public final boolean L(Map.Entry entry) {
        entry.getClass();
        m();
        int iV = v(entry.getKey());
        if (iV < 0) {
            return false;
        }
        Object[] objArr = this.b;
        objArr.getClass();
        if (!vz0.a(objArr[iV], entry.getValue())) {
            return false;
        }
        M(iV);
        return true;
    }

    public final void M(int i) {
        ba1.f(this.a, i);
        Object[] objArr = this.b;
        if (objArr != null) {
            ba1.f(objArr, i);
        }
        N(this.c[i]);
        this.c[i] = -1;
        this.i = size() - 1;
        J();
    }

    public final void N(int i) {
        int iE = h02.e(this.e * 2, z() / 2);
        int i2 = 0;
        int i3 = i;
        do {
            i = i == 0 ? z() - 1 : i - 1;
            i2++;
            int i4 = this.e;
            int[] iArr = this.d;
            if (i2 > i4) {
                iArr[i3] = 0;
                return;
            }
            int i5 = iArr[i];
            if (i5 == 0) {
                iArr[i3] = 0;
                return;
            }
            if (i5 < 0) {
                iArr[i3] = -1;
            } else {
                int i6 = i5 - 1;
                if (((D(this.a[i6]) - i) & (z() - 1)) >= i2) {
                    this.d[i3] = i5;
                    this.c[i6] = i3;
                }
                iE--;
            }
            i3 = i;
            i2 = 0;
            iE--;
        } while (iE >= 0);
        this.d[i3] = -1;
    }

    public final boolean P(Object obj) {
        m();
        int iV = v(obj);
        if (iV < 0) {
            return false;
        }
        M(iV);
        return true;
    }

    public final boolean Q(Object obj) {
        m();
        int iW = w(obj);
        if (iW < 0) {
            return false;
        }
        M(iW);
        return true;
    }

    public final boolean R(int i) {
        int iX = x();
        int i2 = this.f;
        int i3 = iX - i2;
        int size = i2 - size();
        return i3 < i && i3 + size >= i && size >= x() / 4;
    }

    public final f S() {
        return new f(this);
    }

    @Override // java.util.Map
    public void clear() {
        m();
        int i = this.f - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.c;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.d[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        ba1.g(this.a, 0, this.f);
        Object[] objArr = this.b;
        if (objArr != null) {
            ba1.g(objArr, 0, this.f);
        }
        this.i = 0;
        this.f = 0;
        J();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return v(obj) >= 0;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return w(obj) >= 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return y();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof Map) && q((Map) obj);
        }
        return true;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        int iV = v(obj);
        if (iV < 0) {
            return null;
        }
        Object[] objArr = this.b;
        objArr.getClass();
        return objArr[iV];
    }

    @Override // java.util.Map
    public int hashCode() {
        b bVarT = t();
        int iL = 0;
        while (bVarT.hasNext()) {
            iL += bVarT.l();
        }
        return iL;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    public final int j(Object obj) {
        m();
        while (true) {
            int iD = D(obj);
            int iE = h02.e(this.e * 2, z() / 2);
            int i = 0;
            while (true) {
                int i2 = this.d[iD];
                if (i2 <= 0) {
                    if (this.f < x()) {
                        int i3 = this.f;
                        int i4 = i3 + 1;
                        this.f = i4;
                        this.a[i3] = obj;
                        this.c[i3] = iD;
                        this.d[iD] = i4;
                        this.i = size() + 1;
                        J();
                        if (i > this.e) {
                            this.e = i;
                        }
                        return i3;
                    }
                    s(1);
                } else {
                    if (vz0.a(this.a[i2 - 1], obj)) {
                        return -i2;
                    }
                    i++;
                    if (i > iE) {
                        K(z() * 2);
                        break;
                    }
                    iD = iD == 0 ? z() - 1 : iD - 1;
                }
            }
        }
    }

    public final Object[] k() {
        Object[] objArr = this.b;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArrD = ba1.d(x());
        this.b = objArrD;
        return objArrD;
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return A();
    }

    public final Map l() {
        m();
        this.m = true;
        if (size() > 0) {
            return this;
        }
        sb1 sb1Var = o;
        sb1Var.getClass();
        return sb1Var;
    }

    public final void m() {
        if (this.m) {
            pg3.a();
        }
    }

    public final void n(boolean z) {
        int i;
        Object[] objArr = this.b;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.f;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.c;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.a;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.d[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        ba1.g(this.a, i3, i);
        if (objArr != null) {
            ba1.g(objArr, i3, this.f);
        }
        this.f = i3;
    }

    public final boolean o(Collection collection) {
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!p((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean p(Map.Entry entry) {
        entry.getClass();
        int iV = v(entry.getKey());
        if (iV < 0) {
            return false;
        }
        Object[] objArr = this.b;
        objArr.getClass();
        return vz0.a(objArr[iV], entry.getValue());
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        m();
        int iJ = j(obj);
        Object[] objArrK = k();
        if (iJ >= 0) {
            objArrK[iJ] = obj2;
            return null;
        }
        int i = (-iJ) - 1;
        Object obj3 = objArrK[i];
        objArrK[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        map.getClass();
        m();
        G(map.entrySet());
    }

    public final boolean q(Map map) {
        return size() == map.size() && o(map.entrySet());
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        m();
        int iV = v(obj);
        if (iV < 0) {
            return null;
        }
        Object[] objArr = this.b;
        objArr.getClass();
        Object obj2 = objArr[iV];
        M(iV);
        return obj2;
    }

    public final void s(int i) {
        if (R(i)) {
            n(true);
        } else {
            r(this.f + i);
        }
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return B();
    }

    public final b t() {
        return new b(this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((size() * 3) + 2);
        sb.append("{");
        b bVarT = t();
        int i = 0;
        while (bVarT.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            bVarT.k(sb);
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    public final int v(Object obj) {
        int iD = D(obj);
        int i = this.e;
        while (true) {
            int i2 = this.d[iD];
            if (i2 == 0) {
                return -1;
            }
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (vz0.a(this.a[i3], obj)) {
                    return i3;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            iD = iD == 0 ? z() - 1 : iD - 1;
        }
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return C();
    }

    public final int w(Object obj) {
        int i = this.f;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.c[i] >= 0) {
                Object[] objArr = this.b;
                objArr.getClass();
                if (vz0.a(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    public final int x() {
        return this.a.length;
    }

    public Set y() {
        tb1 tb1Var = this.l;
        if (tb1Var != null) {
            return tb1Var;
        }
        tb1 tb1Var2 = new tb1(this);
        this.l = tb1Var2;
        return tb1Var2;
    }

    public final int z() {
        return this.d.length;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final int c(int i) {
            return Integer.highestOneBit(h02.c(i, 1) * 3);
        }

        public final int d(int i) {
            return Integer.numberOfLeadingZeros(i) + 1;
        }

        public final sb1 e() {
            return sb1.o;
        }

        public a() {
        }
    }

    public sb1() {
        this(8);
    }

    public sb1(int i) {
        this(ba1.d(i), null, new int[i], new int[n.c(i)], 2, 0);
    }
}
