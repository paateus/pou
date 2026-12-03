package com.google.crypto.tink.signature;

import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.signature.SlhDsaParameters;
import com.google.crypto.tink.util.Bytes;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class SlhDsaPublicKey extends SignaturePublicKey {
    public final SlhDsaParameters a;
    public final Bytes b;
    public final Bytes c;
    public final Integer d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder {
        public SlhDsaParameters a;
        public Bytes b;
        public Integer c;

        private Builder() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        public SlhDsaPublicKey a() throws GeneralSecurityException {
            SlhDsaParameters slhDsaParameters = this.a;
            if (slhDsaParameters == null) {
                av3.a("Cannot build without parameters");
                return null;
            }
            if (slhDsaParameters.f() == SlhDsaParameters.Variant.c && this.c != null) {
                av3.a("IdRequirement must be null for variant NO_PREFIX");
                return null;
            }
            if (this.a.f() == SlhDsaParameters.Variant.b && this.c == null) {
                av3.a("Id requirement missing for parameters' variant TINK");
                return null;
            }
            if (this.b == null) {
                av3.a("Cannot build without public key bytes");
                return null;
            }
            if (this.a.c() != SlhDsaParameters.HashType.b) {
                throw new GeneralSecurityException("Unknown SLH-DSA hash type option " + this.a.c() + "; only SHA2 is currently supported");
            }
            if (this.a.d() != 64) {
                throw new GeneralSecurityException("Unknown SLH-DSA private key size " + this.a.d() + "; only security level 128 (private key size 64) is currently supported");
            }
            if (this.a.e() != SlhDsaParameters.SignatureType.c) {
                throw new GeneralSecurityException("Unknown SLH-DSA signature type " + this.a.e() + "; only \"S\" (SMALL_SIGNATURE) is currently supported");
            }
            if (this.b.c() == 32) {
                return new SlhDsaPublicKey(this.a, this.b, b(), this.c);
            }
            throw new GeneralSecurityException("Incorrect public key size for SLH-DSA-SHA2-128S: should be 32, but was " + this.b.c());
        }

        public final Bytes b() {
            if (this.a.f() == SlhDsaParameters.Variant.c) {
                return OutputPrefixUtil.a;
            }
            if (this.a.f() == SlhDsaParameters.Variant.b) {
                return OutputPrefixUtil.b(this.c.intValue());
            }
            i42.a("Unknown SlhDsaParameters.Variant: ", this.a.f());
            return null;
        }

        public Builder c(Integer num) {
            this.c = num;
            return this;
        }

        public Builder d(SlhDsaParameters slhDsaParameters) {
            this.a = slhDsaParameters;
            return this;
        }

        public Builder e(Bytes bytes) {
            this.b = bytes;
            return this;
        }
    }

    public SlhDsaPublicKey(SlhDsaParameters slhDsaParameters, Bytes bytes, Bytes bytes2, Integer num) {
        this.a = slhDsaParameters;
        this.b = bytes;
        this.c = bytes2;
        this.d = num;
    }

    public static Builder e() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.d;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public Bytes c() {
        return this.c;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public SlhDsaParameters b() {
        return this.a;
    }

    public Bytes g() {
        return this.b;
    }
}
