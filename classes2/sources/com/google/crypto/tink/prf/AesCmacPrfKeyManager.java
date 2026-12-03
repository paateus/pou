package com.google.crypto.tink.prf;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.internal.KeyManagerRegistry;
import com.google.crypto.tink.internal.LegacyKeyManagerImpl;
import com.google.crypto.tink.internal.MutableKeyCreationRegistry;
import com.google.crypto.tink.internal.MutableParametersRegistry;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.AesCmacPrfKeyManager;
import com.google.crypto.tink.prf.AesCmacPrfParameters;
import com.google.crypto.tink.prf.internal.AesCmacPrfProtoSerialization;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.subtle.PrfAesCmac;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesCmacPrfKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: g4
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return AesCmacPrfKeyManager.c((AesCmacPrfKey) key);
        }
    }, AesCmacPrfKey.class, Prf.class);
    public static final KeyManager b = LegacyKeyManagerImpl.e(d(), Prf.class, KeyData.KeyMaterialType.SYMMETRIC, com.google.crypto.tink.proto.AesCmacPrfKey.Z());
    public static final KeyCreator c = new KeyCreator() { // from class: h4
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return AesCmacPrfKeyManager.f((AesCmacPrfParameters) parameters, num);
        }
    };

    private AesCmacPrfKeyManager() {
    }

    public static Prf c(AesCmacPrfKey aesCmacPrfKey) throws GeneralSecurityException {
        h(aesCmacPrfKey.b());
        return PrfAesCmac.b(aesCmacPrfKey);
    }

    public static String d() {
        return "type.googleapis.com/google.crypto.tink.AesCmacPrfKey";
    }

    public static Map e() {
        HashMap map = new HashMap();
        AesCmacPrfParameters aesCmacPrfParameters = PredefinedPrfParameters.d;
        map.put("AES256_CMAC_PRF", aesCmacPrfParameters);
        map.put("AES_CMAC_PRF", aesCmacPrfParameters);
        return Collections.unmodifiableMap(map);
    }

    public static AesCmacPrfKey f(AesCmacPrfParameters aesCmacPrfParameters, Integer num) throws GeneralSecurityException {
        if (num == null) {
            h(aesCmacPrfParameters);
            return AesCmacPrfKey.d(aesCmacPrfParameters, SecretBytes.b(aesCmacPrfParameters.c()));
        }
        av3.a("Id Requirement is not supported for AES CMAC PRF keys");
        return null;
    }

    public static void g(boolean z) throws GeneralSecurityException {
        if (!TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS.e()) {
            av3.a("Registering AES CMAC PRF is not supported in FIPS mode");
            return;
        }
        AesCmacPrfProtoSerialization.g();
        MutableKeyCreationRegistry.f().b(c, AesCmacPrfParameters.class);
        MutablePrimitiveRegistry.b().c(a);
        MutableParametersRegistry.a().c(e());
        KeyManagerRegistry.d().g(b, z);
    }

    public static void h(AesCmacPrfParameters aesCmacPrfParameters) throws GeneralSecurityException {
        if (aesCmacPrfParameters.c() == 32) {
            return;
        }
        av3.a("Key size must be 32 bytes");
    }
}
