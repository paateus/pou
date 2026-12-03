package com.fyber.inneractive.sdk.player.exoplayer2.util;

import android.util.Log;
import defpackage.zr3;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class l {
    public static final byte[] a = {0, 0, 0, 1};
    public static final float[] b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object c = new Object();
    public static int[] d = new int[10];

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static k a(byte[] bArr, int i, int i2) {
        int iD;
        boolean z;
        boolean z2;
        int iD2;
        boolean z3;
        boolean zC;
        float f;
        o oVar = new o(bArr, i, i2);
        oVar.d(8);
        int iB = oVar.b(8);
        oVar.d(16);
        int iD3 = oVar.d();
        if (iB == 100 || iB == 110 || iB == 122 || iB == 244 || iB == 44 || iB == 83 || iB == 86 || iB == 118 || iB == 128 || iB == 138) {
            iD = oVar.d();
            boolean zC2 = iD == 3 ? oVar.c() : false;
            oVar.d();
            oVar.d();
            oVar.f();
            if (oVar.c()) {
                int i3 = iD != 3 ? 8 : 12;
                int i4 = 0;
                while (i4 < i3) {
                    if (oVar.c()) {
                        int i5 = i4 < 6 ? 16 : 64;
                        int iE = 8;
                        int i6 = 8;
                        for (int i7 = 0; i7 < i5; i7++) {
                            if (iE != 0) {
                                iE = ((oVar.e() + i6) + 256) % 256;
                            }
                            if (iE != 0) {
                                i6 = iE;
                            }
                        }
                    }
                    i4++;
                }
            }
            z = zC2;
        } else {
            iD = 1;
            z = false;
        }
        int iD4 = oVar.d() + 4;
        int iD5 = oVar.d();
        if (iD5 == 0) {
            iD2 = oVar.d() + 4;
            z2 = z;
        } else {
            if (iD5 == 1) {
                boolean zC3 = oVar.c();
                oVar.e();
                oVar.e();
                long jD = oVar.d();
                z2 = z;
                for (int i8 = 0; i8 < jD; i8++) {
                    oVar.d();
                }
                z3 = zC3;
                iD2 = 0;
                oVar.d();
                oVar.f();
                int iD6 = oVar.d() + 1;
                int iD7 = oVar.d() + 1;
                zC = oVar.c();
                int i9 = 2 - (zC ? 1 : 0);
                int i10 = iD7 * i9;
                if (!zC) {
                    oVar.f();
                }
                oVar.f();
                int i11 = iD6 * 16;
                int i12 = i10 * 16;
                if (oVar.c()) {
                    int iD8 = oVar.d();
                    int iD9 = oVar.d();
                    int iD10 = oVar.d();
                    int iD11 = oVar.d();
                    if (iD != 0) {
                        int i13 = iD == 3 ? 1 : 2;
                        i9 *= iD == 1 ? 2 : 1;
                        i = i13;
                    }
                    i11 -= (iD8 + iD9) * i;
                    i12 -= (iD10 + iD11) * i9;
                }
                int i14 = i11;
                int i15 = i12;
                if (oVar.c() || !oVar.c()) {
                    f = 1.0f;
                } else {
                    int iB2 = oVar.b(8);
                    if (iB2 == 255) {
                        int iB3 = oVar.b(16);
                        int iB4 = oVar.b(16);
                        if (iB3 != 0 && iB4 != 0) {
                            f = iB3 / iB4;
                        }
                    } else {
                        float[] fArr = b;
                        if (iB2 < 17) {
                            f = fArr[iB2];
                        } else {
                            Log.w("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iB2);
                            f = 1.0f;
                        }
                    }
                }
                return new k(iD3, i14, i15, f, z2, zC, iD4, iD5, iD2, z3);
            }
            z2 = z;
            iD2 = 0;
        }
        z3 = false;
        oVar.d();
        oVar.f();
        int iD62 = oVar.d() + 1;
        int iD72 = oVar.d() + 1;
        zC = oVar.c();
        int i92 = 2 - (zC ? 1 : 0);
        int i102 = iD72 * i92;
        if (!zC) {
        }
        oVar.f();
        int i112 = iD62 * 16;
        int i122 = i102 * 16;
        if (oVar.c()) {
        }
        int i142 = i112;
        int i152 = i122;
        if (oVar.c()) {
            f = 1.0f;
        }
        return new k(iD3, i142, i152, f, z2, zC, iD4, iD5, iD2, z3);
    }

    public static int a(int i, byte[] bArr) {
        int i2;
        synchronized (c) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    if (i3 >= i - 2) {
                        i3 = i;
                        break;
                    }
                    try {
                        if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                            break;
                        }
                        i3++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i3 < i) {
                    int[] iArr = d;
                    if (iArr.length <= i4) {
                        d = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    d[i4] = i3;
                    i3 += 3;
                    i4++;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = d[i7] - i6;
                System.arraycopy(bArr, i6, bArr, i5, i8);
                int i9 = i5 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i5 = i9 + 2;
                bArr[i10] = 0;
                i6 += i8 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i5, i2 - i5);
        }
        return i2;
    }

    public static int a(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        if (i3 < 0) {
            zr3.a();
            return 0;
        }
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            a(zArr);
            return i - 3;
        }
        if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            a(zArr);
            return i - 2;
        }
        if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            a(zArr);
            return i - 1;
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            byte b2 = bArr[i5];
            if ((b2 & 254) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && b2 == 1) {
                    a(zArr);
                    return i6;
                }
                i5 -= 2;
            }
            i5 += 3;
        }
        zArr[0] = i3 <= 2 ? !(i3 != 2 ? !(zArr[1] && bArr[i4] == 1) : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
        zArr[1] = i3 <= 1 ? zArr[2] && bArr[i4] == 0 : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
        zArr[2] = bArr[i4] == 0;
        return i2;
    }

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }
}
