package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import defpackage.nl3;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class HashBiMap<K, V> extends AbstractMap<K, V> implements BiMap<K, V>, Serializable {
    public transient Object[] a;
    public transient Object[] b;
    public transient int c;
    public transient int d;
    public transient int[] e;
    public transient int[] f;
    public transient int[] g;
    public transient int[] h;
    public transient int i;
    public transient int j;
    public transient int[] k;
    public transient int[] l;
    public transient Set m;
    public transient Set n;
    public transient Set o;
    public transient BiMap p;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class EntryForKey extends AbstractMapEntry<K, V> {
        public final Object a;
        public int b;

        public EntryForKey(int i) {
            this.a = NullnessCasts.a(HashBiMap.this.a[i]);
            this.b = i;
        }

        public void b() {
            int i = this.b;
            if (i != -1) {
                HashBiMap hashBiMap = HashBiMap.this;
                if (i <= hashBiMap.c && Objects.a(hashBiMap.a[i], this.a)) {
                    return;
                }
            }
            this.b = HashBiMap.this.n(this.a);
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getKey() {
            return this.a;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getValue() {
            b();
            int i = this.b;
            return i == -1 ? NullnessCasts.b() : NullnessCasts.a(HashBiMap.this.b[i]);
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object setValue(Object obj) {
            b();
            int i = this.b;
            HashBiMap hashBiMap = HashBiMap.this;
            if (i == -1) {
                hashBiMap.put(this.a, obj);
                return NullnessCasts.b();
            }
            Object objA = NullnessCasts.a(hashBiMap.b[i]);
            if (Objects.a(objA, obj)) {
                return obj;
            }
            HashBiMap.this.F(this.b, obj, false);
            return objA;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class EntryForValue<K, V> extends AbstractMapEntry<V, K> {
        public final HashBiMap a;
        public final Object b;
        public int c;

        public EntryForValue(HashBiMap hashBiMap, int i) {
            this.a = hashBiMap;
            this.b = NullnessCasts.a(hashBiMap.b[i]);
            this.c = i;
        }

        private void b() {
            int i = this.c;
            if (i != -1) {
                HashBiMap hashBiMap = this.a;
                if (i <= hashBiMap.c && Objects.a(this.b, hashBiMap.b[i])) {
                    return;
                }
            }
            this.c = this.a.p(this.b);
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getKey() {
            return this.b;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getValue() {
            b();
            int i = this.c;
            return i == -1 ? NullnessCasts.b() : NullnessCasts.a(this.a.a[i]);
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object setValue(Object obj) {
            b();
            int i = this.c;
            HashBiMap hashBiMap = this.a;
            if (i == -1) {
                hashBiMap.y(this.b, obj, false);
                return NullnessCasts.b();
            }
            Object objA = NullnessCasts.a(hashBiMap.a[i]);
            if (Objects.a(objA, obj)) {
                return obj;
            }
            this.a.E(this.c, obj, false);
            return objA;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class EntrySet extends View<K, V, Map.Entry<K, V>> {
        public EntrySet() {
            super(HashBiMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                int iN = HashBiMap.this.n(key);
                if (iN != -1 && Objects.a(value, HashBiMap.this.b[iN])) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.HashBiMap.View
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry d(int i) {
            return new EntryForKey(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iD = Hashing.d(key);
            int iO = HashBiMap.this.o(key, iD);
            if (iO == -1 || !Objects.a(value, HashBiMap.this.b[iO])) {
                return false;
            }
            HashBiMap.this.B(iO, iD);
            return true;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Inverse<K, V> extends AbstractMap<V, K> implements BiMap<V, K>, Serializable {
        public final HashBiMap a;
        public transient Set b;

        public Inverse(HashBiMap hashBiMap) {
            this.a = hashBiMap;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.a.p = this;
        }

        @Override // com.google.common.collect.BiMap
        public BiMap B0() {
            return this.a;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.a.containsValue(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(Object obj) {
            return this.a.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            Set set = this.b;
            if (set != null) {
                return set;
            }
            InverseEntrySet inverseEntrySet = new InverseEntrySet(this.a);
            this.b = inverseEntrySet;
            return inverseEntrySet;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            return this.a.r(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return this.a.values();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            return this.a.y(obj, obj2, false);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            return this.a.D(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.a.c;
        }

        @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.BiMap
        public Set values() {
            return this.a.keySet();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class InverseEntrySet<K, V> extends View<K, V, Map.Entry<V, K>> {
        public InverseEntrySet(HashBiMap hashBiMap) {
            super(hashBiMap);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                int iP = this.a.p(key);
                if (iP != -1 && Objects.a(this.a.a[iP], value)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.HashBiMap.View
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry d(int i) {
            return new EntryForValue(this.a, i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iD = Hashing.d(key);
            int iQ = this.a.q(key, iD);
            if (iQ == -1 || !Objects.a(this.a.a[iQ], value)) {
                return false;
            }
            this.a.C(iQ, iD);
            return true;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class KeySet extends View<K, V, K> {
        public KeySet() {
            super(HashBiMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return HashBiMap.this.containsKey(obj);
        }

        @Override // com.google.common.collect.HashBiMap.View
        public Object d(int i) {
            return NullnessCasts.a(HashBiMap.this.a[i]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iD = Hashing.d(obj);
            int iO = HashBiMap.this.o(obj, iD);
            if (iO == -1) {
                return false;
            }
            HashBiMap.this.B(iO, iD);
            return true;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class ValueSet extends View<K, V, V> {
        public ValueSet() {
            super(HashBiMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return HashBiMap.this.containsValue(obj);
        }

        @Override // com.google.common.collect.HashBiMap.View
        public Object d(int i) {
            return NullnessCasts.a(HashBiMap.this.b[i]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iD = Hashing.d(obj);
            int iQ = HashBiMap.this.q(obj, iD);
            if (iQ == -1) {
                return false;
            }
            HashBiMap.this.C(iQ, iD);
            return true;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class View<K, V, T> extends AbstractSet<T> {
        public final HashBiMap a;

        public View(HashBiMap hashBiMap) {
            this.a = hashBiMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.a.clear();
        }

        public abstract Object d(int i);

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new Iterator<T>() { // from class: com.google.common.collect.HashBiMap.View.1
                public int a;
                public int b = -1;
                public int c;
                public int d;

                {
                    this.a = View.this.a.i;
                    HashBiMap hashBiMap = View.this.a;
                    this.c = hashBiMap.d;
                    this.d = hashBiMap.c;
                }

                public final void b() {
                    if (View.this.a.d == this.c) {
                        return;
                    }
                    gj.a();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    b();
                    return this.a != -2 && this.d > 0;
                }

                @Override // java.util.Iterator
                public Object next() {
                    if (!hasNext()) {
                        nl3.a();
                        return null;
                    }
                    Object objD = View.this.d(this.a);
                    this.b = this.a;
                    this.a = View.this.a.l[this.a];
                    this.d--;
                    return objD;
                }

                @Override // java.util.Iterator
                public void remove() {
                    b();
                    CollectPreconditions.e(this.b != -1);
                    View.this.a.z(this.b);
                    int i = this.a;
                    HashBiMap hashBiMap = View.this.a;
                    if (i == hashBiMap.c) {
                        this.a = this.b;
                    }
                    this.b = -1;
                    this.c = hashBiMap.d;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.c;
        }
    }

    public static int[] h(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    public static int[] l(int[] iArr, int i) {
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, i);
        Arrays.fill(iArrCopyOf, length, i, -1);
        return iArrCopyOf;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iH = Serialization.h(objectInputStream);
        s(16);
        Serialization.c(this, objectInputStream, iH);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        Serialization.i(this, objectOutputStream);
    }

    public final void A(int i, int i2, int i3) {
        Preconditions.d(i != -1);
        i(i, i2);
        j(i, i3);
        G(this.k[i], this.l[i]);
        w(this.c - 1, i);
        Object[] objArr = this.a;
        int i4 = this.c;
        objArr[i4 - 1] = null;
        this.b[i4 - 1] = null;
        this.c = i4 - 1;
        this.d++;
    }

    public void B(int i, int i2) {
        A(i, i2, Hashing.d(this.b[i]));
    }

    @Override // com.google.common.collect.BiMap
    public BiMap B0() {
        BiMap biMap = this.p;
        if (biMap != null) {
            return biMap;
        }
        Inverse inverse = new Inverse(this);
        this.p = inverse;
        return inverse;
    }

    public void C(int i, int i2) {
        A(i, Hashing.d(this.a[i]), i2);
    }

    public Object D(Object obj) {
        int iD = Hashing.d(obj);
        int iQ = q(obj, iD);
        if (iQ == -1) {
            return null;
        }
        Object obj2 = this.a[iQ];
        C(iQ, iD);
        return obj2;
    }

    public final void E(int i, Object obj, boolean z) {
        int i2;
        Preconditions.d(i != -1);
        int iD = Hashing.d(obj);
        int iO = o(obj, iD);
        int i3 = this.j;
        if (iO == -1) {
            i2 = -2;
        } else {
            if (!z) {
                jq0.a("Key already present in map: ", obj);
                return;
            }
            i3 = this.k[iO];
            i2 = this.l[iO];
            B(iO, iD);
            if (i == this.c) {
                i = iO;
            }
        }
        if (i3 == i) {
            i3 = this.k[i];
        } else if (i3 == this.c) {
            i3 = iO;
        }
        if (i2 == i) {
            iO = this.l[i];
        } else if (i2 != this.c) {
            iO = i2;
        }
        G(this.k[i], this.l[i]);
        i(i, Hashing.d(this.a[i]));
        this.a[i] = obj;
        t(i, Hashing.d(obj));
        G(i3, i);
        G(i, iO);
    }

    public final void F(int i, Object obj, boolean z) {
        Preconditions.d(i != -1);
        int iD = Hashing.d(obj);
        int iQ = q(obj, iD);
        if (iQ != -1) {
            if (!z) {
                jq0.a("Value already present in map: ", obj);
                return;
            } else {
                C(iQ, iD);
                if (i == this.c) {
                    i = iQ;
                }
            }
        }
        j(i, Hashing.d(this.b[i]));
        this.b[i] = obj;
        v(i, iD);
    }

    public final void G(int i, int i2) {
        if (i == -2) {
            this.i = i2;
        } else {
            this.l[i] = i2;
        }
        if (i2 == -2) {
            this.j = i;
        } else {
            this.k[i2] = i;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.a, 0, this.c, (Object) null);
        Arrays.fill(this.b, 0, this.c, (Object) null);
        Arrays.fill(this.e, -1);
        Arrays.fill(this.f, -1);
        Arrays.fill(this.g, 0, this.c, -1);
        Arrays.fill(this.h, 0, this.c, -1);
        Arrays.fill(this.k, 0, this.c, -1);
        Arrays.fill(this.l, 0, this.c, -1);
        this.c = 0;
        this.i = -2;
        this.j = -2;
        this.d++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return n(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        return p(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.o;
        if (set != null) {
            return set;
        }
        EntrySet entrySet = new EntrySet();
        this.o = entrySet;
        return entrySet;
    }

    public final int g(int i) {
        return (this.e.length - 1) & i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        int iN = n(obj);
        if (iN == -1) {
            return null;
        }
        return this.b[iN];
    }

    public final void i(int i, int i2) {
        Preconditions.d(i != -1);
        int iG = g(i2);
        int[] iArr = this.e;
        int i3 = iArr[iG];
        int[] iArr2 = this.g;
        if (i3 == i) {
            iArr[iG] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i4 = iArr2[i3];
        while (true) {
            int i5 = i3;
            i3 = i4;
            if (i3 == -1) {
                throw new AssertionError("Expected to find entry with key " + this.a[i]);
            }
            int[] iArr3 = this.g;
            if (i3 == i) {
                iArr3[i5] = iArr3[i];
                iArr3[i] = -1;
                return;
            }
            i4 = iArr3[i3];
        }
    }

    public final void j(int i, int i2) {
        Preconditions.d(i != -1);
        int iG = g(i2);
        int[] iArr = this.f;
        int i3 = iArr[iG];
        int[] iArr2 = this.h;
        if (i3 == i) {
            iArr[iG] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i4 = iArr2[i3];
        while (true) {
            int i5 = i3;
            i3 = i4;
            if (i3 == -1) {
                throw new AssertionError("Expected to find entry with value " + this.b[i]);
            }
            int[] iArr3 = this.h;
            if (i3 == i) {
                iArr3[i5] = iArr3[i];
                iArr3[i] = -1;
                return;
            }
            i4 = iArr3[i3];
        }
    }

    public final void k(int i) {
        int[] iArr = this.g;
        if (iArr.length < i) {
            int iD = ImmutableCollection.Builder.d(iArr.length, i);
            this.a = Arrays.copyOf(this.a, iD);
            this.b = Arrays.copyOf(this.b, iD);
            this.g = l(this.g, iD);
            this.h = l(this.h, iD);
            this.k = l(this.k, iD);
            this.l = l(this.l, iD);
        }
        if (this.e.length < i) {
            int iA = Hashing.a(i, 1.0d);
            this.e = h(iA);
            this.f = h(iA);
            for (int i2 = 0; i2 < this.c; i2++) {
                int iG = g(Hashing.d(this.a[i2]));
                int[] iArr2 = this.g;
                int[] iArr3 = this.e;
                iArr2[i2] = iArr3[iG];
                iArr3[iG] = i2;
                int iG2 = g(Hashing.d(this.b[i2]));
                int[] iArr4 = this.h;
                int[] iArr5 = this.f;
                iArr4[i2] = iArr5[iG2];
                iArr5[iG2] = i2;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.m;
        if (set != null) {
            return set;
        }
        KeySet keySet = new KeySet();
        this.m = keySet;
        return keySet;
    }

    public int m(Object obj, int i, int[] iArr, int[] iArr2, Object[] objArr) {
        int i2 = iArr[g(i)];
        while (i2 != -1) {
            if (Objects.a(objArr[i2], obj)) {
                return i2;
            }
            i2 = iArr2[i2];
        }
        return -1;
    }

    public int n(Object obj) {
        return o(obj, Hashing.d(obj));
    }

    public int o(Object obj, int i) {
        return m(obj, i, this.e, this.g, this.a);
    }

    public int p(Object obj) {
        return q(obj, Hashing.d(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        return x(obj, obj2, false);
    }

    public int q(Object obj, int i) {
        return m(obj, i, this.f, this.h, this.b);
    }

    public Object r(Object obj) {
        int iP = p(obj);
        if (iP == -1) {
            return null;
        }
        return this.a[iP];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        int iD = Hashing.d(obj);
        int iO = o(obj, iD);
        if (iO == -1) {
            return null;
        }
        Object obj2 = this.b[iO];
        B(iO, iD);
        return obj2;
    }

    public void s(int i) {
        CollectPreconditions.b(i, "expectedSize");
        int iA = Hashing.a(i, 1.0d);
        this.c = 0;
        this.a = new Object[i];
        this.b = new Object[i];
        this.e = h(iA);
        this.f = h(iA);
        this.g = h(i);
        this.h = h(i);
        this.i = -2;
        this.j = -2;
        this.k = h(i);
        this.l = h(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.c;
    }

    public final void t(int i, int i2) {
        Preconditions.d(i != -1);
        int iG = g(i2);
        int[] iArr = this.g;
        int[] iArr2 = this.e;
        iArr[i] = iArr2[iG];
        iArr2[iG] = i;
    }

    public final void v(int i, int i2) {
        Preconditions.d(i != -1);
        int iG = g(i2);
        int[] iArr = this.h;
        int[] iArr2 = this.f;
        iArr[i] = iArr2[iG];
        iArr2[iG] = i;
    }

    @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.BiMap
    public Set values() {
        Set set = this.n;
        if (set != null) {
            return set;
        }
        ValueSet valueSet = new ValueSet();
        this.n = valueSet;
        return valueSet;
    }

    public final void w(int i, int i2) {
        int i3;
        int[] iArr;
        int i4;
        int[] iArr2;
        if (i == i2) {
            return;
        }
        int i5 = this.k[i];
        int i6 = this.l[i];
        G(i5, i2);
        G(i2, i6);
        Object[] objArr = this.a;
        Object obj = objArr[i];
        Object[] objArr2 = this.b;
        Object obj2 = objArr2[i];
        objArr[i2] = obj;
        objArr2[i2] = obj2;
        int iG = g(Hashing.d(obj));
        int[] iArr3 = this.e;
        int i7 = iArr3[iG];
        if (i7 == i) {
            iArr3[iG] = i2;
        } else {
            int i8 = this.g[i7];
            while (true) {
                i3 = i7;
                i7 = i8;
                iArr = this.g;
                if (i7 == i) {
                    break;
                } else {
                    i8 = iArr[i7];
                }
            }
            iArr[i3] = i2;
        }
        int[] iArr4 = this.g;
        iArr4[i2] = iArr4[i];
        iArr4[i] = -1;
        int iG2 = g(Hashing.d(obj2));
        int[] iArr5 = this.f;
        int i9 = iArr5[iG2];
        if (i9 == i) {
            iArr5[iG2] = i2;
        } else {
            int i10 = this.h[i9];
            while (true) {
                i4 = i9;
                i9 = i10;
                iArr2 = this.h;
                if (i9 == i) {
                    break;
                } else {
                    i10 = iArr2[i9];
                }
            }
            iArr2[i4] = i2;
        }
        int[] iArr6 = this.h;
        iArr6[i2] = iArr6[i];
        iArr6[i] = -1;
    }

    public Object x(Object obj, Object obj2, boolean z) {
        int iD = Hashing.d(obj);
        int iO = o(obj, iD);
        if (iO != -1) {
            Object obj3 = this.b[iO];
            if (Objects.a(obj3, obj2)) {
                return obj2;
            }
            F(iO, obj2, z);
            return obj3;
        }
        int iD2 = Hashing.d(obj2);
        int iQ = q(obj2, iD2);
        if (!z) {
            Preconditions.k(iQ == -1, "Value already present: %s", obj2);
        } else if (iQ != -1) {
            C(iQ, iD2);
        }
        k(this.c + 1);
        Object[] objArr = this.a;
        int i = this.c;
        objArr[i] = obj;
        this.b[i] = obj2;
        t(i, iD);
        v(this.c, iD2);
        G(this.j, this.c);
        G(this.c, -2);
        this.c++;
        this.d++;
        return null;
    }

    public Object y(Object obj, Object obj2, boolean z) {
        int iD = Hashing.d(obj);
        int iQ = q(obj, iD);
        if (iQ != -1) {
            Object obj3 = this.a[iQ];
            if (Objects.a(obj3, obj2)) {
                return obj2;
            }
            E(iQ, obj2, z);
            return obj3;
        }
        int i = this.j;
        int iD2 = Hashing.d(obj2);
        int iO = o(obj2, iD2);
        if (!z) {
            Preconditions.k(iO == -1, "Key already present: %s", obj2);
        } else if (iO != -1) {
            i = this.k[iO];
            B(iO, iD2);
        }
        k(this.c + 1);
        Object[] objArr = this.a;
        int i2 = this.c;
        objArr[i2] = obj2;
        this.b[i2] = obj;
        t(i2, iD2);
        v(this.c, iD);
        int i3 = i == -2 ? this.i : this.l[i];
        G(i, this.c);
        G(this.c, i3);
        this.c++;
        this.d++;
        return null;
    }

    public void z(int i) {
        B(i, Hashing.d(this.a[i]));
    }
}
