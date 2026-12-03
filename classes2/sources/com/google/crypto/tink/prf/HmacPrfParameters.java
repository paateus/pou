package com.google.crypto.tink.prf;

import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class HmacPrfParameters extends PrfParameters {
    public final int a;
    public final HashType b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public Integer a;
        public HashType b;

        private Builder() {
            this.a = null;
            this.b = null;
        }

        public HmacPrfParameters a() throws GeneralSecurityException {
            Integer num = this.a;
            if (num == null) {
                av3.a("key size is not set");
                return null;
            }
            if (this.b != null) {
                return new HmacPrfParameters(num.intValue(), this.b);
            }
            av3.a("hash type is not set");
            return null;
        }

        public Builder b(HashType hashType) {
            this.b = hashType;
            return this;
        }

        public Builder c(int i) throws InvalidAlgorithmParameterException {
            if (i < 16) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit or larger are supported", Integer.valueOf(i * 8)));
            }
            this.a = Integer.valueOf(i);
            return this;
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

    public HmacPrfParameters(int i, HashType hashType) {
        this.a = i;
        this.b = hashType;
    }

    public static Builder b() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return false;
    }

    public HashType c() {
        return this.b;
    }

    public int d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HmacPrfParameters)) {
            return false;
        }
        HmacPrfParameters hmacPrfParameters = (HmacPrfParameters) obj;
        return hmacPrfParameters.d() == d() && hmacPrfParameters.c() == c();
    }

    public int hashCode() {
        return Objects.hash(HmacPrfParameters.class, Integer.valueOf(this.a), this.b);
    }

    public String toString() {
        return "HMAC PRF Parameters (hashType: " + this.b + " and " + this.a + "-byte key)";
    }
}
