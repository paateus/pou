package com.google.crypto.tink.jwt;

import com.google.crypto.tink.signature.RsaSsaPssPrivateKey;
import com.google.crypto.tink.util.SecretBigInteger;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class JwtRsaSsaPssPrivateKey extends JwtSignaturePrivateKey {
    public final JwtRsaSsaPssPublicKey a;
    public final RsaSsaPssPrivateKey b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder {
        public Optional a;
        public Optional b;
        public Optional c;
        public Optional d;
        public Optional e;
        public Optional f;
        public Optional g;

        private Builder() {
            this.a = Optional.empty();
            this.b = Optional.empty();
            this.c = Optional.empty();
            this.d = Optional.empty();
            this.e = Optional.empty();
            this.f = Optional.empty();
            this.g = Optional.empty();
        }

        public JwtRsaSsaPssPrivateKey a() throws GeneralSecurityException {
            if (!this.a.isPresent()) {
                av3.a("Cannot build without a RSA SSA PSS public key");
                return null;
            }
            if (!this.c.isPresent() || !this.d.isPresent()) {
                av3.a("Cannot build without prime factors");
                return null;
            }
            if (!this.b.isPresent()) {
                av3.a("Cannot build without private exponent");
                return null;
            }
            if (!this.e.isPresent() || !this.f.isPresent()) {
                av3.a("Cannot build without prime exponents");
                return null;
            }
            if (this.g.isPresent()) {
                return new JwtRsaSsaPssPrivateKey((JwtRsaSsaPssPublicKey) this.a.get(), RsaSsaPssPrivateKey.f().f(((JwtRsaSsaPssPublicKey) this.a.get()).h()).d((SecretBigInteger) this.c.get(), (SecretBigInteger) this.d.get()).e((SecretBigInteger) this.b.get()).c((SecretBigInteger) this.e.get(), (SecretBigInteger) this.f.get()).b((SecretBigInteger) this.g.get()).a());
            }
            av3.a("Cannot build without CRT coefficient");
            return null;
        }

        public Builder b(SecretBigInteger secretBigInteger) {
            this.g = Optional.of(secretBigInteger);
            return this;
        }

        public Builder c(SecretBigInteger secretBigInteger, SecretBigInteger secretBigInteger2) {
            this.e = Optional.of(secretBigInteger);
            this.f = Optional.of(secretBigInteger2);
            return this;
        }

        public Builder d(SecretBigInteger secretBigInteger, SecretBigInteger secretBigInteger2) {
            this.c = Optional.of(secretBigInteger);
            this.d = Optional.of(secretBigInteger2);
            return this;
        }

        public Builder e(SecretBigInteger secretBigInteger) {
            this.b = Optional.of(secretBigInteger);
            return this;
        }

        public Builder f(JwtRsaSsaPssPublicKey jwtRsaSsaPssPublicKey) {
            this.a = Optional.of(jwtRsaSsaPssPublicKey);
            return this;
        }
    }

    public JwtRsaSsaPssPrivateKey(JwtRsaSsaPssPublicKey jwtRsaSsaPssPublicKey, RsaSsaPssPrivateKey rsaSsaPssPrivateKey) {
        this.a = jwtRsaSsaPssPublicKey;
        this.b = rsaSsaPssPrivateKey;
    }

    public static Builder e() {
        return new Builder();
    }

    public SecretBigInteger f() {
        return this.b.g();
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePrivateKey
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public JwtRsaSsaPssParameters b() {
        return this.a.b();
    }

    public SecretBigInteger h() {
        return this.b.i();
    }

    public SecretBigInteger i() {
        return this.b.j();
    }

    public SecretBigInteger j() {
        return this.b.k();
    }

    public SecretBigInteger k() {
        return this.b.l();
    }

    public SecretBigInteger l() {
        return this.b.m();
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePrivateKey
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public JwtRsaSsaPssPublicKey d() {
        return this.a;
    }

    public RsaSsaPssPrivateKey n() {
        return this.b;
    }
}
