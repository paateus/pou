package com.google.crypto.tink.jwt;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.PrivateKeyManager;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.internal.LegacyKeyManagerImpl;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.jwt.JwtEcdsaParameters;
import com.google.crypto.tink.jwt.JwtEcdsaPrivateKey;
import com.google.crypto.tink.jwt.JwtEcdsaPublicKey;
import com.google.crypto.tink.jwt.JwtEcdsaSignKeyManager;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.signature.EcdsaPrivateKey;
import com.google.crypto.tink.subtle.EcdsaSignJce;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.util.SecretBigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class JwtEcdsaSignKeyManager {
    public static final PrivateKeyManager a = LegacyKeyManagerImpl.f(d(), Void.class, com.google.crypto.tink.proto.JwtEcdsaPrivateKey.b0());
    public static final KeyManager b = LegacyKeyManagerImpl.e(JwtEcdsaVerifyKeyManager.b(), Void.class, KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, com.google.crypto.tink.proto.JwtEcdsaPublicKey.i0());
    public static final PrimitiveConstructor c = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: e51
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return JwtEcdsaSignKeyManager.b((JwtEcdsaPrivateKey) key);
        }
    }, JwtEcdsaPrivateKey.class, JwtPublicKeySign.class);
    public static final KeyCreator d = new KeyCreator() { // from class: f51
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return JwtEcdsaSignKeyManager.c((JwtEcdsaParameters) parameters, num);
        }
    };
    public static final TinkFipsUtil.AlgorithmFipsCompatibility e = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private JwtEcdsaSignKeyManager() {
    }

    public static JwtPublicKeySign b(final JwtEcdsaPrivateKey jwtEcdsaPrivateKey) {
        final PublicKeySign publicKeySignB = EcdsaSignJce.b(e(jwtEcdsaPrivateKey));
        final String strB = jwtEcdsaPrivateKey.b().c().b();
        return new JwtPublicKeySign() { // from class: com.google.crypto.tink.jwt.JwtEcdsaSignKeyManager.1
        };
    }

    public static JwtEcdsaPrivateKey c(JwtEcdsaParameters jwtEcdsaParameters, Integer num) throws InvalidAlgorithmParameterException {
        KeyPair keyPairH = EllipticCurves.h(jwtEcdsaParameters.c().a());
        ECPublicKey eCPublicKey = (ECPublicKey) keyPairH.getPublic();
        ECPrivateKey eCPrivateKey = (ECPrivateKey) keyPairH.getPrivate();
        JwtEcdsaPublicKey.Builder builderH = JwtEcdsaPublicKey.d().g(jwtEcdsaParameters).h(eCPublicKey.getW());
        if (num != null) {
            builderH.f(num);
        }
        return JwtEcdsaPrivateKey.e(builderH.a(), SecretBigInteger.a(eCPrivateKey.getS(), InsecureSecretKeyAccess.a()));
    }

    public static String d() {
        return "type.googleapis.com/google.crypto.tink.JwtEcdsaPrivateKey";
    }

    public static EcdsaPrivateKey e(JwtEcdsaPrivateKey jwtEcdsaPrivateKey) {
        return jwtEcdsaPrivateKey.f();
    }
}
