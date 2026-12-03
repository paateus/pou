package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.HybridDecrypt;
import com.google.crypto.tink.HybridEncrypt;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.PrivateKeyManager;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.hybrid.HpkeParameters;
import com.google.crypto.tink.hybrid.HpkePrivateKey;
import com.google.crypto.tink.hybrid.HpkeProtoSerialization;
import com.google.crypto.tink.hybrid.HpkePublicKey;
import com.google.crypto.tink.hybrid.internal.HpkePrivateKeyManager;
import com.google.crypto.tink.internal.BigIntegerEncoding;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.internal.KeyManagerRegistry;
import com.google.crypto.tink.internal.LegacyKeyManagerImpl;
import com.google.crypto.tink.internal.MutableKeyCreationRegistry;
import com.google.crypto.tink.internal.MutableParametersRegistry;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import defpackage.hx0;
import defpackage.ix0;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class HpkePrivateKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new ix0(), HpkePrivateKey.class, HybridDecrypt.class);
    public static final PrimitiveConstructor b = PrimitiveConstructor.b(new hx0(), HpkePublicKey.class, HybridEncrypt.class);
    public static final PrivateKeyManager c = LegacyKeyManagerImpl.f(c(), HybridDecrypt.class, com.google.crypto.tink.proto.HpkePrivateKey.c0());
    public static final KeyManager d = LegacyKeyManagerImpl.e(HpkePublicKeyManager.a(), HybridEncrypt.class, KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, com.google.crypto.tink.proto.HpkePublicKey.d0());
    public static final KeyCreator e = new KeyCreator() { // from class: fw0
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return HpkePrivateKeyManager.b((HpkeParameters) parameters, num);
        }
    };

    private HpkePrivateKeyManager() {
    }

    public static HpkePrivateKey b(HpkeParameters hpkeParameters, Integer num) throws GeneralSecurityException {
        Bytes bytesA;
        SecretBytes secretBytesA;
        if (hpkeParameters.e().equals(HpkeParameters.KemId.f)) {
            byte[] bArrB = com.google.crypto.tink.subtle.X25519.b();
            secretBytesA = SecretBytes.a(bArrB, InsecureSecretKeyAccess.a());
            bytesA = Bytes.a(com.google.crypto.tink.subtle.X25519.c(bArrB));
        } else {
            if (!hpkeParameters.e().equals(HpkeParameters.KemId.c) && !hpkeParameters.e().equals(HpkeParameters.KemId.d) && !hpkeParameters.e().equals(HpkeParameters.KemId.e)) {
                av3.a("Unknown KEM ID");
                return null;
            }
            EllipticCurves.CurveType curveTypeD = HpkeUtil.d(hpkeParameters.e());
            KeyPair keyPairG = EllipticCurves.g(curveTypeD);
            bytesA = Bytes.a(EllipticCurves.t(curveTypeD, EllipticCurves.PointFormatType.UNCOMPRESSED, ((ECPublicKey) keyPairG.getPublic()).getW()));
            secretBytesA = SecretBytes.a(BigIntegerEncoding.c(((ECPrivateKey) keyPairG.getPrivate()).getS(), HpkeUtil.a(hpkeParameters.e())), InsecureSecretKeyAccess.a());
        }
        return HpkePrivateKey.f(HpkePublicKey.e(hpkeParameters, bytesA, num), secretBytesA);
    }

    public static String c() {
        return "type.googleapis.com/google.crypto.tink.HpkePrivateKey";
    }

    public static Map d() {
        HashMap map = new HashMap();
        HpkeParameters.Builder builderB = HpkeParameters.b();
        HpkeParameters.Variant variant = HpkeParameters.Variant.b;
        HpkeParameters.Builder builderE = builderB.e(variant);
        HpkeParameters.KemId kemId = HpkeParameters.KemId.f;
        HpkeParameters.Builder builderD = builderE.d(kemId);
        HpkeParameters.KdfId kdfId = HpkeParameters.KdfId.c;
        HpkeParameters.Builder builderC = builderD.c(kdfId);
        HpkeParameters.AeadId aeadId = HpkeParameters.AeadId.c;
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_128_GCM", builderC.b(aeadId).a());
        HpkeParameters.Builder builderB2 = HpkeParameters.b();
        HpkeParameters.Variant variant2 = HpkeParameters.Variant.d;
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_128_GCM_RAW", builderB2.e(variant2).d(kemId).c(kdfId).b(aeadId).a());
        HpkeParameters.Builder builderC2 = HpkeParameters.b().e(variant).d(kemId).c(kdfId);
        HpkeParameters.AeadId aeadId2 = HpkeParameters.AeadId.d;
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_256_GCM", builderC2.b(aeadId2).a());
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_AES_256_GCM_RAW", HpkeParameters.b().e(variant2).d(kemId).c(kdfId).b(aeadId2).a());
        HpkeParameters.Builder builderC3 = HpkeParameters.b().e(variant).d(kemId).c(kdfId);
        HpkeParameters.AeadId aeadId3 = HpkeParameters.AeadId.e;
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_CHACHA20_POLY1305", builderC3.b(aeadId3).a());
        map.put("DHKEM_X25519_HKDF_SHA256_HKDF_SHA256_CHACHA20_POLY1305_RAW", HpkeParameters.b().e(variant2).d(kemId).c(kdfId).b(aeadId3).a());
        HpkeParameters.Builder builderE2 = HpkeParameters.b().e(variant);
        HpkeParameters.KemId kemId2 = HpkeParameters.KemId.c;
        map.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_128_GCM", builderE2.d(kemId2).c(kdfId).b(aeadId).a());
        map.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_128_GCM_RAW", HpkeParameters.b().e(variant2).d(kemId2).c(kdfId).b(aeadId).a());
        map.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_256_GCM", HpkeParameters.b().e(variant).d(kemId2).c(kdfId).b(aeadId2).a());
        map.put("DHKEM_P256_HKDF_SHA256_HKDF_SHA256_AES_256_GCM_RAW", HpkeParameters.b().e(variant2).d(kemId2).c(kdfId).b(aeadId2).a());
        HpkeParameters.Builder builderE3 = HpkeParameters.b().e(variant);
        HpkeParameters.KemId kemId3 = HpkeParameters.KemId.d;
        HpkeParameters.Builder builderD2 = builderE3.d(kemId3);
        HpkeParameters.KdfId kdfId2 = HpkeParameters.KdfId.d;
        map.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_128_GCM", builderD2.c(kdfId2).b(aeadId).a());
        map.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_128_GCM_RAW", HpkeParameters.b().e(variant2).d(kemId3).c(kdfId2).b(aeadId).a());
        map.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_256_GCM", HpkeParameters.b().e(variant).d(kemId3).c(kdfId2).b(aeadId2).a());
        map.put("DHKEM_P384_HKDF_SHA384_HKDF_SHA384_AES_256_GCM_RAW", HpkeParameters.b().e(variant2).d(kemId3).c(kdfId2).b(aeadId2).a());
        HpkeParameters.Builder builderE4 = HpkeParameters.b().e(variant);
        HpkeParameters.KemId kemId4 = HpkeParameters.KemId.e;
        HpkeParameters.Builder builderD3 = builderE4.d(kemId4);
        HpkeParameters.KdfId kdfId3 = HpkeParameters.KdfId.e;
        map.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_128_GCM", builderD3.c(kdfId3).b(aeadId).a());
        map.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_128_GCM_RAW", HpkeParameters.b().e(variant2).d(kemId4).c(kdfId3).b(aeadId).a());
        map.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_256_GCM", HpkeParameters.b().e(variant).d(kemId4).c(kdfId3).b(aeadId2).a());
        map.put("DHKEM_P521_HKDF_SHA512_HKDF_SHA512_AES_256_GCM_RAW", HpkeParameters.b().e(variant2).d(kemId4).c(kdfId3).b(aeadId2).a());
        return Collections.unmodifiableMap(map);
    }

    public static void e(boolean z) throws GeneralSecurityException {
        if (!TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS.e()) {
            av3.a("Registering HPKE Hybrid Encryption is not supported in FIPS mode");
            return;
        }
        HpkeProtoSerialization.m();
        MutableParametersRegistry.a().c(d());
        MutablePrimitiveRegistry.b().c(a);
        MutablePrimitiveRegistry.b().c(b);
        MutableKeyCreationRegistry.f().b(e, HpkeParameters.class);
        KeyManagerRegistry.d().g(c, z);
        KeyManagerRegistry.d().g(d, false);
    }
}
