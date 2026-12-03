package com.google.crypto.tink.hybrid;

import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class HpkeParameters extends HybridParameters {
    public final KemId a;
    public final KdfId b;
    public final AeadId c;
    public final Variant d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class AeadId extends AlgorithmIdentifier {
        public static final AeadId c = new AeadId("AES_128_GCM", 1);
        public static final AeadId d = new AeadId("AES_256_GCM", 2);
        public static final AeadId e = new AeadId("CHACHA20_POLY1305", 3);

        public AeadId(String str, int i) {
            super(str, i);
        }

        @Override // com.google.crypto.tink.hybrid.HpkeParameters.AlgorithmIdentifier
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static class AlgorithmIdentifier {
        public final String a;
        public final int b;

        public AlgorithmIdentifier(String str, int i) {
            this.a = str;
            this.b = i;
        }

        public String toString() {
            return String.format("%s(0x%04x)", this.a, Integer.valueOf(this.b));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public KemId a;
        public KdfId b;
        public AeadId c;
        public Variant d;

        private Builder() {
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = Variant.d;
        }

        public HpkeParameters a() throws GeneralSecurityException {
            KemId kemId = this.a;
            if (kemId == null) {
                av3.a("HPKE KEM parameter is not set");
                return null;
            }
            KdfId kdfId = this.b;
            if (kdfId == null) {
                av3.a("HPKE KDF parameter is not set");
                return null;
            }
            AeadId aeadId = this.c;
            if (aeadId == null) {
                av3.a("HPKE AEAD parameter is not set");
                return null;
            }
            Variant variant = this.d;
            if (variant != null) {
                return new HpkeParameters(kemId, kdfId, aeadId, variant);
            }
            av3.a("HPKE variant is not set");
            return null;
        }

        public Builder b(AeadId aeadId) {
            this.c = aeadId;
            return this;
        }

        public Builder c(KdfId kdfId) {
            this.b = kdfId;
            return this;
        }

        public Builder d(KemId kemId) {
            this.a = kemId;
            return this;
        }

        public Builder e(Variant variant) {
            this.d = variant;
            return this;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class KdfId extends AlgorithmIdentifier {
        public static final KdfId c = new KdfId("HKDF_SHA256", 1);
        public static final KdfId d = new KdfId("HKDF_SHA384", 2);
        public static final KdfId e = new KdfId("HKDF_SHA512", 3);

        public KdfId(String str, int i) {
            super(str, i);
        }

        @Override // com.google.crypto.tink.hybrid.HpkeParameters.AlgorithmIdentifier
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class KemId extends AlgorithmIdentifier {
        public static final KemId c = new KemId("DHKEM_P256_HKDF_SHA256", 16);
        public static final KemId d = new KemId("DHKEM_P384_HKDF_SHA384", 17);
        public static final KemId e = new KemId("DHKEM_P521_HKDF_SHA512", 18);
        public static final KemId f = new KemId("DHKEM_X25519_HKDF_SHA256", 32);

        public KemId(String str, int i) {
            super(str, i);
        }

        @Override // com.google.crypto.tink.hybrid.HpkeParameters.AlgorithmIdentifier
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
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

    public HpkeParameters(KemId kemId, KdfId kdfId, AeadId aeadId, Variant variant) {
        this.a = kemId;
        this.b = kdfId;
        this.c = aeadId;
        this.d = variant;
    }

    public static Builder b() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.d != Variant.d;
    }

    public AeadId c() {
        return this.c;
    }

    public KdfId d() {
        return this.b;
    }

    public KemId e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HpkeParameters)) {
            return false;
        }
        HpkeParameters hpkeParameters = (HpkeParameters) obj;
        return this.a == hpkeParameters.a && this.b == hpkeParameters.b && this.c == hpkeParameters.c && this.d == hpkeParameters.d;
    }

    public Variant f() {
        return this.d;
    }

    public int hashCode() {
        return Objects.hash(HpkeParameters.class, this.a, this.b, this.c, this.d);
    }

    public String toString() {
        return "HPKE Parameters (Variant: " + this.d + ", KemId: " + this.a + ", KdfId: " + this.b + ", AeadId: " + this.c + ")";
    }
}
