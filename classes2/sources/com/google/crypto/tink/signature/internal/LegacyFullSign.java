package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.internal.KeyManagerRegistry;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.subtle.Bytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class LegacyFullSign implements PublicKeySign {
    public final PublicKeySign a;
    public final byte[] b;
    public final byte[] c;

    public LegacyFullSign(PublicKeySign publicKeySign, byte[] bArr, byte[] bArr2) {
        this.a = publicKeySign;
        this.b = bArr;
        this.c = bArr2;
    }

    public static PublicKeySign b(LegacyProtoKey legacyProtoKey) throws GeneralSecurityException {
        ProtoKeySerialization protoKeySerializationE = legacyProtoKey.e(InsecureSecretKeyAccess.a());
        return new LegacyFullSign((PublicKeySign) KeyManagerRegistry.d().a(protoKeySerializationE.f(), PublicKeySign.class).d(protoKeySerializationE.g()), LegacyFullVerify.d(protoKeySerializationE), LegacyFullVerify.c(protoKeySerializationE));
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] a(byte[] bArr) {
        byte[] bArr2 = this.c;
        int length = bArr2.length;
        PublicKeySign publicKeySign = this.a;
        byte[] bArrA = length == 0 ? publicKeySign.a(bArr) : publicKeySign.a(Bytes.a(bArr, bArr2));
        byte[] bArr3 = this.b;
        return bArr3.length == 0 ? bArrA : Bytes.a(bArr3, bArrA);
    }
}
