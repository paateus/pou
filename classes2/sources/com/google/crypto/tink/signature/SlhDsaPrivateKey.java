package com.google.crypto.tink.signature;

import com.google.crypto.tink.signature.SlhDsaParameters;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class SlhDsaPrivateKey extends SignaturePrivateKey {
    public final SlhDsaPublicKey a;
    public final SecretBytes b;

    public SlhDsaPrivateKey(SlhDsaPublicKey slhDsaPublicKey, SecretBytes secretBytes) {
        this.a = slhDsaPublicKey;
        this.b = secretBytes;
    }

    public static SlhDsaPrivateKey f(SlhDsaPublicKey slhDsaPublicKey, SecretBytes secretBytes) throws GeneralSecurityException {
        if (secretBytes.c() != 64) {
            av3.a("Incorrect private key size for SLH-DSA");
            return null;
        }
        if (slhDsaPublicKey.b().c() == SlhDsaParameters.HashType.b && slhDsaPublicKey.b().d() == 64 && slhDsaPublicKey.b().e() == SlhDsaParameters.SignatureType.c) {
            return new SlhDsaPrivateKey(slhDsaPublicKey, secretBytes);
        }
        av3.a("Unknown SKH-DSA instance; only SLH-DSA-SHA2-128S is currently supported");
        return null;
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public SlhDsaParameters b() {
        return this.a.b();
    }

    public SecretBytes h() {
        return this.b;
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public SlhDsaPublicKey e() {
        return this.a;
    }
}
