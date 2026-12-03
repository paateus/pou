package com.google.crypto.tink.signature;

import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class RsaSsaPkcs1Parameters extends SignatureParameters {
    public static final BigInteger e = BigInteger.valueOf(65537);
    public final int a;
    public final BigInteger b;
    public final Variant c;
    public final HashType d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public static final BigInteger e;
        public static final BigInteger f;
        public Integer a;
        public BigInteger b;
        public HashType c;
        public Variant d;

        static {
            BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
            e = bigIntegerValueOf;
            f = bigIntegerValueOf.pow(256);
        }

        private Builder() {
            this.a = null;
            this.b = RsaSsaPkcs1Parameters.e;
            this.c = null;
            this.d = Variant.e;
        }

        public RsaSsaPkcs1Parameters a() throws GeneralSecurityException {
            Integer num = this.a;
            if (num == null) {
                av3.a("key size is not set");
                return null;
            }
            if (this.b == null) {
                av3.a("publicExponent is not set");
                return null;
            }
            if (this.c == null) {
                av3.a("hash type is not set");
                return null;
            }
            if (this.d == null) {
                av3.a("variant is not set");
                return null;
            }
            if (num.intValue() < 2048) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 2048 bits", this.a));
            }
            f(this.b);
            return new RsaSsaPkcs1Parameters(this.a.intValue(), this.b, this.d, this.c);
        }

        public Builder b(HashType hashType) {
            this.c = hashType;
            return this;
        }

        public Builder c(int i) {
            this.a = Integer.valueOf(i);
            return this;
        }

        public Builder d(BigInteger bigInteger) {
            this.b = bigInteger;
            return this;
        }

        public Builder e(Variant variant) {
            this.d = variant;
            return this;
        }

        public final void f(BigInteger bigInteger) throws InvalidAlgorithmParameterException {
            int iCompareTo = bigInteger.compareTo(RsaSsaPkcs1Parameters.e);
            if (iCompareTo == 0) {
                return;
            }
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (bigInteger.mod(e).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (bigInteger.compareTo(f) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class HashType {
        public static final HashType b = new HashType("SHA256");
        public static final HashType c = new HashType("SHA384");
        public static final HashType d = new HashType("SHA512");
        public final String a;

        public HashType(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class Variant {
        public static final Variant b = new Variant("TINK");
        public static final Variant c = new Variant("CRUNCHY");
        public static final Variant d = new Variant("LEGACY");
        public static final Variant e = new Variant("NO_PREFIX");
        public final String a;

        public Variant(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    public RsaSsaPkcs1Parameters(int i, BigInteger bigInteger, Variant variant, HashType hashType) {
        this.a = i;
        this.b = bigInteger;
        this.c = variant;
        this.d = hashType;
    }

    public static Builder b() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.c != Variant.e;
    }

    public HashType c() {
        return this.d;
    }

    public int d() {
        return this.a;
    }

    public BigInteger e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RsaSsaPkcs1Parameters)) {
            return false;
        }
        RsaSsaPkcs1Parameters rsaSsaPkcs1Parameters = (RsaSsaPkcs1Parameters) obj;
        return rsaSsaPkcs1Parameters.d() == d() && Objects.equals(rsaSsaPkcs1Parameters.e(), e()) && rsaSsaPkcs1Parameters.f() == f() && rsaSsaPkcs1Parameters.c() == c();
    }

    public Variant f() {
        return this.c;
    }

    public int hashCode() {
        return Objects.hash(RsaSsaPkcs1Parameters.class, Integer.valueOf(this.a), this.b, this.c, this.d);
    }

    public String toString() {
        return "RSA SSA PKCS1 Parameters (variant: " + this.c + ", hashType: " + this.d + ", publicExponent: " + this.b + ", and " + this.a + "-bit modulus)";
    }
}
