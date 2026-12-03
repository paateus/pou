package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.StreamingAead;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.internal.KeyManagerRegistry;
import com.google.crypto.tink.internal.LegacyKeyManagerImpl;
import com.google.crypto.tink.internal.MutableKeyCreationRegistry;
import com.google.crypto.tink.internal.MutableParametersRegistry;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.streamingaead.AesCtrHmacStreamingKeyManager;
import com.google.crypto.tink.streamingaead.AesCtrHmacStreamingParameters;
import com.google.crypto.tink.streamingaead.internal.AesCtrHmacStreamingProtoSerialization;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import defpackage.w4;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesCtrHmacStreamingKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new w4(), AesCtrHmacStreamingKey.class, StreamingAead.class);
    public static final KeyCreator b = new KeyCreator() { // from class: x4
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return AesCtrHmacStreamingKeyManager.b((AesCtrHmacStreamingParameters) parameters, num);
        }
    };
    public static final KeyManager c = LegacyKeyManagerImpl.e(c(), StreamingAead.class, KeyData.KeyMaterialType.SYMMETRIC, com.google.crypto.tink.proto.AesCtrHmacStreamingKey.b0());

    private AesCtrHmacStreamingKeyManager() {
    }

    public static AesCtrHmacStreamingKey b(AesCtrHmacStreamingParameters aesCtrHmacStreamingParameters, Integer num) {
        return AesCtrHmacStreamingKey.d(aesCtrHmacStreamingParameters, SecretBytes.b(aesCtrHmacStreamingParameters.h()));
    }

    public static String c() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey";
    }

    public static Map d() {
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256_4KB", PredefinedStreamingAeadParameters.a);
        map.put("AES128_CTR_HMAC_SHA256_1MB", PredefinedStreamingAeadParameters.b);
        map.put("AES256_CTR_HMAC_SHA256_4KB", PredefinedStreamingAeadParameters.c);
        map.put("AES256_CTR_HMAC_SHA256_1MB", PredefinedStreamingAeadParameters.d);
        return Collections.unmodifiableMap(map);
    }

    public static void e(boolean z) throws GeneralSecurityException {
        if (!TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS.e()) {
            av3.a("Registering AES CTR HMAC Streaming AEAD is not supported in FIPS mode");
            return;
        }
        AesCtrHmacStreamingProtoSerialization.g();
        MutableParametersRegistry.a().c(d());
        MutableKeyCreationRegistry.f().b(b, AesCtrHmacStreamingParameters.class);
        MutablePrimitiveRegistry.b().c(a);
        KeyManagerRegistry.d().g(c, z);
    }
}
