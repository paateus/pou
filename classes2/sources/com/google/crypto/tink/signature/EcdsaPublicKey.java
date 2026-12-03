package com.google.crypto.tink.signature;

import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.signature.EcdsaParameters;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class EcdsaPublicKey extends SignaturePublicKey {
    public final EcdsaParameters a;
    public final ECPoint b;
    public final Bytes c;
    public final Integer d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder {
        public EcdsaParameters a;
        public ECPoint b;
        public Integer c;

        private Builder() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        public EcdsaPublicKey a() throws GeneralSecurityException {
            EcdsaParameters ecdsaParameters = this.a;
            if (ecdsaParameters == null) {
                av3.a("Cannot build without parameters");
                return null;
            }
            ECPoint eCPoint = this.b;
            if (eCPoint == null) {
                av3.a("Cannot build without public point");
                return null;
            }
            EllipticCurvesUtil.b(eCPoint, ecdsaParameters.c().a().getCurve());
            if (this.a.a() && this.c == null) {
                av3.a("Cannot create key without ID requirement with parameters with ID requirement");
                return null;
            }
            if (this.a.a() || this.c == null) {
                return new EcdsaPublicKey(this.a, this.b, b(), this.c);
            }
            av3.a("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }

        public final Bytes b() {
            if (this.a.f() == EcdsaParameters.Variant.e) {
                return OutputPrefixUtil.a;
            }
            if (this.a.f() == EcdsaParameters.Variant.d || this.a.f() == EcdsaParameters.Variant.c) {
                return OutputPrefixUtil.a(this.c.intValue());
            }
            if (this.a.f() == EcdsaParameters.Variant.b) {
                return OutputPrefixUtil.b(this.c.intValue());
            }
            i42.a("Unknown EcdsaParameters.Variant: ", this.a.f());
            return null;
        }

        public Builder c(Integer num) {
            this.c = num;
            return this;
        }

        public Builder d(EcdsaParameters ecdsaParameters) {
            this.a = ecdsaParameters;
            return this;
        }

        public Builder e(ECPoint eCPoint) {
            this.b = eCPoint;
            return this;
        }
    }

    public EcdsaPublicKey(EcdsaParameters ecdsaParameters, ECPoint eCPoint, Bytes bytes, Integer num) {
        this.a = ecdsaParameters;
        this.b = eCPoint;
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

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public Bytes c() {
        return this.c;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public EcdsaParameters b() {
        return this.a;
    }

    public ECPoint g() {
        return this.b;
    }
}
