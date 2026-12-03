package com.google.crypto.tink.signature;

import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class RsaSsaPssParameters extends SignatureParameters {
    public static final BigInteger g = BigInteger.valueOf(65537);
    public final int a;
    public final BigInteger b;
    public final Variant c;
    public final HashType d;
    public final HashType e;
    public final int f;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public static final BigInteger g;
        public static final BigInteger h;
        public Integer a;
        public BigInteger b;
        public HashType c;
        public HashType d;
        public Integer e;
        public Variant f;

        static {
            BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
            g = bigIntegerValueOf;
            h = bigIntegerValueOf.pow(256);
        }

        private Builder() {
            this.a = null;
            this.b = RsaSsaPssParameters.g;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = Variant.e;
        }

        public RsaSsaPssParameters a() throws GeneralSecurityException {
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
                av3.a("signature hash type is not set");
                return null;
            }
            if (this.d == null) {
                av3.a("mgf1 hash type is not set");
                return null;
            }
            if (this.f == null) {
                av3.a("variant is not set");
                return null;
            }
            if (this.e == null) {
                av3.a("salt length is not set");
                return null;
            }
            if (num.intValue() < 2048) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least %d bits", this.a, 2048));
            }
            if (this.c == this.d) {
                h(this.b);
                return new RsaSsaPssParameters(this.a.intValue(), this.b, this.f, this.c, this.d, this.e.intValue());
            }
            av3.a("MGF1 hash is different from signature hash");
            return null;
        }

        public Builder b(HashType hashType) {
            this.d = hashType;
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

        public Builder e(int i) throws GeneralSecurityException {
            if (i < 0) {
                throw new GeneralSecurityException(String.format("Invalid salt length in bytes %d; salt length must be positive", Integer.valueOf(i)));
            }
            this.e = Integer.valueOf(i);
            return this;
        }

        public Builder f(HashType hashType) {
            this.c = hashType;
            return this;
        }

        public Builder g(Variant variant) {
            this.f = variant;
            return this;
        }

        public final void h(BigInteger bigInteger) throws InvalidAlgorithmParameterException {
            int iCompareTo = bigInteger.compareTo(RsaSsaPssParameters.g);
            if (iCompareTo == 0) {
                return;
            }
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (bigInteger.mod(g).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (bigInteger.compareTo(h) > 0) {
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

    public RsaSsaPssParameters(int i, BigInteger bigInteger, Variant variant, HashType hashType, HashType hashType2, int i2) {
        this.a = i;
        this.b = bigInteger;
        this.c = variant;
        this.d = hashType;
        this.e = hashType2;
        this.f = i2;
    }

    public static Builder b() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.c != Variant.e;
    }

    public HashType c() {
        return this.e;
    }

    public int d() {
        return this.a;
    }

    public BigInteger e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RsaSsaPssParameters)) {
            return false;
        }
        RsaSsaPssParameters rsaSsaPssParameters = (RsaSsaPssParameters) obj;
        return rsaSsaPssParameters.d() == d() && Objects.equals(rsaSsaPssParameters.e(), e()) && rsaSsaPssParameters.h() == h() && rsaSsaPssParameters.g() == g() && rsaSsaPssParameters.c() == c() && rsaSsaPssParameters.f() == f();
    }

    public int f() {
        return this.f;
    }

    public HashType g() {
        return this.d;
    }

    public Variant h() {
        return this.c;
    }

    public int hashCode() {
        return Objects.hash(RsaSsaPssParameters.class, Integer.valueOf(this.a), this.b, this.c, this.d, this.e, Integer.valueOf(this.f));
    }

    public String toString() {
        return "RSA SSA PSS Parameters (variant: " + this.c + ", signature hashType: " + this.d + ", mgf1 hashType: " + this.e + ", saltLengthBytes: " + this.f + ", publicExponent: " + this.b + ", and " + this.a + "-bit modulus)";
    }
}
