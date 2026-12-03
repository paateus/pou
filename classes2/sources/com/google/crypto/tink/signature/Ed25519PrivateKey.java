package com.google.crypto.tink.signature;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.internal.Ed25519;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class Ed25519PrivateKey extends SignaturePrivateKey {
    public final Ed25519PublicKey a;
    public final SecretBytes b;

    public Ed25519PrivateKey(Ed25519PublicKey ed25519PublicKey, SecretBytes secretBytes) {
        this.a = ed25519PublicKey;
        this.b = secretBytes;
    }

    public static Ed25519PrivateKey f(Ed25519PublicKey ed25519PublicKey, SecretBytes secretBytes) throws GeneralSecurityException {
        if (ed25519PublicKey == null) {
            av3.a("Ed25519 key cannot be constructed without an Ed25519 public key");
            return null;
        }
        if (secretBytes.c() == 32) {
            if (Arrays.equals(ed25519PublicKey.h().d(), Ed25519.v(Ed25519.j(secretBytes.d(InsecureSecretKeyAccess.a()))))) {
                return new Ed25519PrivateKey(ed25519PublicKey, secretBytes);
            }
            av3.a("Ed25519 keys mismatch");
            return null;
        }
        throw new GeneralSecurityException("Ed25519 key must be constructed with key of length 32 bytes, not " + secretBytes.c());
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public Ed25519Parameters b() {
        return this.a.b();
    }

    public SecretBytes h() {
        return this.b;
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public Ed25519PublicKey e() {
        return this.a;
    }
}
