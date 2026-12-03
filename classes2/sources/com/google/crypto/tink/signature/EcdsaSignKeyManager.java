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
import com.google.crypto.tink.signature.EcdsaParameters;
import com.google.crypto.tink.signature.EcdsaSignKeyManager;
import com.google.crypto.tink.signature.internal.EcdsaProtoSerialization;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.util.SecretBigInteger;
import defpackage.av3;
import defpackage.w90;
import defpackage.x90;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class EcdsaSignKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new w90(), EcdsaPrivateKey.class, PublicKeySign.class);
    public static final PrimitiveConstructor b = PrimitiveConstructor.b(new x90(), EcdsaPublicKey.class, PublicKeyVerify.class);
    public static final PrivateKeyManager c = LegacyKeyManagerImpl.f(c(), PublicKeySign.class, com.google.crypto.tink.proto.EcdsaPrivateKey.b0());
    public static final KeyManager d = LegacyKeyManagerImpl.e(EcdsaVerifyKeyManager.a(), PublicKeyVerify.class, KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, com.google.crypto.tink.proto.EcdsaPublicKey.f0());
    public static final KeyCreator e = new KeyCreator() { // from class: y90
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return EcdsaSignKeyManager.b((EcdsaParameters) parameters, num);
        }
    };
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private EcdsaSignKeyManager() {
    }

    public static EcdsaPrivateKey b(EcdsaParameters ecdsaParameters, Integer num) throws GeneralSecurityException {
        KeyPair keyPairH = EllipticCurves.h(ecdsaParameters.c().a());
        ECPublicKey eCPublicKey = (ECPublicKey) keyPairH.getPublic();
        ECPrivateKey eCPrivateKey = (ECPrivateKey) keyPairH.getPrivate();
        return EcdsaPrivateKey.f().c(EcdsaPublicKey.e().d(ecdsaParameters).c(num).e(eCPublicKey.getW()).a()).b(SecretBigInteger.a(eCPrivateKey.getS(), InsecureSecretKeyAccess.a())).a();
    }

    public static String c() {
        return "type.googleapis.com/google.crypto.tink.EcdsaPrivateKey";
    }

    public static Map d() {
        HashMap map = new HashMap();
        map.put("ECDSA_P256", PredefinedSignatureParameters.a);
        map.put("ECDSA_P256_IEEE_P1363", PredefinedSignatureParameters.d);
        map.put("ECDSA_P256_RAW", EcdsaParameters.b().c(EcdsaParameters.HashType.b).b(EcdsaParameters.CurveType.c).d(EcdsaParameters.SignatureEncoding.b).e(EcdsaParameters.Variant.e).a());
        map.put("ECDSA_P256_IEEE_P1363_WITHOUT_PREFIX", PredefinedSignatureParameters.f);
        map.put("ECDSA_P384", PredefinedSignatureParameters.b);
        map.put("ECDSA_P384_IEEE_P1363", PredefinedSignatureParameters.e);
        EcdsaParameters.Builder builderC = EcdsaParameters.b().c(EcdsaParameters.HashType.d);
        EcdsaParameters.CurveType curveType = EcdsaParameters.CurveType.d;
        EcdsaParameters.Builder builderB = builderC.b(curveType);
        EcdsaParameters.SignatureEncoding signatureEncoding = EcdsaParameters.SignatureEncoding.c;
        EcdsaParameters.Builder builderD = builderB.d(signatureEncoding);
        EcdsaParameters.Variant variant = EcdsaParameters.Variant.b;
        map.put("ECDSA_P384_SHA512", builderD.e(variant).a());
        map.put("ECDSA_P384_SHA384", EcdsaParameters.b().c(EcdsaParameters.HashType.c).b(curveType).d(signatureEncoding).e(variant).a());
        map.put("ECDSA_P521", PredefinedSignatureParameters.c);
        map.put("ECDSA_P521_IEEE_P1363", PredefinedSignatureParameters.g);
        return Collections.unmodifiableMap(map);
    }

    public static void e(boolean z) throws GeneralSecurityException {
        TinkFipsUtil.AlgorithmFipsCompatibility algorithmFipsCompatibility = f;
        if (!algorithmFipsCompatibility.e()) {
            av3.a("Can not use ECDSA in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        EcdsaProtoSerialization.m();
        MutableParametersRegistry.a().c(d());
        MutablePrimitiveRegistry.b().c(a);
        MutablePrimitiveRegistry.b().c(b);
        MutableKeyCreationRegistry.f().b(e, EcdsaParameters.class);
        KeyManagerRegistry.d().h(c, algorithmFipsCompatibility, z);
        KeyManagerRegistry.d().h(d, algorithmFipsCompatibility, false);
    }
}
