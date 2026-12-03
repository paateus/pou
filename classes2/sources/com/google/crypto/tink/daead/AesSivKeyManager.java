package com.google.crypto.tink.daead;

import com.google.crypto.tink.DeterministicAead;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.daead.AesSivKey;
import com.google.crypto.tink.daead.AesSivKeyManager;
import com.google.crypto.tink.daead.AesSivParameters;
import com.google.crypto.tink.daead.internal.AesSivProtoSerialization;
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
import com.google.crypto.tink.subtle.AesSiv;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesSivKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: b6
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return AesSivKeyManager.c((AesSivKey) key);
        }
    }, AesSivKey.class, DeterministicAead.class);
    public static final KeyManager b = LegacyKeyManagerImpl.e(d(), DeterministicAead.class, KeyData.KeyMaterialType.SYMMETRIC, com.google.crypto.tink.proto.AesSivKey.Z());
    public static final MutableKeyDerivationRegistry.InsecureKeyCreator c = new MutableKeyDerivationRegistry.InsecureKeyCreator() { // from class: c6
        @Override // com.google.crypto.tink.internal.MutableKeyDerivationRegistry.InsecureKeyCreator
        public final Key a(Parameters parameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) {
            return AesSivKeyManager.b((AesSivParameters) parameters, inputStream, num, secretKeyAccess);
        }
    };
    public static final KeyCreator d = new KeyCreator() { // from class: d6
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return AesSivKeyManager.f((AesSivParameters) parameters, num);
        }
    };

    private AesSivKeyManager() {
    }

    public static AesSivKey b(AesSivParameters aesSivParameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) throws InvalidAlgorithmParameterException {
        h(aesSivParameters);
        return AesSivKey.e().e(aesSivParameters).c(num).d(Util.g(inputStream, aesSivParameters.c(), secretKeyAccess)).a();
    }

    public static DeterministicAead c(AesSivKey aesSivKey) throws InvalidAlgorithmParameterException {
        h(aesSivKey.b());
        return AesSiv.a(aesSivKey);
    }

    public static String d() {
        return "type.googleapis.com/google.crypto.tink.AesSivKey";
    }

    public static Map e() {
        HashMap map = new HashMap();
        map.put("AES256_SIV", PredefinedDeterministicAeadParameters.a);
        map.put("AES256_SIV_RAW", AesSivParameters.b().b(64).c(AesSivParameters.Variant.d).a());
        return Collections.unmodifiableMap(map);
    }

    public static AesSivKey f(AesSivParameters aesSivParameters, Integer num) throws InvalidAlgorithmParameterException {
        h(aesSivParameters);
        return AesSivKey.e().e(aesSivParameters).c(num).d(SecretBytes.b(aesSivParameters.c())).a();
    }

    public static void g(boolean z) throws GeneralSecurityException {
        if (!TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS.e()) {
            av3.a("Registering AES SIV is not supported in FIPS mode");
            return;
        }
        AesSivProtoSerialization.i();
        MutablePrimitiveRegistry.b().c(a);
        MutableParametersRegistry.a().c(e());
        MutableKeyDerivationRegistry.d().a(c, AesSivParameters.class);
        MutableKeyCreationRegistry.f().b(d, AesSivParameters.class);
        KeyManagerRegistry.d().g(b, z);
    }

    public static void h(AesSivParameters aesSivParameters) throws InvalidAlgorithmParameterException {
        if (aesSivParameters.c() == 64) {
            return;
        }
        throw new InvalidAlgorithmParameterException("invalid key size: " + aesSivParameters.c() + ". Valid keys must have 64 bytes.");
    }
}
