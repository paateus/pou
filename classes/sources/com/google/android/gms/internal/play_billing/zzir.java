package com.google.android.gms.internal.play_billing;

import defpackage.jr3;
import defpackage.pg3;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzir {
    public static final zzir f = new zzir(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d;
    public boolean e;

    public zzir(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static zzir c() {
        return f;
    }

    public static zzir e(zzir zzirVar, zzir zzirVar2) {
        int i = zzirVar.a + zzirVar2.a;
        int[] iArrCopyOf = Arrays.copyOf(zzirVar.b, i);
        System.arraycopy(zzirVar2.b, 0, iArrCopyOf, zzirVar.a, zzirVar2.a);
        Object[] objArrCopyOf = Arrays.copyOf(zzirVar.c, i);
        System.arraycopy(zzirVar2.c, 0, objArrCopyOf, zzirVar.a, zzirVar2.a);
        return new zzir(i, iArrCopyOf, objArrCopyOf, true);
    }

    public static zzir f() {
        return new zzir(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iY;
        int iZ;
        int iY2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.c[i3]).getClass();
                    iY2 = zzfx.y(i5 << 3) + 8;
                } else if (i6 == 2) {
                    int i7 = i5 << 3;
                    zzfp zzfpVar = (zzfp) this.c[i3];
                    int iY3 = zzfx.y(i7);
                    int iF = zzfpVar.f();
                    iY2 = iY3 + zzfx.y(iF) + iF;
                } else if (i6 == 3) {
                    int iY4 = zzfx.y(i5 << 3);
                    iY = iY4 + iY4;
                    iZ = ((zzir) this.c[i3]).a();
                } else {
                    if (i6 != 5) {
                        jr3.a(new zzha("Protocol message tag had invalid wire type."));
                        return 0;
                    }
                    ((Integer) this.c[i3]).getClass();
                    iY2 = zzfx.y(i5 << 3) + 4;
                }
                i2 += iY2;
            } else {
                int i8 = i5 << 3;
                long jLongValue = ((Long) this.c[i3]).longValue();
                iY = zzfx.y(i8);
                iZ = zzfx.z(jLongValue);
            }
            iY2 = iY + iZ;
            i2 += iY2;
        }
        this.d = i2;
        return i2;
    }

    public final int b() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iY = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2] >>> 3;
            zzfp zzfpVar = (zzfp) this.c[i2];
            int iY2 = zzfx.y(8);
            int iY3 = zzfx.y(16) + zzfx.y(i3);
            int iY4 = zzfx.y(24);
            int iF = zzfpVar.f();
            iY += iY2 + iY2 + iY3 + iY4 + zzfx.y(iF) + iF;
        }
        this.d = iY;
        return iY;
    }

    public final zzir d(zzir zzirVar) {
        if (zzirVar.equals(f)) {
            return this;
        }
        g();
        int i = this.a + zzirVar.a;
        m(i);
        System.arraycopy(zzirVar.b, 0, this.b, this.a, zzirVar.a);
        System.arraycopy(zzirVar.c, 0, this.c, this.a, zzirVar.a);
        this.a = i;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzir)) {
            return false;
        }
        zzir zzirVar = (zzir) obj;
        int i = this.a;
        if (i == zzirVar.a) {
            int[] iArr = this.b;
            int[] iArr2 = zzirVar.b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.c;
                    Object[] objArr2 = zzirVar.c;
                    int i3 = this.a;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                }
                if (iArr[i2] != iArr2[i2]) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    public final void g() {
        if (this.e) {
            return;
        }
        pg3.a();
    }

    public final void h() {
        if (this.e) {
            this.e = false;
        }
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = i + 527;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final void i(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.a; i2++) {
            zzht.b(sb, i, String.valueOf(this.b[i2] >>> 3), this.c[i2]);
        }
    }

    public final void j(int i, Object obj) {
        g();
        m(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void k(zzji zzjiVar) {
        for (int i = 0; i < this.a; i++) {
            zzjiVar.w(this.b[i] >>> 3, this.c[i]);
        }
    }

    public final void l(zzji zzjiVar) {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    zzjiVar.l(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    zzjiVar.H(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    zzjiVar.v(i3, (zzfp) obj);
                } else if (i4 == 3) {
                    zzjiVar.z(i3);
                    ((zzir) obj).l(zzjiVar);
                    zzjiVar.p(i3);
                } else {
                    if (i4 != 5) {
                        cx0.a(new zzha("Protocol message tag had invalid wire type."));
                        return;
                    }
                    zzjiVar.j(i3, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void m(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }

    private zzir() {
        this(0, new int[8], new Object[8], true);
    }
}
