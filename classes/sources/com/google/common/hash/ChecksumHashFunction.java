package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.util.zip.Checksum;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class ChecksumHashFunction extends AbstractHashFunction implements Serializable {
    private static final long serialVersionUID = 0;
    public final ImmutableSupplier a;
    public final int b;
    public final String c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class ChecksumHasher extends AbstractByteHasher {
        public final Checksum b;

        public ChecksumHasher(Checksum checksum) {
            this.b = (Checksum) Preconditions.r(checksum);
        }

        @Override // com.google.common.hash.Hasher
        public HashCode i() {
            long value = this.b.getValue();
            return ChecksumHashFunction.this.b == 32 ? HashCode.g((int) value) : HashCode.h(value);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public void l(byte b) {
            this.b.update(b);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public void n(byte[] bArr, int i, int i2) {
            this.b.update(bArr, i, i2);
        }
    }

    public ChecksumHashFunction(ImmutableSupplier immutableSupplier, int i, String str) {
        this.a = (ImmutableSupplier) Preconditions.r(immutableSupplier);
        Preconditions.g(i == 32 || i == 64, "bits (%s) must be either 32 or 64", i);
        this.b = i;
        this.c = (String) Preconditions.r(str);
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher a() {
        return new ChecksumHasher((Checksum) this.a.get());
    }

    @Override // com.google.common.hash.HashFunction
    public int c() {
        return this.b;
    }

    public String toString() {
        return this.c;
    }
}
