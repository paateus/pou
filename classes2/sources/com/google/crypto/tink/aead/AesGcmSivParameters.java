package com.google.crypto.tink.aead;

import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesGcmSivParameters extends AeadParameters {
    public final int a;
    public final Variant b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public Integer a;
        public Variant b;

        private Builder() {
            this.a = null;
            this.b = Variant.d;
        }

        public AesGcmSivParameters a() throws GeneralSecurityException {
            Integer num = this.a;
            if (num == null) {
                av3.a("Key size is not set");
                return null;
            }
            if (this.b != null) {
                return new AesGcmSivParameters(num.intValue(), this.b);
            }
            av3.a("Variant is not set");
            return null;
        }

        public Builder b(int i) throws InvalidAlgorithmParameterException {
            if (i != 16 && i != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
            }
            this.a = Integer.valueOf(i);
            return this;
        }

        public Builder c(Variant variant) {
            this.b = variant;
            return this;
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

    public AesGcmSivParameters(int i, Variant variant) {
        this.a = i;
        this.b = variant;
    }

    public static Builder b() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.b != Variant.d;
    }

    public int c() {
        return this.a;
    }

    public Variant d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AesGcmSivParameters)) {
            return false;
        }
        AesGcmSivParameters aesGcmSivParameters = (AesGcmSivParameters) obj;
        return aesGcmSivParameters.c() == c() && aesGcmSivParameters.d() == d();
    }

    public int hashCode() {
        return Objects.hash(AesGcmSivParameters.class, Integer.valueOf(this.a), this.b);
    }

    public String toString() {
        return "AesGcmSiv Parameters (variant: " + this.b + ", " + this.a + "-byte key)";
    }
}
