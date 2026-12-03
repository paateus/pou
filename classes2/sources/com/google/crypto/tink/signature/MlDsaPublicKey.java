package com.google.crypto.tink.signature;

import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.signature.MlDsaParameters;
import com.google.crypto.tink.util.Bytes;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class MlDsaPublicKey extends SignaturePublicKey {
    public final MlDsaParameters a;
    public final Bytes b;
    public final Bytes c;
    public final Integer d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder {
        public MlDsaParameters a;
        public Bytes b;
        public Integer c;

        private Builder() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        public MlDsaPublicKey a() throws GeneralSecurityException {
            MlDsaParameters mlDsaParameters = this.a;
            if (mlDsaParameters == null) {
                av3.a("Cannot build without parameters");
                return null;
            }
            if (mlDsaParameters.d() == MlDsaParameters.Variant.c && this.c != null) {
                av3.a("Id requirement present for parameters' variant NO_PREFIX");
                return null;
            }
            if (this.a.d() == MlDsaParameters.Variant.b && this.c == null) {
                av3.a("Id requirement missing for parameters' variant TINK");
                return null;
            }
            if (this.b == null) {
                av3.a("Cannot build without public key bytes");
                return null;
            }
            if (this.a.c() != MlDsaParameters.MlDsaInstance.b) {
                av3.a("Unknown ML-DSA instance; only ML-DSA-65 is currently supported");
                return null;
            }
            if (this.b.c() == 1952) {
                return new MlDsaPublicKey(this.a, this.b, b(), this.c);
            }
            av3.a("Incorrect public key size for ML-DSA-65");
            return null;
        }

        public final Bytes b() {
            if (this.a.d() == MlDsaParameters.Variant.c) {
                return OutputPrefixUtil.a;
            }
            if (this.a.d() == MlDsaParameters.Variant.b) {
                return OutputPrefixUtil.b(this.c.intValue());
            }
            i42.a("Unknown MlDsaParameters.Variant: ", this.a.d());
            return null;
        }

        public Builder c(Integer num) {
            this.c = num;
            return this;
        }

        public Builder d(MlDsaParameters mlDsaParameters) {
            this.a = mlDsaParameters;
            return this;
        }

        public Builder e(Bytes bytes) {
            this.b = bytes;
            return this;
        }
    }

    public MlDsaPublicKey(MlDsaParameters mlDsaParameters, Bytes bytes, Bytes bytes2, Integer num) {
        this.a = mlDsaParameters;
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
    public MlDsaParameters b() {
        return this.a;
    }

    public Bytes g() {
        return this.b;
    }
}
