package com.google.crypto.tink.aead;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.aead.AesGcmSivKeyManager;
import com.google.crypto.tink.aead.AesGcmSivParameters;
import com.google.crypto.tink.aead.internal.AesGcmSivProtoSerialization;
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
import defpackage.z3;
import java.io.InputStream;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesGcmSivKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new z3(), AesGcmSivKey.class, Aead.class);
    public static final KeyCreator b = new KeyCreator() { // from class: v5
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return AesGcmSivKeyManager.b((AesGcmSivParameters) parameters, num);
        }
    };
    public static final MutableKeyDerivationRegistry.InsecureKeyCreator c = new MutableKeyDerivationRegistry.InsecureKeyCreator() { // from class: w5
        @Override // com.google.crypto.tink.internal.MutableKeyDerivationRegistry.InsecureKeyCreator
        public final Key a(Parameters parameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) {
            return AesGcmSivKeyManager.c((AesGcmSivParameters) parameters, inputStream, num, secretKeyAccess);
        }
    };
    public static final KeyManager d = LegacyKeyManagerImpl.e("type.googleapis.com/google.crypto.tink.AesGcmSivKey", Aead.class, KeyData.KeyMaterialType.SYMMETRIC, com.google.crypto.tink.proto.AesGcmSivKey.Z());

    private AesGcmSivKeyManager() {
    }

    public static AesGcmSivKey b(AesGcmSivParameters aesGcmSivParameters, Integer num) {
        return AesGcmSivKey.e().e(aesGcmSivParameters).c(num).d(SecretBytes.b(aesGcmSivParameters.c())).a();
    }

    public static AesGcmSivKey c(AesGcmSivParameters aesGcmSivParameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) {
        return AesGcmSivKey.e().e(aesGcmSivParameters).c(num).d(Util.g(inputStream, aesGcmSivParameters.c(), secretKeyAccess)).a();
    }

    public static Map d() throws InvalidAlgorithmParameterException {
        HashMap map = new HashMap();
        AesGcmSivParameters.Builder builderB = AesGcmSivParameters.b().b(16);
        AesGcmSivParameters.Variant variant = AesGcmSivParameters.Variant.b;
        map.put("AES128_GCM_SIV", builderB.c(variant).a());
        AesGcmSivParameters.Builder builderB2 = AesGcmSivParameters.b().b(16);
        AesGcmSivParameters.Variant variant2 = AesGcmSivParameters.Variant.d;
        map.put("AES128_GCM_SIV_RAW", builderB2.c(variant2).a());
        map.put("AES256_GCM_SIV", AesGcmSivParameters.b().b(32).c(variant).a());
        map.put("AES256_GCM_SIV_RAW", AesGcmSivParameters.b().b(32).c(variant2).a());
        return Collections.unmodifiableMap(map);
    }

    public static void e(boolean z) {
        if (!TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS.e()) {
            av3.a("Registering AES GCM SIV is not supported in FIPS mode");
            return;
        }
        AesGcmSivProtoSerialization.g();
        MutableParametersRegistry.a().c(d());
        MutableKeyDerivationRegistry.d().a(c, AesGcmSivParameters.class);
        MutableKeyCreationRegistry.f().b(b, AesGcmSivParameters.class);
        MutablePrimitiveRegistry.b().c(a);
        KeyManagerRegistry.d().g(d, z);
    }
}
