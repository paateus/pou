package com.google.crypto.tink.aead;

import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesCtrHmacAeadParameters extends AeadParameters {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final Variant e;
    public final HashType f;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public Integer a;
        public Integer b;
        public Integer c;
        public Integer d;
        public HashType e;
        public Variant f;

        private Builder() {
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = Variant.d;
        }

        public static void h(int i, HashType hashType) throws GeneralSecurityException {
            if (hashType == HashType.b) {
                if (i > 20) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", Integer.valueOf(i)));
                }
                return;
            }
            if (hashType == HashType.c) {
                if (i > 28) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", Integer.valueOf(i)));
                }
                return;
            }
            if (hashType == HashType.d) {
                if (i > 32) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", Integer.valueOf(i)));
                }
            } else if (hashType == HashType.e) {
                if (i > 48) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", Integer.valueOf(i)));
                }
            } else if (hashType != HashType.f) {
                av3.a("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
            } else if (i > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", Integer.valueOf(i)));
            }
        }

        public AesCtrHmacAeadParameters a() throws GeneralSecurityException {
            if (this.a == null) {
                av3.a("AES key size is not set");
                return null;
            }
            if (this.b == null) {
                av3.a("HMAC key size is not set");
                return null;
            }
            if (this.c == null) {
                av3.a("iv size is not set");
                return null;
            }
            Integer num = this.d;
            if (num == null) {
                av3.a("tag size is not set");
                return null;
            }
            if (this.e == null) {
                av3.a("hash type is not set");
                return null;
            }
            if (this.f != null) {
                h(num.intValue(), this.e);
                return new AesCtrHmacAeadParameters(this.a.intValue(), this.b.intValue(), this.c.intValue(), this.d.intValue(), this.f, this.e);
            }
            av3.a("variant is not set");
            return null;
        }

        public Builder b(int i) throws InvalidAlgorithmParameterException {
            if (i != 16 && i != 24 && i != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
            }
            this.a = Integer.valueOf(i);
            return this;
        }

        public Builder c(HashType hashType) {
            this.e = hashType;
            return this;
        }

        public Builder d(int i) throws InvalidAlgorithmParameterException {
            if (i < 16) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(i)));
            }
            this.b = Integer.valueOf(i);
            return this;
        }

        public Builder e(int i) throws GeneralSecurityException {
            if (i < 12 || i > 16) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", Integer.valueOf(i)));
            }
            this.c = Integer.valueOf(i);
            return this;
        }

        public Builder f(int i) throws GeneralSecurityException {
            if (i < 10) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i)));
            }
            this.d = Integer.valueOf(i);
            return this;
        }

        public Builder g(Variant variant) {
            this.f = variant;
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

    public AesCtrHmacAeadParameters(int i, int i2, int i3, int i4, Variant variant, HashType hashType) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = variant;
        this.f = hashType;
    }

    public static Builder b() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.e != Variant.d;
    }

    public int c() {
        return this.a;
    }

    public HashType d() {
        return this.f;
    }

    public int e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AesCtrHmacAeadParameters)) {
            return false;
        }
        AesCtrHmacAeadParameters aesCtrHmacAeadParameters = (AesCtrHmacAeadParameters) obj;
        return aesCtrHmacAeadParameters.c() == c() && aesCtrHmacAeadParameters.e() == e() && aesCtrHmacAeadParameters.f() == f() && aesCtrHmacAeadParameters.g() == g() && aesCtrHmacAeadParameters.h() == h() && aesCtrHmacAeadParameters.d() == d();
    }

    public int f() {
        return this.c;
    }

    public int g() {
        return this.d;
    }

    public Variant h() {
        return this.e;
    }

    public int hashCode() {
        return Objects.hash(AesCtrHmacAeadParameters.class, Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), this.e, this.f);
    }

    public String toString() {
        return "AesCtrHmacAead Parameters (variant: " + this.e + ", hashType: " + this.f + ", " + this.c + "-byte IV, and " + this.d + "-byte tags, and " + this.a + "-byte AES key, and " + this.b + "-byte HMAC key)";
    }
}
