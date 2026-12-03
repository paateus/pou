package com.google.crypto.tink.jwt;

import com.google.crypto.tink.signature.EcdsaPrivateKey;
import com.google.crypto.tink.util.SecretBigInteger;
import com.google.errorprone.annotations.Immutable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class JwtEcdsaPrivateKey extends JwtSignaturePrivateKey {
    public final JwtEcdsaPublicKey a;
    public final EcdsaPrivateKey b;

    public JwtEcdsaPrivateKey(JwtEcdsaPublicKey jwtEcdsaPublicKey, EcdsaPrivateKey ecdsaPrivateKey) {
        this.a = jwtEcdsaPublicKey;
        this.b = ecdsaPrivateKey;
    }

    public static JwtEcdsaPrivateKey e(JwtEcdsaPublicKey jwtEcdsaPublicKey, SecretBigInteger secretBigInteger) {
        return new JwtEcdsaPrivateKey(jwtEcdsaPublicKey, EcdsaPrivateKey.f().c(jwtEcdsaPublicKey.e()).b(secretBigInteger).a());
    }

    public EcdsaPrivateKey f() {
        return this.b;
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePrivateKey
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public JwtEcdsaParameters b() {
        return this.a.b();
    }

    public SecretBigInteger h() {
        return this.b.h();
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePrivateKey
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public JwtEcdsaPublicKey d() {
        return this.a;
    }
}
