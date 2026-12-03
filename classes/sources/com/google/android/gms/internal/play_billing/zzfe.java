package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.kr3;
import defpackage.wh4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzfe {
    public static volatile int a = 100;

    public static int a(byte[] bArr, int i, zzfd zzfdVar) throws zzhb {
        int i2 = i(bArr, i, zzfdVar);
        int i3 = zzfdVar.a;
        if (i3 < 0) {
            wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i3 > bArr.length - i2) {
            wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i3 == 0) {
            zzfdVar.c = zzfp.b;
            return i2;
        }
        zzfdVar.c = zzfp.q(bArr, i2, i3);
        return i2 + i3;
    }

    public static int b(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static int c(zzib zzibVar, byte[] bArr, int i, int i2, int i3, zzfd zzfdVar) throws zzhb {
        Object objG = zzibVar.g();
        int iM = m(objG, zzibVar, bArr, i, i2, i3, zzfdVar);
        zzibVar.d(objG);
        zzfdVar.c = objG;
        return iM;
    }

    public static int d(zzib zzibVar, byte[] bArr, int i, int i2, zzfd zzfdVar) throws zzhb {
        Object objG = zzibVar.g();
        int iN = n(objG, zzibVar, bArr, i, i2, zzfdVar);
        zzibVar.d(objG);
        zzfdVar.c = objG;
        return iN;
    }

    public static int e(zzib zzibVar, int i, byte[] bArr, int i2, int i3, zzgu zzguVar, zzfd zzfdVar) throws zzhb {
        int iD = d(zzibVar, bArr, i2, i3, zzfdVar);
        zzguVar.add(zzfdVar.c);
        while (iD < i3) {
            int i4 = i(bArr, iD, zzfdVar);
            if (i != zzfdVar.a) {
                break;
            }
            iD = d(zzibVar, bArr, i4, i3, zzfdVar);
            zzguVar.add(zzfdVar.c);
        }
        return iD;
    }

    public static int f(byte[] bArr, int i, zzgu zzguVar, zzfd zzfdVar) throws zzhb {
        zzgq zzgqVar = (zzgq) zzguVar;
        int i2 = i(bArr, i, zzfdVar);
        int i3 = zzfdVar.a;
        if (i3 < 0) {
            wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i3 > bArr.length - i2) {
            wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i4 = i3 + i2;
        while (i2 < i4) {
            i2 = i(bArr, i2, zzfdVar);
            zzgqVar.p(zzfdVar.a);
        }
        if (i2 == i4) {
            return i2;
        }
        wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    public static int g(byte[] bArr, int i, zzfd zzfdVar) throws zzhb {
        int i2;
        int i3 = i(bArr, i, zzfdVar);
        int i4 = zzfdVar.a;
        if (i4 < 0) {
            wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i4 == 0) {
            zzfdVar.c = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            return i3;
        }
        int i5 = zzjc.a;
        int length = bArr.length;
        if ((((length - i3) - i4) | i3 | i4) < 0) {
            kr3.a("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(length), Integer.valueOf(i3), Integer.valueOf(i4)});
            return 0;
        }
        int i6 = i3 + i4;
        char[] cArr = new char[i4];
        int i7 = 0;
        while (i3 < i6) {
            byte b = bArr[i3];
            if (!zziy.d(b)) {
                break;
            }
            i3++;
            cArr[i7] = (char) b;
            i7++;
        }
        int i8 = i7;
        while (i3 < i6) {
            int i9 = i3 + 1;
            byte b2 = bArr[i3];
            if (zziy.d(b2)) {
                cArr[i8] = (char) b2;
                i8++;
                i3 = i9;
                while (i3 < i6) {
                    byte b3 = bArr[i3];
                    if (zziy.d(b3)) {
                        i3++;
                        cArr[i8] = (char) b3;
                        i8++;
                    }
                }
            } else {
                if (b2 < -32) {
                    if (i9 >= i6) {
                        wh4.a("Protocol message had invalid UTF-8.");
                        return 0;
                    }
                    i2 = i8 + 1;
                    i3 += 2;
                    zziy.c(b2, bArr[i9], cArr, i8);
                } else if (b2 < -16) {
                    if (i9 >= i6 - 1) {
                        wh4.a("Protocol message had invalid UTF-8.");
                        return 0;
                    }
                    i2 = i8 + 1;
                    int i10 = i3 + 2;
                    i3 += 3;
                    zziy.b(b2, bArr[i9], bArr[i10], cArr, i8);
                } else {
                    if (i9 >= i6 - 2) {
                        wh4.a("Protocol message had invalid UTF-8.");
                        return 0;
                    }
                    byte b4 = bArr[i9];
                    int i11 = i3 + 3;
                    byte b5 = bArr[i3 + 2];
                    i3 += 4;
                    zziy.a(b2, b4, b5, bArr[i11], cArr, i8);
                    i8 += 2;
                }
                i8 = i2;
            }
        }
        zzfdVar.c = new String(cArr, 0, i8);
        return i6;
    }

    public static int h(int i, byte[] bArr, int i2, int i3, zzir zzirVar, zzfd zzfdVar) throws zzhb {
        if ((i >>> 3) == 0) {
            wh4.a("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iL = l(bArr, i2, zzfdVar);
            zzirVar.j(i, Long.valueOf(zzfdVar.b));
            return iL;
        }
        if (i4 == 1) {
            zzirVar.j(i, Long.valueOf(p(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int i5 = i(bArr, i2, zzfdVar);
            int i6 = zzfdVar.a;
            if (i6 < 0) {
                wh4.a("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i6 > bArr.length - i5) {
                wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i6 == 0) {
                zzirVar.j(i, zzfp.b);
            } else {
                zzirVar.j(i, zzfp.q(bArr, i5, i6));
            }
            return i5 + i6;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                zzirVar.j(i, Integer.valueOf(b(bArr, i2)));
                return i2 + 4;
            }
            wh4.a("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i7 = (i & (-8)) | 4;
        zzir zzirVarF = zzir.f();
        int i8 = zzfdVar.e + 1;
        zzfdVar.e = i8;
        q(i8);
        int i9 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int i10 = i(bArr, i2, zzfdVar);
            int i11 = zzfdVar.a;
            if (i11 == i7) {
                i9 = i11;
                i2 = i10;
                break;
            }
            i2 = h(i11, bArr, i10, i3, zzirVarF, zzfdVar);
            i9 = i11;
        }
        zzfdVar.e--;
        if (i2 > i3 || i9 != i7) {
            wh4.a("Failed to parse the message.");
            return 0;
        }
        zzirVar.j(i, zzirVarF);
        return i2;
    }

    public static int i(byte[] bArr, int i, zzfd zzfdVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return j(b, bArr, i2, zzfdVar);
        }
        zzfdVar.a = b;
        return i2;
    }

    public static int j(int i, byte[] bArr, int i2, zzfd zzfdVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            zzfdVar.a = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zzfdVar.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzfdVar.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzfdVar.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzfdVar.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int k(int i, byte[] bArr, int i2, int i3, zzgu zzguVar, zzfd zzfdVar) {
        zzgq zzgqVar = (zzgq) zzguVar;
        int i4 = i(bArr, i2, zzfdVar);
        zzgqVar.p(zzfdVar.a);
        while (i4 < i3) {
            int i5 = i(bArr, i4, zzfdVar);
            if (i != zzfdVar.a) {
                break;
            }
            i4 = i(bArr, i5, zzfdVar);
            zzgqVar.p(zzfdVar.a);
        }
        return i4;
    }

    public static int l(byte[] bArr, int i, zzfd zzfdVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zzfdVar.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & 127) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (r10 & 127) << i4;
            b = bArr[i3];
            i3 = i5;
        }
        zzfdVar.b = j2;
        return i3;
    }

    public static int m(Object obj, zzib zzibVar, byte[] bArr, int i, int i2, int i3, zzfd zzfdVar) throws zzhb {
        int i4 = zzfdVar.e + 1;
        zzfdVar.e = i4;
        q(i4);
        int iZ = ((zzhu) zzibVar).z(obj, bArr, i, i2, i3, zzfdVar);
        zzfdVar.e--;
        zzfdVar.c = obj;
        return iZ;
    }

    public static int n(Object obj, zzib zzibVar, byte[] bArr, int i, int i2, zzfd zzfdVar) throws zzhb {
        int iJ = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iJ = j(i3, bArr, iJ, zzfdVar);
            i3 = zzfdVar.a;
        }
        int i4 = iJ;
        if (i3 < 0 || i3 > i2 - i4) {
            wh4.a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i5 = zzfdVar.e + 1;
        zzfdVar.e = i5;
        q(i5);
        int i6 = i4 + i3;
        zzibVar.i(obj, bArr, i4, i6, zzfdVar);
        zzfdVar.e--;
        zzfdVar.c = obj;
        return i6;
    }

    public static int o(int i, byte[] bArr, int i2, int i3, zzfd zzfdVar) throws zzhb {
        if ((i >>> 3) == 0) {
            wh4.a("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return l(bArr, i2, zzfdVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return i(bArr, i2, zzfdVar) + zzfdVar.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            wh4.a("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = (i & (-8)) | 4;
        int i6 = zzfdVar.e + 1;
        zzfdVar.e = i6;
        q(i6);
        int i7 = 0;
        while (i2 < i3) {
            i2 = i(bArr, i2, zzfdVar);
            i7 = zzfdVar.a;
            if (i7 == i5) {
                break;
            }
            i2 = o(i7, bArr, i2, i3, zzfdVar);
        }
        zzfdVar.e--;
        if (i2 <= i3 && i7 == i5) {
            return i2;
        }
        wh4.a("Failed to parse the message.");
        return 0;
    }

    public static long p(byte[] bArr, int i) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public static void q(int i) throws zzhb {
        if (i < a) {
            return;
        }
        wh4.a("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }
}
