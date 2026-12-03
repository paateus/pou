package com.google.crypto.tink.signature;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.PrivateKeyManager;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.internal.KeyManagerRegistry;
import com.google.crypto.tink.internal.LegacyKeyManagerImpl;
import com.google.crypto.tink.internal.MutableKeyCreationRegistry;
import com.google.crypto.tink.internal.MutableParametersRegistry;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.signature.RsaSsaPkcs1Parameters;
import com.google.crypto.tink.signature.RsaSsaPkcs1SignKeyManager;
import com.google.crypto.tink.signature.internal.RsaSsaPkcs1ProtoSerialization;
import com.google.crypto.tink.subtle.EngineFactory;
import com.google.crypto.tink.util.SecretBigInteger;
import com.google.protobuf.CodedOutputStream;
import defpackage.a52;
import defpackage.av3;
import defpackage.b52;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class RsaSsaPkcs1SignKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new a52(), RsaSsaPkcs1PrivateKey.class, PublicKeySign.class);
    public static final PrimitiveConstructor b = PrimitiveConstructor.b(new b52(), RsaSsaPkcs1PublicKey.class, PublicKeyVerify.class);
    public static final PrivateKeyManager c = LegacyKeyManagerImpl.f(c(), PublicKeySign.class, com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.m0());
    public static final KeyManager d = LegacyKeyManagerImpl.e(RsaSsaPkcs1VerifyKeyManager.a(), PublicKeyVerify.class, KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey.f0());
    public static final KeyCreator e = new KeyCreator() { // from class: c52
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return RsaSsaPkcs1SignKeyManager.b((RsaSsaPkcs1Parameters) parameters, num);
        }
    };
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private RsaSsaPkcs1SignKeyManager() {
    }

    public static RsaSsaPkcs1PrivateKey b(RsaSsaPkcs1Parameters rsaSsaPkcs1Parameters, Integer num) throws GeneralSecurityException {
        KeyPairGenerator keyPairGenerator = (KeyPairGenerator) EngineFactory.g.a("RSA");
        keyPairGenerator.initialize(new RSAKeyGenParameterSpec(rsaSsaPkcs1Parameters.d(), new BigInteger(1, rsaSsaPkcs1Parameters.e().toByteArray())));
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
        return RsaSsaPkcs1PrivateKey.f().f(RsaSsaPkcs1PublicKey.e().e(rsaSsaPkcs1Parameters).d(rSAPublicKey.getModulus()).c(num).a()).d(SecretBigInteger.a(rSAPrivateCrtKey.getPrimeP(), InsecureSecretKeyAccess.a()), SecretBigInteger.a(rSAPrivateCrtKey.getPrimeQ(), InsecureSecretKeyAccess.a())).e(SecretBigInteger.a(rSAPrivateCrtKey.getPrivateExponent(), InsecureSecretKeyAccess.a())).c(SecretBigInteger.a(rSAPrivateCrtKey.getPrimeExponentP(), InsecureSecretKeyAccess.a()), SecretBigInteger.a(rSAPrivateCrtKey.getPrimeExponentQ(), InsecureSecretKeyAccess.a())).b(SecretBigInteger.a(rSAPrivateCrtKey.getCrtCoefficient(), InsecureSecretKeyAccess.a())).a();
    }

    public static String c() {
        return "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey";
    }

    public static Map d() {
        HashMap map = new HashMap();
        map.put("RSA_SSA_PKCS1_3072_SHA256_F4", PredefinedSignatureParameters.j);
        RsaSsaPkcs1Parameters.Builder builderC = RsaSsaPkcs1Parameters.b().b(RsaSsaPkcs1Parameters.HashType.b).c(3072);
        BigInteger bigInteger = RsaSsaPkcs1Parameters.e;
        RsaSsaPkcs1Parameters.Builder builderD = builderC.d(bigInteger);
        RsaSsaPkcs1Parameters.Variant variant = RsaSsaPkcs1Parameters.Variant.e;
        map.put("RSA_SSA_PKCS1_3072_SHA256_F4_RAW", builderD.e(variant).a());
        map.put("RSA_SSA_PKCS1_3072_SHA256_F4_WITHOUT_PREFIX", PredefinedSignatureParameters.k);
        map.put("RSA_SSA_PKCS1_4096_SHA512_F4", PredefinedSignatureParameters.l);
        map.put("RSA_SSA_PKCS1_4096_SHA512_F4_RAW", RsaSsaPkcs1Parameters.b().b(RsaSsaPkcs1Parameters.HashType.d).c(CodedOutputStream.DEFAULT_BUFFER_SIZE).d(bigInteger).e(variant).a());
        return map;
    }

    public static void e(boolean z) throws GeneralSecurityException {
        TinkFipsUtil.AlgorithmFipsCompatibility algorithmFipsCompatibility = f;
        if (!algorithmFipsCompatibility.e()) {
            av3.a("Can not use RSA SSA PKCS1 in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        RsaSsaPkcs1ProtoSerialization.p();
        MutableParametersRegistry.a().c(d());
        MutablePrimitiveRegistry.b().c(a);
        MutablePrimitiveRegistry.b().c(b);
        MutableKeyCreationRegistry.f().b(e, RsaSsaPkcs1Parameters.class);
        KeyManagerRegistry.d().h(c, algorithmFipsCompatibility, z);
        KeyManagerRegistry.d().h(d, algorithmFipsCompatibility, false);
    }
}
