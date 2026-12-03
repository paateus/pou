package com.google.common.hash;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class SipHashFunction extends AbstractHashFunction implements Serializable {
    public static final HashFunction e = new SipHashFunction(2, 4, 506097522914230528L, 1084818905618843912L);
    private static final long serialVersionUID = 0;
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SipHasher extends AbstractStreamingHasher {
        public final int d;
        public final int e;
        public long f;
        public long g;
        public long h;
        public long i;
        public long j;
        public long k;

        public SipHasher(int i, int i2, long j, long j2) {
            super(8);
            this.j = 0L;
            this.k = 0L;
            this.d = i;
            this.e = i2;
            this.f = 8317987319222330741L ^ j;
            this.g = 7237128888997146477L ^ j2;
            this.h = 7816392313619706465L ^ j;
            this.i = 8387220255154660723L ^ j2;
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public HashCode k() {
            long j = this.k ^ (this.j << 56);
            this.k = j;
            q(j);
            this.h ^= 255;
            r(this.e);
            return HashCode.h(((this.f ^ this.g) ^ this.h) ^ this.i);
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public void n(ByteBuffer byteBuffer) {
            this.j += 8;
            q(byteBuffer.getLong());
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public void o(ByteBuffer byteBuffer) {
            this.j += byteBuffer.remaining();
            int i = 0;
            while (byteBuffer.hasRemaining()) {
                this.k ^= (byteBuffer.get() & 255) << i;
                i += 8;
            }
        }

        public final void q(long j) {
            this.i ^= j;
            r(this.d);
            this.f = j ^ this.f;
        }

        public final void r(int i) {
            for (int i2 = 0; i2 < i; i2++) {
                long j = this.f;
                long j2 = this.g;
                this.f = j + j2;
                this.h += this.i;
                this.g = Long.rotateLeft(j2, 13);
                long jRotateLeft = Long.rotateLeft(this.i, 16);
                long j3 = this.g;
                long j4 = this.f;
                this.g = j3 ^ j4;
                this.i = jRotateLeft ^ this.h;
                long jRotateLeft2 = Long.rotateLeft(j4, 32);
                long j5 = this.h;
                long j6 = this.g;
                this.h = j5 + j6;
                this.f = jRotateLeft2 + this.i;
                this.g = Long.rotateLeft(j6, 17);
                long jRotateLeft3 = Long.rotateLeft(this.i, 21);
                long j7 = this.g;
                long j8 = this.h;
                this.g = j7 ^ j8;
                this.i = jRotateLeft3 ^ this.f;
                this.h = Long.rotateLeft(j8, 32);
            }
        }
    }

    public SipHashFunction(int i, int i2, long j, long j2) {
        Preconditions.g(i > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", i);
        Preconditions.g(i2 > 0, "The number of SipRound iterations (d=%s) during Finalization must be positive.", i2);
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher a() {
        return new SipHasher(this.a, this.b, this.c, this.d);
    }

    @Override // com.google.common.hash.HashFunction
    public int c() {
        return 64;
    }

    public boolean equals(Object obj) {
        if (obj instanceof SipHashFunction) {
            SipHashFunction sipHashFunction = (SipHashFunction) obj;
            if (this.a == sipHashFunction.a && this.b == sipHashFunction.b && this.c == sipHashFunction.c && this.d == sipHashFunction.d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (int) ((((SipHashFunction.class.hashCode() ^ this.a) ^ this.b) ^ this.c) ^ this.d);
    }

    public String toString() {
        return "Hashing.sipHash" + this.a + RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED + this.b + "(" + this.c + ", " + this.d + ")";
    }
}
