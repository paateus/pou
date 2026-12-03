package com.google.crypto.tink.aead;

import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class XAesGcmParameters extends AeadParameters {
    public final Variant a;
    public final int b;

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

    public XAesGcmParameters(Variant variant, int i) {
        this.a = variant;
        this.b = i;
    }

    public static XAesGcmParameters b(Variant variant, int i) throws GeneralSecurityException {
        if (i >= 8 && i <= 12) {
            return new XAesGcmParameters(variant, i);
        }
        av3.a("Salt size must be between 8 and 12 bytes");
        return null;
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.a != Variant.c;
    }

    public int c() {
        return this.b;
    }

    public Variant d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof XAesGcmParameters)) {
            return false;
        }
        XAesGcmParameters xAesGcmParameters = (XAesGcmParameters) obj;
        return xAesGcmParameters.d() == d() && xAesGcmParameters.c() == c();
    }

    public int hashCode() {
        return Objects.hash(XAesGcmParameters.class, this.a, Integer.valueOf(this.b));
    }

    public String toString() {
        return "X-AES-GCM Parameters (variant: " + this.a + "salt_size_bytes: " + this.b + ")";
    }
}
