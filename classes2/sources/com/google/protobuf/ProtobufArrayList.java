package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class ProtobufArrayList<E> extends AbstractProtobufList<E> implements RandomAccess {
    public static final ProtobufArrayList c = new ProtobufArrayList(new Object[0], 0, false);
    public Object[] a;
    public int b;

    public ProtobufArrayList() {
        this(new Object[10], 0, true);
    }

    public static Object[] d(int i) {
        return new Object[i];
    }

    public static ProtobufArrayList e() {
        return c;
    }

    private void f(int i) {
        if (i < 0 || i >= this.b) {
            je3.a(g(i));
        }
    }

    private String g(int i) {
        return "Index:" + i + ", Size:" + this.b;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i, Object obj) {
        int i2;
        ensureIsMutable();
        if (i < 0 || i > (i2 = this.b)) {
            je3.a(g(i));
            return;
        }
        Object[] objArr = this.a;
        if (i2 < objArr.length) {
            System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
        } else {
            Object[] objArrD = d(((i2 * 3) / 2) + 1);
            System.arraycopy(this.a, 0, objArrD, 0, i);
            System.arraycopy(this.a, i, objArrD, i + 1, this.b - i);
            this.a = objArrD;
        }
        this.a[i] = obj;
        this.b++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        f(i);
        return this.a[i];
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public ProtobufArrayList mutableCopyWithCapacity2(int i) {
        if (i >= this.b) {
            return new ProtobufArrayList(Arrays.copyOf(this.a, i), this.b, true);
        }
        s72.a();
        return null;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Object remove(int i) {
        ensureIsMutable();
        f(i);
        Object[] objArr = this.a;
        Object obj = objArr[i];
        if (i < this.b - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (r2 - i) - 1);
        }
        this.b--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public Object set(int i, Object obj) {
        ensureIsMutable();
        f(i);
        Object[] objArr = this.a;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.b;
    }

    public ProtobufArrayList(Object[] objArr, int i, boolean z) {
        super(z);
        this.a = objArr;
        this.b = i;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        ensureIsMutable();
        int i = this.b;
        Object[] objArr = this.a;
        if (i == objArr.length) {
            this.a = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
        }
        Object[] objArr2 = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        objArr2[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
