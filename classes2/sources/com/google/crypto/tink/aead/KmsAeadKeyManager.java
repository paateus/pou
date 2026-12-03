package com.google.crypto.tink.aead;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.KmsClients;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.aead.KmsAeadKeyManager;
import com.google.crypto.tink.aead.LegacyKmsAeadKey;
import com.google.crypto.tink.aead.LegacyKmsAeadParameters;
import com.google.crypto.tink.aead.internal.LegacyFullAead;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.internal.KeyManagerRegistry;
import com.google.crypto.tink.internal.LegacyKeyManagerImpl;
import com.google.crypto.tink.internal.MutableKeyCreationRegistry;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KmsAeadKey;
import defpackage.av3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class KmsAeadKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: g71
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return KmsAeadKeyManager.c((LegacyKmsAeadKey) key);
        }
    }, LegacyKmsAeadKey.class, Aead.class);
    public static final KeyManager b = LegacyKeyManagerImpl.e(d(), Aead.class, KeyData.KeyMaterialType.REMOTE, KmsAeadKey.Z());
    public static final KeyCreator c = new KeyCreator() { // from class: h71
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return KmsAeadKeyManager.e((LegacyKmsAeadParameters) parameters, num);
        }
    };

    private KmsAeadKeyManager() {
    }

    public static Aead c(LegacyKmsAeadKey legacyKmsAeadKey) {
        return LegacyFullAead.c(KmsClients.a(legacyKmsAeadKey.b().c()).b(legacyKmsAeadKey.b().c()), legacyKmsAeadKey.c());
    }

    public static String d() {
        return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
    }

    public static LegacyKmsAeadKey e(LegacyKmsAeadParameters legacyKmsAeadParameters, Integer num) {
        return LegacyKmsAeadKey.e(legacyKmsAeadParameters, num);
    }

    public static void f(boolean z) {
        if (!TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS.e()) {
            av3.a("Registering KMS AEAD is not supported in FIPS mode");
            return;
        }
        LegacyKmsAeadProtoSerialization.g();
        MutablePrimitiveRegistry.b().c(a);
        MutableKeyCreationRegistry.f().b(c, LegacyKmsAeadParameters.class);
        KeyManagerRegistry.d().g(b, z);
    }
}
