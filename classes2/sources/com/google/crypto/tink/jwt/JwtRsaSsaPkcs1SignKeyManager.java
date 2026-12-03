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
import com.google.crypto.tink.jwt.JwtRsaSsaPkcs1Parameters;
import com.google.crypto.tink.jwt.JwtRsaSsaPkcs1PrivateKey;
import com.google.crypto.tink.jwt.JwtRsaSsaPkcs1PublicKey;
import com.google.crypto.tink.jwt.JwtRsaSsaPkcs1SignKeyManager;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.signature.RsaSsaPkcs1PrivateKey;
import com.google.crypto.tink.subtle.EngineFactory;
import com.google.crypto.tink.subtle.RsaSsaPkcs1SignJce;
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
public final class JwtRsaSsaPkcs1SignKeyManager {
    public static final PrivateKeyManager a = LegacyKeyManagerImpl.f(d(), Void.class, com.google.crypto.tink.proto.JwtRsaSsaPkcs1PrivateKey.m0());
    public static final KeyManager b = LegacyKeyManagerImpl.e(JwtRsaSsaPkcs1VerifyKeyManager.b(), Void.class, KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, com.google.crypto.tink.proto.JwtRsaSsaPkcs1PublicKey.i0());
    public static final PrimitiveConstructor c = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: p51
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return JwtRsaSsaPkcs1SignKeyManager.b((JwtRsaSsaPkcs1PrivateKey) key);
        }
    }, JwtRsaSsaPkcs1PrivateKey.class, JwtPublicKeySign.class);
    public static final KeyCreator d = new KeyCreator() { // from class: q51
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return JwtRsaSsaPkcs1SignKeyManager.c((JwtRsaSsaPkcs1Parameters) parameters, num);
        }
    };
    public static final TinkFipsUtil.AlgorithmFipsCompatibility e = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private JwtRsaSsaPkcs1SignKeyManager() {
    }

    public static JwtPublicKeySign b(final JwtRsaSsaPkcs1PrivateKey jwtRsaSsaPkcs1PrivateKey) {
        final PublicKeySign publicKeySignB = RsaSsaPkcs1SignJce.b(e(jwtRsaSsaPkcs1PrivateKey));
        final String strA = jwtRsaSsaPkcs1PrivateKey.b().c().a();
        return new JwtPublicKeySign() { // from class: com.google.crypto.tink.jwt.JwtRsaSsaPkcs1SignKeyManager.1
        };
    }

    public static JwtRsaSsaPkcs1PrivateKey c(JwtRsaSsaPkcs1Parameters jwtRsaSsaPkcs1Parameters, Integer num) throws GeneralSecurityException {
        KeyPairGenerator keyPairGenerator = (KeyPairGenerator) EngineFactory.g.a("RSA");
        keyPairGenerator.initialize(new RSAKeyGenParameterSpec(jwtRsaSsaPkcs1Parameters.e(), new BigInteger(1, jwtRsaSsaPkcs1Parameters.f().toByteArray())));
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
        JwtRsaSsaPkcs1PublicKey.Builder builderE = JwtRsaSsaPkcs1PublicKey.e().f(jwtRsaSsaPkcs1Parameters).e(rSAPublicKey.getModulus());
        if (num != null) {
            builderE.d(num);
        }
        return JwtRsaSsaPkcs1PrivateKey.e().f(builderE.a()).d(SecretBigInteger.a(rSAPrivateCrtKey.getPrimeP(), InsecureSecretKeyAccess.a()), SecretBigInteger.a(rSAPrivateCrtKey.getPrimeQ(), InsecureSecretKeyAccess.a())).e(SecretBigInteger.a(rSAPrivateCrtKey.getPrivateExponent(), InsecureSecretKeyAccess.a())).c(SecretBigInteger.a(rSAPrivateCrtKey.getPrimeExponentP(), InsecureSecretKeyAccess.a()), SecretBigInteger.a(rSAPrivateCrtKey.getPrimeExponentQ(), InsecureSecretKeyAccess.a())).b(SecretBigInteger.a(rSAPrivateCrtKey.getCrtCoefficient(), InsecureSecretKeyAccess.a())).a();
    }

    public static String d() {
        return "type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PrivateKey";
    }

    public static RsaSsaPkcs1PrivateKey e(JwtRsaSsaPkcs1PrivateKey jwtRsaSsaPkcs1PrivateKey) {
        return jwtRsaSsaPkcs1PrivateKey.n();
    }
}
