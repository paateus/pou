package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.common.hash.BloomFilter;
import com.google.common.primitives.Longs;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
enum BloomFilterStrategies implements BloomFilter.Strategy {
    MURMUR128_MITZ_32 { // from class: com.google.common.hash.BloomFilterStrategies.1
        @Override // com.google.common.hash.BloomFilter.Strategy
        public boolean u(Object obj, Funnel funnel, int i, LockFreeBitArray lockFreeBitArray) {
            long jA = lockFreeBitArray.a();
            long jC = Hashing.a().b(obj, funnel).c();
            int i2 = (int) jC;
            int i3 = (int) (jC >>> 32);
            for (int i4 = 1; i4 <= i; i4++) {
                int i5 = (i4 * i3) + i2;
                if (i5 < 0) {
                    i5 = ~i5;
                }
                if (!lockFreeBitArray.b(i5 % jA)) {
                    return false;
                }
            }
            return true;
        }
    },
    MURMUR128_MITZ_64 { // from class: com.google.common.hash.BloomFilterStrategies.2
        public final long e(byte[] bArr) {
            return Longs.d(bArr[7], bArr[6], bArr[5], bArr[4], bArr[3], bArr[2], bArr[1], bArr[0]);
        }

        public final long f(byte[] bArr) {
            return Longs.d(bArr[15], bArr[14], bArr[13], bArr[12], bArr[11], bArr[10], bArr[9], bArr[8]);
        }

        @Override // com.google.common.hash.BloomFilter.Strategy
        public boolean u(Object obj, Funnel funnel, int i, LockFreeBitArray lockFreeBitArray) {
            long jA = lockFreeBitArray.a();
            byte[] bArrI = Hashing.a().b(obj, funnel).i();
            long jE = e(bArrI);
            long jF = f(bArrI);
            for (int i2 = 0; i2 < i; i2++) {
                if (!lockFreeBitArray.b((Long.MAX_VALUE & jE) % jA)) {
                    return false;
                }
                jE += jF;
            }
            return true;
        }
    };

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class LockFreeBitArray {
        public final AtomicLongArray a;
        public final LongAddable b;

        public LockFreeBitArray(long[] jArr) {
            Preconditions.e(jArr.length > 0, "data length is zero!");
            this.a = new AtomicLongArray(jArr);
            this.b = LongAddables.a();
            long jBitCount = 0;
            for (long j : jArr) {
                jBitCount += Long.bitCount(j);
            }
            this.b.add(jBitCount);
        }

        public static long[] c(AtomicLongArray atomicLongArray) {
            int length = atomicLongArray.length();
            long[] jArr = new long[length];
            for (int i = 0; i < length; i++) {
                jArr[i] = atomicLongArray.get(i);
            }
            return jArr;
        }

        public long a() {
            return this.a.length() * 64;
        }

        public boolean b(long j) {
            return ((1 << ((int) j)) & this.a.get((int) (j >>> 6))) != 0;
        }

        public boolean equals(Object obj) {
            if (obj instanceof LockFreeBitArray) {
                return Arrays.equals(c(this.a), c(((LockFreeBitArray) obj).a));
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(c(this.a));
        }
    }
}
