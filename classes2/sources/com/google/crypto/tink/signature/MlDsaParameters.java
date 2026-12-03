package com.google.crypto.tink.signature;

import com.google.errorprone.annotations.Immutable;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class MlDsaParameters extends SignatureParameters {
    public final MlDsaInstance a;
    public final Variant b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class MlDsaInstance {
        public static final MlDsaInstance b = new MlDsaInstance("ML_DSA_65");
        public static final MlDsaInstance c = new MlDsaInstance("ML_DSA_87");
        public final String a;

        public MlDsaInstance(String str) {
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

    public MlDsaParameters(MlDsaInstance mlDsaInstance, Variant variant) {
        this.a = mlDsaInstance;
        this.b = variant;
    }

    public static MlDsaParameters b(MlDsaInstance mlDsaInstance, Variant variant) {
        return new MlDsaParameters(mlDsaInstance, variant);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.b != Variant.c;
    }

    public MlDsaInstance c() {
        return this.a;
    }

    public Variant d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof MlDsaParameters)) {
            return false;
        }
        MlDsaParameters mlDsaParameters = (MlDsaParameters) obj;
        return mlDsaParameters.c() == c() && mlDsaParameters.d() == d();
    }

    public int hashCode() {
        return Objects.hash(MlDsaParameters.class, this.a, this.b);
    }

    public String toString() {
        return "ML-DSA Parameters (ML-DSA instance: " + this.a + ", variant: " + this.b + ")";
    }
}
