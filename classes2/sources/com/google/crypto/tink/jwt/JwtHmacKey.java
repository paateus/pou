package com.google.crypto.tink.jwt;

import com.google.crypto.tink.jwt.JwtHmacParameters;
import com.google.crypto.tink.subtle.Base64;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class JwtHmacKey extends JwtMacKey {
    public final JwtHmacParameters a;
    public final SecretBytes b;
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

        public JwtHmacKey a() throws GeneralSecurityException {
            if (!this.a.isPresent()) {
                av3.a("Parameters are required");
                return null;
            }
            if (!this.b.isPresent()) {
                av3.a("KeyBytes are required");
                return null;
            }
            if (((JwtHmacParameters) this.a.get()).d() != ((SecretBytes) this.b.get()).c()) {
                av3.a("Key size mismatch");
                return null;
            }
            if (((JwtHmacParameters) this.a.get()).a() && !this.c.isPresent()) {
                av3.a("Cannot create key without ID requirement with parameters with ID requirement");
                return null;
            }
            if (((JwtHmacParameters) this.a.get()).a() || !this.c.isPresent()) {
                return new JwtHmacKey((JwtHmacParameters) this.a.get(), (SecretBytes) this.b.get(), this.c, b());
            }
            av3.a("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }

        public final Optional b() throws GeneralSecurityException {
            if (((JwtHmacParameters) this.a.get()).e().equals(JwtHmacParameters.KidStrategy.b)) {
                byte[] bArrArray = ByteBuffer.allocate(4).putInt(((Integer) this.c.get()).intValue()).array();
                if (!this.d.isPresent()) {
                    return Optional.of(Base64.j(bArrArray));
                }
                av3.a("customKid must not be set for KidStrategy BASE64_ENCODED_KEY_ID");
                return null;
            }
            if (((JwtHmacParameters) this.a.get()).e().equals(JwtHmacParameters.KidStrategy.d)) {
                if (this.d.isPresent()) {
                    return this.d;
                }
                av3.a("customKid needs to be set for KidStrategy CUSTOM");
                return null;
            }
            if (!((JwtHmacParameters) this.a.get()).e().equals(JwtHmacParameters.KidStrategy.c)) {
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

        public Builder d(int i) {
            this.c = Optional.of(Integer.valueOf(i));
            return this;
        }

        public Builder e(SecretBytes secretBytes) {
            this.b = Optional.of(secretBytes);
            return this;
        }

        public Builder f(JwtHmacParameters jwtHmacParameters) {
            this.a = Optional.of(jwtHmacParameters);
            return this;
        }
    }

    public JwtHmacKey(JwtHmacParameters jwtHmacParameters, SecretBytes secretBytes, Optional optional, Optional optional2) {
        this.a = jwtHmacParameters;
        this.b = secretBytes;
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

    public SecretBytes e() {
        return this.b;
    }

    public Optional f() {
        return this.d;
    }

    @Override // com.google.crypto.tink.jwt.JwtMacKey
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public JwtHmacParameters b() {
        return this.a;
    }
}
