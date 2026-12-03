package com.google.crypto.tink.aead;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.aead.AesCtrHmacAeadKeyManager;
import com.google.crypto.tink.aead.AesCtrHmacAeadParameters;
import com.google.crypto.tink.aead.internal.AesCtrHmacAeadProtoSerialization;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.internal.KeyManagerRegistry;
import com.google.crypto.tink.internal.LegacyKeyManagerImpl;
import com.google.crypto.tink.internal.MutableKeyCreationRegistry;
import com.google.crypto.tink.internal.MutableKeyDerivationRegistry;
import com.google.crypto.tink.internal.MutableParametersRegistry;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import defpackage.x3;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesCtrHmacAeadKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new x3(), AesCtrHmacAeadKey.class, Aead.class);
    public static final KeyManager b = LegacyKeyManagerImpl.e(c(), Aead.class, KeyData.KeyMaterialType.SYMMETRIC, com.google.crypto.tink.proto.AesCtrHmacAeadKey.b0());
    public static final MutableKeyDerivationRegistry.InsecureKeyCreator c = new MutableKeyDerivationRegistry.InsecureKeyCreator() { // from class: q4
        @Override // com.google.crypto.tink.internal.MutableKeyDerivationRegistry.InsecureKeyCreator
        public final Key a(Parameters parameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) {
            return AesCtrHmacAeadKeyManager.b((AesCtrHmacAeadParameters) parameters, inputStream, num, secretKeyAccess);
        }
    };
    public static final KeyCreator d = new KeyCreator() { // from class: r4
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return AesCtrHmacAeadKeyManager.a((AesCtrHmacAeadParameters) parameters, num);
        }
    };
    public static final TinkFipsUtil.AlgorithmFipsCompatibility e = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private AesCtrHmacAeadKeyManager() {
    }

    public static AesCtrHmacAeadKey a(AesCtrHmacAeadParameters aesCtrHmacAeadParameters, Integer num) throws GeneralSecurityException {
        f(aesCtrHmacAeadParameters);
        return AesCtrHmacAeadKey.e().f(aesCtrHmacAeadParameters).e(num).c(SecretBytes.b(aesCtrHmacAeadParameters.c())).d(SecretBytes.b(aesCtrHmacAeadParameters.e())).a();
    }

    public static AesCtrHmacAeadKey b(AesCtrHmacAeadParameters aesCtrHmacAeadParameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) {
        return AesCtrHmacAeadKey.e().f(aesCtrHmacAeadParameters).e(num).c(Util.g(inputStream, aesCtrHmacAeadParameters.c(), secretKeyAccess)).d(Util.g(inputStream, aesCtrHmacAeadParameters.e(), secretKeyAccess)).a();
    }

    public static String c() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
    }

    public static Map d() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256", PredefinedAeadParameters.e);
        AesCtrHmacAeadParameters.Builder builderE = AesCtrHmacAeadParameters.b().b(16).d(32).f(16).e(16);
        AesCtrHmacAeadParameters.HashType hashType = AesCtrHmacAeadParameters.HashType.d;
        AesCtrHmacAeadParameters.Builder builderC = builderE.c(hashType);
        AesCtrHmacAeadParameters.Variant variant = AesCtrHmacAeadParameters.Variant.d;
        map.put("AES128_CTR_HMAC_SHA256_RAW", builderC.g(variant).a());
        map.put("AES256_CTR_HMAC_SHA256", PredefinedAeadParameters.f);
        map.put("AES256_CTR_HMAC_SHA256_RAW", AesCtrHmacAeadParameters.b().b(32).d(32).f(32).e(16).c(hashType).g(variant).a());
        return Collections.unmodifiableMap(map);
    }

    public static void e(boolean z) {
        TinkFipsUtil.AlgorithmFipsCompatibility algorithmFipsCompatibility = e;
        if (!algorithmFipsCompatibility.e()) {
            av3.a("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        AesCtrHmacAeadProtoSerialization.h();
        MutablePrimitiveRegistry.b().c(a);
        MutableParametersRegistry.a().c(d());
        MutableKeyDerivationRegistry.d().a(c, AesCtrHmacAeadParameters.class);
        MutableKeyCreationRegistry.f().b(d, AesCtrHmacAeadParameters.class);
        KeyManagerRegistry.d().h(b, algorithmFipsCompatibility, z);
    }

    public static void f(AesCtrHmacAeadParameters aesCtrHmacAeadParameters) throws GeneralSecurityException {
        if (aesCtrHmacAeadParameters.c() == 16 || aesCtrHmacAeadParameters.c() == 32) {
            return;
        }
        av3.a("AES key size must be 16 or 32 bytes");
    }
}
