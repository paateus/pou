package com.google.crypto.tink.signature;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.util.SecretBigInteger;
import defpackage.av3;
import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class RsaSsaPkcs1PrivateKey extends SignaturePrivateKey {
    public final RsaSsaPkcs1PublicKey a;
    public final SecretBigInteger b;
    public final SecretBigInteger c;
    public final SecretBigInteger d;
    public final SecretBigInteger e;
    public final SecretBigInteger f;
    public final SecretBigInteger g;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder {
        public RsaSsaPkcs1PublicKey a;
        public SecretBigInteger b;
        public SecretBigInteger c;
        public SecretBigInteger d;
        public SecretBigInteger e;
        public SecretBigInteger f;
        public SecretBigInteger g;

        private Builder() {
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
        }

        public RsaSsaPkcs1PrivateKey a() throws GeneralSecurityException {
            RsaSsaPkcs1PublicKey rsaSsaPkcs1PublicKey = this.a;
            if (rsaSsaPkcs1PublicKey == null) {
                av3.a("Cannot build without a RSA SSA PKCS1 public key");
                return null;
            }
            if (this.c == null || this.d == null) {
                av3.a("Cannot build without prime factors");
                return null;
            }
            if (this.b == null) {
                av3.a("Cannot build without private exponent");
                return null;
            }
            if (this.e == null || this.f == null) {
                av3.a("Cannot build without prime exponents");
                return null;
            }
            if (this.g == null) {
                av3.a("Cannot build without CRT coefficient");
                return null;
            }
            BigInteger bigIntegerE = rsaSsaPkcs1PublicKey.b().e();
            BigInteger bigIntegerF = this.a.f();
            BigInteger bigIntegerB = this.c.b(InsecureSecretKeyAccess.a());
            BigInteger bigIntegerB2 = this.d.b(InsecureSecretKeyAccess.a());
            BigInteger bigIntegerB3 = this.b.b(InsecureSecretKeyAccess.a());
            BigInteger bigIntegerB4 = this.e.b(InsecureSecretKeyAccess.a());
            BigInteger bigIntegerB5 = this.f.b(InsecureSecretKeyAccess.a());
            BigInteger bigIntegerB6 = this.g.b(InsecureSecretKeyAccess.a());
            if (!bigIntegerB.isProbablePrime(10)) {
                av3.a("p is not a prime");
                return null;
            }
            if (!bigIntegerB2.isProbablePrime(10)) {
                av3.a("q is not a prime");
                return null;
            }
            if (!bigIntegerB.multiply(bigIntegerB2).equals(bigIntegerF)) {
                av3.a("Prime p times prime q is not equal to the public key's modulus");
                return null;
            }
            BigInteger bigInteger = BigInteger.ONE;
            BigInteger bigIntegerSubtract = bigIntegerB.subtract(bigInteger);
            BigInteger bigIntegerSubtract2 = bigIntegerB2.subtract(bigInteger);
            if (!bigIntegerE.multiply(bigIntegerB3).mod(bigIntegerSubtract.divide(bigIntegerSubtract.gcd(bigIntegerSubtract2)).multiply(bigIntegerSubtract2)).equals(bigInteger)) {
                av3.a("D is invalid.");
                return null;
            }
            if (!bigIntegerE.multiply(bigIntegerB4).mod(bigIntegerSubtract).equals(bigInteger)) {
                av3.a("dP is invalid.");
                return null;
            }
            if (!bigIntegerE.multiply(bigIntegerB5).mod(bigIntegerSubtract2).equals(bigInteger)) {
                av3.a("dQ is invalid.");
                return null;
            }
            if (bigIntegerB2.multiply(bigIntegerB6).mod(bigIntegerB).equals(bigInteger)) {
                return new RsaSsaPkcs1PrivateKey(this.a, this.c, this.d, this.b, this.e, this.f, this.g);
            }
            av3.a("qInv is invalid.");
            return null;
        }

        public Builder b(SecretBigInteger secretBigInteger) {
            this.g = secretBigInteger;
            return this;
        }

        public Builder c(SecretBigInteger secretBigInteger, SecretBigInteger secretBigInteger2) {
            this.e = secretBigInteger;
            this.f = secretBigInteger2;
            return this;
        }

        public Builder d(SecretBigInteger secretBigInteger, SecretBigInteger secretBigInteger2) {
            this.c = secretBigInteger;
            this.d = secretBigInteger2;
            return this;
        }

        public Builder e(SecretBigInteger secretBigInteger) {
            this.b = secretBigInteger;
            return this;
        }

        public Builder f(RsaSsaPkcs1PublicKey rsaSsaPkcs1PublicKey) {
            this.a = rsaSsaPkcs1PublicKey;
            return this;
        }
    }

    public RsaSsaPkcs1PrivateKey(RsaSsaPkcs1PublicKey rsaSsaPkcs1PublicKey, SecretBigInteger secretBigInteger, SecretBigInteger secretBigInteger2, SecretBigInteger secretBigInteger3, SecretBigInteger secretBigInteger4, SecretBigInteger secretBigInteger5, SecretBigInteger secretBigInteger6) {
        this.a = rsaSsaPkcs1PublicKey;
        this.c = secretBigInteger;
        this.d = secretBigInteger2;
        this.b = secretBigInteger3;
        this.e = secretBigInteger4;
        this.f = secretBigInteger5;
        this.g = secretBigInteger6;
    }

    public static Builder f() {
        return new Builder();
    }

    public SecretBigInteger g() {
        return this.g;
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public RsaSsaPkcs1Parameters b() {
        return this.a.b();
    }

    public SecretBigInteger i() {
        return this.e;
    }

    public SecretBigInteger j() {
        return this.f;
    }

    public SecretBigInteger k() {
        return this.c;
    }

    public SecretBigInteger l() {
        return this.d;
    }

    public SecretBigInteger m() {
        return this.b;
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public RsaSsaPkcs1PublicKey e() {
        return this.a;
    }
}
