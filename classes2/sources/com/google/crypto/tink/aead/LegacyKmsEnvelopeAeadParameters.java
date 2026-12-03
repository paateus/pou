package com.google.crypto.tink.aead;

import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class LegacyKmsEnvelopeAeadParameters extends AeadParameters {
    public final Variant a;
    public final String b;
    public final DekParsingStrategy c;
    public final AeadParameters d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class DekParsingStrategy {
        public static final DekParsingStrategy b = new DekParsingStrategy("ASSUME_AES_GCM");
        public static final DekParsingStrategy c = new DekParsingStrategy("ASSUME_XCHACHA20POLY1305");
        public static final DekParsingStrategy d = new DekParsingStrategy("ASSUME_CHACHA20POLY1305");
        public static final DekParsingStrategy e = new DekParsingStrategy("ASSUME_AES_CTR_HMAC");
        public static final DekParsingStrategy f = new DekParsingStrategy("ASSUME_AES_EAX");
        public static final DekParsingStrategy g = new DekParsingStrategy("ASSUME_AES_GCM_SIV");
        public final String a;

        public DekParsingStrategy(String str) {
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
        public static final Variant c = new Variant("NO_PREFIX");
        public final String a;

        public Variant(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    public LegacyKmsEnvelopeAeadParameters(Variant variant, String str, DekParsingStrategy dekParsingStrategy, AeadParameters aeadParameters) {
        this.a = variant;
        this.b = str;
        this.c = dekParsingStrategy;
        this.d = aeadParameters;
    }

    public static Builder b() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.a != Variant.c;
    }

    public AeadParameters c() {
        return this.d;
    }

    public String d() {
        return this.b;
    }

    public Variant e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LegacyKmsEnvelopeAeadParameters)) {
            return false;
        }
        LegacyKmsEnvelopeAeadParameters legacyKmsEnvelopeAeadParameters = (LegacyKmsEnvelopeAeadParameters) obj;
        return legacyKmsEnvelopeAeadParameters.c.equals(this.c) && legacyKmsEnvelopeAeadParameters.d.equals(this.d) && legacyKmsEnvelopeAeadParameters.b.equals(this.b) && legacyKmsEnvelopeAeadParameters.a.equals(this.a);
    }

    public int hashCode() {
        return Objects.hash(LegacyKmsEnvelopeAeadParameters.class, this.b, this.c, this.d, this.a);
    }

    public String toString() {
        return "LegacyKmsEnvelopeAead Parameters (kekUri: " + this.b + ", dekParsingStrategy: " + this.c + ", dekParametersForNewKeys: " + this.d + ", variant: " + this.a + ")";
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder {
        public Variant a;
        public String b;
        public DekParsingStrategy c;
        public AeadParameters d;

        public static boolean b(DekParsingStrategy dekParsingStrategy, AeadParameters aeadParameters) {
            if (dekParsingStrategy.equals(DekParsingStrategy.b) && (aeadParameters instanceof AesGcmParameters)) {
                return true;
            }
            if (dekParsingStrategy == DekParsingStrategy.d && (aeadParameters instanceof ChaCha20Poly1305Parameters)) {
                return true;
            }
            if (dekParsingStrategy == DekParsingStrategy.c && (aeadParameters instanceof XChaCha20Poly1305Parameters)) {
                return true;
            }
            if (dekParsingStrategy == DekParsingStrategy.e && (aeadParameters instanceof AesCtrHmacAeadParameters)) {
                return true;
            }
            if (dekParsingStrategy == DekParsingStrategy.f && (aeadParameters instanceof AesEaxParameters)) {
                return true;
            }
            return dekParsingStrategy == DekParsingStrategy.g && (aeadParameters instanceof AesGcmSivParameters);
        }

        public LegacyKmsEnvelopeAeadParameters a() throws GeneralSecurityException {
            if (this.a == null) {
                this.a = Variant.c;
            }
            if (this.b == null) {
                av3.a("kekUri must be set");
                return null;
            }
            if (this.c == null) {
                av3.a("dekParsingStrategy must be set");
                return null;
            }
            AeadParameters aeadParameters = this.d;
            if (aeadParameters == null) {
                av3.a("dekParametersForNewKeys must be set");
                return null;
            }
            if (aeadParameters.a()) {
                av3.a("dekParametersForNewKeys must not have ID Requirements");
                return null;
            }
            if (b(this.c, this.d)) {
                return new LegacyKmsEnvelopeAeadParameters(this.a, this.b, this.c, this.d);
            }
            throw new GeneralSecurityException("Cannot use parsing strategy " + this.c.toString() + " when new keys are picked according to " + this.d + ".");
        }

        public Builder c(AeadParameters aeadParameters) {
            this.d = aeadParameters;
            return this;
        }

        public Builder d(DekParsingStrategy dekParsingStrategy) {
            this.c = dekParsingStrategy;
            return this;
        }

        public Builder e(String str) {
            this.b = str;
            return this;
        }

        public Builder f(Variant variant) {
            this.a = variant;
            return this;
        }

        private Builder() {
        }
    }
}
