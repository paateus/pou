package com.google.crypto.tink.jwt;

import com.google.crypto.tink.jwt.JwtRsaSsaPkcs1Parameters;
import com.google.crypto.tink.signature.RsaSsaPkcs1Parameters;
import com.google.crypto.tink.signature.RsaSsaPkcs1PublicKey;
import com.google.crypto.tink.subtle.Base64;
import defpackage.av3;
import defpackage.i71;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class JwtRsaSsaPkcs1PublicKey extends JwtSignaturePublicKey {
    public final JwtRsaSsaPkcs1Parameters a;
    public final RsaSsaPkcs1PublicKey b;
    public final Optional c;
    public final Optional d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder {
        public Optional a;
        public Optional b;
        public Optional c;
        public Optional d;

        private Builder() {
            this.a = Optional.empty();
            this.b = Optional.empty();
            this.c = Optional.empty();
            this.d = Optional.empty();
        }

        public JwtRsaSsaPkcs1PublicKey a() throws GeneralSecurityException {
            if (!this.a.isPresent()) {
                av3.a("Cannot build without parameters");
                return null;
            }
            if (!this.b.isPresent()) {
                av3.a("Cannot build without modulus");
                return null;
            }
            RsaSsaPkcs1PublicKey rsaSsaPkcs1PublicKeyK = JwtRsaSsaPkcs1PublicKey.k((JwtRsaSsaPkcs1Parameters) this.a.get(), (BigInteger) this.b.get());
            if (((JwtRsaSsaPkcs1Parameters) this.a.get()).a() && !this.c.isPresent()) {
                av3.a("Cannot create key without ID requirement with parameters with ID requirement");
                return null;
            }
            if (((JwtRsaSsaPkcs1Parameters) this.a.get()).a() || !this.c.isPresent()) {
                return new JwtRsaSsaPkcs1PublicKey((JwtRsaSsaPkcs1Parameters) this.a.get(), rsaSsaPkcs1PublicKeyK, this.c, b());
            }
            av3.a("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }

        public final Optional b() throws GeneralSecurityException {
            if (((JwtRsaSsaPkcs1Parameters) this.a.get()).d().equals(JwtRsaSsaPkcs1Parameters.KidStrategy.b)) {
                if (!this.d.isPresent()) {
                    return Optional.of(Base64.j(ByteBuffer.allocate(4).putInt(((Integer) this.c.get()).intValue()).array()));
                }
                av3.a("customKid must not be set for KidStrategy BASE64_ENCODED_KEY_ID");
                return null;
            }
            if (((JwtRsaSsaPkcs1Parameters) this.a.get()).d().equals(JwtRsaSsaPkcs1Parameters.KidStrategy.d)) {
                if (this.d.isPresent()) {
                    return this.d;
                }
                av3.a("customKid needs to be set for KidStrategy CUSTOM");
                return null;
            }
            if (!((JwtRsaSsaPkcs1Parameters) this.a.get()).d().equals(JwtRsaSsaPkcs1Parameters.KidStrategy.c)) {
                t72.a("Unknown kid strategy");
                return null;
            }
            if (!this.d.isPresent()) {
                return Optional.empty();
            }
            av3.a("customKid must not be set for KidStrategy IGNORED");
            return null;
        }

        public Builder c(String str) {
            this.d = Optional.of(str);
            return this;
        }

        public Builder d(Integer num) {
            this.c = Optional.of(num);
            return this;
        }

        public Builder e(BigInteger bigInteger) {
            this.b = Optional.of(bigInteger);
            return this;
        }

        public Builder f(JwtRsaSsaPkcs1Parameters jwtRsaSsaPkcs1Parameters) {
            this.a = Optional.of(jwtRsaSsaPkcs1Parameters);
            return this;
        }
    }

    public JwtRsaSsaPkcs1PublicKey(JwtRsaSsaPkcs1Parameters jwtRsaSsaPkcs1Parameters, RsaSsaPkcs1PublicKey rsaSsaPkcs1PublicKey, Optional optional, Optional optional2) {
        this.a = jwtRsaSsaPkcs1Parameters;
        this.b = rsaSsaPkcs1PublicKey;
        this.c = optional;
        this.d = optional2;
    }

    public static Builder e() {
        return new Builder();
    }

    public static RsaSsaPkcs1Parameters.HashType f(JwtRsaSsaPkcs1Parameters.Algorithm algorithm) throws GeneralSecurityException {
        if (algorithm.equals(JwtRsaSsaPkcs1Parameters.Algorithm.b)) {
            return RsaSsaPkcs1Parameters.HashType.b;
        }
        if (algorithm == JwtRsaSsaPkcs1Parameters.Algorithm.c) {
            return RsaSsaPkcs1Parameters.HashType.c;
        }
        if (algorithm == JwtRsaSsaPkcs1Parameters.Algorithm.d) {
            return RsaSsaPkcs1Parameters.HashType.d;
        }
        i71.a("unknown algorithm ", algorithm);
        return null;
    }

    public static RsaSsaPkcs1PublicKey k(JwtRsaSsaPkcs1Parameters jwtRsaSsaPkcs1Parameters, BigInteger bigInteger) throws GeneralSecurityException {
        return RsaSsaPkcs1PublicKey.e().e(RsaSsaPkcs1Parameters.b().c(jwtRsaSsaPkcs1Parameters.e()).d(jwtRsaSsaPkcs1Parameters.f()).b(f(jwtRsaSsaPkcs1Parameters.c())).e(RsaSsaPkcs1Parameters.Variant.e).a()).d(bigInteger).a();
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return (Integer) this.c.orElse(null);
    }

    public Optional g() {
        return this.d;
    }

    public BigInteger h() {
        return this.b.f();
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePublicKey
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public JwtRsaSsaPkcs1Parameters b() {
        return this.a;
    }

    public RsaSsaPkcs1PublicKey j() {
        return this.b;
    }
}
