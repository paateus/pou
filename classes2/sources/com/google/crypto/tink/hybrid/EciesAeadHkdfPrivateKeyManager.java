package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.HybridDecrypt;
import com.google.crypto.tink.HybridEncrypt;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.PrivateKeyManager;
import com.google.crypto.tink.aead.AesCtrHmacAeadParameters;
import com.google.crypto.tink.aead.AesGcmParameters;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager;
import com.google.crypto.tink.hybrid.EciesParameters;
import com.google.crypto.tink.hybrid.internal.EciesProtoSerialization;
import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.internal.KeyManagerRegistry;
import com.google.crypto.tink.internal.LegacyKeyManagerImpl;
import com.google.crypto.tink.internal.MutableKeyCreationRegistry;
import com.google.crypto.tink.internal.MutableParametersRegistry;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.proto.EciesAeadHkdfPrivateKey;
import com.google.crypto.tink.proto.EciesAeadHkdfPublicKey;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.util.SecretBigInteger;
import defpackage.aa0;
import defpackage.av3;
import defpackage.i71;
import defpackage.z90;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class EciesAeadHkdfPrivateKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new z90(), EciesPrivateKey.class, HybridDecrypt.class);
    public static final PrimitiveConstructor b = PrimitiveConstructor.b(new aa0(), EciesPublicKey.class, HybridEncrypt.class);
    public static final PrivateKeyManager c = LegacyKeyManagerImpl.f(c(), HybridDecrypt.class, EciesAeadHkdfPrivateKey.c0());
    public static final KeyManager d = LegacyKeyManagerImpl.e(EciesAeadHkdfPublicKeyManager.a(), HybridEncrypt.class, KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, EciesAeadHkdfPublicKey.f0());
    public static final KeyCreator e = new KeyCreator() { // from class: ba0
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return EciesAeadHkdfPrivateKeyManager.b((EciesParameters) parameters, num);
        }
    };

    private EciesAeadHkdfPrivateKeyManager() {
    }

    public static EciesPrivateKey b(EciesParameters eciesParameters, Integer num) throws InvalidAlgorithmParameterException {
        KeyPair keyPairH = EllipticCurves.h(f(eciesParameters.e()));
        return EciesPrivateKey.g(EciesPublicKey.f(eciesParameters, ((ECPublicKey) keyPairH.getPublic()).getW(), num), SecretBigInteger.a(((ECPrivateKey) keyPairH.getPrivate()).getS(), InsecureSecretKeyAccess.a()));
    }

    public static String c() {
        return "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey";
    }

    public static Map d() throws GeneralSecurityException {
        HashMap map = new HashMap();
        EciesParameters.Builder builderD = EciesParameters.d();
        EciesParameters.CurveType curveType = EciesParameters.CurveType.b;
        EciesParameters.Builder builderB = builderD.b(curveType);
        EciesParameters.HashType hashType = EciesParameters.HashType.d;
        EciesParameters.Builder builderD2 = builderB.d(hashType);
        EciesParameters.PointFormat pointFormat = EciesParameters.PointFormat.c;
        EciesParameters.Builder builderE = builderD2.e(pointFormat);
        EciesParameters.Variant variant = EciesParameters.Variant.b;
        EciesParameters.Builder builderG = builderE.g(variant);
        AesGcmParameters.Builder builderD3 = AesGcmParameters.b().b(12).c(16).d(16);
        AesGcmParameters.Variant variant2 = AesGcmParameters.Variant.d;
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM", builderG.c(builderD3.e(variant2).a()).a());
        EciesParameters.Builder builderE2 = EciesParameters.d().b(curveType).d(hashType).e(pointFormat);
        EciesParameters.Variant variant3 = EciesParameters.Variant.d;
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM_RAW", builderE2.g(variant3).c(AesGcmParameters.b().b(12).c(16).d(16).e(variant2).a()).a());
        EciesParameters.Builder builderD4 = EciesParameters.d().b(curveType).d(hashType);
        EciesParameters.PointFormat pointFormat2 = EciesParameters.PointFormat.b;
        map.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_GCM", builderD4.e(pointFormat2).g(variant).c(AesGcmParameters.b().b(12).c(16).d(16).e(variant2).a()).a());
        map.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_GCM_RAW", EciesParameters.d().b(curveType).d(hashType).e(pointFormat2).g(variant3).c(AesGcmParameters.b().b(12).c(16).d(16).e(variant2).a()).a());
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM_COMPRESSED_WITHOUT_PREFIX", EciesParameters.d().b(curveType).d(hashType).e(pointFormat2).g(variant3).c(AesGcmParameters.b().b(12).c(16).d(16).e(variant2).a()).a());
        EciesParameters.Builder builderG2 = EciesParameters.d().b(curveType).d(hashType).e(pointFormat).g(variant);
        AesCtrHmacAeadParameters.Builder builderE3 = AesCtrHmacAeadParameters.b().b(16).d(32).f(16).e(16);
        AesCtrHmacAeadParameters.HashType hashType2 = AesCtrHmacAeadParameters.HashType.d;
        AesCtrHmacAeadParameters.Builder builderC = builderE3.c(hashType2);
        AesCtrHmacAeadParameters.Variant variant4 = AesCtrHmacAeadParameters.Variant.d;
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256", builderG2.c(builderC.g(variant4).a()).a());
        map.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256_RAW", EciesParameters.d().b(curveType).d(hashType).e(pointFormat).g(variant3).c(AesCtrHmacAeadParameters.b().b(16).d(32).f(16).e(16).c(hashType2).g(variant4).a()).a());
        map.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256", EciesParameters.d().b(curveType).d(hashType).e(pointFormat2).g(variant).c(AesCtrHmacAeadParameters.b().b(16).d(32).f(16).e(16).c(hashType2).g(variant4).a()).a());
        map.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256_RAW", EciesParameters.d().b(curveType).d(hashType).e(pointFormat2).g(variant3).c(AesCtrHmacAeadParameters.b().b(16).d(32).f(16).e(16).c(hashType2).g(variant4).a()).a());
        return Collections.unmodifiableMap(map);
    }

    public static void e(boolean z) throws GeneralSecurityException {
        if (!TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS.e()) {
            av3.a("Registering ECIES Hybrid Encryption is not supported in FIPS mode");
            return;
        }
        EciesProtoSerialization.l();
        MutableParametersRegistry.a().c(d());
        MutablePrimitiveRegistry.b().c(a);
        MutablePrimitiveRegistry.b().c(b);
        MutableKeyCreationRegistry.f().b(e, EciesParameters.class);
        KeyManagerRegistry.d().g(c, z);
        KeyManagerRegistry.d().g(d, false);
    }

    public static final ECParameterSpec f(EciesParameters.CurveType curveType) throws GeneralSecurityException {
        if (curveType == EciesParameters.CurveType.b) {
            return EllipticCurvesUtil.a;
        }
        if (curveType == EciesParameters.CurveType.c) {
            return EllipticCurvesUtil.b;
        }
        if (curveType == EciesParameters.CurveType.d) {
            return EllipticCurvesUtil.c;
        }
        i71.a("Unsupported curve type: ", curveType);
        return null;
    }
}
