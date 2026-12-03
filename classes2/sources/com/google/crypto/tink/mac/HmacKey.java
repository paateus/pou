package com.google.crypto.tink.mac;

import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.mac.HmacParameters;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class HmacKey extends MacKey {
    public final HmacParameters a;
    public final SecretBytes b;
    public final Bytes c;
    public final Integer d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder {
        public HmacParameters a;
        public SecretBytes b;
        public Integer c;

        private Builder() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        public HmacKey a() throws GeneralSecurityException {
            HmacParameters hmacParameters = this.a;
            if (hmacParameters == null || this.b == null) {
                av3.a("Cannot build without parameters and/or key material");
                return null;
            }
            if (hmacParameters.e() != this.b.c()) {
                av3.a("Key size mismatch");
                return null;
            }
            if (this.a.a() && this.c == null) {
                av3.a("Cannot create key without ID requirement with parameters with ID requirement");
                return null;
            }
            if (this.a.a() || this.c == null) {
                return new HmacKey(this.a, this.b, b(), this.c);
            }
            av3.a("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }

        public final Bytes b() {
            if (this.a.g() == HmacParameters.Variant.e) {
                return OutputPrefixUtil.a;
            }
            if (this.a.g() == HmacParameters.Variant.d || this.a.g() == HmacParameters.Variant.c) {
                return OutputPrefixUtil.a(this.c.intValue());
            }
            if (this.a.g() == HmacParameters.Variant.b) {
                return OutputPrefixUtil.b(this.c.intValue());
            }
            i42.a("Unknown HmacParameters.Variant: ", this.a.g());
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

        public Builder e(HmacParameters hmacParameters) {
            this.a = hmacParameters;
            return this;
        }
    }

    public HmacKey(HmacParameters hmacParameters, SecretBytes secretBytes, Bytes bytes, Integer num) {
        this.a = hmacParameters;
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

    @Override // com.google.crypto.tink.mac.MacKey
    public Bytes c() {
        return this.c;
    }

    public SecretBytes f() {
        return this.b;
    }

    @Override // com.google.crypto.tink.mac.MacKey
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public HmacParameters b() {
        return this.a;
    }
}
