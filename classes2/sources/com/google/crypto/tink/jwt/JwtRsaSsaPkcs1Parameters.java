package com.google.crypto.tink.jwt;

import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class JwtRsaSsaPkcs1Parameters extends JwtSignatureParameters {
    public static final BigInteger e = BigInteger.valueOf(65537);
    public final int a;
    public final BigInteger b;
    public final KidStrategy c;
    public final Algorithm d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class Algorithm {
        public static final Algorithm b = new Algorithm("RS256");
        public static final Algorithm c = new Algorithm("RS384");
        public static final Algorithm d = new Algorithm("RS512");
        public final String a;

        public Algorithm(String str) {
            this.a = str;
        }

        public String a() {
            return this.a;
        }

        public String toString() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public static final BigInteger e;
        public static final BigInteger f;
        public Optional a;
        public Optional b;
        public Optional c;
        public Optional d;

        static {
            BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
            e = bigIntegerValueOf;
            f = bigIntegerValueOf.pow(256);
        }

        private Builder() {
            this.a = Optional.empty();
            this.b = Optional.of(JwtRsaSsaPkcs1Parameters.e);
            this.c = Optional.empty();
            this.d = Optional.empty();
        }

        public JwtRsaSsaPkcs1Parameters a() throws GeneralSecurityException {
            if (!this.a.isPresent()) {
                av3.a("key size is not set");
                return null;
            }
            if (!this.b.isPresent()) {
                av3.a("publicExponent is not set");
                return null;
            }
            if (!this.d.isPresent()) {
                av3.a("Algorithm must be set");
                return null;
            }
            if (!this.c.isPresent()) {
                av3.a("KidStrategy must be set");
                return null;
            }
            if (((Integer) this.a.get()).intValue() < 2048) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid modulus size in bits %d; must be at least 2048 bits", this.a.get()));
            }
            f((BigInteger) this.b.get());
            return new JwtRsaSsaPkcs1Parameters(((Integer) this.a.get()).intValue(), (BigInteger) this.b.get(), (KidStrategy) this.c.get(), (Algorithm) this.d.get());
        }

        public Builder b(Algorithm algorithm) {
            this.d = Optional.of(algorithm);
            return this;
        }

        public Builder c(KidStrategy kidStrategy) {
            this.c = Optional.of(kidStrategy);
            return this;
        }

        public Builder d(int i) {
            this.a = Optional.of(Integer.valueOf(i));
            return this;
        }

        public Builder e(BigInteger bigInteger) {
            this.b = Optional.of(bigInteger);
            return this;
        }

        public final void f(BigInteger bigInteger) throws InvalidAlgorithmParameterException {
            int iCompareTo = bigInteger.compareTo(JwtRsaSsaPkcs1Parameters.e);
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
    public static final class KidStrategy {
        public static final KidStrategy b = new KidStrategy("BASE64_ENCODED_KEY_ID");
        public static final KidStrategy c = new KidStrategy("IGNORED");
        public static final KidStrategy d = new KidStrategy("CUSTOM");
        public final String a;

        public KidStrategy(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    public JwtRsaSsaPkcs1Parameters(int i, BigInteger bigInteger, KidStrategy kidStrategy, Algorithm algorithm) {
        this.a = i;
        this.b = bigInteger;
        this.c = kidStrategy;
        this.d = algorithm;
    }

    public static Builder b() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.c.equals(KidStrategy.b);
    }

    public Algorithm c() {
        return this.d;
    }

    public KidStrategy d() {
        return this.c;
    }

    public int e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JwtRsaSsaPkcs1Parameters)) {
            return false;
        }
        JwtRsaSsaPkcs1Parameters jwtRsaSsaPkcs1Parameters = (JwtRsaSsaPkcs1Parameters) obj;
        return jwtRsaSsaPkcs1Parameters.e() == e() && Objects.equals(jwtRsaSsaPkcs1Parameters.f(), f()) && jwtRsaSsaPkcs1Parameters.c.equals(this.c) && jwtRsaSsaPkcs1Parameters.d.equals(this.d);
    }

    public BigInteger f() {
        return this.b;
    }

    public int hashCode() {
        return Objects.hash(JwtRsaSsaPkcs1Parameters.class, Integer.valueOf(this.a), this.b, this.c, this.d);
    }

    public String toString() {
        return "JWT RSA SSA PKCS1 Parameters (kidStrategy: " + this.c + ", algorithm " + this.d + ", publicExponent: " + this.b + ", and " + this.a + "-bit modulus)";
    }
}
