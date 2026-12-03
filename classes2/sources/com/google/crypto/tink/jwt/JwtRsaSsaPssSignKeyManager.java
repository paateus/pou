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
import com.google.crypto.tink.jwt.JwtRsaSsaPssParameters;
import com.google.crypto.tink.jwt.JwtRsaSsaPssPrivateKey;
import com.google.crypto.tink.jwt.JwtRsaSsaPssPublicKey;
import com.google.crypto.tink.jwt.JwtRsaSsaPssSignKeyManager;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.signature.RsaSsaPssPrivateKey;
import com.google.crypto.tink.subtle.EngineFactory;
import com.google.crypto.tink.subtle.RsaSsaPssSignJce;
import com.google.crypto.tink.util.SecretBigInteger;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAKeyGenParameterSpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class JwtRsaSsaPssSignKeyManager {
    public static final PrivateKeyManager a = LegacyKeyManagerImpl.f(d(), Void.class, com.google.crypto.tink.proto.JwtRsaSsaPssPrivateKey.m0());
    public static final KeyManager b = LegacyKeyManagerImpl.e(JwtRsaSsaPssVerifyKeyManager.b(), Void.class, KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, com.google.crypto.tink.proto.JwtRsaSsaPssPublicKey.i0());
    public static final KeyCreator c = new KeyCreator() { // from class: x51
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return JwtRsaSsaPssSignKeyManager.c((JwtRsaSsaPssParameters) parameters, num);
        }
    };
    public static final PrimitiveConstructor d = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: y51
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return JwtRsaSsaPssSignKeyManager.b((JwtRsaSsaPssPrivateKey) key);
        }
    }, JwtRsaSsaPssPrivateKey.class, JwtPublicKeySign.class);
    public static final TinkFipsUtil.AlgorithmFipsCompatibility e = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private JwtRsaSsaPssSignKeyManager() {
    }

    public static JwtPublicKeySign b(final JwtRsaSsaPssPrivateKey jwtRsaSsaPssPrivateKey) {
        final PublicKeySign publicKeySignB = RsaSsaPssSignJce.b(e(jwtRsaSsaPssPrivateKey));
        final String strA = jwtRsaSsaPssPrivateKey.b().c().a();
        return new JwtPublicKeySign() { // from class: com.google.crypto.tink.jwt.JwtRsaSsaPssSignKeyManager.1
        };
    }

    public static JwtRsaSsaPssPrivateKey c(JwtRsaSsaPssParameters jwtRsaSsaPssParameters, Integer num) throws GeneralSecurityException {
        KeyPairGenerator keyPairGenerator = (KeyPairGenerator) EngineFactory.g.a("RSA");
        keyPairGenerator.initialize(new RSAKeyGenParameterSpec(jwtRsaSsaPssParameters.e(), new BigInteger(1, jwtRsaSsaPssParameters.f().toByteArray())));
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
        JwtRsaSsaPssPublicKey.Builder builderG = JwtRsaSsaPssPublicKey.d().h(jwtRsaSsaPssParameters).g(rSAPublicKey.getModulus());
        if (num != null) {
            builderG.f(num);
        }
        return JwtRsaSsaPssPrivateKey.e().f(builderG.a()).d(SecretBigInteger.a(rSAPrivateCrtKey.getPrimeP(), InsecureSecretKeyAccess.a()), SecretBigInteger.a(rSAPrivateCrtKey.getPrimeQ(), InsecureSecretKeyAccess.a())).e(SecretBigInteger.a(rSAPrivateCrtKey.getPrivateExponent(), InsecureSecretKeyAccess.a())).c(SecretBigInteger.a(rSAPrivateCrtKey.getPrimeExponentP(), InsecureSecretKeyAccess.a()), SecretBigInteger.a(rSAPrivateCrtKey.getPrimeExponentQ(), InsecureSecretKeyAccess.a())).b(SecretBigInteger.a(rSAPrivateCrtKey.getCrtCoefficient(), InsecureSecretKeyAccess.a())).a();
    }

    public static String d() {
        return "type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPrivateKey";
    }

    public static RsaSsaPssPrivateKey e(JwtRsaSsaPssPrivateKey jwtRsaSsaPssPrivateKey) {
        return jwtRsaSsaPssPrivateKey.n();
    }
}
