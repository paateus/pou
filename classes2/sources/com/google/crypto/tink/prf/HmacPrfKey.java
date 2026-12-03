package com.google.crypto.tink.prf;

import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class HmacPrfKey extends PrfKey {
    public final HmacPrfParameters a;
    public final SecretBytes b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public HmacPrfParameters a;
        public SecretBytes b;

        private Builder() {
            this.a = null;
            this.b = null;
        }

        public HmacPrfKey a() throws GeneralSecurityException {
            HmacPrfParameters hmacPrfParameters = this.a;
            if (hmacPrfParameters == null || this.b == null) {
                av3.a("Cannot build without parameters and/or key material");
                return null;
            }
            if (hmacPrfParameters.d() == this.b.c()) {
                return new HmacPrfKey(this.a, this.b);
            }
            av3.a("Key size mismatch");
            return null;
        }

        public Builder b(SecretBytes secretBytes) {
            this.b = secretBytes;
            return this;
        }

        public Builder c(HmacPrfParameters hmacPrfParameters) {
            this.a = hmacPrfParameters;
            return this;
        }
    }

    public HmacPrfKey(HmacPrfParameters hmacPrfParameters, SecretBytes secretBytes) {
        this.a = hmacPrfParameters;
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
    public HmacPrfParameters b() {
        return this.a;
    }
}
