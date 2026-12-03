package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.aead.AesCtrHmacAeadParameters;
import com.google.crypto.tink.aead.AesGcmParameters;
import com.google.crypto.tink.aead.XChaCha20Poly1305Parameters;
import com.google.crypto.tink.daead.AesSivParameters;
import com.google.crypto.tink.hybrid.EciesParameters;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import defpackage.mw0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class EciesParameters extends HybridParameters {
    public static final Set g = (Set) TinkBugException.a(new TinkBugException.ThrowingSupplier() { // from class: ca0
        @Override // com.google.crypto.tink.internal.TinkBugException.ThrowingSupplier
        public final Object get() {
            return EciesParameters.k();
        }
    });
    public final CurveType a;
    public final HashType b;
    public final PointFormat c;
    public final Variant d;
    public final Parameters e;
    public final Bytes f;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public CurveType a;
        public HashType b;
        public PointFormat c;
        public Parameters d;
        public Variant e;
        public Bytes f;

        private Builder() {
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = Variant.d;
            this.f = null;
        }

        public EciesParameters a() throws GeneralSecurityException {
            CurveType curveType = this.a;
            if (curveType == null) {
                av3.a("Elliptic curve type is not set");
                return null;
            }
            if (this.b == null) {
                av3.a("Hash type is not set");
                return null;
            }
            if (this.d == null) {
                av3.a("DEM parameters are not set");
                return null;
            }
            if (this.e == null) {
                av3.a("Variant is not set");
                return null;
            }
            CurveType curveType2 = CurveType.e;
            if (curveType != curveType2 && this.c == null) {
                av3.a("Point format is not set");
                return null;
            }
            if (curveType != curveType2 || this.c == null) {
                return new EciesParameters(this.a, this.b, this.c, this.d, this.e, this.f);
            }
            av3.a("For Curve25519 point format must not be set");
            return null;
        }

        public Builder b(CurveType curveType) {
            this.a = curveType;
            return this;
        }

        public Builder c(Parameters parameters) throws GeneralSecurityException {
            if (EciesParameters.g.contains(parameters)) {
                this.d = parameters;
                return this;
            }
            mw0.a("Invalid DEM parameters ", parameters, "; only AES128_GCM_RAW, AES256_GCM_RAW, AES128_CTR_HMAC_SHA256_RAW, AES256_CTR_HMAC_SHA256_RAW XCHACHA20_POLY1305_RAW and AES256_SIV_RAW are currently supported.");
            return null;
        }

        public Builder d(HashType hashType) {
            this.b = hashType;
            return this;
        }

        public Builder e(PointFormat pointFormat) {
            this.c = pointFormat;
            return this;
        }

        public Builder f(Bytes bytes) {
            if (bytes.c() == 0) {
                this.f = null;
                return this;
            }
            this.f = bytes;
            return this;
        }

        public Builder g(Variant variant) {
            this.e = variant;
            return this;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class CurveType {
        public static final CurveType b = new CurveType("NIST_P256");
        public static final CurveType c = new CurveType("NIST_P384");
        public static final CurveType d = new CurveType("NIST_P521");
        public static final CurveType e = new CurveType("X25519");
        public final String a;

        public CurveType(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class HashType {
        public static final HashType b = new HashType("SHA1");
        public static final HashType c = new HashType("SHA224");
        public static final HashType d = new HashType("SHA256");
        public static final HashType e = new HashType("SHA384");
        public static final HashType f = new HashType("SHA512");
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
    public static final class PointFormat {
        public static final PointFormat b = new PointFormat("COMPRESSED");
        public static final PointFormat c = new PointFormat("UNCOMPRESSED");
        public static final PointFormat d = new PointFormat("LEGACY_UNCOMPRESSED");
        public final String a;

        public PointFormat(String str) {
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
        public static final Variant d = new Variant("NO_PREFIX");
        public final String a;

        public Variant(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    public EciesParameters(CurveType curveType, HashType hashType, PointFormat pointFormat, Parameters parameters, Variant variant, Bytes bytes) {
        this.a = curveType;
        this.b = hashType;
        this.c = pointFormat;
        this.e = parameters;
        this.d = variant;
        this.f = bytes;
    }

    public static Builder d() {
        return new Builder();
    }

    public static Set k() throws GeneralSecurityException {
        HashSet hashSet = new HashSet();
        AesGcmParameters.Builder builderD = AesGcmParameters.b().b(12).c(16).d(16);
        AesGcmParameters.Variant variant = AesGcmParameters.Variant.d;
        hashSet.add(builderD.e(variant).a());
        hashSet.add(AesGcmParameters.b().b(12).c(32).d(16).e(variant).a());
        AesCtrHmacAeadParameters.Builder builderE = AesCtrHmacAeadParameters.b().b(16).d(32).f(16).e(16);
        AesCtrHmacAeadParameters.HashType hashType = AesCtrHmacAeadParameters.HashType.d;
        AesCtrHmacAeadParameters.Builder builderC = builderE.c(hashType);
        AesCtrHmacAeadParameters.Variant variant2 = AesCtrHmacAeadParameters.Variant.d;
        hashSet.add(builderC.g(variant2).a());
        hashSet.add(AesCtrHmacAeadParameters.b().b(32).d(32).f(32).e(16).c(hashType).g(variant2).a());
        hashSet.add(XChaCha20Poly1305Parameters.b());
        hashSet.add(AesSivParameters.b().b(64).c(AesSivParameters.Variant.d).a());
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.d != Variant.d;
    }

    public CurveType e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof EciesParameters)) {
            return false;
        }
        EciesParameters eciesParameters = (EciesParameters) obj;
        return eciesParameters.e() == e() && eciesParameters.g() == g() && eciesParameters.h() == h() && Objects.equals(eciesParameters.f(), f()) && eciesParameters.j() == j() && Objects.equals(eciesParameters.i(), i());
    }

    public Parameters f() {
        return this.e;
    }

    public HashType g() {
        return this.b;
    }

    public PointFormat h() {
        return this.c;
    }

    public int hashCode() {
        return Objects.hash(EciesParameters.class, this.a, this.b, this.c, this.e, this.d, this.f);
    }

    public Bytes i() {
        return this.f;
    }

    public Variant j() {
        return this.d;
    }

    public String toString() {
        return String.format("EciesParameters(curveType=%s, hashType=%s, pointFormat=%s, demParameters=%s, variant=%s, salt=%s)", this.a, this.b, this.c, this.e, this.d, this.f);
    }
}
