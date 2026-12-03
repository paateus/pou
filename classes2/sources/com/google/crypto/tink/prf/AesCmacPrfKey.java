package com.google.crypto.tink.prf;

import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class AesCmacPrfKey extends PrfKey {
    public final AesCmacPrfParameters a;
    public final SecretBytes b;

    public AesCmacPrfKey(AesCmacPrfParameters aesCmacPrfParameters, SecretBytes secretBytes) {
        this.a = aesCmacPrfParameters;
        this.b = secretBytes;
    }

    public static AesCmacPrfKey d(AesCmacPrfParameters aesCmacPrfParameters, SecretBytes secretBytes) throws GeneralSecurityException {
        if (aesCmacPrfParameters.c() == secretBytes.c()) {
            return new AesCmacPrfKey(aesCmacPrfParameters, secretBytes);
        }
        av3.a("Key size mismatch");
        return null;
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return null;
    }

    public SecretBytes e() {
        return this.b;
    }

    @Override // com.google.crypto.tink.prf.PrfKey
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public AesCmacPrfParameters b() {
        return this.a;
    }
}
