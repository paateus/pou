package defpackage;

import com.vungle.ads.internal.protos.Sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class zo2 {
    public int A;
    public int B;
    public short[] a;
    public short[] b;
    public short[] c;
    public short[] d;
    public float e;
    public float f;
    public float g;
    public float h;
    public int i;
    public int j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public zo2(int i, int i2) {
        e(i, i2);
        this.e = 1.0f;
        this.g = 1.0f;
        this.f = 1.0f;
        this.h = 1.0f;
        this.i = 0;
        this.j = 0;
        this.k = false;
        this.l = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0014 A[PHI: r0
      0x0014: PHI (r0v3 int) = (r0v1 int), (r0v2 int) binds: [B:5:0x0012, B:8:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(short[] sArr, int i, int i2, float f) {
        int i3 = (int) (f * 4096.0f);
        int i4 = this.m;
        int i5 = i * i4;
        int i6 = (i2 * i4) + i5;
        while (i5 < i6) {
            int i7 = (sArr[i5] * i3) >> 12;
            int i8 = 32767;
            if (i7 > 32767) {
                i7 = i8;
            } else {
                i8 = -32767;
                if (i7 < -32767) {
                }
            }
            sArr[i5] = (short) i7;
            i5++;
        }
    }

    public void B(float f) {
        this.g = f;
    }

    public final int C(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f >= 2.0f) {
            i3 = (int) (i2 / (f - 1.0f));
        } else {
            this.w = (int) ((i2 * (2.0f - f)) / (f - 1.0f));
            i3 = i2;
        }
        k(i3);
        s(i3, this.m, this.b, this.r, sArr, i, sArr, i + i2);
        this.r += i3;
        return i3;
    }

    public void D(byte[] bArr, int i) {
        a(bArr, i);
        v();
    }

    public void E(short[] sArr, int i) {
        b(sArr, i);
        v();
    }

    public final void a(byte[] bArr, int i) {
        int i2 = i / (this.m * 2);
        j(i2);
        int i3 = this.q * this.m;
        int i4 = 0;
        while (true) {
            int i5 = i4 + 1;
            if (i5 >= i) {
                this.q += i2;
                return;
            }
            this.a[i3] = (short) ((bArr[i5] << 8) | (bArr[i4] & 255));
            i4 += 2;
            i3++;
        }
    }

    public final void b(short[] sArr, int i) {
        if (i == 0) {
            return;
        }
        j(i);
        q(this.a, this.q, sArr, 0, i);
        this.q += i;
    }

    public final void c(int i) {
        zo2 zo2Var;
        int i2;
        int i3;
        if (this.r == i) {
            return;
        }
        r(i);
        int i4 = 0;
        while (this.s - i4 >= this.v) {
            int iL = this.l(this.c, i4, false);
            int i5 = (int) (iL / this.g);
            this.k(i5);
            float f = this.g;
            int i6 = this.m;
            if (f >= 1.0f) {
                short[] sArr = this.b;
                int i7 = this.r;
                short[] sArr2 = this.c;
                zo2Var = this;
                zo2Var.s(i5, i6, sArr, i7, sArr2, i4, sArr2, (i4 + iL) - i5);
                i2 = i5;
                i3 = iL;
            } else {
                zo2Var = this;
                i2 = i5;
                short[] sArr3 = zo2Var.b;
                int i8 = zo2Var.r;
                int i9 = i4;
                short[] sArr4 = zo2Var.c;
                i3 = iL;
                zo2Var.t(i3, i6, i2 - iL, sArr3, i8, sArr4, i9, sArr4, i9);
                i4 = i9;
            }
            zo2Var.r += i2;
            i4 += i3;
            this = zo2Var;
        }
        this.y(i4);
    }

    public final void d(float f, int i) {
        int i2;
        int i3;
        int i4 = this.x;
        int i5 = (int) (i4 / f);
        while (true) {
            if (i5 <= 16384 && i4 <= 16384) {
                break;
            }
            i5 >>= 1;
            i4 >>= 1;
        }
        if (this.r == i) {
            return;
        }
        r(i);
        int i6 = 0;
        while (i6 < this.s - 1) {
            while (true) {
                i2 = this.i;
                int i7 = (i2 + 1) * i5;
                i3 = this.j;
                if (i7 <= i3 * i4) {
                    break;
                }
                k(1);
                int i8 = 0;
                while (true) {
                    int i9 = this.m;
                    if (i8 < i9) {
                        this.b[(this.r * i9) + i8] = p(this.c, i6 + i8, i4, i5);
                        i8++;
                    }
                }
                this.j++;
                this.r++;
            }
            int i10 = i2 + 1;
            this.i = i10;
            if (i10 == i4) {
                this.i = 0;
                if (i3 != i5) {
                    System.out.printf("Assertion failed: newRatePosition != newSampleRate\n", new Object[0]);
                }
                this.j = 0;
            }
            i6++;
        }
        y(i6);
    }

    public final void e(int i, int i2) {
        this.t = i / 400;
        int i3 = i / 65;
        this.u = i3;
        int i4 = i3 * 2;
        this.v = i4;
        this.n = i4;
        this.a = new short[i4 * i2];
        this.p = i4;
        this.b = new short[i4 * i2];
        this.o = i4;
        this.c = new short[i4 * i2];
        this.d = new short[i4];
        this.x = i;
        this.m = i2;
        this.i = 0;
        this.j = 0;
        this.y = 0;
    }

    public final void f(float f) {
        int iC;
        int i = this.q;
        if (i < this.v) {
            return;
        }
        int i2 = 0;
        do {
            if (this.w > 0) {
                iC = g(i2);
            } else {
                int iL = l(this.a, i2, true);
                double d = f;
                short[] sArr = this.a;
                iC = d > 1.0d ? iL + C(sArr, i2, f, iL) : o(sArr, i2, f, iL);
            }
            i2 += iC;
        } while (this.v + i2 <= i);
        x(i2);
    }

    public final int g(int i) {
        int i2 = this.w;
        int i3 = this.v;
        if (i2 > i3) {
            i2 = i3;
        }
        h(this.a, i, i2);
        this.w -= i2;
        return i2;
    }

    public final void h(short[] sArr, int i, int i2) {
        k(i2);
        q(this.b, this.r, sArr, i, i2);
        this.r += i2;
    }

    public final void i(short[] sArr, int i, int i2) {
        int i3 = this.v / i2;
        int i4 = this.m;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.d[i7] = (short) (i8 / i5);
        }
    }

    public final void j(int i) {
        int i2 = this.q + i;
        int i3 = this.n;
        if (i2 > i3) {
            int i4 = i3 + (i3 >> 1) + i;
            this.n = i4;
            this.a = z(this.a, i4);
        }
    }

    public final void k(int i) {
        int i2 = this.r + i;
        int i3 = this.p;
        if (i2 > i3) {
            int i4 = i3 + (i3 >> 1) + i;
            this.p = i4;
            this.b = z(this.b, i4);
        }
    }

    public final int l(short[] sArr, int i, boolean z) {
        int iM;
        int i2 = this.x;
        int i3 = (i2 <= 4000 || this.l != 0) ? 1 : i2 / Sdk.SDKError.Reason.VUNGLE_OIT_CREATION_ERROR_VALUE;
        if (this.m == 1 && i3 == 1) {
            iM = m(sArr, i, this.t, this.u);
        } else {
            i(sArr, i, i3);
            int iM2 = m(this.d, 0, this.t / i3, this.u / i3);
            if (i3 != 1) {
                int i4 = iM2 * i3;
                int i5 = i3 << 2;
                int i6 = i4 - i5;
                int i7 = i4 + i5;
                int i8 = this.t;
                if (i6 < i8) {
                    i6 = i8;
                }
                int i9 = this.u;
                if (i7 > i9) {
                    i7 = i9;
                }
                if (this.m == 1) {
                    iM = m(sArr, i, i6, i7);
                } else {
                    i(sArr, i, 1);
                    iM = m(this.d, 0, i6, i7);
                }
            } else {
                iM = iM2;
            }
        }
        int i10 = u(iM, this.A, this.B, z) ? this.y : iM;
        this.z = this.A;
        this.y = iM;
        return i10;
    }

    public final int m(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.m;
        int i5 = 255;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int i9 = 0;
            for (int i10 = 0; i10 < i2; i10++) {
                short s = sArr[i4 + i10];
                short s2 = sArr[i4 + i2 + i10];
                i9 += s >= s2 ? s - s2 : s2 - s;
            }
            if (i9 * i7 < i6 * i2) {
                i7 = i2;
                i6 = i9;
            }
            if (i9 * i5 > i8 * i2) {
                i5 = i2;
                i8 = i9;
            }
            i2++;
        }
        this.A = i6 / i7;
        this.B = i8 / i5;
        return i7;
    }

    public void n() {
        int i;
        int i2 = this.q;
        float f = this.e;
        float f2 = this.g;
        int i3 = this.r + ((int) ((((i2 / (f / f2)) + this.s) / (this.h * f2)) + 0.5f));
        j((this.v * 2) + i2);
        int i4 = 0;
        while (true) {
            i = this.v;
            int i5 = this.m;
            if (i4 >= i * 2 * i5) {
                break;
            }
            this.a[(i5 * i2) + i4] = 0;
            i4++;
        }
        this.q += i * 2;
        E(null, 0);
        if (this.r > i3) {
            this.r = i3;
        }
        this.q = 0;
        this.w = 0;
        this.s = 0;
    }

    public final int o(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f < 0.5f) {
            i3 = (int) ((i2 * f) / (1.0f - f));
        } else {
            this.w = (int) ((i2 * ((2.0f * f) - 1.0f)) / (1.0f - f));
            i3 = i2;
        }
        int i4 = i2 + i3;
        k(i4);
        q(this.b, this.r, sArr, i, i2);
        s(i3, this.m, this.b, this.r + i2, sArr, i + i2, sArr, i);
        this.r += i4;
        return i3;
    }

    public final short p(short[] sArr, int i, int i2, int i3) {
        int i4 = this.m;
        short s = sArr[i * i4];
        short s2 = sArr[(i * i4) + i4];
        int i5 = this.j * i2;
        int i6 = this.i;
        int i7 = i6 * i3;
        int i8 = (i6 + 1) * i3;
        int i9 = i8 - i5;
        int i10 = i8 - i7;
        return (short) (((s * i9) + ((i10 - i9) * s2)) / i10);
    }

    public final void q(short[] sArr, int i, short[] sArr2, int i2, int i3) {
        int i4 = this.m;
        System.arraycopy(sArr2, i2 * i4, sArr, i * i4, i3 * i4);
    }

    public final void r(int i) {
        int i2 = this.r - i;
        int i3 = this.s + i2;
        int i4 = this.o;
        if (i3 > i4) {
            int i5 = i4 + (i4 >> 1) + i2;
            this.o = i5;
            this.c = z(this.c, i5);
        }
        q(this.c, this.s, this.b, i, i2);
        this.r = i;
        this.s += i2;
    }

    public final void s(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr2[i9] * (i - i10)) + (sArr3[i8] * i10)) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }

    public final void t(int i, int i2, int i3, short[] sArr, int i4, short[] sArr2, int i5, short[] sArr3, int i6) {
        for (int i7 = 0; i7 < i2; i7++) {
            int i8 = (i4 * i2) + i7;
            int i9 = (i6 * i2) + i7;
            int i10 = (i5 * i2) + i7;
            for (int i11 = 0; i11 < i + i3; i11++) {
                if (i11 < i3) {
                    sArr[i8] = (short) ((sArr2[i10] * (i - i11)) / i);
                    i10 += i2;
                } else {
                    if (i11 < i) {
                        sArr[i8] = (short) (((sArr2[i10] * (i - i11)) + (sArr3[i9] * (i11 - i3))) / i);
                        i10 += i2;
                    } else {
                        sArr[i8] = (short) ((sArr3[i9] * (i11 - i3)) / i);
                    }
                    i9 += i2;
                }
                i8 += i2;
            }
        }
    }

    public final boolean u(int i, int i2, int i3, boolean z) {
        if (i2 == 0 || this.y == 0) {
            return false;
        }
        return z ? i3 <= i2 * 3 && i2 * 2 > this.z * 3 : i2 > this.z;
    }

    public final void v() {
        int i = this.r;
        float f = this.e;
        float f2 = this.g;
        float f3 = f / f2;
        float f4 = this.h;
        if (!this.k) {
            f4 *= f2;
        }
        double d = f3;
        if (d > 1.00001d || d < 0.99999d) {
            f(f3);
        } else {
            h(this.a, 0, this.q);
            this.q = 0;
        }
        if (this.k) {
            if (this.g != 1.0f) {
                c(i);
            }
        } else if (f4 != 1.0f) {
            d(f4, i);
        }
        float f5 = this.f;
        if (f5 != 1.0f) {
            A(this.b, i, this.r - i, f5);
        }
    }

    public int w(byte[] bArr, int i) {
        int i2;
        int i3;
        int i4 = i / (this.m * 2);
        int i5 = this.r;
        int i6 = 0;
        if (i5 == 0 || i4 == 0) {
            return 0;
        }
        if (i5 > i4) {
            i2 = i4;
            i3 = i5 - i4;
        } else {
            i2 = i5;
            i3 = 0;
        }
        while (true) {
            int i7 = this.m * i2;
            short[] sArr = this.b;
            if (i6 >= i7) {
                q(sArr, 0, sArr, i2, i3);
                this.r = i3;
                return i2 * 2 * this.m;
            }
            short s = sArr[i6];
            int i8 = i6 << 1;
            bArr[i8] = (byte) (s & 255);
            bArr[i8 + 1] = (byte) (s >> 8);
            i6++;
        }
    }

    public final void x(int i) {
        int i2 = this.q - i;
        short[] sArr = this.a;
        q(sArr, 0, sArr, i, i2);
        this.q = i2;
    }

    public final void y(int i) {
        if (i == 0) {
            return;
        }
        short[] sArr = this.c;
        q(sArr, 0, sArr, i, this.s - i);
        this.s -= i;
    }

    public final short[] z(short[] sArr, int i) {
        int length = i * this.m;
        short[] sArr2 = new short[length];
        if (sArr.length <= length) {
            length = sArr.length;
        }
        System.arraycopy(sArr, 0, sArr2, 0, length);
        return sArr2;
    }
}
