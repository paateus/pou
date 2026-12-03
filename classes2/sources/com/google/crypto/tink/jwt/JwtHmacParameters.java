package com.google.crypto.tink.jwt;

import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Objects;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class JwtHmacParameters extends JwtMacParameters {
    public final int a;
    public final KidStrategy b;
    public final Algorithm c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class Algorithm {
        public static final Algorithm b = new Algorithm("HS256");
        public static final Algorithm c = new Algorithm("HS384");
        public static final Algorithm d = new Algorithm("HS512");
        public final String a;

        public Algorithm(String str) {
            this.a = str;
        }

        public String a() {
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
        public Optional c;

        private Builder() {
            this.a = Optional.empty();
            this.b = Optional.empty();
            this.c = Optional.empty();
        }

        public JwtHmacParameters a() throws GeneralSecurityException {
            if (!this.a.isPresent()) {
                av3.a("Key Size must be set");
                return null;
            }
            if (!this.c.isPresent()) {
                av3.a("Algorithm must be set");
                return null;
            }
            if (!this.b.isPresent()) {
                av3.a("KidStrategy must be set");
                return null;
            }
            if (((Integer) this.a.get()).intValue() >= 16) {
                return new JwtHmacParameters(((Integer) this.a.get()).intValue(), (KidStrategy) this.b.get(), (Algorithm) this.c.get());
            }
            av3.a("Key size must be at least 16 bytes");
            return null;
        }

        public Builder b(Algorithm algorithm) {
            this.c = Optional.of(algorithm);
            return this;
        }

        public Builder c(int i) {
            this.a = Optional.of(Integer.valueOf(i));
            return this;
        }

        public Builder d(KidStrategy kidStrategy) {
            this.b = Optional.of(kidStrategy);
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

    public JwtHmacParameters(int i, KidStrategy kidStrategy, Algorithm algorithm) {
        this.a = i;
        this.b = kidStrategy;
        this.c = algorithm;
    }

    public static Builder b() {
        return new Builder();
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.b.equals(KidStrategy.b);
    }

    public Algorithm c() {
        return this.c;
    }

    public int d() {
        return this.a;
    }

    public KidStrategy e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JwtHmacParameters)) {
            return false;
        }
        JwtHmacParameters jwtHmacParameters = (JwtHmacParameters) obj;
        return jwtHmacParameters.a == this.a && jwtHmacParameters.b.equals(this.b) && jwtHmacParameters.c.equals(this.c);
    }

    public int hashCode() {
        return Objects.hash(JwtHmacParameters.class, Integer.valueOf(this.a), this.b, this.c);
    }

    public String toString() {
        return "JWT HMAC Parameters (kidStrategy: " + this.b + ", Algorithm " + this.c + ", and " + this.a + "-byte key)";
    }
}
