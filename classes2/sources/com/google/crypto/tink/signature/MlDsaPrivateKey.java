package com.google.crypto.tink.signature;

import com.google.crypto.tink.signature.MlDsaParameters;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class MlDsaPrivateKey extends SignaturePrivateKey {
    public final MlDsaPublicKey a;
    public final SecretBytes b;

    public MlDsaPrivateKey(MlDsaPublicKey mlDsaPublicKey, SecretBytes secretBytes) {
        this.a = mlDsaPublicKey;
        this.b = secretBytes;
    }

    public static MlDsaPrivateKey f(MlDsaPublicKey mlDsaPublicKey, SecretBytes secretBytes) throws GeneralSecurityException {
        if (secretBytes.c() != 32) {
            av3.a("Incorrect private seed size for ML-DSA");
            return null;
        }
        if (mlDsaPublicKey.b().c() == MlDsaParameters.MlDsaInstance.b) {
            return new MlDsaPrivateKey(mlDsaPublicKey, secretBytes);
        }
        av3.a("Unknown ML-DSA instance; only ML-DSA-65 is currently supported");
        return null;
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public MlDsaParameters b() {
        return this.a.b();
    }

    public SecretBytes h() {
        return this.b;
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public MlDsaPublicKey e() {
        return this.a;
    }
}
