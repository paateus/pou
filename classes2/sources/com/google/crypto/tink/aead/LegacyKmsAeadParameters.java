package com.google.crypto.tink.aead;

import com.google.errorprone.annotations.Immutable;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class LegacyKmsAeadParameters extends AeadParameters {
    public final String a;
    public final Variant b;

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

    public LegacyKmsAeadParameters(String str, Variant variant) {
        this.a = str;
        this.b = variant;
    }

    public static LegacyKmsAeadParameters b(String str, Variant variant) {
        return new LegacyKmsAeadParameters(str, variant);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.b != Variant.c;
    }

    public String c() {
        return this.a;
    }

    public Variant d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LegacyKmsAeadParameters)) {
            return false;
        }
        LegacyKmsAeadParameters legacyKmsAeadParameters = (LegacyKmsAeadParameters) obj;
        return legacyKmsAeadParameters.a.equals(this.a) && legacyKmsAeadParameters.b.equals(this.b);
    }

    public int hashCode() {
        return Objects.hash(LegacyKmsAeadParameters.class, this.a, this.b);
    }

    public String toString() {
        return "LegacyKmsAead Parameters (keyUri: " + this.a + ", variant: " + this.b + ")";
    }
}
