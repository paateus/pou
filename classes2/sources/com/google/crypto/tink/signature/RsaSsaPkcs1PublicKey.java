package com.google.crypto.tink.signature;

import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.signature.RsaSsaPkcs1Parameters;
import com.google.crypto.tink.util.Bytes;
import defpackage.av3;
import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class RsaSsaPkcs1PublicKey extends SignaturePublicKey {
    public final RsaSsaPkcs1Parameters a;
    public final BigInteger b;
    public final Bytes c;
    public final Integer d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder {
        public RsaSsaPkcs1Parameters a;
        public BigInteger b;
        public Integer c;

        private Builder() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        public RsaSsaPkcs1PublicKey a() throws GeneralSecurityException {
            if (this.a == null) {
                av3.a("Cannot build without parameters");
                return null;
            }
            BigInteger bigInteger = this.b;
            if (bigInteger == null) {
                av3.a("Cannot build without modulus");
                return null;
            }
            int iBitLength = bigInteger.bitLength();
            int iD = this.a.d();
            if (iBitLength != iD) {
                throw new GeneralSecurityException("Got modulus size " + iBitLength + ", but parameters requires modulus size " + iD);
            }
            if (this.a.a() && this.c == null) {
                av3.a("Cannot create key without ID requirement with parameters with ID requirement");
                return null;
            }
            if (this.a.a() || this.c == null) {
                return new RsaSsaPkcs1PublicKey(this.a, this.b, b(), this.c);
            }
            av3.a("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }

        public final Bytes b() {
            if (this.a.f() == RsaSsaPkcs1Parameters.Variant.e) {
                return OutputPrefixUtil.a;
            }
            if (this.a.f() == RsaSsaPkcs1Parameters.Variant.d || this.a.f() == RsaSsaPkcs1Parameters.Variant.c) {
                return OutputPrefixUtil.a(this.c.intValue());
            }
            if (this.a.f() == RsaSsaPkcs1Parameters.Variant.b) {
                return OutputPrefixUtil.b(this.c.intValue());
            }
            i42.a("Unknown RsaSsaPkcs1Parameters.Variant: ", this.a.f());
            return null;
        }

        public Builder c(Integer num) {
            this.c = num;
            return this;
        }

        public Builder d(BigInteger bigInteger) {
            this.b = bigInteger;
            return this;
        }

        public Builder e(RsaSsaPkcs1Parameters rsaSsaPkcs1Parameters) {
            this.a = rsaSsaPkcs1Parameters;
            return this;
        }
    }

    public RsaSsaPkcs1PublicKey(RsaSsaPkcs1Parameters rsaSsaPkcs1Parameters, BigInteger bigInteger, Bytes bytes, Integer num) {
        this.a = rsaSsaPkcs1Parameters;
        this.b = bigInteger;
        this.c = bytes;
        this.d = num;
    }

    public static Builder e() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.d;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public Bytes c() {
        return this.c;
    }

    public BigInteger f() {
        return this.b;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public RsaSsaPkcs1Parameters b() {
        return this.a;
    }
}
