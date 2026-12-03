package com.google.crypto.tink.prf;

import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class HkdfPrfKey extends PrfKey {
    public final HkdfPrfParameters a;
    public final SecretBytes b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public HkdfPrfParameters a;
        public SecretBytes b;

        private Builder() {
            this.a = null;
            this.b = null;
        }

        public HkdfPrfKey a() throws GeneralSecurityException {
            HkdfPrfParameters hkdfPrfParameters = this.a;
            if (hkdfPrfParameters == null || this.b == null) {
                av3.a("Cannot build without parameters and/or key material");
                return null;
            }
            if (hkdfPrfParameters.d() == this.b.c()) {
                return new HkdfPrfKey(this.a, this.b);
            }
            av3.a("Key size mismatch");
            return null;
        }

        public Builder b(SecretBytes secretBytes) {
            this.b = secretBytes;
            return this;
        }

        public Builder c(HkdfPrfParameters hkdfPrfParameters) {
            this.a = hkdfPrfParameters;
            return this;
        }
    }

    public HkdfPrfKey(HkdfPrfParameters hkdfPrfParameters, SecretBytes secretBytes) {
        this.a = hkdfPrfParameters;
        this.b = secretBytes;
    }

    public static Builder d() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return null;
    }

    public SecretBytes e() {
        return this.b;
    }

    @Override // com.google.crypto.tink.prf.PrfKey
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public HkdfPrfParameters b() {
        return this.a;
    }
}
