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
import com.google.crypto.tink.signature.RsaSsaPssParameters;
import com.google.crypto.tink.signature.RsaSsaPssSignKeyManager;
import com.google.crypto.tink.signature.internal.RsaSsaPssProtoSerialization;
import com.google.crypto.tink.subtle.EngineFactory;
import com.google.crypto.tink.util.SecretBigInteger;
import com.google.protobuf.CodedOutputStream;
import defpackage.av3;
import defpackage.j52;
import defpackage.k52;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class RsaSsaPssSignKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new j52(), RsaSsaPssPrivateKey.class, PublicKeySign.class);
    public static final PrimitiveConstructor b = PrimitiveConstructor.b(new k52(), RsaSsaPssPublicKey.class, PublicKeyVerify.class);
    public static final PrivateKeyManager c = LegacyKeyManagerImpl.f(c(), PublicKeySign.class, com.google.crypto.tink.proto.RsaSsaPssPrivateKey.m0());
    public static final KeyManager d = LegacyKeyManagerImpl.e(RsaSsaPssVerifyKeyManager.a(), PublicKeyVerify.class, KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, com.google.crypto.tink.proto.RsaSsaPssPublicKey.f0());
    public static final KeyCreator e = new KeyCreator() { // from class: l52
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return RsaSsaPssSignKeyManager.b((RsaSsaPssParameters) parameters, num);
        }
    };
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private RsaSsaPssSignKeyManager() {
    }

    public static RsaSsaPssPrivateKey b(RsaSsaPssParameters rsaSsaPssParameters, Integer num) throws GeneralSecurityException {
        KeyPairGenerator keyPairGenerator = (KeyPairGenerator) EngineFactory.g.a("RSA");
        keyPairGenerator.initialize(new RSAKeyGenParameterSpec(rsaSsaPssParameters.d(), new BigInteger(1, rsaSsaPssParameters.e().toByteArray())));
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
        return RsaSsaPssPrivateKey.f().f(RsaSsaPssPublicKey.e().e(rsaSsaPssParameters).d(rSAPublicKey.getModulus()).c(num).a()).d(SecretBigInteger.a(rSAPrivateCrtKey.getPrimeP(), InsecureSecretKeyAccess.a()), SecretBigInteger.a(rSAPrivateCrtKey.getPrimeQ(), InsecureSecretKeyAccess.a())).e(SecretBigInteger.a(rSAPrivateCrtKey.getPrivateExponent(), InsecureSecretKeyAccess.a())).c(SecretBigInteger.a(rSAPrivateCrtKey.getPrimeExponentP(), InsecureSecretKeyAccess.a()), SecretBigInteger.a(rSAPrivateCrtKey.getPrimeExponentQ(), InsecureSecretKeyAccess.a())).b(SecretBigInteger.a(rSAPrivateCrtKey.getCrtCoefficient(), InsecureSecretKeyAccess.a())).a();
    }

    public static String c() {
        return "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey";
    }

    public static Map d() {
        HashMap map = new HashMap();
        RsaSsaPssParameters.Builder builderB = RsaSsaPssParameters.b();
        RsaSsaPssParameters.HashType hashType = RsaSsaPssParameters.HashType.b;
        RsaSsaPssParameters.Builder builderC = builderB.f(hashType).b(hashType).e(32).c(3072);
        BigInteger bigInteger = RsaSsaPssParameters.g;
        RsaSsaPssParameters.Builder builderD = builderC.d(bigInteger);
        RsaSsaPssParameters.Variant variant = RsaSsaPssParameters.Variant.b;
        map.put("RSA_SSA_PSS_3072_SHA256_F4", builderD.g(variant).a());
        RsaSsaPssParameters.Builder builderD2 = RsaSsaPssParameters.b().f(hashType).b(hashType).e(32).c(3072).d(bigInteger);
        RsaSsaPssParameters.Variant variant2 = RsaSsaPssParameters.Variant.e;
        map.put("RSA_SSA_PSS_3072_SHA256_F4_RAW", builderD2.g(variant2).a());
        map.put("RSA_SSA_PSS_3072_SHA256_SHA256_32_F4", PredefinedSignatureParameters.m);
        RsaSsaPssParameters.Builder builderB2 = RsaSsaPssParameters.b();
        RsaSsaPssParameters.HashType hashType2 = RsaSsaPssParameters.HashType.d;
        map.put("RSA_SSA_PSS_4096_SHA512_F4", builderB2.f(hashType2).b(hashType2).e(64).c(CodedOutputStream.DEFAULT_BUFFER_SIZE).d(bigInteger).g(variant).a());
        map.put("RSA_SSA_PSS_4096_SHA512_F4_RAW", RsaSsaPssParameters.b().f(hashType2).b(hashType2).e(64).c(CodedOutputStream.DEFAULT_BUFFER_SIZE).d(bigInteger).g(variant2).a());
        map.put("RSA_SSA_PSS_4096_SHA512_SHA512_64_F4", PredefinedSignatureParameters.n);
        return Collections.unmodifiableMap(map);
    }

    public static void e(boolean z) throws GeneralSecurityException {
        TinkFipsUtil.AlgorithmFipsCompatibility algorithmFipsCompatibility = f;
        if (!algorithmFipsCompatibility.e()) {
            av3.a("Can not use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        RsaSsaPssProtoSerialization.p();
        MutableParametersRegistry.a().c(d());
        MutablePrimitiveRegistry.b().c(a);
        MutablePrimitiveRegistry.b().c(b);
        MutableKeyCreationRegistry.f().b(e, RsaSsaPssParameters.class);
        KeyManagerRegistry.d().h(c, algorithmFipsCompatibility, z);
        KeyManagerRegistry.d().h(d, algorithmFipsCompatibility, false);
    }
}
