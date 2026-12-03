package com.google.android.gms.internal.play_billing;

import defpackage.pg3;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
class zzii extends AbstractMap {
    public Object[] a;
    public int b;
    public Map c;
    public boolean d;
    public volatile zzig e;
    public Map f;

    private zzii() {
        Map map = Collections.EMPTY_MAP;
        this.c = map;
        this.f = map;
    }

    public void a() {
        if (this.d) {
            return;
        }
        this.c = this.c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.c);
        this.f = this.f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f);
        this.d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        p();
        if (this.b != 0) {
            this.a = null;
            this.b = 0;
        }
        if (this.c.isEmpty()) {
            return;
        }
        this.c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        zzgg zzggVar = (zzgg) obj;
        return m(zzggVar) >= 0 || this.c.containsKey(zzggVar);
    }

    public final int d() {
        return this.b;
    }

    public final Iterable e() {
        return this.c.isEmpty() ? Collections.EMPTY_SET : this.c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.e == null) {
            this.e = new zzig(this, null);
        }
        return this.e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzii)) {
            return super.equals(obj);
        }
        zzii zziiVar = (zzii) obj;
        int size = size();
        if (size != zziiVar.size()) {
            return false;
        }
        int i = this.b;
        if (i != zziiVar.b) {
            return entrySet().equals(zziiVar.entrySet());
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (!h(i2).equals(zziiVar.h(i2))) {
                return false;
            }
        }
        if (i != size) {
            return this.c.equals(zziiVar.c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(zzgg zzggVar, Object obj) {
        p();
        int iM = m(zzggVar);
        if (iM >= 0) {
            return ((zzie) this.a[iM]).setValue(obj);
        }
        p();
        if (this.a == null) {
            this.a = new Object[16];
        }
        int i = -(iM + 1);
        if (i >= 16) {
            return o().put(zzggVar, obj);
        }
        if (this.b == 16) {
            zzie zzieVar = (zzie) this.a[15];
            this.b = 15;
            o().put(zzieVar.d(), zzieVar.getValue());
        }
        Object[] objArr = this.a;
        int length = objArr.length;
        System.arraycopy(objArr, i, objArr, i + 1, 15 - i);
        this.a[i] = new zzie(this, zzggVar, obj);
        this.b++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        zzgg zzggVar = (zzgg) obj;
        int iM = m(zzggVar);
        return iM >= 0 ? ((zzie) this.a[iM]).getValue() : this.c.get(zzggVar);
    }

    public final Map.Entry h(int i) {
        if (i < this.b) {
            return (zzie) this.a[i];
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = this.b;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += this.a[i2].hashCode();
        }
        return this.c.size() > 0 ? iHashCode + this.c.hashCode() : iHashCode;
    }

    public final boolean k() {
        return this.d;
    }

    public final int m(zzgg zzggVar) {
        int i = this.b;
        int i2 = i - 1;
        int i3 = 0;
        if (i2 >= 0) {
            int iCompareTo = zzggVar.compareTo(((zzie) this.a[i2]).d());
            if (iCompareTo > 0) {
                return -(i + 1);
            }
            if (iCompareTo == 0) {
                return i2;
            }
        }
        while (i3 <= i2) {
            int i4 = (i3 + i2) / 2;
            int iCompareTo2 = zzggVar.compareTo(((zzie) this.a[i4]).d());
            if (iCompareTo2 < 0) {
                i2 = i4 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i4;
                }
                i3 = i4 + 1;
            }
        }
        return -(i3 + 1);
    }

    public final Object n(int i) {
        p();
        Object value = ((zzie) this.a[i]).getValue();
        Object[] objArr = this.a;
        System.arraycopy(objArr, i + 1, objArr, i, (this.b - i) - 1);
        this.b--;
        if (!this.c.isEmpty()) {
            Iterator it = o().entrySet().iterator();
            Object[] objArr2 = this.a;
            int i2 = this.b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i2] = new zzie(this, (zzgg) entry.getKey(), entry.getValue());
            this.b++;
            it.remove();
        }
        return value;
    }

    public final SortedMap o() {
        p();
        if (this.c.isEmpty() && !(this.c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.c = treeMap;
            this.f = treeMap.descendingMap();
        }
        return (SortedMap) this.c;
    }

    public final void p() {
        if (this.d) {
            pg3.a();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        p();
        zzgg zzggVar = (zzgg) obj;
        int iM = m(zzggVar);
        if (iM >= 0) {
            return n(iM);
        }
        if (this.c.isEmpty()) {
            return null;
        }
        return this.c.remove(zzggVar);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.b + this.c.size();
    }

    public /* synthetic */ zzii(zzih zzihVar) {
        Map map = Collections.EMPTY_MAP;
        this.c = map;
        this.f = map;
    }
}
