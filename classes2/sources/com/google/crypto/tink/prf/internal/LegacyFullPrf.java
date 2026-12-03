package com.google.crypto.tink.prf.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.internal.KeyManagerRegistry;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.prf.Prf;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public class LegacyFullPrf implements Prf {
    public final Prf a;

    public LegacyFullPrf(Prf prf) {
        this.a = prf;
    }

    public static Prf b(LegacyProtoKey legacyProtoKey) throws GeneralSecurityException {
        ProtoKeySerialization protoKeySerializationE = legacyProtoKey.e(InsecureSecretKeyAccess.a());
        return new LegacyFullPrf((Prf) KeyManagerRegistry.d().a(protoKeySerializationE.f(), Prf.class).d(protoKeySerializationE.g()));
    }

    @Override // com.google.crypto.tink.prf.Prf
    public byte[] a(byte[] bArr, int i) {
        return this.a.a(bArr, i);
    }
}
