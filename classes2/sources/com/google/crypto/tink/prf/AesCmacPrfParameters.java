package com.google.crypto.tink.prf;

import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesCmacPrfParameters extends PrfParameters {
    public final int a;

    public AesCmacPrfParameters(int i) {
        this.a = i;
    }

    public static AesCmacPrfParameters b(int i) throws InvalidAlgorithmParameterException {
        if (i == 16 || i == 32) {
            return new AesCmacPrfParameters(i);
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit are supported", Integer.valueOf(i * 8)));
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return false;
    }

    public int c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof AesCmacPrfParameters) && ((AesCmacPrfParameters) obj).c() == c();
    }

    public int hashCode() {
        return Objects.hash(AesCmacPrfParameters.class, Integer.valueOf(this.a));
    }

    public String toString() {
        return "AesCmac PRF Parameters (" + this.a + "-byte key)";
    }
}
