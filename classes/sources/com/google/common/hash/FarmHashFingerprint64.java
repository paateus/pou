package com.google.common.hash;

import com.google.common.base.Preconditions;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class FarmHashFingerprint64 extends AbstractNonStreamingHashFunction {
    public static final HashFunction a = new FarmHashFingerprint64();

    public static long f(byte[] bArr, int i, int i2) {
        return i2 <= 32 ? i2 <= 16 ? g(bArr, i, i2) : i(bArr, i, i2) : i2 <= 64 ? j(bArr, i, i2) : k(bArr, i, i2);
    }

    public static long g(byte[] bArr, int i, int i2) {
        if (i2 >= 8) {
            long j = (i2 * 2) - 7286425919675154353L;
            long jB = LittleEndianByteArray.b(bArr, i) - 7286425919675154353L;
            long jB2 = LittleEndianByteArray.b(bArr, (i + i2) - 8);
            return h((Long.rotateRight(jB2, 37) * j) + jB, (Long.rotateRight(jB, 25) + jB2) * j, j);
        }
        if (i2 >= 4) {
            return h(i2 + ((LittleEndianByteArray.a(bArr, i) & 4294967295L) << 3), LittleEndianByteArray.a(bArr, (i + i2) - 4) & 4294967295L, (i2 * 2) - 7286425919675154353L);
        }
        if (i2 <= 0) {
            return -7286425919675154353L;
        }
        return l((((bArr[i] & 255) + ((bArr[(i2 >> 1) + i] & 255) << 8)) * (-7286425919675154353L)) ^ ((i2 + ((bArr[i + (i2 - 1)] & 255) << 2)) * (-4348849565147123417L))) * (-7286425919675154353L);
    }

    public static long h(long j, long j2, long j3) {
        long j4 = (j ^ j2) * j3;
        long j5 = ((j4 ^ (j4 >>> 47)) ^ j2) * j3;
        return (j5 ^ (j5 >>> 47)) * j3;
    }

    public static long i(byte[] bArr, int i, int i2) {
        long j = (i2 * 2) - 7286425919675154353L;
        long jB = LittleEndianByteArray.b(bArr, i) * (-5435081209227447693L);
        long jB2 = LittleEndianByteArray.b(bArr, i + 8);
        int i3 = i + i2;
        long jB3 = LittleEndianByteArray.b(bArr, i3 - 8) * j;
        return h(Long.rotateRight(jB + jB2, 43) + Long.rotateRight(jB3, 30) + (LittleEndianByteArray.b(bArr, i3 - 16) * (-7286425919675154353L)), jB3 + jB + Long.rotateRight(jB2 - 7286425919675154353L, 18), j);
    }

    public static long j(byte[] bArr, int i, int i2) {
        long j = (i2 * 2) - 7286425919675154353L;
        long jB = LittleEndianByteArray.b(bArr, i) * (-7286425919675154353L);
        long jB2 = LittleEndianByteArray.b(bArr, i + 8);
        int i3 = i + i2;
        long jB3 = LittleEndianByteArray.b(bArr, i3 - 8) * j;
        long jRotateRight = Long.rotateRight(jB + jB2, 43) + Long.rotateRight(jB3, 30) + (LittleEndianByteArray.b(bArr, i3 - 16) * (-7286425919675154353L));
        long jH = h(jRotateRight, jB3 + Long.rotateRight(jB2 - 7286425919675154353L, 18) + jB, j);
        long jB4 = LittleEndianByteArray.b(bArr, i + 16) * j;
        long jB5 = LittleEndianByteArray.b(bArr, i + 24);
        long jB6 = (jRotateRight + LittleEndianByteArray.b(bArr, i3 - 32)) * j;
        return h(Long.rotateRight(jB4 + jB5, 43) + Long.rotateRight(jB6, 30) + ((jH + LittleEndianByteArray.b(bArr, i3 - 24)) * j), jB4 + Long.rotateRight(jB + jB5, 18) + jB6, j);
    }

    public static long k(byte[] bArr, int i, int i2) {
        byte[] bArr2 = bArr;
        long jL = l(-7956866745689871395L) * (-7286425919675154353L);
        long[] jArr = new long[2];
        long[] jArr2 = new long[2];
        boolean z = true;
        int i3 = i2 - 1;
        int i4 = i + ((i3 / 64) * 64);
        int i5 = i3 & 63;
        int i6 = i4 + i5;
        int i7 = i6 - 63;
        long jB = 2480279821605975764L;
        long jB2 = 95310865018149119L + LittleEndianByteArray.b(bArr, i);
        long j = jL;
        int i8 = i;
        while (true) {
            boolean z2 = z;
            long jRotateRight = Long.rotateRight(jB2 + jB + jArr[0] + LittleEndianByteArray.b(bArr2, i8 + 8), 37) * (-5435081209227447693L);
            long jRotateRight2 = Long.rotateRight(jB + jArr[z2 ? 1 : 0] + LittleEndianByteArray.b(bArr2, i8 + 48), 42) * (-5435081209227447693L);
            long j2 = jRotateRight ^ jArr2[z2 ? 1 : 0];
            jB = jRotateRight2 + jArr[0] + LittleEndianByteArray.b(bArr2, i8 + 40);
            long jRotateRight3 = Long.rotateRight(j + jArr2[0], 33) * (-5435081209227447693L);
            m(bArr2, i8, jArr[z2 ? 1 : 0] * (-5435081209227447693L), j2 + jArr2[0], jArr);
            int i9 = i8;
            long[] jArr3 = jArr;
            m(bArr2, i9 + 32, jRotateRight3 + jArr2[z2 ? 1 : 0], LittleEndianByteArray.b(bArr2, i9 + 16) + jB, jArr2);
            i8 = i9 + 64;
            if (i8 == i4) {
                long j3 = ((j2 & 255) << (z2 ? 1L : 0L)) - 5435081209227447693L;
                long j4 = jArr2[0] + i5;
                jArr2[0] = j4;
                long j5 = jArr3[0] + j4;
                jArr3[0] = j5;
                jArr2[0] = jArr2[0] + j5;
                long jRotateRight4 = Long.rotateRight(jRotateRight3 + jB + jArr3[0] + LittleEndianByteArray.b(bArr2, i6 - 55), 37) * j3;
                long jRotateRight5 = Long.rotateRight(jB + jArr3[z2 ? 1 : 0] + LittleEndianByteArray.b(bArr2, i6 - 15), 42) * j3;
                long j6 = jRotateRight4 ^ (jArr2[z2 ? 1 : 0] * 9);
                long jB3 = jRotateRight5 + (jArr3[0] * 9) + LittleEndianByteArray.b(bArr2, i6 - 23);
                long jRotateRight6 = Long.rotateRight(j2 + jArr2[0], 33) * j3;
                m(bArr2, i7, jArr3[z2 ? 1 : 0] * j3, jArr2[0] + j6, jArr3);
                m(bArr2, i6 - 31, jRotateRight6 + jArr2[z2 ? 1 : 0], LittleEndianByteArray.b(bArr2, i6 - 47) + jB3, jArr2);
                return h(h(jArr3[0], jArr2[0], j3) + (l(jB3) * (-4348849565147123417L)) + j6, h(jArr3[z2 ? 1 : 0], jArr2[z2 ? 1 : 0], j3) + jRotateRight6, j3);
            }
            bArr2 = bArr;
            z = z2 ? 1 : 0;
            j = j2;
            jB2 = jRotateRight3;
            jArr = jArr3;
        }
    }

    public static long l(long j) {
        return j ^ (j >>> 47);
    }

    public static void m(byte[] bArr, int i, long j, long j2, long[] jArr) {
        long jB = LittleEndianByteArray.b(bArr, i);
        long jB2 = LittleEndianByteArray.b(bArr, i + 8);
        long jB3 = LittleEndianByteArray.b(bArr, i + 16);
        long jB4 = LittleEndianByteArray.b(bArr, i + 24);
        long j3 = j + jB;
        long j4 = jB2 + j3 + jB3;
        long jRotateRight = Long.rotateRight(j2 + j3 + jB4, 21) + Long.rotateRight(j4, 44);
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
        return "Hashing.farmHashFingerprint64()";
    }
}
