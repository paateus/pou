package com.google.crypto.tink.signature;

import com.google.errorprone.annotations.Immutable;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class SlhDsaParameters extends SignatureParameters {
    public final HashType a;
    public final SignatureType b;
    public final Variant c;
    public final int d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class HashType {
        public static final HashType b = new HashType("SHA2");
        public static final HashType c = new HashType("SHAKE");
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
    public static final class SignatureType {
        public static final SignatureType b = new SignatureType("F");
        public static final SignatureType c = new SignatureType("S");
        public final String a;

        public SignatureType(String str) {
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

    public SlhDsaParameters(HashType hashType, int i, SignatureType signatureType, Variant variant) {
        this.a = hashType;
        this.d = i;
        this.b = signatureType;
        this.c = variant;
    }

    public static SlhDsaParameters b(Variant variant) {
        return new SlhDsaParameters(HashType.b, 64, SignatureType.c, variant);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.c != Variant.c;
    }

    public HashType c() {
        return this.a;
    }

    public int d() {
        return this.d;
    }

    public SignatureType e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SlhDsaParameters)) {
            return false;
        }
        SlhDsaParameters slhDsaParameters = (SlhDsaParameters) obj;
        return slhDsaParameters.c() == c() && slhDsaParameters.e() == e() && slhDsaParameters.f() == f() && slhDsaParameters.d() == d();
    }

    public Variant f() {
        return this.c;
    }

    public int hashCode() {
        return Objects.hash(SlhDsaParameters.class, this.a, Integer.valueOf(this.d), this.b, this.c);
    }

    public String toString() {
        return "SLH-DSA-" + this.a.toString() + "-" + (this.d * 2) + this.b + " instance, variant: " + this.c;
    }
}
