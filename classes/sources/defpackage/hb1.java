package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class hb1 implements Cloneable {
    public /* synthetic */ boolean a;
    public /* synthetic */ long[] b;
    public /* synthetic */ Object[] c;
    public /* synthetic */ int d;

    public hb1(int i) {
        if (i == 0) {
            this.b = w00.b;
            this.c = w00.c;
        } else {
            int iF = w00.f(i);
            this.b = new long[iF];
            this.c = new Object[iF];
        }
    }

    public void c() {
        int i = this.d;
        Object[] objArr = this.c;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.d = 0;
        this.a = false;
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public hb1 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        hb1 hb1Var = (hb1) objClone;
        hb1Var.b = (long[]) this.b.clone();
        hb1Var.c = (Object[]) this.c.clone();
        return hb1Var;
    }

    public Object f(long j) {
        int iB = w00.b(this.b, this.d, j);
        if (iB < 0 || this.c[iB] == ib1.a) {
            return null;
        }
        return this.c[iB];
    }

    public long g(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.d)) {
            d23.a("Expected index to be within 0..size()-1, but was ", i);
            return 0L;
        }
        if (this.a) {
            long[] jArr = this.b;
            Object[] objArr = this.c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != ib1.a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.a = false;
            this.d = i3;
        }
        return this.b[i];
    }

    public void h(long j, Object obj) {
        int iB = w00.b(this.b, this.d, j);
        if (iB >= 0) {
            this.c[iB] = obj;
            return;
        }
        int i = ~iB;
        if (i < this.d && this.c[i] == ib1.a) {
            this.b[i] = j;
            this.c[i] = obj;
            return;
        }
        if (this.a) {
            int i2 = this.d;
            long[] jArr = this.b;
            if (i2 >= jArr.length) {
                Object[] objArr = this.c;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj2 = objArr[i4];
                    if (obj2 != ib1.a) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr[i3] = obj2;
                            objArr[i4] = null;
                        }
                        i3++;
                    }
                }
                this.a = false;
                this.d = i3;
                i = ~w00.b(this.b, i3, j);
            }
        }
        int i5 = this.d;
        if (i5 >= this.b.length) {
            int iF = w00.f(i5 + 1);
            this.b = Arrays.copyOf(this.b, iF);
            this.c = Arrays.copyOf(this.c, iF);
        }
        int i6 = this.d;
        if (i6 - i != 0) {
            long[] jArr2 = this.b;
            int i7 = i + 1;
            mj.g(jArr2, jArr2, i7, i, i6);
            Object[] objArr2 = this.c;
            mj.h(objArr2, objArr2, i7, i, this.d);
        }
        this.b[i] = j;
        this.c[i] = obj;
        this.d++;
    }

    public void i(long j) {
        int iB = w00.b(this.b, this.d, j);
        if (iB < 0 || this.c[iB] == ib1.a) {
            return;
        }
        this.c[iB] = ib1.a;
        this.a = true;
    }

    public int j() {
        if (this.a) {
            int i = this.d;
            long[] jArr = this.b;
            Object[] objArr = this.c;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != ib1.a) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.a = false;
            this.d = i2;
        }
        return this.d;
    }

    public Object l(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.d)) {
            d23.a("Expected index to be within 0..size()-1, but was ", i);
            return null;
        }
        if (this.a) {
            long[] jArr = this.b;
            Object[] objArr = this.c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != ib1.a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.a = false;
            this.d = i3;
        }
        return this.c[i];
    }

    public String toString() {
        if (j() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append('{');
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(g(i2));
            sb.append('=');
            Object objL = l(i2);
            if (objL != sb) {
                sb.append(objL);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public hb1() {
        this(0, 1, null);
    }

    public /* synthetic */ hb1(int i, int i2, d50 d50Var) {
        this((i2 & 1) != 0 ? 10 : i);
    }
}
