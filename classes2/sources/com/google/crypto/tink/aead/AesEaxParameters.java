package com.google.crypto.tink.aead;

import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesEaxParameters extends AeadParameters {
    public final int a;
    public final int b;
    public final int c;
    public final Variant d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public Integer a;
        public Integer b;
        public Integer c;
        public Variant d;

        private Builder() {
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = Variant.d;
        }

        public AesEaxParameters a() throws GeneralSecurityException {
            Integer num = this.a;
            if (num == null) {
                av3.a("Key size is not set");
                return null;
            }
            if (this.b == null) {
                av3.a("IV size is not set");
                return null;
            }
            if (this.d == null) {
                av3.a("Variant is not set");
                return null;
            }
            if (this.c != null) {
                return new AesEaxParameters(num.intValue(), this.b.intValue(), this.c.intValue(), this.d);
            }
            av3.a("Tag size is not set");
            return null;
        }

        public Builder b(int i) throws GeneralSecurityException {
            if (i != 12 && i != 16) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i)));
            }
            this.b = Integer.valueOf(i);
            return this;
        }

        public Builder c(int i) throws InvalidAlgorithmParameterException {
            if (i != 16 && i != 24 && i != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
            }
            this.a = Integer.valueOf(i);
            return this;
        }

        public Builder d(int i) throws GeneralSecurityException {
            if (i < 0 || i > 16) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; value must be at most 16 bytes", Integer.valueOf(i)));
            }
            this.c = Integer.valueOf(i);
            return this;
        }

        public Builder e(Variant variant) {
            this.d = variant;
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

    public AesEaxParameters(int i, int i2, int i3, Variant variant) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = variant;
    }

    public static Builder b() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.d != Variant.d;
    }

    public int c() {
        return this.b;
    }

    public int d() {
        return this.a;
    }

    public int e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AesEaxParameters)) {
            return false;
        }
        AesEaxParameters aesEaxParameters = (AesEaxParameters) obj;
        return aesEaxParameters.d() == d() && aesEaxParameters.c() == c() && aesEaxParameters.e() == e() && aesEaxParameters.f() == f();
    }

    public Variant f() {
        return this.d;
    }

    public int hashCode() {
        return Objects.hash(AesEaxParameters.class, Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), this.d);
    }

    public String toString() {
        return "AesEax Parameters (variant: " + this.d + ", " + this.b + "-byte IV, " + this.c + "-byte tag, and " + this.a + "-byte key)";
    }
}
