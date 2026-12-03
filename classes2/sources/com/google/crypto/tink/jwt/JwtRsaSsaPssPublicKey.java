package com.google.crypto.tink.jwt;

import com.google.crypto.tink.jwt.JwtRsaSsaPssParameters;
import com.google.crypto.tink.signature.RsaSsaPssParameters;
import com.google.crypto.tink.signature.RsaSsaPssPublicKey;
import com.google.crypto.tink.subtle.Base64;
import defpackage.av3;
import defpackage.i71;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class JwtRsaSsaPssPublicKey extends JwtSignaturePublicKey {
    public final JwtRsaSsaPssParameters a;
    public final RsaSsaPssPublicKey b;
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

        public static RsaSsaPssParameters.HashType c(JwtRsaSsaPssParameters.Algorithm algorithm) throws GeneralSecurityException {
            if (algorithm.equals(JwtRsaSsaPssParameters.Algorithm.b)) {
                return RsaSsaPssParameters.HashType.b;
            }
            if (algorithm == JwtRsaSsaPssParameters.Algorithm.c) {
                return RsaSsaPssParameters.HashType.c;
            }
            if (algorithm == JwtRsaSsaPssParameters.Algorithm.d) {
                return RsaSsaPssParameters.HashType.d;
            }
            i71.a("unknown algorithm ", algorithm);
            return null;
        }

        public static int d(JwtRsaSsaPssParameters.Algorithm algorithm) throws GeneralSecurityException {
            if (algorithm.equals(JwtRsaSsaPssParameters.Algorithm.b)) {
                return 32;
            }
            if (algorithm == JwtRsaSsaPssParameters.Algorithm.c) {
                return 48;
            }
            if (algorithm == JwtRsaSsaPssParameters.Algorithm.d) {
                return 64;
            }
            i71.a("unknown algorithm ", algorithm);
            return 0;
        }

        public JwtRsaSsaPssPublicKey a() throws GeneralSecurityException {
            if (!this.a.isPresent()) {
                av3.a("Cannot build without parameters");
                return null;
            }
            if (!this.b.isPresent()) {
                av3.a("Cannot build without modulus");
                return null;
            }
            RsaSsaPssParameters.HashType hashTypeC = c(((JwtRsaSsaPssParameters) this.a.get()).c());
            RsaSsaPssPublicKey rsaSsaPssPublicKeyA = RsaSsaPssPublicKey.e().e(RsaSsaPssParameters.b().c(((JwtRsaSsaPssParameters) this.a.get()).e()).d(((JwtRsaSsaPssParameters) this.a.get()).f()).f(hashTypeC).b(hashTypeC).e(d(((JwtRsaSsaPssParameters) this.a.get()).c())).g(RsaSsaPssParameters.Variant.e).a()).d((BigInteger) this.b.get()).a();
            if (((JwtRsaSsaPssParameters) this.a.get()).a() && !this.c.isPresent()) {
                av3.a("Cannot create key without ID requirement with parameters with ID requirement");
                return null;
            }
            if (((JwtRsaSsaPssParameters) this.a.get()).a() || !this.c.isPresent()) {
                return new JwtRsaSsaPssPublicKey((JwtRsaSsaPssParameters) this.a.get(), rsaSsaPssPublicKeyA, this.c, b());
            }
            av3.a("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }

        public final Optional b() throws GeneralSecurityException {
            if (((JwtRsaSsaPssParameters) this.a.get()).d().equals(JwtRsaSsaPssParameters.KidStrategy.b)) {
                if (!this.d.isPresent()) {
                    return Optional.of(Base64.j(ByteBuffer.allocate(4).putInt(((Integer) this.c.get()).intValue()).array()));
                }
                av3.a("customKid must not be set for KidStrategy BASE64_ENCODED_KEY_ID");
                return null;
            }
            if (((JwtRsaSsaPssParameters) this.a.get()).d().equals(JwtRsaSsaPssParameters.KidStrategy.d)) {
                if (this.d.isPresent()) {
                    return this.d;
                }
                av3.a("customKid needs to be set for KidStrategy CUSTOM");
                return null;
            }
            if (!((JwtRsaSsaPssParameters) this.a.get()).d().equals(JwtRsaSsaPssParameters.KidStrategy.c)) {
                t72.a("Unknown kid strategy");
                return null;
            }
            if (!this.d.isPresent()) {
                return Optional.empty();
            }
            av3.a("customKid must not be set for KidStrategy IGNORED");
            return null;
        }

        public Builder e(String str) {
            this.d = Optional.of(str);
            return this;
        }

        public Builder f(Integer num) {
            this.c = Optional.of(num);
            return this;
        }

        public Builder g(BigInteger bigInteger) {
            this.b = Optional.of(bigInteger);
            return this;
        }

        public Builder h(JwtRsaSsaPssParameters jwtRsaSsaPssParameters) {
            this.a = Optional.of(jwtRsaSsaPssParameters);
            return this;
        }
    }

    public JwtRsaSsaPssPublicKey(JwtRsaSsaPssParameters jwtRsaSsaPssParameters, RsaSsaPssPublicKey rsaSsaPssPublicKey, Optional optional, Optional optional2) {
        this.a = jwtRsaSsaPssParameters;
        this.b = rsaSsaPssPublicKey;
        this.c = optional;
        this.d = optional2;
    }

    public static Builder d() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return (Integer) this.c.orElse(null);
    }

    public Optional e() {
        return this.d;
    }

    public BigInteger f() {
        return this.b.f();
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePublicKey
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public JwtRsaSsaPssParameters b() {
        return this.a;
    }

    public RsaSsaPssPublicKey h() {
        return this.b;
    }
}
