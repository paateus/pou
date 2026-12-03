package com.google.crypto.tink.aead;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.KmsClients;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.aead.KmsEnvelopeAeadKeyManager;
import com.google.crypto.tink.aead.LegacyKmsEnvelopeAeadKey;
import com.google.crypto.tink.aead.LegacyKmsEnvelopeAeadParameters;
import com.google.crypto.tink.aead.internal.LegacyFullAead;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.internal.KeyManagerRegistry;
import com.google.crypto.tink.internal.LegacyKeyManagerImpl;
import com.google.crypto.tink.internal.MutableKeyCreationRegistry;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KmsEnvelopeAeadKey;
import defpackage.av3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class KmsEnvelopeAeadKeyManager {
    public static final KeyManager a = LegacyKeyManagerImpl.e(d(), Aead.class, KeyData.KeyMaterialType.SYMMETRIC, KmsEnvelopeAeadKey.Z());
    public static final KeyCreator b = new KeyCreator() { // from class: j71
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return KmsEnvelopeAeadKeyManager.e((LegacyKmsEnvelopeAeadParameters) parameters, num);
        }
    };
    public static final PrimitiveConstructor c = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: k71
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return KmsEnvelopeAeadKeyManager.c((LegacyKmsEnvelopeAeadKey) key);
        }
    }, LegacyKmsEnvelopeAeadKey.class, Aead.class);

    private KmsEnvelopeAeadKeyManager() {
    }

    public static Aead c(LegacyKmsEnvelopeAeadKey legacyKmsEnvelopeAeadKey) {
        String strD = legacyKmsEnvelopeAeadKey.b().d();
        return LegacyFullAead.c(KmsEnvelopeAead.d(legacyKmsEnvelopeAeadKey.b().c(), KmsClients.a(strD).b(strD)), legacyKmsEnvelopeAeadKey.c());
    }

    public static String d() {
        return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
    }

    public static LegacyKmsEnvelopeAeadKey e(LegacyKmsEnvelopeAeadParameters legacyKmsEnvelopeAeadParameters, Integer num) {
        return LegacyKmsEnvelopeAeadKey.e(legacyKmsEnvelopeAeadParameters, num);
    }

    public static void f(boolean z) {
        if (!TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS.e()) {
            av3.a("Registering KMS Envelope AEAD is not supported in FIPS mode");
            return;
        }
        LegacyKmsEnvelopeAeadProtoSerialization.h();
        MutableKeyCreationRegistry.f().b(b, LegacyKmsEnvelopeAeadParameters.class);
        MutablePrimitiveRegistry.b().c(c);
        KeyManagerRegistry.d().g(a, z);
    }
}
