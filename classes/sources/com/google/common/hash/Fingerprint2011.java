package com.google.common.hash;

import com.google.common.base.Preconditions;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class Fingerprint2011 extends AbstractNonStreamingHashFunction {
    public static final HashFunction a = new Fingerprint2011();

    public static long f(byte[] bArr, int i, int i2) {
        long jH = h((i2 <= 32 ? j(bArr, i, i2, -1397348546323613475L) : i2 <= 64 ? i(bArr, i, i2) : g(bArr, i, i2)) + (i2 >= 9 ? LittleEndianByteArray.b(bArr, (i + i2) - 8) : -6505348102511208375L), i2 >= 8 ? LittleEndianByteArray.b(bArr, i) : -6505348102511208375L);
        return (jH == 0 || jH == 1) ? jH - 2 : jH;
    }

    public static long g(byte[] bArr, int i, int i2) {
        byte[] bArr2 = bArr;
        long jB = LittleEndianByteArray.b(bArr, i);
        int i3 = i + i2;
        long jB2 = LittleEndianByteArray.b(bArr2, i3 - 16) ^ (-8261664234251669945L);
        long jB3 = (-6505348102511208375L) ^ LittleEndianByteArray.b(bArr2, i3 - 56);
        long[] jArr = new long[2];
        long[] jArr2 = new long[2];
        long j = i2;
        l(bArr2, i3 - 64, j, jB2, jArr);
        l(bArr2, i3 - 32, j * (-8261664234251669945L), -6505348102511208375L, jArr2);
        long[] jArr3 = jArr2;
        long jK = jB3 + (k(jArr[1]) * (-8261664234251669945L));
        long jRotateRight = Long.rotateRight(jB + jK, 39) * (-8261664234251669945L);
        int i4 = (i2 - 1) & (-64);
        long jRotateRight2 = Long.rotateRight(jB2, 33) * (-8261664234251669945L);
        long j2 = jRotateRight;
        int i5 = i;
        while (true) {
            long jRotateRight3 = Long.rotateRight(j2 + jRotateRight2 + jArr[0] + LittleEndianByteArray.b(bArr2, i5 + 16), 37) * (-8261664234251669945L);
            long jRotateRight4 = Long.rotateRight(jRotateRight2 + jArr[1] + LittleEndianByteArray.b(bArr2, i5 + 48), 42) * (-8261664234251669945L);
            long j3 = jArr3[1] ^ jRotateRight3;
            long j4 = jRotateRight4 ^ jArr[0];
            long jRotateRight5 = Long.rotateRight(jArr3[0] ^ jK, 33);
            l(bArr2, i5, jArr[1] * (-8261664234251669945L), jArr3[0] + j3, jArr);
            int i6 = i5;
            long[] jArr4 = jArr3;
            jRotateRight2 = j4;
            l(bArr, i6 + 32, jArr3[1] + jRotateRight5, jRotateRight2, jArr4);
            i5 = i6 + 64;
            i4 -= 64;
            if (i4 == 0) {
                return h(h(jArr[0], jArr4[0]) + (k(jRotateRight2) * (-8261664234251669945L)) + j3, h(jArr[1], jArr4[1]) + jRotateRight5);
            }
            bArr2 = bArr;
            jArr3 = jArr4;
            j2 = jRotateRight5;
            jK = j3;
        }
    }

    public static long h(long j, long j2) {
        long j3 = (j2 ^ j) * (-4132994306676758123L);
        long j4 = (j ^ (j3 ^ (j3 >>> 47))) * (-4132994306676758123L);
        return (j4 ^ (j4 >>> 47)) * (-4132994306676758123L);
    }

    private static long i(byte[] bArr, int i, int i2) {
        long jB = LittleEndianByteArray.b(bArr, i + 24);
        int i3 = i + i2;
        int i4 = i3 - 16;
        long jB2 = LittleEndianByteArray.b(bArr, i) + ((i2 + LittleEndianByteArray.b(bArr, i4)) * (-6505348102511208375L));
        long jRotateRight = Long.rotateRight(jB2 + jB, 52);
        long jRotateRight2 = Long.rotateRight(jB2, 37);
        long jB3 = jB2 + LittleEndianByteArray.b(bArr, i + 8);
        long jRotateRight3 = jRotateRight2 + Long.rotateRight(jB3, 7);
        int i5 = i + 16;
        long jB4 = jB3 + LittleEndianByteArray.b(bArr, i5);
        long j = jB + jB4;
        long jRotateRight4 = jRotateRight + Long.rotateRight(jB4, 31) + jRotateRight3;
        long jB5 = LittleEndianByteArray.b(bArr, i5) + LittleEndianByteArray.b(bArr, i3 - 32);
        long jB6 = LittleEndianByteArray.b(bArr, i3 - 8);
        long jRotateRight5 = Long.rotateRight(jB5 + jB6, 52);
        long jRotateRight6 = Long.rotateRight(jB5, 37);
        long jB7 = jB5 + LittleEndianByteArray.b(bArr, i3 - 24);
        long jRotateRight7 = jRotateRight6 + Long.rotateRight(jB7, 7);
        long jB8 = jB7 + LittleEndianByteArray.b(bArr, i4);
        return k((k(((j + jRotateRight5 + Long.rotateRight(jB8, 31) + jRotateRight7) * (-4288712594273399085L)) + ((jB6 + jB8 + jRotateRight4) * (-6505348102511208375L))) * (-6505348102511208375L)) + jRotateRight4) * (-4288712594273399085L);
    }

    public static long j(byte[] bArr, int i, int i2, long j) {
        int i3 = i2 & (-8);
        int i4 = i2 & 7;
        long jC = j ^ (i2 * (-4132994306676758123L));
        for (int i5 = 0; i5 < i3; i5 += 8) {
            jC = (jC ^ (k(LittleEndianByteArray.b(bArr, i + i5) * (-4132994306676758123L)) * (-4132994306676758123L))) * (-4132994306676758123L);
        }
        if (i4 != 0) {
            jC = (LittleEndianByteArray.c(bArr, i + i3, i4) ^ jC) * (-4132994306676758123L);
        }
        return k(k(jC) * (-4132994306676758123L));
    }

    private static long k(long j) {
        return j ^ (j >>> 47);
    }

    private static void l(byte[] bArr, int i, long j, long j2, long[] jArr) {
        long jB = LittleEndianByteArray.b(bArr, i);
        long jB2 = LittleEndianByteArray.b(bArr, i + 8);
        long jB3 = LittleEndianByteArray.b(bArr, i + 16);
        long jB4 = LittleEndianByteArray.b(bArr, i + 24);
        long j3 = j + jB;
        long j4 = jB2 + j3 + jB3;
        long jRotateRight = Long.rotateRight(j2 + j3 + jB4, 51) + Long.rotateRight(j4, 23);
        jArr[0] = j4 + jB4;
        jArr[1] = jRotateRight + j3;
    }

    @Override // com.google.common.hash.HashFunction
    public int c() {
        return 64;
    }

    @Override // com.google.common.hash.AbstractNonStreamingHashFunction
    public HashCode d(byte[] bArr, int i, int i2) {
        Preconditions.w(i, i + i2, bArr.length);
        return HashCode.h(f(bArr, i, i2));
    }

    public String toString() {
        return "Hashing.fingerprint2011()";
    }
}
