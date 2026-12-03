package com.google.crypto.tink.streamingaead;

import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class AesCtrHmacStreamingParameters extends StreamingAeadParameters {
    public final Integer a;
    public final Integer b;
    public final HashType c;
    public final HashType d;
    public final Integer e;
    public final Integer f;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public Integer a = null;
        public Integer b = null;
        public HashType c = null;
        public HashType d = null;
        public Integer e = null;
        public Integer f = null;

        public AesCtrHmacStreamingParameters a() throws GeneralSecurityException {
            if (this.a == null) {
                av3.a("keySizeBytes needs to be set");
                return null;
            }
            Integer num = this.b;
            if (num == null) {
                av3.a("derivedKeySizeBytes needs to be set");
                return null;
            }
            if (this.c == null) {
                av3.a("hkdfHashType needs to be set");
                return null;
            }
            if (this.d == null) {
                av3.a("hmacHashType needs to be set");
                return null;
            }
            if (this.e == null) {
                av3.a("hmacTagSizeBytes needs to be set");
                return null;
            }
            if (this.f == null) {
                av3.a("ciphertextSegmentSizeBytes needs to be set");
                return null;
            }
            if (num.intValue() != 16 && this.b.intValue() != 32) {
                throw new GeneralSecurityException("derivedKeySizeBytes needs to be 16 or 32, not " + this.b);
            }
            if (this.a.intValue() < this.b.intValue()) {
                throw new GeneralSecurityException("keySizeBytes needs to be at least derivedKeySizeBytes, i.e., " + this.b);
            }
            if (this.f.intValue() <= this.b.intValue() + this.e.intValue() + 8) {
                throw new GeneralSecurityException("ciphertextSegmentSizeBytes needs to be at least derivedKeySizeBytes + hmacTagSizeBytes + 9, i.e., " + (this.b.intValue() + this.e.intValue() + 9));
            }
            HashType hashType = this.d;
            int i = hashType != HashType.c ? hashType == HashType.b ? 20 : 0 : 32;
            if (hashType == HashType.d) {
                i = 64;
            }
            if (this.e.intValue() >= 10 && this.e.intValue() <= i) {
                return new AesCtrHmacStreamingParameters(this.a, this.b, this.c, this.d, this.e, this.f);
            }
            throw new GeneralSecurityException("hmacTagSize must be in range [10, " + i + "], but is " + this.e);
        }

        public Builder b(int i) {
            this.f = Integer.valueOf(i);
            return this;
        }

        public Builder c(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        public Builder d(HashType hashType) {
            this.c = hashType;
            return this;
        }

        public Builder e(HashType hashType) {
            this.d = hashType;
            return this;
        }

        public Builder f(Integer num) {
            this.e = num;
            return this;
        }

        public Builder g(int i) {
            this.a = Integer.valueOf(i);
            return this;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class HashType {
        public static final HashType b = new HashType("SHA1");
        public static final HashType c = new HashType("SHA256");
        public static final HashType d = new HashType("SHA512");
        public final String a;

        public HashType(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    public AesCtrHmacStreamingParameters(Integer num, Integer num2, HashType hashType, HashType hashType2, Integer num3, Integer num4) {
        this.a = num;
        this.b = num2;
        this.c = hashType;
        this.d = hashType2;
        this.e = num3;
        this.f = num4;
    }

    public static Builder b() {
        return new Builder();
    }

    public int c() {
        return this.f.intValue();
    }

    public int d() {
        return this.b.intValue();
    }

    public HashType e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AesCtrHmacStreamingParameters)) {
            return false;
        }
        AesCtrHmacStreamingParameters aesCtrHmacStreamingParameters = (AesCtrHmacStreamingParameters) obj;
        return aesCtrHmacStreamingParameters.h() == h() && aesCtrHmacStreamingParameters.d() == d() && aesCtrHmacStreamingParameters.e() == e() && aesCtrHmacStreamingParameters.f() == f() && aesCtrHmacStreamingParameters.g() == g() && aesCtrHmacStreamingParameters.c() == c();
    }

    public HashType f() {
        return this.d;
    }

    public int g() {
        return this.e.intValue();
    }

    public int h() {
        return this.a.intValue();
    }

    public int hashCode() {
        return Objects.hash(AesCtrHmacStreamingParameters.class, this.a, this.b, this.c, this.d, this.e, this.f);
    }

    public String toString() {
        return "AesCtrHmacStreaming Parameters (IKM size: " + this.a + ", " + this.b + "-byte AES key, " + this.c + " for HKDF, " + this.c + " for HMAC, " + this.e + "-byte tags, " + this.f + "-byte ciphertexts)";
    }
}
