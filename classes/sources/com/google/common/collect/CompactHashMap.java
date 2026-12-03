package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import defpackage.nl3;
import defpackage.ww;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Object j = new Object();
    public transient Object a;
    public transient int[] b;
    public transient Object[] c;
    public transient Object[] d;
    public transient int e;
    public transient int f;
    public transient Set g;
    public transient Set h;
    public transient Collection i;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class EntrySetView extends AbstractSet<Map.Entry<K, V>> {
        public EntrySetView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map mapZ = CompactHashMap.this.z();
            if (mapZ != null) {
                return mapZ.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int iG = CompactHashMap.this.G(entry.getKey());
                if (iG != -1 && Objects.a(CompactHashMap.this.a0(iG), entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return CompactHashMap.this.B();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iE;
            int iF;
            Map mapZ = CompactHashMap.this.z();
            if (mapZ != null) {
                return mapZ.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (CompactHashMap.this.M() || (iF = CompactHashing.f(entry.getKey(), entry.getValue(), (iE = CompactHashMap.this.E()), CompactHashMap.this.R(), CompactHashMap.this.P(), CompactHashMap.this.Q(), CompactHashMap.this.S())) == -1) {
                return false;
            }
            CompactHashMap.this.L(iF, iE);
            CompactHashMap.f(CompactHashMap.this);
            CompactHashMap.this.F();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public abstract class Itr<T> implements Iterator<T> {
        public int a;
        public int b;
        public int c;

        public Itr() {
            this.a = CompactHashMap.this.e;
            this.b = CompactHashMap.this.C();
            this.c = -1;
        }

        public final void b() {
            if (CompactHashMap.this.e == this.a) {
                return;
            }
            gj.a();
        }

        public abstract Object c(int i);

        public void d() {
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
            Object objC = c(i);
            this.b = CompactHashMap.this.D(this.b);
            return objC;
        }

        @Override // java.util.Iterator
        public void remove() {
            b();
            CollectPreconditions.e(this.c >= 0);
            d();
            CompactHashMap compactHashMap = CompactHashMap.this;
            compactHashMap.remove(compactHashMap.J(this.c));
            this.b = CompactHashMap.this.p(this.b, this.c);
            this.c = -1;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class KeySetView extends AbstractSet<K> {
        public KeySetView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return CompactHashMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return CompactHashMap.this.K();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map mapZ = CompactHashMap.this.z();
            return mapZ != null ? mapZ.keySet().remove(obj) : CompactHashMap.this.N(obj) != CompactHashMap.j;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class MapEntry extends AbstractMapEntry<K, V> {
        public final Object a;
        public int b;

        public MapEntry(int i) {
            this.a = CompactHashMap.this.J(i);
            this.b = i;
        }

        public final void b() {
            int i = this.b;
            if (i == -1 || i >= CompactHashMap.this.size() || !Objects.a(this.a, CompactHashMap.this.J(this.b))) {
                this.b = CompactHashMap.this.G(this.a);
            }
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getKey() {
            return this.a;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getValue() {
            Map mapZ = CompactHashMap.this.z();
            if (mapZ != null) {
                return NullnessCasts.a(mapZ.get(this.a));
            }
            b();
            int i = this.b;
            return i == -1 ? NullnessCasts.b() : CompactHashMap.this.a0(i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object setValue(Object obj) {
            Map mapZ = CompactHashMap.this.z();
            if (mapZ != 0) {
                return NullnessCasts.a(mapZ.put(this.a, obj));
            }
            b();
            int i = this.b;
            CompactHashMap compactHashMap = CompactHashMap.this;
            if (i == -1) {
                compactHashMap.put(this.a, obj);
                return NullnessCasts.b();
            }
            Object objA0 = compactHashMap.a0(i);
            CompactHashMap.this.Z(this.b, obj);
            return objA0;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class ValuesView extends AbstractCollection<V> {
        public ValuesView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return CompactHashMap.this.b0();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    public CompactHashMap() {
        H(3);
    }

    public static /* synthetic */ int f(CompactHashMap compactHashMap) {
        int i = compactHashMap.f;
        compactHashMap.f = i - 1;
        return i;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            ww.a("Invalid size: ", i);
            return;
        }
        H(i);
        for (int i2 = 0; i2 < i; i2++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    public static CompactHashMap s() {
        return new CompactHashMap();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator itB = B();
        while (itB.hasNext()) {
            Map.Entry entry = (Map.Entry) itB.next();
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    public static CompactHashMap y(int i) {
        return new CompactHashMap(i);
    }

    public final int A(int i) {
        return P()[i];
    }

    public Iterator B() {
        Map mapZ = z();
        return mapZ != null ? mapZ.entrySet().iterator() : new CompactHashMap<K, V>.Itr<Map.Entry<K, V>>() { // from class: com.google.common.collect.CompactHashMap.2
            @Override // com.google.common.collect.CompactHashMap.Itr
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public Map.Entry c(int i) {
                return new MapEntry(i);
            }
        };
    }

    public int C() {
        return isEmpty() ? -1 : 0;
    }

    public int D(int i) {
        int i2 = i + 1;
        if (i2 < this.f) {
            return i2;
        }
        return -1;
    }

    public final int E() {
        return (1 << (this.e & 31)) - 1;
    }

    public void F() {
        this.e += 32;
    }

    public final int G(Object obj) {
        if (M()) {
            return -1;
        }
        int iD = Hashing.d(obj);
        int iE = E();
        int iH = CompactHashing.h(R(), iD & iE);
        if (iH == 0) {
            return -1;
        }
        int iB = CompactHashing.b(iD, iE);
        do {
            int i = iH - 1;
            int iA = A(i);
            if (CompactHashing.b(iA, iE) == iB && Objects.a(obj, J(i))) {
                return i;
            }
            iH = CompactHashing.c(iA, iE);
        } while (iH != 0);
        return -1;
    }

    public void H(int i) {
        Preconditions.e(i >= 0, "Expected size must be >= 0");
        this.e = Ints.e(i, 1, 1073741823);
    }

    public void I(int i, Object obj, Object obj2, int i2, int i3) {
        W(i, CompactHashing.d(i2, 0, i3));
        Y(i, obj);
        Z(i, obj2);
    }

    public final Object J(int i) {
        return Q()[i];
    }

    public Iterator K() {
        Map mapZ = z();
        return mapZ != null ? mapZ.keySet().iterator() : new CompactHashMap<K, V>.Itr<K>() { // from class: com.google.common.collect.CompactHashMap.1
            @Override // com.google.common.collect.CompactHashMap.Itr
            public Object c(int i) {
                return CompactHashMap.this.J(i);
            }
        };
    }

    public void L(int i, int i2) {
        Object objR = R();
        int[] iArrP = P();
        Object[] objArrQ = Q();
        Object[] objArrS = S();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrQ[i] = null;
            objArrS[i] = null;
            iArrP[i] = 0;
            return;
        }
        Object obj = objArrQ[i3];
        objArrQ[i] = obj;
        objArrS[i] = objArrS[i3];
        objArrQ[i3] = null;
        objArrS[i3] = null;
        iArrP[i] = iArrP[i3];
        iArrP[i3] = 0;
        int iD = Hashing.d(obj) & i2;
        int iH = CompactHashing.h(objR, iD);
        if (iH == size) {
            CompactHashing.i(objR, iD, i + 1);
            return;
        }
        while (true) {
            int i4 = iH - 1;
            int i5 = iArrP[i4];
            int iC = CompactHashing.c(i5, i2);
            if (iC == size) {
                iArrP[i4] = CompactHashing.d(i5, i + 1, i2);
                return;
            }
            iH = iC;
        }
    }

    public boolean M() {
        return this.a == null;
    }

    public final Object N(Object obj) {
        if (M()) {
            return j;
        }
        int iE = E();
        int iF = CompactHashing.f(obj, null, iE, R(), P(), Q(), null);
        if (iF == -1) {
            return j;
        }
        Object objA0 = a0(iF);
        L(iF, iE);
        this.f--;
        F();
        return objA0;
    }

    public final int[] P() {
        int[] iArr = this.b;
        java.util.Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] Q() {
        Object[] objArr = this.c;
        java.util.Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object R() {
        Object obj = this.a;
        java.util.Objects.requireNonNull(obj);
        return obj;
    }

    public final Object[] S() {
        Object[] objArr = this.d;
        java.util.Objects.requireNonNull(objArr);
        return objArr;
    }

    public void T(int i) {
        this.b = Arrays.copyOf(P(), i);
        this.c = Arrays.copyOf(Q(), i);
        this.d = Arrays.copyOf(S(), i);
    }

    public final void U(int i) {
        int iMin;
        int length = P().length;
        if (i <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        T(iMin);
    }

    public final int V(int i, int i2, int i3, int i4) {
        Object objA = CompactHashing.a(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            CompactHashing.i(objA, i3 & i5, i4 + 1);
        }
        Object objR = R();
        int[] iArrP = P();
        for (int i6 = 0; i6 <= i; i6++) {
            int iH = CompactHashing.h(objR, i6);
            while (iH != 0) {
                int i7 = iH - 1;
                int i8 = iArrP[i7];
                int iB = CompactHashing.b(i8, i) | i6;
                int i9 = iB & i5;
                int iH2 = CompactHashing.h(objA, i9);
                CompactHashing.i(objA, i9, iH);
                iArrP[i7] = CompactHashing.d(iB, iH2, i5);
                iH = CompactHashing.c(i8, i);
            }
        }
        this.a = objA;
        X(i5);
        return i5;
    }

    public final void W(int i, int i2) {
        P()[i] = i2;
    }

    public final void X(int i) {
        this.e = CompactHashing.d(this.e, 32 - Integer.numberOfLeadingZeros(i), 31);
    }

    public final void Y(int i, Object obj) {
        Q()[i] = obj;
    }

    public final void Z(int i, Object obj) {
        S()[i] = obj;
    }

    public final Object a0(int i) {
        return S()[i];
    }

    public Iterator b0() {
        Map mapZ = z();
        return mapZ != null ? mapZ.values().iterator() : new CompactHashMap<K, V>.Itr<V>() { // from class: com.google.common.collect.CompactHashMap.3
            @Override // com.google.common.collect.CompactHashMap.Itr
            public Object c(int i) {
                return CompactHashMap.this.a0(i);
            }
        };
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (M()) {
            return;
        }
        F();
        Map mapZ = z();
        if (mapZ != null) {
            this.e = Ints.e(size(), 3, 1073741823);
            mapZ.clear();
            this.a = null;
            this.f = 0;
            return;
        }
        Arrays.fill(Q(), 0, this.f, (Object) null);
        Arrays.fill(S(), 0, this.f, (Object) null);
        CompactHashing.g(R());
        Arrays.fill(P(), 0, this.f, 0);
        this.f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map mapZ = z();
        return mapZ != null ? mapZ.containsKey(obj) : G(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map mapZ = z();
        if (mapZ != null) {
            return mapZ.containsValue(obj);
        }
        for (int i = 0; i < this.f; i++) {
            if (Objects.a(obj, a0(i))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.h;
        if (set != null) {
            return set;
        }
        Set setT = t();
        this.h = setT;
        return setT;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Map mapZ = z();
        if (mapZ != null) {
            return mapZ.get(obj);
        }
        int iG = G(obj);
        if (iG == -1) {
            return null;
        }
        o(iG);
        return a0(iG);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.g;
        if (set != null) {
            return set;
        }
        Set setW = w();
        this.g = setW;
        return setW;
    }

    public int p(int i, int i2) {
        return i - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (M()) {
            q();
        }
        Map mapZ = z();
        if (mapZ != null) {
            return mapZ.put(obj, obj2);
        }
        int[] iArrP = P();
        Object[] objArrQ = Q();
        Object[] objArrS = S();
        int i = this.f;
        int i2 = i + 1;
        int iD = Hashing.d(obj);
        int iE = E();
        int i3 = iD & iE;
        int iH = CompactHashing.h(R(), i3);
        if (iH != 0) {
            int iB = CompactHashing.b(iD, iE);
            int i4 = 0;
            while (true) {
                int i5 = iH - 1;
                int i6 = iArrP[i5];
                if (CompactHashing.b(i6, iE) == iB && Objects.a(obj, objArrQ[i5])) {
                    Object obj3 = objArrS[i5];
                    objArrS[i5] = obj2;
                    o(i5);
                    return obj3;
                }
                int iC = CompactHashing.c(i6, iE);
                i4++;
                if (iC != 0) {
                    iH = iC;
                } else {
                    if (i4 >= 9) {
                        return r().put(obj, obj2);
                    }
                    if (i2 > iE) {
                        iE = V(iE, CompactHashing.e(iE), iD, i);
                    } else {
                        iArrP[i5] = CompactHashing.d(i6, i2, iE);
                    }
                }
            }
        } else if (i2 > iE) {
            iE = V(iE, CompactHashing.e(iE), iD, i);
        } else {
            CompactHashing.i(R(), i3, i2);
        }
        int i7 = iE;
        U(i2);
        I(i, obj, obj2, iD, i7);
        this.f = i2;
        F();
        return null;
    }

    public int q() {
        Preconditions.y(M(), "Arrays already allocated");
        int i = this.e;
        int iJ = CompactHashing.j(i);
        this.a = CompactHashing.a(iJ);
        X(iJ - 1);
        this.b = new int[i];
        this.c = new Object[i];
        this.d = new Object[i];
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map r() {
        Map mapV = v(E() + 1);
        int iC = C();
        while (iC >= 0) {
            mapV.put(J(iC), a0(iC));
            iC = D(iC);
        }
        this.a = mapV;
        this.b = null;
        this.c = null;
        this.d = null;
        F();
        return mapV;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        Map mapZ = z();
        if (mapZ != null) {
            return mapZ.remove(obj);
        }
        Object objN = N(obj);
        if (objN == j) {
            return null;
        }
        return objN;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map mapZ = z();
        return mapZ != null ? mapZ.size() : this.f;
    }

    public Set t() {
        return new EntrySetView();
    }

    public Map v(int i) {
        return new LinkedHashMap(i, 1.0f);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.i;
        if (collection != null) {
            return collection;
        }
        Collection collectionX = x();
        this.i = collectionX;
        return collectionX;
    }

    public Set w() {
        return new KeySetView();
    }

    public Collection x() {
        return new ValuesView();
    }

    public Map z() {
        Object obj = this.a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public CompactHashMap(int i) {
        H(i);
    }

    public void o(int i) {
    }
}
