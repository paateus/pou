package com.google.crypto.tink.jwt;

import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.util.Objects;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class JwtEcdsaParameters extends JwtSignatureParameters {
    public final KidStrategy a;
    public final Algorithm b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class Algorithm {
        public static final Algorithm c = new Algorithm("ES256", EllipticCurvesUtil.a);
        public static final Algorithm d = new Algorithm("ES384", EllipticCurvesUtil.b);
        public static final Algorithm e = new Algorithm("ES512", EllipticCurvesUtil.c);
        public final String a;
        public final ECParameterSpec b;

        public Algorithm(String str, ECParameterSpec eCParameterSpec) {
            this.a = str;
            this.b = eCParameterSpec;
        }

        public ECParameterSpec a() {
            return this.b;
        }

        public String b() {
            return this.a;
        }

        public String toString() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public Optional a;
        public Optional b;

        private Builder() {
            this.a = Optional.empty();
            this.b = Optional.empty();
        }

        public JwtEcdsaParameters a() throws GeneralSecurityException {
            if (!this.b.isPresent()) {
                av3.a("Algorithm must be set");
                return null;
            }
            if (this.a.isPresent()) {
                return new JwtEcdsaParameters((KidStrategy) this.a.get(), (Algorithm) this.b.get());
            }
            av3.a("KidStrategy must be set");
            return null;
        }

        public Builder b(Algorithm algorithm) {
            this.b = Optional.of(algorithm);
            return this;
        }

        public Builder c(KidStrategy kidStrategy) {
            this.a = Optional.of(kidStrategy);
            return this;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class KidStrategy {
        public static final KidStrategy b = new KidStrategy("BASE64_ENCODED_KEY_ID");
        public static final KidStrategy c = new KidStrategy("IGNORED");
        public static final KidStrategy d = new KidStrategy("CUSTOM");
        public final String a;

        public KidStrategy(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    public JwtEcdsaParameters(KidStrategy kidStrategy, Algorithm algorithm) {
        this.a = kidStrategy;
        this.b = algorithm;
    }

    public static Builder b() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.a.equals(KidStrategy.b);
    }

    public Algorithm c() {
        return this.b;
    }

    public KidStrategy d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JwtEcdsaParameters)) {
            return false;
        }
        JwtEcdsaParameters jwtEcdsaParameters = (JwtEcdsaParameters) obj;
        return jwtEcdsaParameters.a.equals(this.a) && jwtEcdsaParameters.b.equals(this.b);
    }

    public int hashCode() {
        return Objects.hash(JwtEcdsaParameters.class, this.a, this.b);
    }

    public String toString() {
        return "JWT ECDSA Parameters (kidStrategy: " + this.a + ", Algorithm " + this.b + ")";
    }
}
