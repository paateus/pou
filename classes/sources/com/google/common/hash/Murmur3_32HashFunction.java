package com.google.common.hash;

import com.google.common.base.Charsets;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class Murmur3_32HashFunction extends AbstractHashFunction implements Serializable {
    public static final HashFunction c = new Murmur3_32HashFunction(0, false);
    public static final HashFunction d = new Murmur3_32HashFunction(0, true);
    public static final HashFunction e = new Murmur3_32HashFunction(Hashing.a, true);
    private static final long serialVersionUID = 0;
    public final int a;
    public final boolean b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Murmur3_32Hasher extends AbstractHasher {
        public int a;
        public long b;
        public int c;
        public int d = 0;
        public boolean e = false;

        public Murmur3_32Hasher(int i) {
            this.a = i;
        }

        @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public Hasher b(byte b) {
            k(1, b & 255);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public Hasher d(byte[] bArr, int i, int i2) {
            Preconditions.w(i, i + i2, bArr.length);
            int i3 = 0;
            while (true) {
                int i4 = i3 + 4;
                if (i4 > i2) {
                    break;
                }
                k(4, Murmur3_32HashFunction.o(bArr, i3 + i));
                i3 = i4;
            }
            while (i3 < i2) {
                b(bArr[i + i3]);
                i3++;
            }
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public Hasher e(int i) {
            k(4, i);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public Hasher f(CharSequence charSequence, Charset charset) {
            if (!Charsets.c.equals(charset)) {
                return super.f(charSequence, charset);
            }
            int length = charSequence.length();
            int i = 0;
            while (true) {
                int i2 = i + 4;
                if (i2 > length) {
                    break;
                }
                char cCharAt = charSequence.charAt(i);
                char cCharAt2 = charSequence.charAt(i + 1);
                char cCharAt3 = charSequence.charAt(i + 2);
                char cCharAt4 = charSequence.charAt(i + 3);
                if (cCharAt >= '\u0080' || cCharAt2 >= '\u0080' || cCharAt3 >= '\u0080' || cCharAt4 >= '\u0080') {
                    break;
                }
                k(4, (cCharAt2 << '\b') | cCharAt | (cCharAt3 << 16) | (cCharAt4 << 24));
                i = i2;
            }
            while (i < length) {
                char cCharAt5 = charSequence.charAt(i);
                if (cCharAt5 < '\u0080') {
                    k(1, cCharAt5);
                } else if (cCharAt5 < '\u0800') {
                    k(2, Murmur3_32HashFunction.l(cCharAt5));
                } else if (cCharAt5 < '\ud800' || cCharAt5 > '\udfff') {
                    k(3, Murmur3_32HashFunction.k(cCharAt5));
                } else {
                    int iCodePointAt = Character.codePointAt(charSequence, i);
                    if (iCodePointAt == cCharAt5) {
                        a(charSequence.subSequence(i, length).toString().getBytes(charset));
                        return this;
                    }
                    i++;
                    k(4, Murmur3_32HashFunction.m(iCodePointAt));
                }
                i++;
            }
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public Hasher g(long j) {
            k(4, (int) j);
            k(4, j >>> 32);
            return this;
        }

        @Override // com.google.common.hash.Hasher
        public HashCode i() {
            Preconditions.x(!this.e);
            this.e = true;
            int iQ = this.a ^ Murmur3_32HashFunction.q((int) this.b);
            this.a = iQ;
            return Murmur3_32HashFunction.n(iQ, this.d);
        }

        @Override // com.google.common.hash.AbstractHasher
        public Hasher j(char c) {
            k(2, c);
            return this;
        }

        public final void k(int i, long j) {
            long j2 = this.b;
            int i2 = this.c;
            long j3 = ((j & 4294967295L) << i2) | j2;
            this.b = j3;
            int i3 = i2 + (i * 8);
            this.c = i3;
            this.d += i;
            if (i3 >= 32) {
                this.a = Murmur3_32HashFunction.p(this.a, Murmur3_32HashFunction.q((int) j3));
                this.b >>>= 32;
                this.c -= 32;
            }
        }
    }

    public Murmur3_32HashFunction(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public static long k(char c2) {
        return (c2 >>> '\f') | 224 | ((((c2 >>> 6) & 63) | 128) << 8) | (((c2 & '?') | 128) << 16);
    }

    public static long l(char c2) {
        return (c2 >>> 6) | 192 | (((c2 & '?') | 128) << 8);
    }

    public static long m(int i) {
        return (i >>> 18) | 240 | ((((i >>> 12) & 63) | 128) << 8) | ((((i >>> 6) & 63) | 128) << 16) | (((i & 63) | 128) << 24);
    }

    public static HashCode n(int i, int i2) {
        int i3 = i ^ i2;
        int i4 = (i3 ^ (i3 >>> 16)) * (-2048144789);
        int i5 = (i4 ^ (i4 >>> 13)) * (-1028477387);
        return HashCode.g(i5 ^ (i5 >>> 16));
    }

    public static int o(byte[] bArr, int i) {
        return Ints.f(bArr[i + 3], bArr[i + 2], bArr[i + 1], bArr[i]);
    }

    public static int p(int i, int i2) {
        return (Integer.rotateLeft(i ^ i2, 13) * 5) - 430675100;
    }

    public static int q(int i) {
        return Integer.rotateLeft(i * (-862048943), 15) * 461845907;
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher a() {
        return new Murmur3_32Hasher(this.a);
    }

    @Override // com.google.common.hash.HashFunction
    public int c() {
        return 32;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Murmur3_32HashFunction) {
            Murmur3_32HashFunction murmur3_32HashFunction = (Murmur3_32HashFunction) obj;
            if (this.a == murmur3_32HashFunction.a && this.b == murmur3_32HashFunction.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.a ^ Murmur3_32HashFunction.class.hashCode();
    }

    public String toString() {
        return "Hashing.murmur3_32(" + this.a + ")";
    }
}
