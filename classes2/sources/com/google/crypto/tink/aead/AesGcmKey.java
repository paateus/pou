package com.google.crypto.tink.aead;

import com.google.crypto.tink.aead.AesGcmParameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class AesGcmKey extends AeadKey {
    public final AesGcmParameters a;
    public final SecretBytes b;
    public final Bytes c;
    public final Integer d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder {
        public AesGcmParameters a;
        public SecretBytes b;
        public Integer c;

        private Builder() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        public AesGcmKey a() throws GeneralSecurityException {
            AesGcmParameters aesGcmParameters = this.a;
            if (aesGcmParameters == null || this.b == null) {
                av3.a("Cannot build without parameters and/or key material");
                return null;
            }
            if (aesGcmParameters.d() != this.b.c()) {
                av3.a("Key size mismatch");
                return null;
            }
            if (this.a.a() && this.c == null) {
                av3.a("Cannot create key without ID requirement with parameters with ID requirement");
                return null;
            }
            if (this.a.a() || this.c == null) {
                return new AesGcmKey(this.a, this.b, b(), this.c);
            }
            av3.a("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }

        public final Bytes b() {
            if (this.a.f() == AesGcmParameters.Variant.d) {
                return OutputPrefixUtil.a;
            }
            if (this.a.f() == AesGcmParameters.Variant.c) {
                return OutputPrefixUtil.a(this.c.intValue());
            }
            if (this.a.f() == AesGcmParameters.Variant.b) {
                return OutputPrefixUtil.b(this.c.intValue());
            }
            i42.a("Unknown AesGcmParameters.Variant: ", this.a.f());
            return null;
        }

        public Builder c(Integer num) {
            this.c = num;
            return this;
        }

        public Builder d(SecretBytes secretBytes) {
            this.b = secretBytes;
            return this;
        }

        public Builder e(AesGcmParameters aesGcmParameters) {
            this.a = aesGcmParameters;
            return this;
        }
    }

    public AesGcmKey(AesGcmParameters aesGcmParameters, SecretBytes secretBytes, Bytes bytes, Integer num) {
        this.a = aesGcmParameters;
        this.b = secretBytes;
        this.c = bytes;
        this.d = num;
    }

    public static Builder e() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.d;
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    public Bytes c() {
        return this.c;
    }

    public SecretBytes f() {
        return this.b;
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public AesGcmParameters b() {
        return this.a;
    }
}
