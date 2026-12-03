package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.AesCtrHmacAeadParameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesCtrHmacAeadKey extends AeadKey {
    public final AesCtrHmacAeadParameters a;
    public final SecretBytes b;
    public final SecretBytes c;
    public final Bytes d;
    public final Integer e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder {
        public AesCtrHmacAeadParameters a;
        public SecretBytes b;
        public SecretBytes c;
        public Integer d;

        private Builder() {
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
        }

        public AesCtrHmacAeadKey a() throws GeneralSecurityException {
            AesCtrHmacAeadParameters aesCtrHmacAeadParameters = this.a;
            if (aesCtrHmacAeadParameters == null) {
                av3.a("Cannot build without parameters");
                return null;
            }
            if (this.b == null || this.c == null) {
                av3.a("Cannot build without key material");
                return null;
            }
            if (aesCtrHmacAeadParameters.c() != this.b.c()) {
                av3.a("AES key size mismatch");
                return null;
            }
            if (this.a.e() != this.c.c()) {
                av3.a("HMAC key size mismatch");
                return null;
            }
            if (this.a.a() && this.d == null) {
                av3.a("Cannot create key without ID requirement with parameters with ID requirement");
                return null;
            }
            if (this.a.a() || this.d == null) {
                return new AesCtrHmacAeadKey(this.a, this.b, this.c, b(), this.d);
            }
            av3.a("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }

        public final Bytes b() {
            if (this.a.h() == AesCtrHmacAeadParameters.Variant.d) {
                return OutputPrefixUtil.a;
            }
            if (this.a.h() == AesCtrHmacAeadParameters.Variant.c) {
                return OutputPrefixUtil.a(this.d.intValue());
            }
            if (this.a.h() == AesCtrHmacAeadParameters.Variant.b) {
                return OutputPrefixUtil.b(this.d.intValue());
            }
            i42.a("Unknown AesCtrHmacAeadParameters.Variant: ", this.a.h());
            return null;
        }

        public Builder c(SecretBytes secretBytes) {
            this.b = secretBytes;
            return this;
        }

        public Builder d(SecretBytes secretBytes) {
            this.c = secretBytes;
            return this;
        }

        public Builder e(Integer num) {
            this.d = num;
            return this;
        }

        public Builder f(AesCtrHmacAeadParameters aesCtrHmacAeadParameters) {
            this.a = aesCtrHmacAeadParameters;
            return this;
        }
    }

    public AesCtrHmacAeadKey(AesCtrHmacAeadParameters aesCtrHmacAeadParameters, SecretBytes secretBytes, SecretBytes secretBytes2, Bytes bytes, Integer num) {
        this.a = aesCtrHmacAeadParameters;
        this.b = secretBytes;
        this.c = secretBytes2;
        this.d = bytes;
        this.e = num;
    }

    public static Builder e() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.e;
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    public Bytes c() {
        return this.d;
    }

    public SecretBytes f() {
        return this.b;
    }

    public SecretBytes g() {
        return this.c;
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public AesCtrHmacAeadParameters b() {
        return this.a;
    }
}
