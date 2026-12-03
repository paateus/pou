package com.google.crypto.tink.keyderivation.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.internal.MutableKeyDerivationRegistry;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import com.google.crypto.tink.keyderivation.PrfBasedKeyDerivationKey;
import com.google.crypto.tink.subtle.prf.StreamingPrf;
import com.google.errorprone.annotations.Immutable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class PrfBasedKeyDeriver implements KeyDeriver {
    public final StreamingPrf a;
    public final PrfBasedKeyDerivationKey b;

    public PrfBasedKeyDeriver(StreamingPrf streamingPrf, PrfBasedKeyDerivationKey prfBasedKeyDerivationKey) {
        this.a = streamingPrf;
        this.b = prfBasedKeyDerivationKey;
    }

    public static KeyDeriver b(PrfBasedKeyDerivationKey prfBasedKeyDerivationKey) {
        PrfBasedKeyDeriver prfBasedKeyDeriver = new PrfBasedKeyDeriver((StreamingPrf) MutablePrimitiveRegistry.b().a(prfBasedKeyDerivationKey.f(), StreamingPrf.class), prfBasedKeyDerivationKey);
        prfBasedKeyDeriver.a(new byte[]{1});
        return prfBasedKeyDeriver;
    }

    public static KeyDeriver c(PrimitiveRegistry primitiveRegistry, PrfBasedKeyDerivationKey prfBasedKeyDerivationKey) {
        PrfBasedKeyDeriver prfBasedKeyDeriver = new PrfBasedKeyDeriver((StreamingPrf) primitiveRegistry.f(prfBasedKeyDerivationKey.f(), StreamingPrf.class), prfBasedKeyDerivationKey);
        prfBasedKeyDeriver.a(new byte[]{1});
        return prfBasedKeyDeriver;
    }

    @Override // com.google.crypto.tink.keyderivation.internal.KeyDeriver
    public Key a(byte[] bArr) {
        return MutableKeyDerivationRegistry.d().b(this.b.b().b(), this.a.a(bArr), this.b.a(), InsecureSecretKeyAccess.a());
    }
}
