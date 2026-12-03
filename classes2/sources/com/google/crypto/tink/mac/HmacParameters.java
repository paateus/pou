package com.google.crypto.tink.mac;

import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class HmacParameters extends MacParameters {
    public final int a;
    public final int b;
    public final Variant c;
    public final HashType d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public Integer a;
        public Integer b;
        public HashType c;
        public Variant d;

        private Builder() {
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = Variant.e;
        }

        public static void f(int i, HashType hashType) throws GeneralSecurityException {
            if (i < 10) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i)));
            }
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
                av3.a("unknown hash type; must be SHA256, SHA384 or SHA512");
            } else if (i > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", Integer.valueOf(i)));
            }
        }

        public HmacParameters a() throws GeneralSecurityException {
            Integer num = this.a;
            if (num == null) {
                av3.a("key size is not set");
                return null;
            }
            if (this.b == null) {
                av3.a("tag size is not set");
                return null;
            }
            if (this.c == null) {
                av3.a("hash type is not set");
                return null;
            }
            if (this.d == null) {
                av3.a("variant is not set");
                return null;
            }
            if (num.intValue() < 16) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", this.a));
            }
            f(this.b.intValue(), this.c);
            return new HmacParameters(this.a.intValue(), this.b.intValue(), this.d, this.c);
        }

        public Builder b(HashType hashType) {
            this.c = hashType;
            return this;
        }

        public Builder c(int i) {
            this.a = Integer.valueOf(i);
            return this;
        }

        public Builder d(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        public Builder e(Variant variant) {
            this.d = variant;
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

    public HmacParameters(int i, int i2, Variant variant, HashType hashType) {
        this.a = i;
        this.b = i2;
        this.c = variant;
        this.d = hashType;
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

    public HashType d() {
        return this.d;
    }

    public int e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HmacParameters)) {
            return false;
        }
        HmacParameters hmacParameters = (HmacParameters) obj;
        return hmacParameters.e() == e() && hmacParameters.f() == f() && hmacParameters.g() == g() && hmacParameters.d() == d();
    }

    public int f() {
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

    public Variant g() {
        return this.c;
    }

    public int hashCode() {
        return Objects.hash(HmacParameters.class, Integer.valueOf(this.a), Integer.valueOf(this.b), this.c, this.d);
    }

    public String toString() {
        return "HMAC Parameters (variant: " + this.c + ", hashType: " + this.d + ", " + this.b + "-byte tags, and " + this.a + "-byte key)";
    }
}
