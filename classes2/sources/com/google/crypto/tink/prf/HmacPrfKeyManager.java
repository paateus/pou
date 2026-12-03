package com.google.crypto.tink.prf;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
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
import com.google.crypto.tink.prf.HmacPrfKeyManager;
import com.google.crypto.tink.prf.HmacPrfParameters;
import com.google.crypto.tink.prf.internal.HmacPrfProtoSerialization;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import defpackage.nv0;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class HmacPrfKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new nv0(), HmacPrfKey.class, Prf.class);
    public static final KeyManager b = LegacyKeyManagerImpl.e(c(), Prf.class, KeyData.KeyMaterialType.SYMMETRIC, com.google.crypto.tink.proto.HmacPrfKey.b0());
    public static final KeyCreator c = new KeyCreator() { // from class: ov0
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return HmacPrfKeyManager.e((HmacPrfParameters) parameters, num);
        }
    };
    public static final MutableKeyDerivationRegistry.InsecureKeyCreator d = new MutableKeyDerivationRegistry.InsecureKeyCreator() { // from class: pv0
        @Override // com.google.crypto.tink.internal.MutableKeyDerivationRegistry.InsecureKeyCreator
        public final Key a(Parameters parameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) {
            return HmacPrfKeyManager.b((HmacPrfParameters) parameters, inputStream, num, secretKeyAccess);
        }
    };
    public static final TinkFipsUtil.AlgorithmFipsCompatibility e = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private HmacPrfKeyManager() {
    }

    public static HmacPrfKey b(HmacPrfParameters hmacPrfParameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) {
        return HmacPrfKey.d().c(hmacPrfParameters).b(Util.g(inputStream, hmacPrfParameters.d(), secretKeyAccess)).a();
    }

    public static String c() {
        return "type.googleapis.com/google.crypto.tink.HmacPrfKey";
    }

    public static Map d() {
        HashMap map = new HashMap();
        map.put("HMAC_SHA256_PRF", PredefinedPrfParameters.b);
        map.put("HMAC_SHA512_PRF", PredefinedPrfParameters.c);
        return Collections.unmodifiableMap(map);
    }

    public static HmacPrfKey e(HmacPrfParameters hmacPrfParameters, Integer num) throws GeneralSecurityException {
        if (num == null) {
            return HmacPrfKey.d().c(hmacPrfParameters).b(SecretBytes.b(hmacPrfParameters.d())).a();
        }
        av3.a("Id Requirement is not supported for HMAC PRF keys");
        return null;
    }

    public static void f(boolean z) throws GeneralSecurityException {
        TinkFipsUtil.AlgorithmFipsCompatibility algorithmFipsCompatibility = e;
        if (!algorithmFipsCompatibility.e()) {
            av3.a("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        HmacPrfProtoSerialization.h();
        MutablePrimitiveRegistry.b().c(a);
        MutableParametersRegistry.a().c(d());
        MutableKeyCreationRegistry.f().b(c, HmacPrfParameters.class);
        MutableKeyDerivationRegistry.d().a(d, HmacPrfParameters.class);
        KeyManagerRegistry.d().h(b, algorithmFipsCompatibility, z);
    }
}
