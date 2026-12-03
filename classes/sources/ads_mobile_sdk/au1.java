package ads_mobile_sdk;

import ads_mobile_sdk.yh1;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class au1 extends i<Long> implements yh1.e, RandomAccess, defpackage.nz3 {
    private static final long[] d;
    private static final au1 e;
    private long[] b;
    private int c;

    static {
        long[] jArr = new long[0];
        d = jArr;
        e = new au1(jArr, 0, false);
    }

    private au1(long[] jArr, int i, boolean z) {
        super(z);
        this.b = jArr;
        this.c = i;
    }

    private void a(int i, long j) {
        int i2;
        c();
        if (i < 0 || i > (i2 = this.c)) {
            defpackage.je3.a(h(i));
            return;
        }
        long[] jArr = this.b;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[g(jArr.length)];
            System.arraycopy(this.b, 0, jArr2, 0, i);
            System.arraycopy(this.b, i, jArr2, i + 1, this.c - i);
            this.b = jArr2;
        }
        this.b[i] = j;
        this.c++;
        ((AbstractList) this).modCount++;
    }

    private void e(int i) {
        if (i < 0 || i >= this.c) {
            defpackage.je3.a(h(i));
        }
    }

    private static int g(int i) {
        return Math.max(((i * 3) / 2) + 1, 10);
    }

    private String h(int i) {
        return "Index:" + i + ", Size:" + this.c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Long l) {
        a(l.longValue());
        return true;
    }

    @Override // ads_mobile_sdk.i, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        c();
        yh1.a(collection);
        if (!(collection instanceof au1)) {
            return super.addAll(collection);
        }
        au1 au1Var = (au1) collection;
        int i = au1Var.c;
        if (i == 0) {
            return false;
        }
        int i2 = this.c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.b;
        if (i3 > jArr.length) {
            this.b = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(au1Var.b, 0, this.b, this.c, au1Var.c);
        this.c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public long b(int i, long j) {
        c();
        e(i);
        long[] jArr = this.b;
        long j2 = jArr[i];
        jArr[i] = j;
        return j2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public void d(int i) {
        long[] jArr = this.b;
        if (i <= jArr.length) {
            return;
        }
        if (jArr.length == 0) {
            this.b = new long[Math.max(i, 10)];
            return;
        }
        int length = jArr.length;
        while (length < i) {
            length = g(length);
        }
        this.b = Arrays.copyOf(this.b, length);
    }

    @Override // ads_mobile_sdk.i, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof au1)) {
            return super.equals(obj);
        }
        au1 au1Var = (au1) obj;
        if (this.c != au1Var.c) {
            return false;
        }
        long[] jArr = au1Var.b;
        for (int i = 0; i < this.c; i++) {
            if (this.b[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    public long f(int i) {
        e(i);
        return this.b[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public Long get(int i) {
        return Long.valueOf(f(i));
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iA = 1;
        for (int i = 0; i < this.c; i++) {
            iA = (iA * 31) + yh1.a(this.b[i]);
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.b[i] == jLongValue) {
                return i;
            }
        }
        return -1;
    }

    @Override // ads_mobile_sdk.i, java.util.AbstractList, java.util.List
    public Long remove(int i) {
        c();
        e(i);
        long[] jArr = this.b;
        long j = jArr[i];
        if (i < this.c - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (r3 - i) - 1);
        }
        this.c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public void removeRange(int i, int i2) {
        c();
        if (i2 < i) {
            defpackage.je3.a("toIndex < fromIndex");
            return;
        }
        long[] jArr = this.b;
        System.arraycopy(jArr, i2, jArr, i, this.c - i2);
        this.c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public Long set(int i, Long l) {
        return Long.valueOf(b(i, l.longValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, Long l) {
        a(i, l.longValue());
    }

    public static au1 e() {
        return e;
    }

    @Override // ads_mobile_sdk.yh1.e
    public void a(long j) {
        c();
        int i = this.c;
        long[] jArr = this.b;
        if (i == jArr.length) {
            long[] jArr2 = new long[g(jArr.length)];
            System.arraycopy(this.b, 0, jArr2, 0, this.c);
            this.b = jArr2;
        }
        long[] jArr3 = this.b;
        int i2 = this.c;
        this.c = i2 + 1;
        jArr3[i2] = j;
    }

    @Override // ads_mobile_sdk.yh1.f, ads_mobile_sdk.yh1.e
    public yh1.e a(int i) {
        if (i >= this.c) {
            return new au1(i == 0 ? d : Arrays.copyOf(this.b, i), this.c, true);
        }
        defpackage.s72.a();
        return null;
    }
}
