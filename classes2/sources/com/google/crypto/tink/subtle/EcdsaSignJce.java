package com.google.crypto.tink.subtle;

import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.signature.EcdsaPrivateKey;
import com.google.errorprone.annotations.Immutable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class EcdsaSignJce implements PublicKeySign {
    public final PublicKeySign a;

    public static PublicKeySign b(EcdsaPrivateKey ecdsaPrivateKey) {
        return com.google.crypto.tink.signature.internal.EcdsaSignJce.b(ecdsaPrivateKey);
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] a(byte[] bArr) {
        return this.a.a(bArr);
    }
}
