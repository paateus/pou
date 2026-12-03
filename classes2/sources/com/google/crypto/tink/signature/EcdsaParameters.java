package com.google.crypto.tink.signature;

import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class EcdsaParameters extends SignatureParameters {
    public final SignatureEncoding a;
    public final CurveType b;
    public final HashType c;
    public final Variant d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public SignatureEncoding a;
        public CurveType b;
        public HashType c;
        public Variant d;

        private Builder() {
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = Variant.e;
        }

        public EcdsaParameters a() throws GeneralSecurityException {
            SignatureEncoding signatureEncoding = this.a;
            if (signatureEncoding == null) {
                av3.a("signature encoding is not set");
                return null;
            }
            CurveType curveType = this.b;
            if (curveType == null) {
                av3.a("EC curve type is not set");
                return null;
            }
            HashType hashType = this.c;
            if (hashType == null) {
                av3.a("hash type is not set");
                return null;
            }
            Variant variant = this.d;
            if (variant == null) {
                av3.a("variant is not set");
                return null;
            }
            if (curveType == CurveType.c && hashType != HashType.b) {
                av3.a("NIST_P256 requires SHA256");
                return null;
            }
            if (curveType == CurveType.d && hashType != HashType.c && hashType != HashType.d) {
                av3.a("NIST_P384 requires SHA384 or SHA512");
                return null;
            }
            if (curveType != CurveType.e || hashType == HashType.d) {
                return new EcdsaParameters(signatureEncoding, curveType, hashType, variant);
            }
            av3.a("NIST_P521 requires SHA512");
            return null;
        }

        public Builder b(CurveType curveType) {
            this.b = curveType;
            return this;
        }

        public Builder c(HashType hashType) {
            this.c = hashType;
            return this;
        }

        public Builder d(SignatureEncoding signatureEncoding) {
            this.a = signatureEncoding;
            return this;
        }

        public Builder e(Variant variant) {
            this.d = variant;
            return this;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class CurveType {
        public static final CurveType c = new CurveType("NIST_P256", EllipticCurvesUtil.a);
        public static final CurveType d = new CurveType("NIST_P384", EllipticCurvesUtil.b);
        public static final CurveType e = new CurveType("NIST_P521", EllipticCurvesUtil.c);
        public final String a;
        public final ECParameterSpec b;

        public CurveType(String str, ECParameterSpec eCParameterSpec) {
            this.a = str;
            this.b = eCParameterSpec;
        }

        public ECParameterSpec a() {
            return this.b;
        }

        public String toString() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class HashType {
        public static final HashType b = new HashType("SHA256");
        public static final HashType c = new HashType("SHA384");
        public static final HashType d = new HashType("SHA512");
        public final String a;

        public HashType(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class SignatureEncoding {
        public static final SignatureEncoding b = new SignatureEncoding("IEEE_P1363");
        public static final SignatureEncoding c = new SignatureEncoding("DER");
        public final String a;

        public SignatureEncoding(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class Variant {
        public static final Variant b = new Variant("TINK");
        public static final Variant c = new Variant("CRUNCHY");
        public static final Variant d = new Variant("LEGACY");
        public static final Variant e = new Variant("NO_PREFIX");
        public final String a;

        public Variant(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    public EcdsaParameters(SignatureEncoding signatureEncoding, CurveType curveType, HashType hashType, Variant variant) {
        this.a = signatureEncoding;
        this.b = curveType;
        this.c = hashType;
        this.d = variant;
    }

    public static Builder b() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.d != Variant.e;
    }

    public CurveType c() {
        return this.b;
    }

    public HashType d() {
        return this.c;
    }

    public SignatureEncoding e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof EcdsaParameters)) {
            return false;
        }
        EcdsaParameters ecdsaParameters = (EcdsaParameters) obj;
        return ecdsaParameters.e() == e() && ecdsaParameters.c() == c() && ecdsaParameters.d() == d() && ecdsaParameters.f() == f();
    }

    public Variant f() {
        return this.d;
    }

    public int hashCode() {
        return Objects.hash(EcdsaParameters.class, this.a, this.b, this.c, this.d);
    }

    public String toString() {
        return "ECDSA Parameters (variant: " + this.d + ", hashType: " + this.c + ", encoding: " + this.a + ", curve: " + this.b + ")";
    }
}
