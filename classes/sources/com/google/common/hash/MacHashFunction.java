package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import defpackage.jr3;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
final class MacHashFunction extends AbstractHashFunction {
    public final Mac a;
    public final Key b;
    public final String c;
    public final int d;
    public final boolean e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class MacHasher extends AbstractByteHasher {
        public final Mac b;
        public boolean c;

        public MacHasher(Mac mac) {
            this.b = mac;
        }

        @Override // com.google.common.hash.Hasher
        public HashCode i() {
            o();
            this.c = true;
            return HashCode.f(this.b.doFinal());
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public void l(byte b) throws IllegalStateException {
            o();
            this.b.update(b);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public void m(byte[] bArr) throws IllegalStateException {
            o();
            this.b.update(bArr);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        public void n(byte[] bArr, int i, int i2) throws IllegalStateException {
            o();
            this.b.update(bArr, i, i2);
        }

        public final void o() {
            Preconditions.y(!this.c, "Cannot re-use a Hasher after calling hash() on it");
        }
    }

    public static Mac d(String str, Key key) throws NoSuchAlgorithmException, InvalidKeyException {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(key);
            return mac;
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException e2) {
            jr3.a(e2);
            return null;
        }
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher a() {
        if (this.e) {
            try {
                return new MacHasher((Mac) this.a.clone());
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new MacHasher(d(this.a.getAlgorithm(), this.b));
    }

    @Override // com.google.common.hash.HashFunction
    public int c() {
        return this.d;
    }

    public String toString() {
        return this.c;
    }
}
