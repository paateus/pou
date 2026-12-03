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
import com.google.crypto.tink.prf.HkdfPrfKey;
import com.google.crypto.tink.prf.HkdfPrfKeyManager;
import com.google.crypto.tink.prf.HkdfPrfParameters;
import com.google.crypto.tink.prf.internal.HkdfPrfProtoSerialization;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.subtle.prf.HkdfStreamingPrf;
import com.google.crypto.tink.subtle.prf.PrfImpl;
import com.google.crypto.tink.subtle.prf.StreamingPrf;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class HkdfPrfKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: cv0
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return HkdfPrfKeyManager.e((HkdfPrfKey) key);
        }
    }, HkdfPrfKey.class, StreamingPrf.class);
    public static final PrimitiveConstructor b = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: dv0
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return HkdfPrfKeyManager.d((HkdfPrfKey) key);
        }
    }, HkdfPrfKey.class, Prf.class);
    public static final KeyManager c = LegacyKeyManagerImpl.e(f(), Prf.class, KeyData.KeyMaterialType.SYMMETRIC, com.google.crypto.tink.proto.HkdfPrfKey.b0());
    public static final KeyCreator d = new KeyCreator() { // from class: ev0
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return HkdfPrfKeyManager.h((HkdfPrfParameters) parameters, num);
        }
    };

    private HkdfPrfKeyManager() {
    }

    public static Prf d(HkdfPrfKey hkdfPrfKey) {
        return PrfImpl.c(e(hkdfPrfKey));
    }

    public static StreamingPrf e(HkdfPrfKey hkdfPrfKey) throws GeneralSecurityException {
        k(hkdfPrfKey.b());
        return HkdfStreamingPrf.g(hkdfPrfKey);
    }

    public static String f() {
        return "type.googleapis.com/google.crypto.tink.HkdfPrfKey";
    }

    public static Map g() {
        HashMap map = new HashMap();
        map.put("HKDF_SHA256", PredefinedPrfParameters.a);
        return Collections.unmodifiableMap(map);
    }

    public static HkdfPrfKey h(HkdfPrfParameters hkdfPrfParameters, Integer num) throws GeneralSecurityException {
        if (num == null) {
            k(hkdfPrfParameters);
            return HkdfPrfKey.d().c(hkdfPrfParameters).b(SecretBytes.b(hkdfPrfParameters.d())).a();
        }
        av3.a("Id Requirement is not supported for HKDF PRF keys");
        return null;
    }

    public static void i(boolean z) throws GeneralSecurityException {
        if (!TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS.e()) {
            av3.a("Registering HKDF PRF is not supported in FIPS mode");
            return;
        }
        HkdfPrfProtoSerialization.h();
        MutablePrimitiveRegistry.b().c(b);
        MutablePrimitiveRegistry.b().c(a);
        MutableKeyCreationRegistry.f().b(d, HkdfPrfParameters.class);
        MutableParametersRegistry.a().c(g());
        KeyManagerRegistry.d().g(c, z);
    }

    public static String j() {
        return f();
    }

    public static void k(HkdfPrfParameters hkdfPrfParameters) throws GeneralSecurityException {
        if (hkdfPrfParameters.d() < 32) {
            av3.a("Key size must be at least 32");
        } else {
            if (hkdfPrfParameters.c() == HkdfPrfParameters.HashType.d || hkdfPrfParameters.c() == HkdfPrfParameters.HashType.f) {
                return;
            }
            av3.a("Hash type must be SHA256 or SHA512");
        }
    }
}
