package com.google.crypto.tink.streamingaead;

import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class AesGcmHkdfStreamingParameters extends StreamingAeadParameters {
    public final Integer a;
    public final Integer b;
    public final HashType c;
    public final Integer d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public Integer a = null;
        public Integer b = null;
        public HashType c = null;
        public Integer d = null;

        public AesGcmHkdfStreamingParameters a() throws GeneralSecurityException {
            if (this.a == null) {
                av3.a("keySizeBytes needs to be set");
                return null;
            }
            Integer num = this.b;
            if (num == null) {
                av3.a("derivedAesGcmKeySizeBytes needs to be set");
                return null;
            }
            if (this.c == null) {
                av3.a("hkdfHashType needs to be set");
                return null;
            }
            if (this.d == null) {
                av3.a("ciphertextSegmentSizeBytes needs to be set");
                return null;
            }
            if (num.intValue() != 16 && this.b.intValue() != 32) {
                throw new GeneralSecurityException("derivedAesGcmKeySizeBytes needs to be 16 or 32, not " + this.b);
            }
            if (this.a.intValue() < this.b.intValue()) {
                throw new GeneralSecurityException("keySizeBytes needs to be at least derivedAesGcmKeySizeBytes, i.e., " + this.b);
            }
            if (this.d.intValue() > this.b.intValue() + 24) {
                return new AesGcmHkdfStreamingParameters(this.a, this.b, this.c, this.d);
            }
            throw new GeneralSecurityException("ciphertextSegmentSizeBytes needs to be at least derivedAesGcmKeySizeBytes + 25, i.e., " + (this.b.intValue() + 25));
        }

        public Builder b(int i) {
            this.d = Integer.valueOf(i);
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

        public Builder e(int i) {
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

    public AesGcmHkdfStreamingParameters(Integer num, Integer num2, HashType hashType, Integer num3) {
        this.a = num;
        this.b = num2;
        this.c = hashType;
        this.d = num3;
    }

    public static Builder b() {
        return new Builder();
    }

    public int c() {
        return this.d.intValue();
    }

    public int d() {
        return this.b.intValue();
    }

    public HashType e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AesGcmHkdfStreamingParameters)) {
            return false;
        }
        AesGcmHkdfStreamingParameters aesGcmHkdfStreamingParameters = (AesGcmHkdfStreamingParameters) obj;
        return aesGcmHkdfStreamingParameters.f() == f() && aesGcmHkdfStreamingParameters.d() == d() && aesGcmHkdfStreamingParameters.e() == e() && aesGcmHkdfStreamingParameters.c() == c();
    }

    public int f() {
        return this.a.intValue();
    }

    public int hashCode() {
        return Objects.hash(AesGcmHkdfStreamingParameters.class, this.a, this.b, this.c, this.d);
    }

    public String toString() {
        return "AesGcmHkdfStreaming Parameters (IKM size: " + this.a + ", " + this.b + "-byte AES GCM key, " + this.c + " for HKDF " + this.d + "-byte ciphertexts)";
    }
}
