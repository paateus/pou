package com.google.crypto.tink.jwt;

import com.google.crypto.tink.jwt.JwtEcdsaParameters;
import com.google.crypto.tink.signature.EcdsaParameters;
import com.google.crypto.tink.signature.EcdsaPublicKey;
import com.google.crypto.tink.subtle.Base64;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import defpackage.i71;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class JwtEcdsaPublicKey extends JwtSignaturePublicKey {
    public final JwtEcdsaParameters a;
    public final EcdsaPublicKey b;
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

        public static EcdsaParameters.CurveType c(JwtEcdsaParameters jwtEcdsaParameters) throws GeneralSecurityException {
            if (jwtEcdsaParameters.c().equals(JwtEcdsaParameters.Algorithm.c)) {
                return EcdsaParameters.CurveType.c;
            }
            if (jwtEcdsaParameters.c().equals(JwtEcdsaParameters.Algorithm.d)) {
                return EcdsaParameters.CurveType.d;
            }
            if (jwtEcdsaParameters.c().equals(JwtEcdsaParameters.Algorithm.e)) {
                return EcdsaParameters.CurveType.e;
            }
            i71.a("unknown algorithm in parameters: ", jwtEcdsaParameters);
            return null;
        }

        public static EcdsaParameters.HashType d(JwtEcdsaParameters jwtEcdsaParameters) throws GeneralSecurityException {
            if (jwtEcdsaParameters.c().equals(JwtEcdsaParameters.Algorithm.c)) {
                return EcdsaParameters.HashType.b;
            }
            if (jwtEcdsaParameters.c().equals(JwtEcdsaParameters.Algorithm.d)) {
                return EcdsaParameters.HashType.c;
            }
            if (jwtEcdsaParameters.c().equals(JwtEcdsaParameters.Algorithm.e)) {
                return EcdsaParameters.HashType.d;
            }
            i71.a("unknown algorithm in parameters: ", jwtEcdsaParameters);
            return null;
        }

        public JwtEcdsaPublicKey a() throws GeneralSecurityException {
            if (!this.a.isPresent()) {
                av3.a("Cannot build without parameters");
                return null;
            }
            if (!this.b.isPresent()) {
                av3.a("Cannot build without public point");
                return null;
            }
            if (((JwtEcdsaParameters) this.a.get()).a() && !this.c.isPresent()) {
                av3.a("Cannot create key without ID requirement with parameters with ID requirement");
                return null;
            }
            if (!((JwtEcdsaParameters) this.a.get()).a() && this.c.isPresent()) {
                av3.a("Cannot create key with ID requirement with parameters without ID requirement");
                return null;
            }
            return new JwtEcdsaPublicKey((JwtEcdsaParameters) this.a.get(), EcdsaPublicKey.e().d(EcdsaParameters.b().d(EcdsaParameters.SignatureEncoding.b).b(c((JwtEcdsaParameters) this.a.get())).c(d((JwtEcdsaParameters) this.a.get())).a()).e((ECPoint) this.b.get()).a(), b(), this.c);
        }

        public final Optional b() throws GeneralSecurityException {
            if (((JwtEcdsaParameters) this.a.get()).d().equals(JwtEcdsaParameters.KidStrategy.b)) {
                if (!this.d.isPresent()) {
                    return Optional.of(Base64.j(ByteBuffer.allocate(4).putInt(((Integer) this.c.get()).intValue()).array()));
                }
                av3.a("customKid must not be set for KidStrategy BASE64_ENCODED_KEY_ID");
                return null;
            }
            if (((JwtEcdsaParameters) this.a.get()).d().equals(JwtEcdsaParameters.KidStrategy.d)) {
                if (this.d.isPresent()) {
                    return this.d;
                }
                av3.a("customKid needs to be set for KidStrategy CUSTOM");
                return null;
            }
            if (!((JwtEcdsaParameters) this.a.get()).d().equals(JwtEcdsaParameters.KidStrategy.c)) {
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

        public Builder g(JwtEcdsaParameters jwtEcdsaParameters) {
            this.a = Optional.of(jwtEcdsaParameters);
            return this;
        }

        public Builder h(ECPoint eCPoint) {
            this.b = Optional.of(eCPoint);
            return this;
        }
    }

    public JwtEcdsaPublicKey(JwtEcdsaParameters jwtEcdsaParameters, EcdsaPublicKey ecdsaPublicKey, Optional optional, Optional optional2) {
        this.a = jwtEcdsaParameters;
        this.b = ecdsaPublicKey;
        this.c = optional;
        this.d = optional2;
    }

    public static Builder d() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return (Integer) this.d.orElse(null);
    }

    public EcdsaPublicKey e() {
        return this.b;
    }

    public Optional f() {
        return this.c;
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePublicKey
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public JwtEcdsaParameters b() {
        return this.a;
    }

    public ECPoint h() {
        return this.b.g();
    }
}
