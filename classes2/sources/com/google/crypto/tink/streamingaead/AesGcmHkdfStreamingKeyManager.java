package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.StreamingAead;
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
import com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKeyManager;
import com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingParameters;
import com.google.crypto.tink.streamingaead.internal.AesGcmHkdfStreamingProtoSerialization;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import defpackage.h5;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesGcmHkdfStreamingKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new h5(), AesGcmHkdfStreamingKey.class, StreamingAead.class);
    public static final KeyManager b = LegacyKeyManagerImpl.e(d(), StreamingAead.class, KeyData.KeyMaterialType.SYMMETRIC, com.google.crypto.tink.proto.AesGcmHkdfStreamingKey.b0());
    public static final KeyCreator c = new KeyCreator() { // from class: i5
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return AesGcmHkdfStreamingKeyManager.b((AesGcmHkdfStreamingParameters) parameters, num);
        }
    };
    public static final MutableKeyDerivationRegistry.InsecureKeyCreator d = new MutableKeyDerivationRegistry.InsecureKeyCreator() { // from class: j5
        @Override // com.google.crypto.tink.internal.MutableKeyDerivationRegistry.InsecureKeyCreator
        public final Key a(Parameters parameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) {
            return AesGcmHkdfStreamingKeyManager.c((AesGcmHkdfStreamingParameters) parameters, inputStream, num, secretKeyAccess);
        }
    };

    private AesGcmHkdfStreamingKeyManager() {
    }

    public static AesGcmHkdfStreamingKey b(AesGcmHkdfStreamingParameters aesGcmHkdfStreamingParameters, Integer num) {
        return AesGcmHkdfStreamingKey.d(aesGcmHkdfStreamingParameters, SecretBytes.b(aesGcmHkdfStreamingParameters.f()));
    }

    public static AesGcmHkdfStreamingKey c(AesGcmHkdfStreamingParameters aesGcmHkdfStreamingParameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) {
        return AesGcmHkdfStreamingKey.d(aesGcmHkdfStreamingParameters, Util.g(inputStream, aesGcmHkdfStreamingParameters.f(), secretKeyAccess));
    }

    public static String d() {
        return "type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey";
    }

    public static Map e() {
        HashMap map = new HashMap();
        map.put("AES128_GCM_HKDF_4KB", PredefinedStreamingAeadParameters.e);
        map.put("AES128_GCM_HKDF_1MB", PredefinedStreamingAeadParameters.f);
        map.put("AES256_GCM_HKDF_4KB", PredefinedStreamingAeadParameters.g);
        map.put("AES256_GCM_HKDF_1MB", PredefinedStreamingAeadParameters.h);
        return Collections.unmodifiableMap(map);
    }

    public static void f(boolean z) throws GeneralSecurityException {
        if (!TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS.e()) {
            av3.a("Registering AES-GCM HKDF Streaming AEAD is not supported in FIPS mode");
            return;
        }
        AesGcmHkdfStreamingProtoSerialization.g();
        MutableParametersRegistry.a().c(e());
        MutableKeyDerivationRegistry.d().a(d, AesGcmHkdfStreamingParameters.class);
        MutableKeyCreationRegistry.f().b(c, AesGcmHkdfStreamingParameters.class);
        MutablePrimitiveRegistry.b().c(a);
        KeyManagerRegistry.d().g(b, z);
    }
}
