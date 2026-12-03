package com.fyber.inneractive.sdk.player.exoplayer2.audio;

import defpackage.zr3;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final short[] f;
    public int g;
    public short[] h;
    public int i;
    public short[] j;
    public int k;
    public short[] l;
    public int q;
    public int r;
    public int s;
    public int t;
    public int v;
    public int w;
    public int x;
    public int m = 0;
    public int n = 0;
    public int u = 0;
    public float o = 1.0f;
    public float p = 1.0f;

    public w(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = i / 400;
        int i3 = i / 65;
        this.d = i3;
        int i4 = i3 * 2;
        this.e = i4;
        this.f = new short[i4];
        this.g = i4;
        int i5 = i2 * i4;
        this.h = new short[i5];
        this.i = i4;
        this.j = new short[i5];
        this.k = i4;
        this.l = new short[i5];
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x024f A[LOOP:4: B:13:0x0048->B:103:0x024f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0173 A[EDGE_INSN: B:113:0x0173->B:65:0x0173 BREAK  A[LOOP:4: B:13:0x0048->B:103:0x024f], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        int iA;
        int i;
        float f;
        int i2;
        int iMin;
        int i3;
        int i4;
        float f2;
        int i5;
        int i6;
        int i7 = this.r;
        float f3 = this.o / this.p;
        double d = f3;
        float f4 = 1.0f;
        int i8 = 1;
        if (d > 1.00001d || d < 0.99999d) {
            int i9 = this.q;
            if (i9 >= this.e) {
                int i10 = 0;
                while (true) {
                    int i11 = this.t;
                    if (i11 > 0) {
                        iMin = Math.min(this.e, i11);
                        short[] sArr = this.h;
                        b(iMin);
                        int i12 = this.b;
                        System.arraycopy(sArr, i10 * i12, this.j, this.r * i12, i12 * iMin);
                        this.r += iMin;
                        this.t -= iMin;
                        f = f4;
                        i2 = i8;
                    } else {
                        short[] sArr2 = this.h;
                        int i13 = this.a;
                        int i14 = i13 > 4000 ? i13 / 4000 : i8;
                        if (this.b == i8 && i14 == i8) {
                            iA = a(sArr2, i10, this.c, this.d);
                        } else {
                            a(sArr2, i10, i14);
                            int iA2 = a(this.f, 0, this.c / i14, this.d / i14);
                            if (i14 != i8) {
                                int i15 = iA2 * i14;
                                int i16 = i14 * 4;
                                int i17 = i15 - i16;
                                int i18 = i15 + i16;
                                int i19 = this.c;
                                if (i17 < i19) {
                                    i17 = i19;
                                }
                                int i20 = this.d;
                                if (i18 > i20) {
                                    i18 = i20;
                                }
                                if (this.b == i8) {
                                    iA = a(sArr2, i10, i17, i18);
                                } else {
                                    a(sArr2, i10, i8);
                                    iA = a(this.f, 0, i17, i18);
                                }
                            } else {
                                iA = iA2;
                            }
                        }
                        int i21 = this.w;
                        int i22 = (i21 == 0 || (i4 = this.u) == 0 || this.x > i21 * 3 || i21 * 2 <= this.v * 3) ? iA : i4;
                        this.v = i21;
                        this.u = iA;
                        short[] sArr3 = this.h;
                        if (d > 1.0d) {
                            if (f3 >= 2.0f) {
                                i3 = (int) (i22 / (f3 - f4));
                            } else {
                                this.t = (int) (((2.0f - f3) * i22) / (f3 - f4));
                                i3 = i22;
                            }
                            b(i3);
                            int i23 = i22;
                            a(i3, this.b, this.j, this.r, sArr3, i10, sArr3, i10 + i23);
                            this.r += i3;
                            f = f4;
                            i2 = i8;
                            i10 = i23 + i3 + i10;
                            if (this.e + i10 <= i9) {
                                break;
                            }
                            f4 = f;
                            i8 = i2;
                        } else {
                            int i24 = i22;
                            if (f3 < 0.5f) {
                                i = (int) ((i24 * f3) / (f4 - f3));
                            } else {
                                this.t = (int) ((((2.0f * f3) - f4) * i24) / (f4 - f3));
                                i = i24;
                            }
                            int i25 = i24 + i;
                            b(i25);
                            int i26 = this.b;
                            f = f4;
                            i2 = i8;
                            System.arraycopy(sArr3, i10 * i26, this.j, this.r * i26, i26 * i24);
                            int i27 = i10;
                            a(i, this.b, this.j, this.r + i24, sArr3, i10 + i24, sArr3, i27);
                            i10 = i27;
                            this.r += i25;
                            iMin = i;
                        }
                    }
                    i10 += iMin;
                    if (this.e + i10 <= i9) {
                    }
                }
                int i28 = this.q - i10;
                short[] sArr4 = this.h;
                int i29 = this.b;
                System.arraycopy(sArr4, i10 * i29, sArr4, 0, i29 * i28);
                this.q = i28;
            }
            f2 = this.p;
            if (f2 != f || this.r == i7) {
            }
            int i30 = this.a;
            int i31 = (int) (i30 / f2);
            while (true) {
                if (i31 <= 16384 && i30 <= 16384) {
                    break;
                }
                i31 /= 2;
                i30 /= 2;
            }
            int i32 = this.r - i7;
            int i33 = this.s + i32;
            int i34 = this.k;
            if (i33 > i34) {
                int i35 = (i34 / 2) + i32 + i34;
                this.k = i35;
                this.l = Arrays.copyOf(this.l, i35 * this.b);
            }
            short[] sArr5 = this.j;
            int i36 = this.b;
            System.arraycopy(sArr5, i7 * i36, this.l, this.s * i36, i36 * i32);
            this.r = i7;
            this.s += i32;
            int i37 = 0;
            while (true) {
                int i38 = this.s;
                int i39 = i38 - 1;
                if (i37 >= i39) {
                    if (i39 == 0) {
                        return;
                    }
                    short[] sArr6 = this.l;
                    int i40 = this.b;
                    System.arraycopy(sArr6, i39 * i40, sArr6, 0, (i38 - i39) * i40);
                    this.s -= i39;
                    return;
                }
                while (true) {
                    i5 = this.m + 1;
                    int i41 = i5 * i31;
                    i6 = this.n;
                    if (i41 <= i6 * i30) {
                        break;
                    }
                    b(i2);
                    int i42 = 0;
                    while (true) {
                        int i43 = this.b;
                        if (i42 < i43) {
                            short[] sArr7 = this.j;
                            int i44 = (this.r * i43) + i42;
                            short[] sArr8 = this.l;
                            int i45 = (i37 * i43) + i42;
                            short s = sArr8[i45];
                            short s2 = sArr8[i45 + i43];
                            int i46 = this.n * i30;
                            int i47 = this.m;
                            int i48 = i47 * i31;
                            int i49 = (i47 + 1) * i31;
                            int i50 = i49 - i46;
                            int i51 = i49 - i48;
                            sArr7[i44] = (short) ((((i51 - i50) * s2) + (s * i50)) / i51);
                            i42++;
                        }
                    }
                    i2 = 1;
                    this.n++;
                    this.r++;
                }
                this.m = i5;
                if (i5 == i30) {
                    this.m = 0;
                    if (i6 != i31) {
                        zr3.a();
                        return;
                    }
                    this.n = 0;
                }
                i37++;
            }
        } else {
            short[] sArr9 = this.h;
            int i52 = this.q;
            b(i52);
            int i53 = this.b;
            System.arraycopy(sArr9, 0, this.j, this.r * i53, i53 * i52);
            this.r += i52;
            this.q = 0;
        }
        f = 1.0f;
        i2 = 1;
        f2 = this.p;
        if (f2 != f) {
        }
    }

    public final void b(int i) {
        int i2 = this.r + i;
        int i3 = this.i;
        if (i2 > i3) {
            int i4 = (i3 / 2) + i + i3;
            this.i = i4;
            this.j = Arrays.copyOf(this.j, i4 * this.b);
        }
    }

    public final void a(short[] sArr, int i, int i2) {
        int i3 = this.e / i2;
        int i4 = this.b;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.f[i7] = (short) (i8 / i5);
        }
    }

    public final int a(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.b;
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
        this.w = i6 / i7;
        this.x = i8 / i5;
        return i7;
    }

    public final void a(int i) {
        int i2 = this.q + i;
        int i3 = this.g;
        if (i2 > i3) {
            int i4 = (i3 / 2) + i + i3;
            this.g = i4;
            this.h = Arrays.copyOf(this.h, i4 * this.b);
        }
    }

    public static void a(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr3[i8] * i10) + ((i - i10) * sArr2[i9])) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }
}
