package com.google.crypto.tink.aead;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.aead.AesGcmKeyManager;
import com.google.crypto.tink.aead.AesGcmParameters;
import com.google.crypto.tink.aead.internal.AesGcmProtoSerialization;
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
import defpackage.y3;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesGcmKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new y3(), AesGcmKey.class, Aead.class);
    public static final KeyManager b = LegacyKeyManagerImpl.e(d(), Aead.class, KeyData.KeyMaterialType.SYMMETRIC, com.google.crypto.tink.proto.AesGcmKey.Z());
    public static final MutableKeyDerivationRegistry.InsecureKeyCreator c = new MutableKeyDerivationRegistry.InsecureKeyCreator() { // from class: o5
        @Override // com.google.crypto.tink.internal.MutableKeyDerivationRegistry.InsecureKeyCreator
        public final Key a(Parameters parameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) {
            return AesGcmKeyManager.c((AesGcmParameters) parameters, inputStream, num, secretKeyAccess);
        }
    };
    public static final KeyCreator d = new KeyCreator() { // from class: p5
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return AesGcmKeyManager.b((AesGcmParameters) parameters, num);
        }
    };
    public static final TinkFipsUtil.AlgorithmFipsCompatibility e = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private AesGcmKeyManager() {
    }

    public static AesGcmKey b(AesGcmParameters aesGcmParameters, Integer num) throws GeneralSecurityException {
        g(aesGcmParameters);
        return AesGcmKey.e().e(aesGcmParameters).c(num).d(SecretBytes.b(aesGcmParameters.d())).a();
    }

    public static AesGcmKey c(AesGcmParameters aesGcmParameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        g(aesGcmParameters);
        return AesGcmKey.e().e(aesGcmParameters).c(num).d(Util.g(inputStream, aesGcmParameters.d(), secretKeyAccess)).a();
    }

    public static String d() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    public static Map e() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_GCM", PredefinedAeadParameters.a);
        AesGcmParameters.Builder builderD = AesGcmParameters.b().b(12).c(16).d(16);
        AesGcmParameters.Variant variant = AesGcmParameters.Variant.d;
        map.put("AES128_GCM_RAW", builderD.e(variant).a());
        map.put("AES256_GCM", PredefinedAeadParameters.b);
        map.put("AES256_GCM_RAW", AesGcmParameters.b().b(12).c(32).d(16).e(variant).a());
        return Collections.unmodifiableMap(map);
    }

    public static void f(boolean z) {
        TinkFipsUtil.AlgorithmFipsCompatibility algorithmFipsCompatibility = e;
        if (!algorithmFipsCompatibility.e()) {
            av3.a("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        AesGcmProtoSerialization.g();
        MutablePrimitiveRegistry.b().c(a);
        MutableParametersRegistry.a().c(e());
        MutableKeyDerivationRegistry.d().a(c, AesGcmParameters.class);
        MutableKeyCreationRegistry.f().b(d, AesGcmParameters.class);
        KeyManagerRegistry.d().h(b, algorithmFipsCompatibility, z);
    }

    public static final void g(AesGcmParameters aesGcmParameters) throws GeneralSecurityException {
        if (aesGcmParameters.d() != 24) {
            return;
        }
        av3.a("192 bit AES GCM Parameters are not valid");
    }
}
