package com.google.crypto.tink.mac;

import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import defpackage.g51;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesCmacParameters extends MacParameters {
    public final int a;
    public final int b;
    public final Variant c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public Integer a;
        public Integer b;
        public Variant c;

        private Builder() {
            this.a = null;
            this.b = null;
            this.c = Variant.e;
        }

        public AesCmacParameters a() throws GeneralSecurityException {
            Integer num = this.a;
            if (num == null) {
                av3.a("key size not set");
                return null;
            }
            if (this.b == null) {
                av3.a("tag size not set");
                return null;
            }
            if (this.c != null) {
                return new AesCmacParameters(num.intValue(), this.b.intValue(), this.c);
            }
            av3.a("variant not set");
            return null;
        }

        public Builder b(int i) throws InvalidAlgorithmParameterException {
            if (i != 16 && i != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i * 8)));
            }
            this.a = Integer.valueOf(i);
            return this;
        }

        public Builder c(int i) throws GeneralSecurityException {
            if (i < 10 || 16 < i) {
                g51.a("Invalid tag size for AesCmacParameters: ", i);
                return null;
            }
            this.b = Integer.valueOf(i);
            return this;
        }

        public Builder d(Variant variant) {
            this.c = variant;
            return this;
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

    public AesCmacParameters(int i, int i2, Variant variant) {
        this.a = i;
        this.b = i2;
        this.c = variant;
    }

    public static Builder b() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.c != Variant.e;
    }

    public int c() {
        return this.b;
    }

    public int d() {
        return this.a;
    }

    public int e() {
        Variant variant = this.c;
        if (variant == Variant.e) {
            return c();
        }
        if (variant == Variant.b) {
            return c() + 5;
        }
        if (variant == Variant.c) {
            return c() + 5;
        }
        if (variant == Variant.d) {
            return c() + 5;
        }
        t72.a("Unknown variant");
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AesCmacParameters)) {
            return false;
        }
        AesCmacParameters aesCmacParameters = (AesCmacParameters) obj;
        return aesCmacParameters.d() == d() && aesCmacParameters.e() == e() && aesCmacParameters.f() == f();
    }

    public Variant f() {
        return this.c;
    }

    public int hashCode() {
        return Objects.hash(AesCmacParameters.class, Integer.valueOf(this.a), Integer.valueOf(this.b), this.c);
    }

    public String toString() {
        return "AES-CMAC Parameters (variant: " + this.c + ", " + this.b + "-byte tags, and " + this.a + "-byte key)";
    }
}
