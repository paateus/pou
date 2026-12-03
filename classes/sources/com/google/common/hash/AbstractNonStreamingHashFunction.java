package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
abstract class AbstractNonStreamingHashFunction extends AbstractHashFunction {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class BufferingHasher extends AbstractHasher {
        public final ExposedByteArrayOutputStream a;

        public BufferingHasher(int i) {
            this.a = new ExposedByteArrayOutputStream(i);
        }

        @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public Hasher b(byte b) throws IOException {
            this.a.write(b);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public Hasher d(byte[] bArr, int i, int i2) throws IOException {
            this.a.write(bArr, i, i2);
            return this;
        }

        @Override // com.google.common.hash.Hasher
        public HashCode i() {
            return AbstractNonStreamingHashFunction.this.d(this.a.a(), 0, this.a.b());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ExposedByteArrayOutputStream extends ByteArrayOutputStream {
        public ExposedByteArrayOutputStream(int i) {
            super(i);
        }

        public byte[] a() {
            return ((ByteArrayOutputStream) this).buf;
        }

        public int b() {
            return ((ByteArrayOutputStream) this).count;
        }
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher a() {
        return e(32);
    }

    public abstract HashCode d(byte[] bArr, int i, int i2);

    public Hasher e(int i) {
        Preconditions.d(i >= 0);
        return new BufferingHasher(i);
    }
}
