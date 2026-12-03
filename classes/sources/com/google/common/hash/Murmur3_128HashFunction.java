package com.google.common.hash;

import com.google.common.primitives.UnsignedBytes;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class Murmur3_128HashFunction extends AbstractHashFunction implements Serializable {
    public static final HashFunction b = new Murmur3_128HashFunction(0);
    public static final HashFunction c = new Murmur3_128HashFunction(Hashing.a);
    private static final long serialVersionUID = 0;
    public final int a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Murmur3_128Hasher extends AbstractStreamingHasher {
        public long d;
        public long e;
        public int f;

        public Murmur3_128Hasher(int i) {
            super(16);
            long j = i;
            this.d = j;
            this.e = j;
            this.f = 0;
        }

        public static long r(long j) {
            long j2 = (j ^ (j >>> 33)) * (-49064778989728563L);
            long j3 = (j2 ^ (j2 >>> 33)) * (-4265267296055464877L);
            return j3 ^ (j3 >>> 33);
        }

        public static long s(long j) {
            return Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
        }

        public static long t(long j) {
            return Long.rotateLeft(j * 5545529020109919103L, 33) * (-8663945395140668459L);
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public HashCode k() {
            long j = this.d;
            int i = this.f;
            long j2 = j ^ i;
            long j3 = this.e ^ i;
            long j4 = j2 + j3;
            this.d = j4;
            this.e = j3 + j4;
            this.d = r(j4);
            long jR = r(this.e);
            long j5 = this.d + jR;
            this.d = j5;
            this.e = jR + j5;
            return HashCode.f(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.d).putLong(this.e).array());
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public void n(ByteBuffer byteBuffer) {
            q(byteBuffer.getLong(), byteBuffer.getLong());
            this.f += 16;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.common.hash.AbstractStreamingHasher
        public void o(ByteBuffer byteBuffer) {
            long jC;
            long jC2;
            long jC3;
            long jC4;
            long jC5;
            long jC6;
            long jC7;
            this.f += byteBuffer.remaining();
            long jC8 = 0;
            switch (byteBuffer.remaining()) {
                case 1:
                    jC = 0;
                    jC7 = jC ^ UnsignedBytes.c(byteBuffer.get(0));
                    this.d = s(jC7) ^ this.d;
                    this.e ^= t(jC8);
                    break;
                case 2:
                    jC2 = 0;
                    jC = jC2 ^ (UnsignedBytes.c(byteBuffer.get(1)) << 8);
                    jC7 = jC ^ UnsignedBytes.c(byteBuffer.get(0));
                    this.d = s(jC7) ^ this.d;
                    this.e ^= t(jC8);
                    break;
                case 3:
                    jC3 = 0;
                    jC2 = (UnsignedBytes.c(byteBuffer.get(2)) << 16) ^ jC3;
                    jC = jC2 ^ (UnsignedBytes.c(byteBuffer.get(1)) << 8);
                    jC7 = jC ^ UnsignedBytes.c(byteBuffer.get(0));
                    this.d = s(jC7) ^ this.d;
                    this.e ^= t(jC8);
                    break;
                case 4:
                    jC4 = 0;
                    jC3 = jC4 ^ (UnsignedBytes.c(byteBuffer.get(3)) << 24);
                    jC2 = (UnsignedBytes.c(byteBuffer.get(2)) << 16) ^ jC3;
                    jC = jC2 ^ (UnsignedBytes.c(byteBuffer.get(1)) << 8);
                    jC7 = jC ^ UnsignedBytes.c(byteBuffer.get(0));
                    this.d = s(jC7) ^ this.d;
                    this.e ^= t(jC8);
                    break;
                case 5:
                    jC5 = 0;
                    jC4 = jC5 ^ (UnsignedBytes.c(byteBuffer.get(4)) << 32);
                    jC3 = jC4 ^ (UnsignedBytes.c(byteBuffer.get(3)) << 24);
                    jC2 = (UnsignedBytes.c(byteBuffer.get(2)) << 16) ^ jC3;
                    jC = jC2 ^ (UnsignedBytes.c(byteBuffer.get(1)) << 8);
                    jC7 = jC ^ UnsignedBytes.c(byteBuffer.get(0));
                    this.d = s(jC7) ^ this.d;
                    this.e ^= t(jC8);
                    break;
                case 6:
                    jC6 = 0;
                    jC5 = (UnsignedBytes.c(byteBuffer.get(5)) << 40) ^ jC6;
                    jC4 = jC5 ^ (UnsignedBytes.c(byteBuffer.get(4)) << 32);
                    jC3 = jC4 ^ (UnsignedBytes.c(byteBuffer.get(3)) << 24);
                    jC2 = (UnsignedBytes.c(byteBuffer.get(2)) << 16) ^ jC3;
                    jC = jC2 ^ (UnsignedBytes.c(byteBuffer.get(1)) << 8);
                    jC7 = jC ^ UnsignedBytes.c(byteBuffer.get(0));
                    this.d = s(jC7) ^ this.d;
                    this.e ^= t(jC8);
                    break;
                case 7:
                    jC6 = UnsignedBytes.c(byteBuffer.get(6)) << 48;
                    jC5 = (UnsignedBytes.c(byteBuffer.get(5)) << 40) ^ jC6;
                    jC4 = jC5 ^ (UnsignedBytes.c(byteBuffer.get(4)) << 32);
                    jC3 = jC4 ^ (UnsignedBytes.c(byteBuffer.get(3)) << 24);
                    jC2 = (UnsignedBytes.c(byteBuffer.get(2)) << 16) ^ jC3;
                    jC = jC2 ^ (UnsignedBytes.c(byteBuffer.get(1)) << 8);
                    jC7 = jC ^ UnsignedBytes.c(byteBuffer.get(0));
                    this.d = s(jC7) ^ this.d;
                    this.e ^= t(jC8);
                    break;
                case 8:
                    jC7 = byteBuffer.getLong();
                    this.d = s(jC7) ^ this.d;
                    this.e ^= t(jC8);
                    break;
                case 9:
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(8));
                    jC7 = byteBuffer.getLong();
                    this.d = s(jC7) ^ this.d;
                    this.e ^= t(jC8);
                    break;
                case 10:
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(9)) << 8;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(8));
                    jC7 = byteBuffer.getLong();
                    this.d = s(jC7) ^ this.d;
                    this.e ^= t(jC8);
                    break;
                case 11:
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(10)) << 16;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(9)) << 8;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(8));
                    jC7 = byteBuffer.getLong();
                    this.d = s(jC7) ^ this.d;
                    this.e ^= t(jC8);
                    break;
                case 12:
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(11)) << 24;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(10)) << 16;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(9)) << 8;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(8));
                    jC7 = byteBuffer.getLong();
                    this.d = s(jC7) ^ this.d;
                    this.e ^= t(jC8);
                    break;
                case 13:
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(12)) << 32;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(11)) << 24;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(10)) << 16;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(9)) << 8;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(8));
                    jC7 = byteBuffer.getLong();
                    this.d = s(jC7) ^ this.d;
                    this.e ^= t(jC8);
                    break;
                case 14:
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(13)) << 40;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(12)) << 32;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(11)) << 24;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(10)) << 16;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(9)) << 8;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(8));
                    jC7 = byteBuffer.getLong();
                    this.d = s(jC7) ^ this.d;
                    this.e ^= t(jC8);
                    break;
                case 15:
                    jC8 = UnsignedBytes.c(byteBuffer.get(14)) << 48;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(13)) << 40;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(12)) << 32;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(11)) << 24;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(10)) << 16;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(9)) << 8;
                    jC8 ^= UnsignedBytes.c(byteBuffer.get(8));
                    jC7 = byteBuffer.getLong();
                    this.d = s(jC7) ^ this.d;
                    this.e ^= t(jC8);
                    break;
                default:
                    mn.a("Should never get here.");
                    break;
            }
        }

        public final void q(long j, long j2) {
            long jS = s(j) ^ this.d;
            this.d = jS;
            long jRotateLeft = Long.rotateLeft(jS, 27);
            long j3 = this.e;
            this.d = ((jRotateLeft + j3) * 5) + 1390208809;
            long jT = t(j2) ^ j3;
            this.e = jT;
            this.e = ((Long.rotateLeft(jT, 31) + this.d) * 5) + 944331445;
        }
    }

    public Murmur3_128HashFunction(int i) {
        this.a = i;
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher a() {
        return new Murmur3_128Hasher(this.a);
    }

    @Override // com.google.common.hash.HashFunction
    public int c() {
        return 128;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Murmur3_128HashFunction) && this.a == ((Murmur3_128HashFunction) obj).a;
    }

    public int hashCode() {
        return this.a ^ Murmur3_128HashFunction.class.hashCode();
    }

    public String toString() {
        return "Hashing.murmur3_128(" + this.a + ")";
    }
}
