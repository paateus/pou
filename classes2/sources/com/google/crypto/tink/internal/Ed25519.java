package com.google.crypto.tink.internal;

import com.google.crypto.tink.subtle.Bytes;
import com.google.crypto.tink.subtle.EngineFactory;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class Ed25519 {
    public static final CachedXYT a = new CachedXYT(new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
    public static final PartialXYZT b = new PartialXYZT(new XYZ(new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}), new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0});
    public static final byte[] c = {-19, -45, -11, 92, 26, 99, 18, 88, -42, -100, -9, -94, -34, -7, -34, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16};

    private Ed25519() {
    }

    public static boolean A(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr2.length != 64) {
            return false;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, 32, 64);
        if (!n(bArrCopyOfRange)) {
            return false;
        }
        MessageDigest messageDigest = (MessageDigest) EngineFactory.e.a("SHA-512");
        messageDigest.update(bArr2, 0, 32);
        messageDigest.update(bArr3);
        messageDigest.update(bArr);
        byte[] bArrDigest = messageDigest.digest();
        t(bArrDigest);
        byte[] bArrC = f(bArrDigest, XYZT.c(bArr3), bArrCopyOfRange).c();
        for (int i = 0; i < 32; i++) {
            if (bArrC[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static void e(PartialXYZT partialXYZT, XYZT xyzt, CachedXYT cachedXYT) {
        long[] jArr = new long[10];
        long[] jArr2 = partialXYZT.a.a;
        XYZ xyz = xyzt.a;
        Field25519.q(jArr2, xyz.b, xyz.a);
        long[] jArr3 = partialXYZT.a.b;
        XYZ xyz2 = xyzt.a;
        Field25519.o(jArr3, xyz2.b, xyz2.a);
        long[] jArr4 = partialXYZT.a.b;
        Field25519.f(jArr4, jArr4, cachedXYT.b);
        XYZ xyz3 = partialXYZT.a;
        Field25519.f(xyz3.c, xyz3.a, cachedXYT.a);
        Field25519.f(partialXYZT.b, xyzt.b, cachedXYT.c);
        cachedXYT.b(partialXYZT.a.a, xyzt.a.c);
        long[] jArr5 = partialXYZT.a.a;
        Field25519.q(jArr, jArr5, jArr5);
        XYZ xyz4 = partialXYZT.a;
        Field25519.o(xyz4.a, xyz4.c, xyz4.b);
        XYZ xyz5 = partialXYZT.a;
        long[] jArr6 = xyz5.b;
        Field25519.q(jArr6, xyz5.c, jArr6);
        Field25519.q(partialXYZT.a.c, jArr, partialXYZT.b);
        long[] jArr7 = partialXYZT.b;
        Field25519.o(jArr7, jArr, jArr7);
    }

    public static XYZ f(byte[] bArr, XYZT xyzt, byte[] bArr2) {
        CachedXYZT[] cachedXYZTArr = new CachedXYZT[8];
        cachedXYZTArr[0] = new CachedXYZT(xyzt);
        PartialXYZT partialXYZT = new PartialXYZT();
        h(partialXYZT, xyzt);
        XYZT xyzt2 = new XYZT(partialXYZT);
        for (int i = 1; i < 8; i++) {
            e(partialXYZT, xyzt2, cachedXYZTArr[i - 1]);
            cachedXYZTArr[i] = new CachedXYZT(new XYZT(partialXYZT));
        }
        byte[] bArrY = y(bArr);
        byte[] bArrY2 = y(bArr2);
        PartialXYZT partialXYZT2 = new PartialXYZT(b);
        XYZT xyzt3 = new XYZT();
        int i2 = 255;
        while (i2 >= 0 && bArrY[i2] == 0 && bArrY2[i2] == 0) {
            i2--;
        }
        while (i2 >= 0) {
            g(partialXYZT2, new XYZ(partialXYZT2));
            byte b2 = bArrY[i2];
            if (b2 > 0) {
                e(partialXYZT2, XYZT.d(xyzt3, partialXYZT2), cachedXYZTArr[bArrY[i2] / 2]);
            } else if (b2 < 0) {
                z(partialXYZT2, XYZT.d(xyzt3, partialXYZT2), cachedXYZTArr[(-bArrY[i2]) / 2]);
            }
            byte b3 = bArrY2[i2];
            if (b3 > 0) {
                e(partialXYZT2, XYZT.d(xyzt3, partialXYZT2), Ed25519Constants.e[bArrY2[i2] / 2]);
            } else if (b3 < 0) {
                z(partialXYZT2, XYZT.d(xyzt3, partialXYZT2), Ed25519Constants.e[(-bArrY2[i2]) / 2]);
            }
            i2--;
        }
        return new XYZ(partialXYZT2);
    }

    public static void g(PartialXYZT partialXYZT, XYZ xyz) {
        long[] jArr = new long[10];
        Field25519.l(partialXYZT.a.a, xyz.a);
        Field25519.l(partialXYZT.a.c, xyz.b);
        Field25519.l(partialXYZT.b, xyz.c);
        long[] jArr2 = partialXYZT.b;
        Field25519.q(jArr2, jArr2, jArr2);
        Field25519.q(partialXYZT.a.b, xyz.a, xyz.b);
        Field25519.l(jArr, partialXYZT.a.b);
        XYZ xyz2 = partialXYZT.a;
        Field25519.q(xyz2.b, xyz2.c, xyz2.a);
        XYZ xyz3 = partialXYZT.a;
        long[] jArr3 = xyz3.c;
        Field25519.o(jArr3, jArr3, xyz3.a);
        XYZ xyz4 = partialXYZT.a;
        Field25519.o(xyz4.a, jArr, xyz4.b);
        long[] jArr4 = partialXYZT.b;
        Field25519.o(jArr4, jArr4, partialXYZT.a.c);
    }

    public static void h(PartialXYZT partialXYZT, XYZT xyzt) {
        g(partialXYZT, xyzt.a);
    }

    public static int i(int i, int i2) {
        int i3 = (~(i ^ i2)) & 255;
        int i4 = i3 & (i3 << 4);
        int i5 = i4 & (i4 << 2);
        return ((i5 & (i5 << 1)) >> 7) & 1;
    }

    public static byte[] j(byte[] bArr) {
        MessageDigest messageDigest = (MessageDigest) EngineFactory.e.a("SHA-512");
        messageDigest.update(bArr, 0, 32);
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest[0] = (byte) (bArrDigest[0] & 248);
        byte b2 = (byte) (bArrDigest[31] & 127);
        bArrDigest[31] = b2;
        bArrDigest[31] = (byte) (b2 | 64);
        return bArrDigest;
    }

    public static int k(long[] jArr) {
        return Field25519.a(jArr)[0] & 1;
    }

    public static void l() {
        if (Ed25519Constants.a != null) {
            return;
        }
        t72.a("Could not initialize Ed25519.");
    }

    public static boolean m(long[] jArr) {
        long[] jArr2 = new long[jArr.length + 1];
        System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
        Field25519.i(jArr2);
        for (byte b2 : Field25519.a(jArr2)) {
            if (b2 != 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean n(byte[] bArr) {
        for (int i = 31; i >= 0; i--) {
            int i2 = bArr[i] & 255;
            int i3 = c[i] & 255;
            if (i2 != i3) {
                return i2 < i3;
            }
        }
        return false;
    }

    public static long o(byte[] bArr, int i) {
        return ((bArr[i + 2] & 255) << 16) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8);
    }

    public static long p(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | o(bArr, i);
    }

    public static void q(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        long jO = o(bArr2, 0) & 2097151;
        long jP = (p(bArr2, 2) >> 5) & 2097151;
        long jO2 = (o(bArr2, 5) >> 2) & 2097151;
        long jP2 = (p(bArr2, 7) >> 7) & 2097151;
        long jP3 = (p(bArr2, 10) >> 4) & 2097151;
        long jO3 = (o(bArr2, 13) >> 1) & 2097151;
        long jP4 = (p(bArr2, 15) >> 6) & 2097151;
        long jO4 = (o(bArr2, 18) >> 3) & 2097151;
        long jO5 = o(bArr2, 21) & 2097151;
        long jP5 = (p(bArr2, 23) >> 5) & 2097151;
        long jO6 = (o(bArr2, 26) >> 2) & 2097151;
        long jP6 = p(bArr2, 28) >> 7;
        long jO7 = o(bArr3, 0) & 2097151;
        long jP7 = (p(bArr3, 2) >> 5) & 2097151;
        long jO8 = (o(bArr3, 5) >> 2) & 2097151;
        long jP8 = (p(bArr3, 7) >> 7) & 2097151;
        long jP9 = (p(bArr3, 10) >> 4) & 2097151;
        long jO9 = (o(bArr3, 13) >> 1) & 2097151;
        long jP10 = (p(bArr3, 15) >> 6) & 2097151;
        long jO10 = (o(bArr3, 18) >> 3) & 2097151;
        long jO11 = o(bArr3, 21) & 2097151;
        long jP11 = (p(bArr3, 23) >> 5) & 2097151;
        long jO12 = (o(bArr3, 26) >> 2) & 2097151;
        long jP12 = p(bArr3, 28) >> 7;
        long jO13 = o(bArr4, 0) & 2097151;
        long jP13 = (p(bArr4, 2) >> 5) & 2097151;
        long jO14 = (o(bArr4, 5) >> 2) & 2097151;
        long jP14 = (p(bArr4, 7) >> 7) & 2097151;
        long jP15 = (p(bArr4, 10) >> 4) & 2097151;
        long jO15 = (o(bArr4, 13) >> 1) & 2097151;
        long jP16 = (p(bArr4, 15) >> 6) & 2097151;
        long jO16 = (o(bArr4, 18) >> 3) & 2097151;
        long jO17 = o(bArr4, 21) & 2097151;
        long j = jO13 + (jO * jO7);
        long j2 = jP13 + (jO * jP7) + (jP * jO7);
        long j3 = jO14 + (jO * jO8) + (jP * jP7) + (jO2 * jO7);
        long j4 = jP14 + (jO * jP8) + (jP * jO8) + (jO2 * jP7) + (jP2 * jO7);
        long j5 = jP15 + (jO * jP9) + (jP * jP8) + (jO2 * jO8) + (jP2 * jP7) + (jP3 * jO7);
        long j6 = jO15 + (jO * jO9) + (jP * jP9) + (jO2 * jP8) + (jP2 * jO8) + (jP3 * jP7) + (jO3 * jO7);
        long j7 = jP16 + (jO * jP10) + (jP * jO9) + (jO2 * jP9) + (jP2 * jP8) + (jP3 * jO8) + (jO3 * jP7) + (jP4 * jO7);
        long j8 = jO16 + (jO * jO10) + (jP * jP10) + (jO2 * jO9) + (jP2 * jP9) + (jP3 * jP8) + (jO3 * jO8) + (jP4 * jP7) + (jO4 * jO7);
        long j9 = jO17 + (jO * jO11) + (jP * jO10) + (jO2 * jP10) + (jP2 * jO9) + (jP3 * jP9) + (jO3 * jP8) + (jP4 * jO8) + (jO4 * jP7) + (jO5 * jO7);
        long jP17 = ((p(bArr4, 23) >> 5) & 2097151) + (jO * jP11) + (jP * jO11) + (jO2 * jO10) + (jP2 * jP10) + (jP3 * jO9) + (jO3 * jP9) + (jP4 * jP8) + (jO4 * jO8) + (jO5 * jP7) + (jP5 * jO7);
        long jO18 = ((o(bArr4, 26) >> 2) & 2097151) + (jO * jO12) + (jP * jP11) + (jO2 * jO11) + (jP2 * jO10) + (jP3 * jP10) + (jO3 * jO9) + (jP4 * jP9) + (jO4 * jP8) + (jO5 * jO8) + (jP5 * jP7) + (jO6 * jO7);
        long jP18 = (p(bArr4, 28) >> 7) + (jO * jP12) + (jP * jO12) + (jO2 * jP11) + (jP2 * jO11) + (jP3 * jO10) + (jO3 * jP10) + (jP4 * jO9) + (jO4 * jP9) + (jO5 * jP8) + (jP5 * jO8) + (jO6 * jP7) + (jO7 * jP6);
        long j10 = (jP * jP12) + (jO2 * jO12) + (jP2 * jP11) + (jP3 * jO11) + (jO3 * jO10) + (jP4 * jP10) + (jO4 * jO9) + (jO5 * jP9) + (jP5 * jP8) + (jO6 * jO8) + (jP7 * jP6);
        long j11 = (jO2 * jP12) + (jP2 * jO12) + (jP3 * jP11) + (jO3 * jO11) + (jP4 * jO10) + (jO4 * jP10) + (jO5 * jO9) + (jP5 * jP9) + (jO6 * jP8) + (jO8 * jP6);
        long j12 = (jP2 * jP12) + (jP3 * jO12) + (jO3 * jP11) + (jP4 * jO11) + (jO4 * jO10) + (jO5 * jP10) + (jP5 * jO9) + (jO6 * jP9) + (jP8 * jP6);
        long j13 = (jP3 * jP12) + (jO3 * jO12) + (jP4 * jP11) + (jO4 * jO11) + (jO5 * jO10) + (jP5 * jP10) + (jO6 * jO9) + (jP9 * jP6);
        long j14 = (jO3 * jP12) + (jP4 * jO12) + (jO4 * jP11) + (jO5 * jO11) + (jP5 * jO10) + (jO6 * jP10) + (jO9 * jP6);
        long j15 = (jP4 * jP12) + (jO4 * jO12) + (jO5 * jP11) + (jP5 * jO11) + (jO6 * jO10) + (jP10 * jP6);
        long j16 = (jO4 * jP12) + (jO5 * jO12) + (jP5 * jP11) + (jO6 * jO11) + (jO10 * jP6);
        long j17 = (jO5 * jP12) + (jP5 * jO12) + (jO6 * jP11) + (jO11 * jP6);
        long j18 = (jP5 * jP12) + (jO6 * jO12) + (jP11 * jP6);
        long j19 = (jO6 * jP12) + (jO12 * jP6);
        long j20 = jP6 * jP12;
        long j21 = (j + 1048576) >> 21;
        long j22 = j2 + j21;
        long j23 = j - (j21 << 21);
        long j24 = (j3 + 1048576) >> 21;
        long j25 = j4 + j24;
        long j26 = j3 - (j24 << 21);
        long j27 = (j5 + 1048576) >> 21;
        long j28 = j6 + j27;
        long j29 = j5 - (j27 << 21);
        long j30 = (j7 + 1048576) >> 21;
        long j31 = j8 + j30;
        long j32 = j7 - (j30 << 21);
        long j33 = (j9 + 1048576) >> 21;
        long j34 = jP17 + j33;
        long j35 = j9 - (j33 << 21);
        long j36 = (jO18 + 1048576) >> 21;
        long j37 = jP18 + j36;
        long j38 = jO18 - (j36 << 21);
        long j39 = (j10 + 1048576) >> 21;
        long j40 = j11 + j39;
        long j41 = j10 - (j39 << 21);
        long j42 = (j12 + 1048576) >> 21;
        long j43 = j13 + j42;
        long j44 = j12 - (j42 << 21);
        long j45 = (j14 + 1048576) >> 21;
        long j46 = j15 + j45;
        long j47 = j14 - (j45 << 21);
        long j48 = (j16 + 1048576) >> 21;
        long j49 = j17 + j48;
        long j50 = j16 - (j48 << 21);
        long j51 = (j18 + 1048576) >> 21;
        long j52 = j19 + j51;
        long j53 = j18 - (j51 << 21);
        long j54 = (j20 + 1048576) >> 21;
        long j55 = (j22 + 1048576) >> 21;
        long j56 = j26 + j55;
        long j57 = j22 - (j55 << 21);
        long j58 = (j25 + 1048576) >> 21;
        long j59 = j29 + j58;
        long j60 = j25 - (j58 << 21);
        long j61 = (j28 + 1048576) >> 21;
        long j62 = j32 + j61;
        long j63 = j28 - (j61 << 21);
        long j64 = (j31 + 1048576) >> 21;
        long j65 = j35 + j64;
        long j66 = j31 - (j64 << 21);
        long j67 = (j34 + 1048576) >> 21;
        long j68 = j38 + j67;
        long j69 = j34 - (j67 << 21);
        long j70 = (j37 + 1048576) >> 21;
        long j71 = j41 + j70;
        long j72 = j37 - (j70 << 21);
        long j73 = (j40 + 1048576) >> 21;
        long j74 = j44 + j73;
        long j75 = j40 - (j73 << 21);
        long j76 = (j43 + 1048576) >> 21;
        long j77 = j47 + j76;
        long j78 = j43 - (j76 << 21);
        long j79 = (j46 + 1048576) >> 21;
        long j80 = j50 + j79;
        long j81 = j46 - (j79 << 21);
        long j82 = (j49 + 1048576) >> 21;
        long j83 = j53 + j82;
        long j84 = j49 - (j82 << 21);
        long j85 = (j52 + 1048576) >> 21;
        long j86 = (j20 - (j54 << 21)) + j85;
        long j87 = j52 - (j85 << 21);
        long j88 = j78 + (j54 * 136657);
        long j89 = j77 - (j54 * 683901);
        long j90 = ((j75 + (j54 * 654183)) - (j86 * 997805)) + (j87 * 136657);
        long j91 = ((j74 - (j54 * 997805)) + (j86 * 136657)) - (j87 * 683901);
        long j92 = ((((j72 + (j54 * 666643)) + (j86 * 470296)) + (j87 * 654183)) - (j83 * 997805)) + (j84 * 136657);
        long j93 = ((((j71 + (j54 * 470296)) + (j86 * 654183)) - (j87 * 997805)) + (j83 * 136657)) - (j84 * 683901);
        long j94 = j62 + (j80 * 666643);
        long j95 = j65 + (j83 * 666643) + (j84 * 470296) + (j80 * 654183);
        long j96 = ((((j68 + (j86 * 666643)) + (j87 * 470296)) + (j83 * 654183)) - (j84 * 997805)) + (j80 * 136657);
        long j97 = (j94 + 1048576) >> 21;
        long j98 = j66 + (j84 * 666643) + (j80 * 470296) + j97;
        long j99 = j94 - (j97 << 21);
        long j100 = (j95 + 1048576) >> 21;
        long j101 = ((((j69 + (j87 * 666643)) + (j83 * 470296)) + (j84 * 654183)) - (j80 * 997805)) + j100;
        long j102 = j95 - (j100 << 21);
        long j103 = (j96 + 1048576) >> 21;
        long j104 = (j92 - (j80 * 683901)) + j103;
        long j105 = j96 - (j103 << 21);
        long j106 = (j93 + 1048576) >> 21;
        long j107 = (j90 - (j83 * 683901)) + j106;
        long j108 = j93 - (j106 << 21);
        long j109 = (j91 + 1048576) >> 21;
        long j110 = (j88 - (j86 * 683901)) + j109;
        long j111 = j91 - (j109 << 21);
        long j112 = (j89 + 1048576) >> 21;
        long j113 = j81 + j112;
        long j114 = j89 - (j112 << 21);
        long j115 = (j98 + 1048576) >> 21;
        long j116 = j102 + j115;
        long j117 = j98 - (j115 << 21);
        long j118 = (j101 + 1048576) >> 21;
        long j119 = j105 + j118;
        long j120 = j101 - (j118 << 21);
        long j121 = (j104 + 1048576) >> 21;
        long j122 = j108 + j121;
        long j123 = j104 - (j121 << 21);
        long j124 = (j107 + 1048576) >> 21;
        long j125 = j111 + j124;
        long j126 = j107 - (j124 << 21);
        long j127 = (j110 + 1048576) >> 21;
        long j128 = j114 + j127;
        long j129 = j110 - (j127 << 21);
        long j130 = j119 - (j113 * 683901);
        long j131 = ((j116 - (j113 * 997805)) + (j128 * 136657)) - (j129 * 683901);
        long j132 = ((((j99 + (j113 * 470296)) + (j128 * 654183)) - (j129 * 997805)) + (j125 * 136657)) - (j126 * 683901);
        long j133 = j23 + (j122 * 666643);
        long j134 = j56 + (j125 * 666643) + (j126 * 470296) + (j122 * 654183);
        long j135 = ((((j59 + (j128 * 666643)) + (j129 * 470296)) + (j125 * 654183)) - (j126 * 997805)) + (j122 * 136657);
        long j136 = (j133 + 1048576) >> 21;
        long j137 = j57 + (j126 * 666643) + (j122 * 470296) + j136;
        long j138 = j133 - (j136 << 21);
        long j139 = (j134 + 1048576) >> 21;
        long j140 = ((((j60 + (j129 * 666643)) + (j125 * 470296)) + (j126 * 654183)) - (j122 * 997805)) + j139;
        long j141 = j134 - (j139 << 21);
        long j142 = (j135 + 1048576) >> 21;
        long j143 = ((((((j63 + (j113 * 666643)) + (j128 * 470296)) + (j129 * 654183)) - (j125 * 997805)) + (j126 * 136657)) - (j122 * 683901)) + j142;
        long j144 = j135 - (j142 << 21);
        long j145 = (j132 + 1048576) >> 21;
        long j146 = ((((j117 + (j113 * 654183)) - (j128 * 997805)) + (j129 * 136657)) - (j125 * 683901)) + j145;
        long j147 = j132 - (j145 << 21);
        long j148 = (j131 + 1048576) >> 21;
        long j149 = ((j120 + (j113 * 136657)) - (j128 * 683901)) + j148;
        long j150 = j131 - (j148 << 21);
        long j151 = (j130 + 1048576) >> 21;
        long j152 = j123 + j151;
        long j153 = j130 - (j151 << 21);
        long j154 = (j137 + 1048576) >> 21;
        long j155 = j141 + j154;
        long j156 = j137 - (j154 << 21);
        long j157 = (j140 + 1048576) >> 21;
        long j158 = j144 + j157;
        long j159 = j140 - (j157 << 21);
        long j160 = (j143 + 1048576) >> 21;
        long j161 = j147 + j160;
        long j162 = j143 - (j160 << 21);
        long j163 = (j146 + 1048576) >> 21;
        long j164 = j150 + j163;
        long j165 = j146 - (j163 << 21);
        long j166 = (j149 + 1048576) >> 21;
        long j167 = (1048576 + j152) >> 21;
        long j168 = j152 - (j167 << 21);
        long j169 = j138 + (j167 * 666643);
        long j170 = j156 + (j167 * 470296);
        long j171 = j155 + (j167 * 654183);
        long j172 = j159 - (j167 * 997805);
        long j173 = j158 + (j167 * 136657);
        long j174 = j162 - (j167 * 683901);
        long j175 = j169 >> 21;
        long j176 = j170 + j175;
        long j177 = j169 - (j175 << 21);
        long j178 = j176 >> 21;
        long j179 = j171 + j178;
        long j180 = j176 - (j178 << 21);
        long j181 = j179 >> 21;
        long j182 = j172 + j181;
        long j183 = j179 - (j181 << 21);
        long j184 = j182 >> 21;
        long j185 = j173 + j184;
        long j186 = j182 - (j184 << 21);
        long j187 = j185 >> 21;
        long j188 = j174 + j187;
        long j189 = j185 - (j187 << 21);
        long j190 = j188 >> 21;
        long j191 = j161 + j190;
        long j192 = j188 - (j190 << 21);
        long j193 = j191 >> 21;
        long j194 = j165 + j193;
        long j195 = j191 - (j193 << 21);
        long j196 = j194 >> 21;
        long j197 = j164 + j196;
        long j198 = j194 - (j196 << 21);
        long j199 = j197 >> 21;
        long j200 = (j149 - (j166 << 21)) + j199;
        long j201 = j197 - (j199 << 21);
        long j202 = j200 >> 21;
        long j203 = j153 + j166 + j202;
        long j204 = j200 - (j202 << 21);
        long j205 = j203 >> 21;
        long j206 = j168 + j205;
        long j207 = j203 - (j205 << 21);
        long j208 = j206 >> 21;
        long j209 = j206 - (j208 << 21);
        long j210 = j177 + (666643 * j208);
        long j211 = j180 + (470296 * j208);
        long j212 = j183 + (654183 * j208);
        long j213 = j186 - (997805 * j208);
        long j214 = j189 + (136657 * j208);
        long j215 = j192 - (j208 * 683901);
        long j216 = j210 >> 21;
        long j217 = j211 + j216;
        long j218 = j217 >> 21;
        long j219 = j212 + j218;
        long j220 = j217 - (j218 << 21);
        long j221 = j219 >> 21;
        long j222 = j213 + j221;
        long j223 = j219 - (j221 << 21);
        long j224 = j222 >> 21;
        long j225 = j214 + j224;
        long j226 = j222 - (j224 << 21);
        long j227 = j225 >> 21;
        long j228 = j215 + j227;
        long j229 = j225 - (j227 << 21);
        long j230 = j228 >> 21;
        long j231 = j195 + j230;
        long j232 = j228 - (j230 << 21);
        long j233 = j231 >> 21;
        long j234 = j198 + j233;
        long j235 = j231 - (j233 << 21);
        long j236 = j234 >> 21;
        long j237 = j201 + j236;
        long j238 = j234 - (j236 << 21);
        long j239 = j237 >> 21;
        long j240 = j204 + j239;
        long j241 = j240 >> 21;
        long j242 = j207 + j241;
        long j243 = j240 - (j241 << 21);
        long j244 = j242 >> 21;
        long j245 = j209 + j244;
        long j246 = j242 - (j244 << 21);
        bArr[0] = (byte) (j210 - (j216 << 21));
        bArr[1] = (byte) (r0 >> 8);
        bArr[2] = (byte) ((r0 >> 16) | (j220 << 5));
        bArr[3] = (byte) (j220 >> 3);
        bArr[4] = (byte) (j220 >> 11);
        bArr[5] = (byte) ((j220 >> 19) | (j223 << 2));
        bArr[6] = (byte) (j223 >> 6);
        bArr[7] = (byte) ((j223 >> 14) | (j226 << 7));
        bArr[8] = (byte) (j226 >> 1);
        bArr[9] = (byte) (j226 >> 9);
        bArr[10] = (byte) ((j226 >> 17) | (j229 << 4));
        bArr[11] = (byte) (j229 >> 4);
        bArr[12] = (byte) (j229 >> 12);
        bArr[13] = (byte) ((j229 >> 20) | (j232 << 1));
        bArr[14] = (byte) (j232 >> 7);
        bArr[15] = (byte) ((j232 >> 15) | (j235 << 6));
        bArr[16] = (byte) (j235 >> 2);
        bArr[17] = (byte) (j235 >> 10);
        bArr[18] = (byte) ((j235 >> 18) | (j238 << 3));
        bArr[19] = (byte) (j238 >> 5);
        bArr[20] = (byte) (j238 >> 13);
        bArr[21] = (byte) (j237 - (j239 << 21));
        bArr[22] = (byte) (r4 >> 8);
        bArr[23] = (byte) ((r4 >> 16) | (j243 << 5));
        bArr[24] = (byte) (j243 >> 3);
        bArr[25] = (byte) (j243 >> 11);
        bArr[26] = (byte) ((j243 >> 19) | (j246 << 2));
        bArr[27] = (byte) (j246 >> 6);
        bArr[28] = (byte) ((j246 >> 14) | (j245 << 7));
        bArr[29] = (byte) (j245 >> 1);
        bArr[30] = (byte) (j245 >> 9);
        bArr[31] = (byte) (j245 >> 17);
    }

    public static void r(long[] jArr, long[] jArr2) {
        for (int i = 0; i < jArr2.length; i++) {
            jArr[i] = -jArr2[i];
        }
    }

    public static void s(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[10];
        long[] jArr4 = new long[10];
        long[] jArr5 = new long[10];
        Field25519.l(jArr3, jArr2);
        Field25519.l(jArr4, jArr3);
        Field25519.l(jArr4, jArr4);
        Field25519.f(jArr4, jArr2, jArr4);
        Field25519.f(jArr3, jArr3, jArr4);
        Field25519.l(jArr3, jArr3);
        Field25519.f(jArr3, jArr4, jArr3);
        Field25519.l(jArr4, jArr3);
        for (int i = 1; i < 5; i++) {
            Field25519.l(jArr4, jArr4);
        }
        Field25519.f(jArr3, jArr4, jArr3);
        Field25519.l(jArr4, jArr3);
        for (int i2 = 1; i2 < 10; i2++) {
            Field25519.l(jArr4, jArr4);
        }
        Field25519.f(jArr4, jArr4, jArr3);
        Field25519.l(jArr5, jArr4);
        for (int i3 = 1; i3 < 20; i3++) {
            Field25519.l(jArr5, jArr5);
        }
        Field25519.f(jArr4, jArr5, jArr4);
        Field25519.l(jArr4, jArr4);
        for (int i4 = 1; i4 < 10; i4++) {
            Field25519.l(jArr4, jArr4);
        }
        Field25519.f(jArr3, jArr4, jArr3);
        Field25519.l(jArr4, jArr3);
        for (int i5 = 1; i5 < 50; i5++) {
            Field25519.l(jArr4, jArr4);
        }
        Field25519.f(jArr4, jArr4, jArr3);
        Field25519.l(jArr5, jArr4);
        for (int i6 = 1; i6 < 100; i6++) {
            Field25519.l(jArr5, jArr5);
        }
        Field25519.f(jArr4, jArr5, jArr4);
        Field25519.l(jArr4, jArr4);
        for (int i7 = 1; i7 < 50; i7++) {
            Field25519.l(jArr4, jArr4);
        }
        Field25519.f(jArr3, jArr4, jArr3);
        Field25519.l(jArr3, jArr3);
        Field25519.l(jArr3, jArr3);
        Field25519.f(jArr, jArr3, jArr2);
    }

    public static void t(byte[] bArr) {
        long jO = o(bArr, 0) & 2097151;
        long jP = (p(bArr, 2) >> 5) & 2097151;
        long jO2 = (o(bArr, 5) >> 2) & 2097151;
        long jP2 = (p(bArr, 7) >> 7) & 2097151;
        long jP3 = (p(bArr, 10) >> 4) & 2097151;
        long jO3 = (o(bArr, 13) >> 1) & 2097151;
        long jP4 = (p(bArr, 15) >> 6) & 2097151;
        long jO4 = (o(bArr, 18) >> 3) & 2097151;
        long jO5 = o(bArr, 21) & 2097151;
        long jP5 = (p(bArr, 23) >> 5) & 2097151;
        long jO6 = (o(bArr, 26) >> 2) & 2097151;
        long jP6 = (p(bArr, 28) >> 7) & 2097151;
        long jP7 = (p(bArr, 31) >> 4) & 2097151;
        long jO7 = (o(bArr, 34) >> 1) & 2097151;
        long jP8 = (p(bArr, 36) >> 6) & 2097151;
        long jO8 = (o(bArr, 39) >> 3) & 2097151;
        long jO9 = o(bArr, 42) & 2097151;
        long jP9 = (p(bArr, 44) >> 5) & 2097151;
        long jO10 = (o(bArr, 47) >> 2) & 2097151;
        long jP10 = (p(bArr, 49) >> 7) & 2097151;
        long jP11 = (p(bArr, 52) >> 4) & 2097151;
        long jO11 = (o(bArr, 55) >> 1) & 2097151;
        long jP12 = (p(bArr, 57) >> 6) & 2097151;
        long jP13 = p(bArr, 60) >> 3;
        long j = jO9 - (jP13 * 683901);
        long j2 = ((jP8 - (jP13 * 997805)) + (jP12 * 136657)) - (jO11 * 683901);
        long j3 = ((((jP7 + (jP13 * 470296)) + (jP12 * 654183)) - (jO11 * 997805)) + (jP11 * 136657)) - (jP10 * 683901);
        long j4 = jP4 + (jO10 * 666643);
        long j5 = jO4 + (jP10 * 666643) + (jO10 * 470296);
        long j6 = jO5 + (jP11 * 666643) + (jP10 * 470296) + (jO10 * 654183);
        long j7 = (((jP5 + (jO11 * 666643)) + (jP11 * 470296)) + (jP10 * 654183)) - (jO10 * 997805);
        long j8 = ((((jO6 + (jP12 * 666643)) + (jO11 * 470296)) + (jP11 * 654183)) - (jP10 * 997805)) + (jO10 * 136657);
        long j9 = (((((jP6 + (jP13 * 666643)) + (jP12 * 470296)) + (jO11 * 654183)) - (jP11 * 997805)) + (jP10 * 136657)) - (jO10 * 683901);
        long j10 = (j4 + 1048576) >> 21;
        long j11 = j5 + j10;
        long j12 = j4 - (j10 << 21);
        long j13 = (j6 + 1048576) >> 21;
        long j14 = j7 + j13;
        long j15 = j6 - (j13 << 21);
        long j16 = (j8 + 1048576) >> 21;
        long j17 = j9 + j16;
        long j18 = j8 - (j16 << 21);
        long j19 = (j3 + 1048576) >> 21;
        long j20 = ((((jO7 + (jP13 * 654183)) - (jP12 * 997805)) + (jO11 * 136657)) - (jP11 * 683901)) + j19;
        long j21 = j3 - (j19 << 21);
        long j22 = (j2 + 1048576) >> 21;
        long j23 = ((jO8 + (jP13 * 136657)) - (jP12 * 683901)) + j22;
        long j24 = j2 - (j22 << 21);
        long j25 = (j + 1048576) >> 21;
        long j26 = jP9 + j25;
        long j27 = j - (j25 << 21);
        long j28 = (j11 + 1048576) >> 21;
        long j29 = j15 + j28;
        long j30 = j11 - (j28 << 21);
        long j31 = (j14 + 1048576) >> 21;
        long j32 = j18 + j31;
        long j33 = j14 - (j31 << 21);
        long j34 = (j17 + 1048576) >> 21;
        long j35 = j21 + j34;
        long j36 = j17 - (j34 << 21);
        long j37 = (j20 + 1048576) >> 21;
        long j38 = j24 + j37;
        long j39 = j20 - (j37 << 21);
        long j40 = (j23 + 1048576) >> 21;
        long j41 = j27 + j40;
        long j42 = j23 - (j40 << 21);
        long j43 = j32 - (j26 * 683901);
        long j44 = ((j29 - (j26 * 997805)) + (j41 * 136657)) - (j42 * 683901);
        long j45 = ((((j12 + (j26 * 470296)) + (j41 * 654183)) - (j42 * 997805)) + (j38 * 136657)) - (j39 * 683901);
        long j46 = jO + (j35 * 666643);
        long j47 = jP + (j39 * 666643) + (j35 * 470296);
        long j48 = jO2 + (j38 * 666643) + (j39 * 470296) + (j35 * 654183);
        long j49 = (((jP2 + (j42 * 666643)) + (j38 * 470296)) + (j39 * 654183)) - (j35 * 997805);
        long j50 = ((((jP3 + (j41 * 666643)) + (j42 * 470296)) + (j38 * 654183)) - (j39 * 997805)) + (j35 * 136657);
        long j51 = (((((jO3 + (j26 * 666643)) + (j41 * 470296)) + (j42 * 654183)) - (j38 * 997805)) + (j39 * 136657)) - (j35 * 683901);
        long j52 = (j46 + 1048576) >> 21;
        long j53 = j47 + j52;
        long j54 = j46 - (j52 << 21);
        long j55 = (j48 + 1048576) >> 21;
        long j56 = j49 + j55;
        long j57 = j48 - (j55 << 21);
        long j58 = (j50 + 1048576) >> 21;
        long j59 = j51 + j58;
        long j60 = j50 - (j58 << 21);
        long j61 = (j45 + 1048576) >> 21;
        long j62 = ((((j30 + (j26 * 654183)) - (j41 * 997805)) + (j42 * 136657)) - (j38 * 683901)) + j61;
        long j63 = j45 - (j61 << 21);
        long j64 = (j44 + 1048576) >> 21;
        long j65 = ((j33 + (j26 * 136657)) - (j41 * 683901)) + j64;
        long j66 = j44 - (j64 << 21);
        long j67 = (j43 + 1048576) >> 21;
        long j68 = j36 + j67;
        long j69 = j43 - (j67 << 21);
        long j70 = (j53 + 1048576) >> 21;
        long j71 = j57 + j70;
        long j72 = j53 - (j70 << 21);
        long j73 = (j56 + 1048576) >> 21;
        long j74 = j60 + j73;
        long j75 = j56 - (j73 << 21);
        long j76 = (j59 + 1048576) >> 21;
        long j77 = j63 + j76;
        long j78 = j59 - (j76 << 21);
        long j79 = (j62 + 1048576) >> 21;
        long j80 = j66 + j79;
        long j81 = j62 - (j79 << 21);
        long j82 = (j65 + 1048576) >> 21;
        long j83 = (j68 + 1048576) >> 21;
        long j84 = j68 - (j83 << 21);
        long j85 = j54 + (j83 * 666643);
        long j86 = j72 + (j83 * 470296);
        long j87 = j71 + (j83 * 654183);
        long j88 = j75 - (j83 * 997805);
        long j89 = j74 + (j83 * 136657);
        long j90 = j78 - (j83 * 683901);
        long j91 = j85 >> 21;
        long j92 = j86 + j91;
        long j93 = j85 - (j91 << 21);
        long j94 = j92 >> 21;
        long j95 = j87 + j94;
        long j96 = j92 - (j94 << 21);
        long j97 = j95 >> 21;
        long j98 = j88 + j97;
        long j99 = j95 - (j97 << 21);
        long j100 = j98 >> 21;
        long j101 = j89 + j100;
        long j102 = j98 - (j100 << 21);
        long j103 = j101 >> 21;
        long j104 = j90 + j103;
        long j105 = j101 - (j103 << 21);
        long j106 = j104 >> 21;
        long j107 = j77 + j106;
        long j108 = j104 - (j106 << 21);
        long j109 = j107 >> 21;
        long j110 = j81 + j109;
        long j111 = j107 - (j109 << 21);
        long j112 = j110 >> 21;
        long j113 = j80 + j112;
        long j114 = j110 - (j112 << 21);
        long j115 = j113 >> 21;
        long j116 = (j65 - (j82 << 21)) + j115;
        long j117 = j113 - (j115 << 21);
        long j118 = j116 >> 21;
        long j119 = j69 + j82 + j118;
        long j120 = j116 - (j118 << 21);
        long j121 = j119 >> 21;
        long j122 = j84 + j121;
        long j123 = j119 - (j121 << 21);
        long j124 = j122 >> 21;
        long j125 = j122 - (j124 << 21);
        long j126 = j93 + (666643 * j124);
        long j127 = j96 + (470296 * j124);
        long j128 = j99 + (654183 * j124);
        long j129 = j102 - (997805 * j124);
        long j130 = j105 + (136657 * j124);
        long j131 = j108 - (j124 * 683901);
        long j132 = j126 >> 21;
        long j133 = j127 + j132;
        long j134 = j126 - (j132 << 21);
        long j135 = j133 >> 21;
        long j136 = j128 + j135;
        long j137 = j133 - (j135 << 21);
        long j138 = j136 >> 21;
        long j139 = j129 + j138;
        long j140 = j136 - (j138 << 21);
        long j141 = j139 >> 21;
        long j142 = j130 + j141;
        long j143 = j139 - (j141 << 21);
        long j144 = j142 >> 21;
        long j145 = j131 + j144;
        long j146 = j142 - (j144 << 21);
        long j147 = j145 >> 21;
        long j148 = j111 + j147;
        long j149 = j145 - (j147 << 21);
        long j150 = j148 >> 21;
        long j151 = j114 + j150;
        long j152 = j148 - (j150 << 21);
        long j153 = j151 >> 21;
        long j154 = j117 + j153;
        long j155 = j151 - (j153 << 21);
        long j156 = j154 >> 21;
        long j157 = j120 + j156;
        long j158 = j154 - (j156 << 21);
        long j159 = j157 >> 21;
        long j160 = j123 + j159;
        long j161 = j157 - (j159 << 21);
        long j162 = j160 >> 21;
        long j163 = j125 + j162;
        long j164 = j160 - (j162 << 21);
        bArr[0] = (byte) j134;
        bArr[1] = (byte) (j134 >> 8);
        bArr[2] = (byte) ((j134 >> 16) | (j137 << 5));
        bArr[3] = (byte) (j137 >> 3);
        bArr[4] = (byte) (j137 >> 11);
        bArr[5] = (byte) ((j137 >> 19) | (j140 << 2));
        bArr[6] = (byte) (j140 >> 6);
        bArr[7] = (byte) ((j140 >> 14) | (j143 << 7));
        bArr[8] = (byte) (j143 >> 1);
        bArr[9] = (byte) (j143 >> 9);
        bArr[10] = (byte) ((j143 >> 17) | (j146 << 4));
        bArr[11] = (byte) (j146 >> 4);
        bArr[12] = (byte) (j146 >> 12);
        bArr[13] = (byte) ((j146 >> 20) | (j149 << 1));
        bArr[14] = (byte) (j149 >> 7);
        bArr[15] = (byte) ((j149 >> 15) | (j152 << 6));
        bArr[16] = (byte) (j152 >> 2);
        bArr[17] = (byte) (j152 >> 10);
        bArr[18] = (byte) ((j152 >> 18) | (j155 << 3));
        bArr[19] = (byte) (j155 >> 5);
        bArr[20] = (byte) (j155 >> 13);
        bArr[21] = (byte) j158;
        bArr[22] = (byte) (j158 >> 8);
        bArr[23] = (byte) ((j158 >> 16) | (j161 << 5));
        bArr[24] = (byte) (j161 >> 3);
        bArr[25] = (byte) (j161 >> 11);
        bArr[26] = (byte) ((j161 >> 19) | (j164 << 2));
        bArr[27] = (byte) (j164 >> 6);
        bArr[28] = (byte) ((j164 >> 14) | (j163 << 7));
        bArr[29] = (byte) (j163 >> 1);
        bArr[30] = (byte) (j163 >> 9);
        bArr[31] = (byte) (j163 >> 17);
    }

    public static XYZ u(byte[] bArr) {
        int i;
        byte[] bArr2 = new byte[64];
        int i2 = 0;
        while (true) {
            if (i2 >= 32) {
                break;
            }
            int i3 = i2 * 2;
            bArr2[i3] = (byte) (bArr[i2] & 15);
            bArr2[i3 + 1] = (byte) (((bArr[i2] & 255) >> 4) & 15);
            i2++;
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < 63) {
            byte b2 = (byte) (bArr2[i4] + i5);
            bArr2[i4] = b2;
            int i6 = (b2 + 8) >> 4;
            bArr2[i4] = (byte) (b2 - (i6 << 4));
            i4++;
            i5 = i6;
        }
        bArr2[63] = (byte) (bArr2[63] + i5);
        PartialXYZT partialXYZT = new PartialXYZT(b);
        XYZT xyzt = new XYZT();
        for (i = 1; i < 64; i += 2) {
            CachedXYT cachedXYT = new CachedXYT(a);
            w(cachedXYT, i / 2, bArr2[i]);
            e(partialXYZT, XYZT.d(xyzt, partialXYZT), cachedXYT);
        }
        XYZ xyz = new XYZ();
        g(partialXYZT, XYZ.a(xyz, partialXYZT));
        g(partialXYZT, XYZ.a(xyz, partialXYZT));
        g(partialXYZT, XYZ.a(xyz, partialXYZT));
        g(partialXYZT, XYZ.a(xyz, partialXYZT));
        for (int i7 = 0; i7 < 64; i7 += 2) {
            CachedXYT cachedXYT2 = new CachedXYT(a);
            w(cachedXYT2, i7 / 2, bArr2[i7]);
            e(partialXYZT, XYZT.d(xyzt, partialXYZT), cachedXYT2);
        }
        XYZ xyz2 = new XYZ(partialXYZT);
        if (xyz2.b()) {
            return xyz2;
        }
        t72.a("arithmetic error in scalar multiplication");
        return null;
    }

    public static byte[] v(byte[] bArr) {
        return u(bArr).c();
    }

    public static void w(CachedXYT cachedXYT, int i, byte b2) {
        int i2 = (b2 & 255) >> 7;
        int i3 = b2 - (((-i2) & b2) << 1);
        CachedXYT[][] cachedXYTArr = Ed25519Constants.d;
        cachedXYT.a(cachedXYTArr[i][0], i(i3, 1));
        cachedXYT.a(cachedXYTArr[i][1], i(i3, 2));
        cachedXYT.a(cachedXYTArr[i][2], i(i3, 3));
        cachedXYT.a(cachedXYTArr[i][3], i(i3, 4));
        cachedXYT.a(cachedXYTArr[i][4], i(i3, 5));
        cachedXYT.a(cachedXYTArr[i][5], i(i3, 6));
        cachedXYT.a(cachedXYTArr[i][6], i(i3, 7));
        cachedXYT.a(cachedXYTArr[i][7], i(i3, 8));
        long[] jArrCopyOf = Arrays.copyOf(cachedXYT.b, 10);
        long[] jArrCopyOf2 = Arrays.copyOf(cachedXYT.a, 10);
        long[] jArrCopyOf3 = Arrays.copyOf(cachedXYT.c, 10);
        r(jArrCopyOf3, jArrCopyOf3);
        cachedXYT.a(new CachedXYT(jArrCopyOf, jArrCopyOf2, jArrCopyOf3), i2);
    }

    public static byte[] x(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length);
        MessageDigest messageDigest = (MessageDigest) EngineFactory.e.a("SHA-512");
        messageDigest.update(bArr3, 32, 32);
        messageDigest.update(bArrCopyOfRange);
        byte[] bArrDigest = messageDigest.digest();
        t(bArrDigest);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(u(bArrDigest).c(), 0, 32);
        messageDigest.reset();
        messageDigest.update(bArrCopyOfRange2);
        messageDigest.update(bArr2);
        messageDigest.update(bArrCopyOfRange);
        byte[] bArrDigest2 = messageDigest.digest();
        t(bArrDigest2);
        byte[] bArr4 = new byte[32];
        q(bArr4, bArrDigest2, bArr3, bArrDigest);
        return Bytes.a(bArrCopyOfRange2, bArr4);
    }

    public static byte[] y(byte[] bArr) {
        int i;
        byte[] bArr2 = new byte[256];
        for (int i2 = 0; i2 < 256; i2++) {
            bArr2[i2] = (byte) (1 & ((bArr[i2 >> 3] & 255) >> (i2 & 7)));
        }
        for (int i3 = 0; i3 < 256; i3++) {
            if (bArr2[i3] != 0) {
                for (int i4 = 1; i4 <= 6 && (i = i3 + i4) < 256; i4++) {
                    byte b2 = bArr2[i];
                    if (b2 != 0) {
                        byte b3 = bArr2[i3];
                        if ((b2 << i4) + b3 <= 15) {
                            bArr2[i3] = (byte) (b3 + (b2 << i4));
                            bArr2[i] = 0;
                        } else if (b3 - (b2 << i4) >= -15) {
                            bArr2[i3] = (byte) (b3 - (b2 << i4));
                            while (true) {
                                if (i >= 256) {
                                    break;
                                }
                                if (bArr2[i] == 0) {
                                    bArr2[i] = 1;
                                    break;
                                }
                                bArr2[i] = 0;
                                i++;
                            }
                        }
                    }
                }
            }
        }
        return bArr2;
    }

    public static void z(PartialXYZT partialXYZT, XYZT xyzt, CachedXYT cachedXYT) {
        long[] jArr = new long[10];
        long[] jArr2 = partialXYZT.a.a;
        XYZ xyz = xyzt.a;
        Field25519.q(jArr2, xyz.b, xyz.a);
        long[] jArr3 = partialXYZT.a.b;
        XYZ xyz2 = xyzt.a;
        Field25519.o(jArr3, xyz2.b, xyz2.a);
        long[] jArr4 = partialXYZT.a.b;
        Field25519.f(jArr4, jArr4, cachedXYT.a);
        XYZ xyz3 = partialXYZT.a;
        Field25519.f(xyz3.c, xyz3.a, cachedXYT.b);
        Field25519.f(partialXYZT.b, xyzt.b, cachedXYT.c);
        cachedXYT.b(partialXYZT.a.a, xyzt.a.c);
        long[] jArr5 = partialXYZT.a.a;
        Field25519.q(jArr, jArr5, jArr5);
        XYZ xyz4 = partialXYZT.a;
        Field25519.o(xyz4.a, xyz4.c, xyz4.b);
        XYZ xyz5 = partialXYZT.a;
        long[] jArr6 = xyz5.b;
        Field25519.q(jArr6, xyz5.c, jArr6);
        Field25519.o(partialXYZT.a.c, jArr, partialXYZT.b);
        long[] jArr7 = partialXYZT.b;
        Field25519.q(jArr7, jArr, jArr7);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class XYZT {
        public final XYZ a;
        public final long[] b;

        public XYZT() {
            this(new XYZ(), new long[10]);
        }

        public static XYZT c(byte[] bArr) throws GeneralSecurityException {
            long[] jArr = new long[10];
            long[] jArrC = Field25519.c(bArr);
            long[] jArr2 = new long[10];
            jArr2[0] = 1;
            long[] jArr3 = new long[10];
            long[] jArr4 = new long[10];
            long[] jArr5 = new long[10];
            long[] jArr6 = new long[10];
            long[] jArr7 = new long[10];
            Field25519.l(jArr4, jArrC);
            Field25519.f(jArr5, jArr4, Ed25519Constants.a);
            Field25519.o(jArr4, jArr4, jArr2);
            Field25519.q(jArr5, jArr5, jArr2);
            long[] jArr8 = new long[10];
            Field25519.l(jArr8, jArr5);
            Field25519.f(jArr8, jArr8, jArr5);
            Field25519.l(jArr, jArr8);
            Field25519.f(jArr, jArr, jArr5);
            Field25519.f(jArr, jArr, jArr4);
            Ed25519.s(jArr, jArr);
            Field25519.f(jArr, jArr, jArr8);
            Field25519.f(jArr, jArr, jArr4);
            Field25519.l(jArr6, jArr);
            Field25519.f(jArr6, jArr6, jArr5);
            Field25519.o(jArr7, jArr6, jArr4);
            if (Ed25519.m(jArr7)) {
                Field25519.q(jArr7, jArr6, jArr4);
                if (Ed25519.m(jArr7)) {
                    av3.a("Cannot convert given bytes to extended projective coordinates. No square root exists for modulo 2^255-19");
                    return null;
                }
                Field25519.f(jArr, jArr, Ed25519Constants.c);
            }
            if (!Ed25519.m(jArr) && ((bArr[31] & 255) >> 7) != 0) {
                av3.a("Cannot convert given bytes to extended projective coordinates. Computed x is zero and encoded x's least significant bit is not zero");
                return null;
            }
            if (Ed25519.k(jArr) == ((bArr[31] & 255) >> 7)) {
                Ed25519.r(jArr, jArr);
            }
            Field25519.f(jArr3, jArr, jArrC);
            return new XYZT(new XYZ(jArr, jArrC, jArr2), jArr3);
        }

        public static XYZT d(XYZT xyzt, PartialXYZT partialXYZT) {
            Field25519.f(xyzt.a.a, partialXYZT.a.a, partialXYZT.b);
            long[] jArr = xyzt.a.b;
            XYZ xyz = partialXYZT.a;
            Field25519.f(jArr, xyz.b, xyz.c);
            Field25519.f(xyzt.a.c, partialXYZT.a.c, partialXYZT.b);
            long[] jArr2 = xyzt.b;
            XYZ xyz2 = partialXYZT.a;
            Field25519.f(jArr2, xyz2.a, xyz2.b);
            return xyzt;
        }

        public XYZT(XYZ xyz, long[] jArr) {
            this.a = xyz;
            this.b = jArr;
        }

        public XYZT(PartialXYZT partialXYZT) {
            this();
            d(this, partialXYZT);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class PartialXYZT {
        public final XYZ a;
        public final long[] b;

        public PartialXYZT(PartialXYZT partialXYZT) {
            this.a = new XYZ(partialXYZT.a);
            this.b = Arrays.copyOf(partialXYZT.b, 10);
        }

        public PartialXYZT(XYZ xyz, long[] jArr) {
            this.a = xyz;
            this.b = jArr;
        }

        public PartialXYZT() {
            this(new XYZ(), new long[10]);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class CachedXYT {
        public final long[] a;
        public final long[] b;
        public final long[] c;

        public CachedXYT(CachedXYT cachedXYT) {
            this.a = Arrays.copyOf(cachedXYT.a, 10);
            this.b = Arrays.copyOf(cachedXYT.b, 10);
            this.c = Arrays.copyOf(cachedXYT.c, 10);
        }

        public void a(CachedXYT cachedXYT, int i) {
            Curve25519.a(this.a, cachedXYT.a, i);
            Curve25519.a(this.b, cachedXYT.b, i);
            Curve25519.a(this.c, cachedXYT.c, i);
        }

        public void b(long[] jArr, long[] jArr2) {
            System.arraycopy(jArr2, 0, jArr, 0, 10);
        }

        public CachedXYT(long[] jArr, long[] jArr2, long[] jArr3) {
            this.a = jArr;
            this.b = jArr2;
            this.c = jArr3;
        }

        public CachedXYT() {
            this(new long[10], new long[10], new long[10]);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class XYZ {
        public final long[] a;
        public final long[] b;
        public final long[] c;

        public XYZ(XYZ xyz) {
            this.a = Arrays.copyOf(xyz.a, 10);
            this.b = Arrays.copyOf(xyz.b, 10);
            this.c = Arrays.copyOf(xyz.c, 10);
        }

        public static XYZ a(XYZ xyz, PartialXYZT partialXYZT) {
            Field25519.f(xyz.a, partialXYZT.a.a, partialXYZT.b);
            long[] jArr = xyz.b;
            XYZ xyz2 = partialXYZT.a;
            Field25519.f(jArr, xyz2.b, xyz2.c);
            Field25519.f(xyz.c, partialXYZT.a.c, partialXYZT.b);
            return xyz;
        }

        public boolean b() {
            long[] jArr = new long[10];
            Field25519.l(jArr, this.a);
            long[] jArr2 = new long[10];
            Field25519.l(jArr2, this.b);
            long[] jArr3 = new long[10];
            Field25519.l(jArr3, this.c);
            long[] jArr4 = new long[10];
            Field25519.l(jArr4, jArr3);
            long[] jArr5 = new long[10];
            Field25519.o(jArr5, jArr2, jArr);
            Field25519.f(jArr5, jArr5, jArr3);
            long[] jArr6 = new long[10];
            Field25519.f(jArr6, jArr, jArr2);
            Field25519.f(jArr6, jArr6, Ed25519Constants.a);
            Field25519.p(jArr6, jArr4);
            Field25519.h(jArr6, jArr6);
            return Bytes.b(Field25519.a(jArr5), Field25519.a(jArr6));
        }

        public byte[] c() {
            long[] jArr = new long[10];
            long[] jArr2 = new long[10];
            long[] jArr3 = new long[10];
            Field25519.e(jArr, this.c);
            Field25519.f(jArr2, this.a, jArr);
            Field25519.f(jArr3, this.b, jArr);
            byte[] bArrA = Field25519.a(jArr3);
            bArrA[31] = (byte) (bArrA[31] ^ (Ed25519.k(jArr2) << 7));
            return bArrA;
        }

        public XYZ(long[] jArr, long[] jArr2, long[] jArr3) {
            this.a = jArr;
            this.b = jArr2;
            this.c = jArr3;
        }

        public XYZ() {
            this(new long[10], new long[10], new long[10]);
        }

        public XYZ(PartialXYZT partialXYZT) {
            this();
            a(this, partialXYZT);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class CachedXYZT extends CachedXYT {
        public final long[] d;

        public CachedXYZT(XYZT xyzt) {
            this();
            long[] jArr = this.a;
            XYZ xyz = xyzt.a;
            Field25519.q(jArr, xyz.b, xyz.a);
            long[] jArr2 = this.b;
            XYZ xyz2 = xyzt.a;
            Field25519.o(jArr2, xyz2.b, xyz2.a);
            System.arraycopy(xyzt.a.c, 0, this.d, 0, 10);
            Field25519.f(this.c, xyzt.b, Ed25519Constants.b);
        }

        @Override // com.google.crypto.tink.internal.Ed25519.CachedXYT
        public void b(long[] jArr, long[] jArr2) {
            Field25519.f(jArr, jArr2, this.d);
        }

        public CachedXYZT() {
            this(new long[10], new long[10], new long[10], new long[10]);
        }

        public CachedXYZT(long[] jArr, long[] jArr2, long[] jArr3, long[] jArr4) {
            super(jArr, jArr2, jArr4);
            this.d = jArr3;
        }
    }
}
