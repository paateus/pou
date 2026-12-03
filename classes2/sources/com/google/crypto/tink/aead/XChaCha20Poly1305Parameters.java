package com.google.crypto.tink.aead;

import com.google.errorprone.annotations.Immutable;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class XChaCha20Poly1305Parameters extends AeadParameters {
    public final Variant a;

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

    public XChaCha20Poly1305Parameters(Variant variant) {
        this.a = variant;
    }

    public static XChaCha20Poly1305Parameters b() {
        return new XChaCha20Poly1305Parameters(Variant.d);
    }

    public static XChaCha20Poly1305Parameters c(Variant variant) {
        return new XChaCha20Poly1305Parameters(variant);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.a != Variant.d;
    }

    public Variant d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof XChaCha20Poly1305Parameters) && ((XChaCha20Poly1305Parameters) obj).d() == d();
    }

    public int hashCode() {
        return Objects.hash(XChaCha20Poly1305Parameters.class, this.a);
    }

    public String toString() {
        return "XChaCha20Poly1305 Parameters (variant: " + this.a + ")";
    }
}
