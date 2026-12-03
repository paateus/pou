package com.google.crypto.tink.subtle;

import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.Prf;
import com.google.crypto.tink.prf.internal.PrfAesCmacConscrypt;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class PrfAesCmac implements Prf {
    public final Prf a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static class PrfImplementation implements Prf {
        public final Prf a;
        public final Prf b;

        public PrfImplementation(Prf prf, Prf prf2) {
            this.a = prf;
            this.b = prf2;
        }

        @Override // com.google.crypto.tink.prf.Prf
        public byte[] a(byte[] bArr, int i) {
            return bArr.length <= 64 ? this.a.a(bArr, i) : this.b.a(bArr, i);
        }
    }

    public static Prf b(AesCmacPrfKey aesCmacPrfKey) {
        Prf prfC = com.google.crypto.tink.prf.internal.PrfAesCmac.c(aesCmacPrfKey);
        try {
            return new PrfImplementation(prfC, PrfAesCmacConscrypt.b(aesCmacPrfKey));
        } catch (GeneralSecurityException unused) {
            return prfC;
        }
    }

    @Override // com.google.crypto.tink.prf.Prf
    public byte[] a(byte[] bArr, int i) {
        return this.a.a(bArr, i);
    }
}
