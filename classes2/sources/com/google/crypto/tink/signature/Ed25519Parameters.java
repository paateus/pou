package com.google.crypto.tink.signature;

import com.google.errorprone.annotations.Immutable;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class Ed25519Parameters extends SignatureParameters {
    public final Variant a;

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

    public Ed25519Parameters(Variant variant) {
        this.a = variant;
    }

    public static Ed25519Parameters b(Variant variant) {
        return new Ed25519Parameters(variant);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.a != Variant.e;
    }

    public Variant c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Ed25519Parameters) && ((Ed25519Parameters) obj).c() == c();
    }

    public int hashCode() {
        return Objects.hash(Ed25519Parameters.class, this.a);
    }

    public String toString() {
        return "Ed25519 Parameters (variant: " + this.a + ")";
    }
}
