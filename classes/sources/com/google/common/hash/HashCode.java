package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class HashCode {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class BytesHashCode extends HashCode implements Serializable {
        private static final long serialVersionUID = 0;
        public final byte[] b;

        public BytesHashCode(byte[] bArr) {
            this.b = (byte[]) Preconditions.r(bArr);
        }

        @Override // com.google.common.hash.HashCode
        public byte[] a() {
            return (byte[]) this.b.clone();
        }

        @Override // com.google.common.hash.HashCode
        public int b() {
            byte[] bArr = this.b;
            Preconditions.A(bArr.length >= 4, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", bArr.length);
            byte[] bArr2 = this.b;
            return ((bArr2[3] & 255) << 24) | (bArr2[0] & 255) | ((bArr2[1] & 255) << 8) | ((bArr2[2] & 255) << 16);
        }

        @Override // com.google.common.hash.HashCode
        public long c() {
            byte[] bArr = this.b;
            Preconditions.A(bArr.length >= 8, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", bArr.length);
            return l();
        }

        @Override // com.google.common.hash.HashCode
        public int d() {
            return this.b.length * 8;
        }

        @Override // com.google.common.hash.HashCode
        public boolean e(HashCode hashCode) {
            if (this.b.length != hashCode.i().length) {
                return false;
            }
            boolean z = true;
            int i = 0;
            while (true) {
                byte[] bArr = this.b;
                if (i >= bArr.length) {
                    return z;
                }
                z &= bArr[i] == hashCode.i()[i];
                i++;
            }
        }

        @Override // com.google.common.hash.HashCode
        public byte[] i() {
            return this.b;
        }

        @Override // com.google.common.hash.HashCode
        public void k(byte[] bArr, int i, int i2) {
            System.arraycopy(this.b, 0, bArr, i, i2);
        }

        public long l() {
            long j = this.b[0] & 255;
            for (int i = 1; i < Math.min(this.b.length, 8); i++) {
                j |= (this.b[i] & 255) << (i * 8);
            }
            return j;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class IntHashCode extends HashCode implements Serializable {
        private static final long serialVersionUID = 0;
        public final int b;

        public IntHashCode(int i) {
            this.b = i;
        }

        @Override // com.google.common.hash.HashCode
        public byte[] a() {
            int i = this.b;
            return new byte[]{(byte) i, (byte) (i >> 8), (byte) (i >> 16), (byte) (i >> 24)};
        }

        @Override // com.google.common.hash.HashCode
        public int b() {
            return this.b;
        }

        @Override // com.google.common.hash.HashCode
        public long c() {
            throw new IllegalStateException("this HashCode only has 32 bits; cannot create a long");
        }

        @Override // com.google.common.hash.HashCode
        public int d() {
            return 32;
        }

        @Override // com.google.common.hash.HashCode
        public boolean e(HashCode hashCode) {
            return this.b == hashCode.b();
        }

        @Override // com.google.common.hash.HashCode
        public void k(byte[] bArr, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                bArr[i + i3] = (byte) (this.b >> (i3 * 8));
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class LongHashCode extends HashCode implements Serializable {
        private static final long serialVersionUID = 0;
        public final long b;

        public LongHashCode(long j) {
            this.b = j;
        }

        @Override // com.google.common.hash.HashCode
        public byte[] a() {
            return new byte[]{(byte) this.b, (byte) (r0 >> 8), (byte) (r0 >> 16), (byte) (r0 >> 24), (byte) (r0 >> 32), (byte) (r0 >> 40), (byte) (r0 >> 48), (byte) (r0 >> 56)};
        }

        @Override // com.google.common.hash.HashCode
        public int b() {
            return (int) this.b;
        }

        @Override // com.google.common.hash.HashCode
        public long c() {
            return this.b;
        }

        @Override // com.google.common.hash.HashCode
        public int d() {
            return 64;
        }

        @Override // com.google.common.hash.HashCode
        public boolean e(HashCode hashCode) {
            return this.b == hashCode.c();
        }

        @Override // com.google.common.hash.HashCode
        public void k(byte[] bArr, int i, int i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                bArr[i + i3] = (byte) (this.b >> (i3 * 8));
            }
        }
    }

    public static HashCode f(byte[] bArr) {
        return new BytesHashCode(bArr);
    }

    public static HashCode g(int i) {
        return new IntHashCode(i);
    }

    public static HashCode h(long j) {
        return new LongHashCode(j);
    }

    public abstract byte[] a();

    public abstract int b();

    public abstract long c();

    public abstract int d();

    public abstract boolean e(HashCode hashCode);

    public final boolean equals(Object obj) {
        if (obj instanceof HashCode) {
            HashCode hashCode = (HashCode) obj;
            if (d() == hashCode.d() && e(hashCode)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (d() >= 32) {
            return b();
        }
        byte[] bArrI = i();
        int i = bArrI[0] & 255;
        for (int i2 = 1; i2 < bArrI.length; i2++) {
            i |= (bArrI[i2] & 255) << (i2 * 8);
        }
        return i;
    }

    public byte[] i() {
        return a();
    }

    public int j(byte[] bArr, int i, int i2) {
        int iJ = Ints.j(i2, d() / 8);
        Preconditions.w(i, i + iJ, bArr.length);
        k(bArr, i, iJ);
        return iJ;
    }

    public abstract void k(byte[] bArr, int i, int i2);

    public final String toString() {
        byte[] bArrI = i();
        StringBuilder sb = new StringBuilder(bArrI.length * 2);
        for (byte b : bArrI) {
            char[] cArr = a;
            sb.append(cArr[(b >> 4) & 15]);
            sb.append(cArr[b & 15]);
        }
        return sb.toString();
    }
}
