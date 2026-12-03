package com.google.crypto.tink.aead;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.aead.AesEaxKeyManager;
import com.google.crypto.tink.aead.AesEaxParameters;
import com.google.crypto.tink.aead.internal.AesEaxProtoSerialization;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.internal.KeyManagerRegistry;
import com.google.crypto.tink.internal.LegacyKeyManagerImpl;
import com.google.crypto.tink.internal.MutableKeyCreationRegistry;
import com.google.crypto.tink.internal.MutableParametersRegistry;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.a4;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesEaxKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new a4(), AesEaxKey.class, Aead.class);
    public static final KeyManager b = LegacyKeyManagerImpl.e(c(), Aead.class, KeyData.KeyMaterialType.SYMMETRIC, com.google.crypto.tink.proto.AesEaxKey.b0());
    public static final KeyCreator c = new KeyCreator() { // from class: c5
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return AesEaxKeyManager.b((AesEaxParameters) parameters, num);
        }
    };

    private AesEaxKeyManager() {
    }

    public static AesEaxKey b(AesEaxParameters aesEaxParameters, Integer num) throws GeneralSecurityException {
        f(aesEaxParameters);
        return AesEaxKey.e().e(aesEaxParameters).c(num).d(SecretBytes.b(aesEaxParameters.d())).a();
    }

    public static String c() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    public static Map d() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_EAX", PredefinedAeadParameters.c);
        AesEaxParameters.Builder builderD = AesEaxParameters.b().b(16).c(16).d(16);
        AesEaxParameters.Variant variant = AesEaxParameters.Variant.d;
        map.put("AES128_EAX_RAW", builderD.e(variant).a());
        map.put("AES256_EAX", PredefinedAeadParameters.d);
        map.put("AES256_EAX_RAW", AesEaxParameters.b().b(16).c(32).d(16).e(variant).a());
        return Collections.unmodifiableMap(map);
    }

    public static void e(boolean z) {
        if (!TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS.e()) {
            av3.a("Registering AES EAX is not supported in FIPS mode");
            return;
        }
        AesEaxProtoSerialization.h();
        MutablePrimitiveRegistry.b().c(a);
        MutableParametersRegistry.a().c(d());
        MutableKeyCreationRegistry.f().b(c, AesEaxParameters.class);
        KeyManagerRegistry.d().g(b, z);
    }

    public static final void f(AesEaxParameters aesEaxParameters) throws GeneralSecurityException {
        if (aesEaxParameters.d() != 24) {
            return;
        }
        av3.a("192 bit AES GCM Parameters are not valid");
    }
}
