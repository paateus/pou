package com.google.crypto.tink.mac;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Mac;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.internal.KeyManagerRegistry;
import com.google.crypto.tink.internal.LegacyKeyManagerImpl;
import com.google.crypto.tink.internal.MutableKeyCreationRegistry;
import com.google.crypto.tink.internal.MutableParametersRegistry;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.mac.AesCmacKey;
import com.google.crypto.tink.mac.AesCmacKeyManager;
import com.google.crypto.tink.mac.AesCmacParameters;
import com.google.crypto.tink.mac.internal.AesCmacProtoSerialization;
import com.google.crypto.tink.mac.internal.ChunkedAesCmacImpl;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.subtle.PrfMac;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesCmacKeyManager {
    public static final KeyCreator a = new KeyCreator() { // from class: d4
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return AesCmacKeyManager.d((AesCmacParameters) parameters, num);
        }
    };
    public static final PrimitiveConstructor b = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: e4
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return AesCmacKeyManager.e((AesCmacKey) key);
        }
    }, AesCmacKey.class, ChunkedMac.class);
    public static final PrimitiveConstructor c = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: f4
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return AesCmacKeyManager.f((AesCmacKey) key);
        }
    }, AesCmacKey.class, Mac.class);
    public static final KeyManager d = LegacyKeyManagerImpl.e("type.googleapis.com/google.crypto.tink.AesCmacKey", Mac.class, KeyData.KeyMaterialType.SYMMETRIC, com.google.crypto.tink.proto.AesCmacKey.b0());

    private AesCmacKeyManager() {
    }

    public static AesCmacKey d(AesCmacParameters aesCmacParameters, Integer num) throws GeneralSecurityException {
        i(aesCmacParameters);
        return AesCmacKey.e().e(aesCmacParameters).c(SecretBytes.b(aesCmacParameters.d())).d(num).a();
    }

    public static ChunkedMac e(AesCmacKey aesCmacKey) throws GeneralSecurityException {
        i(aesCmacKey.b());
        return ChunkedAesCmacImpl.a(aesCmacKey);
    }

    public static Mac f(AesCmacKey aesCmacKey) throws GeneralSecurityException {
        i(aesCmacKey.b());
        return PrfMac.c(aesCmacKey);
    }

    public static Map g() {
        HashMap map = new HashMap();
        AesCmacParameters aesCmacParameters = PredefinedMacParameters.e;
        map.put("AES_CMAC", aesCmacParameters);
        map.put("AES256_CMAC", aesCmacParameters);
        map.put("AES256_CMAC_RAW", AesCmacParameters.b().b(32).c(16).d(AesCmacParameters.Variant.e).a());
        return Collections.unmodifiableMap(map);
    }

    public static void h(boolean z) throws GeneralSecurityException {
        if (!TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS.e()) {
            av3.a("Registering AES CMAC is not supported in FIPS mode");
            return;
        }
        AesCmacProtoSerialization.h();
        MutableKeyCreationRegistry.f().b(a, AesCmacParameters.class);
        MutablePrimitiveRegistry.b().c(b);
        MutablePrimitiveRegistry.b().c(c);
        MutableParametersRegistry.a().c(g());
        KeyManagerRegistry.d().g(d, z);
    }

    public static void i(AesCmacParameters aesCmacParameters) throws GeneralSecurityException {
        if (aesCmacParameters.d() == 32) {
            return;
        }
        av3.a("AesCmacKey size wrong, must be 32 bytes");
    }
}
