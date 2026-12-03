package com.google.crypto.tink.mac;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Mac;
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
import com.google.crypto.tink.mac.HmacKeyManager;
import com.google.crypto.tink.mac.HmacParameters;
import com.google.crypto.tink.mac.internal.HmacProtoSerialization;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import defpackage.jv0;
import defpackage.kv0;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class HmacKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new jv0(), HmacKey.class, ChunkedMac.class);
    public static final PrimitiveConstructor b = PrimitiveConstructor.b(new kv0(), HmacKey.class, Mac.class);
    public static final KeyManager c = LegacyKeyManagerImpl.e("type.googleapis.com/google.crypto.tink.HmacKey", Mac.class, KeyData.KeyMaterialType.SYMMETRIC, com.google.crypto.tink.proto.HmacKey.c0());
    public static final MutableKeyDerivationRegistry.InsecureKeyCreator d = new MutableKeyDerivationRegistry.InsecureKeyCreator() { // from class: lv0
        @Override // com.google.crypto.tink.internal.MutableKeyDerivationRegistry.InsecureKeyCreator
        public final Key a(Parameters parameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) {
            return HmacKeyManager.a((HmacParameters) parameters, inputStream, num, secretKeyAccess);
        }
    };
    public static final KeyCreator e = new KeyCreator() { // from class: mv0
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return HmacKeyManager.b((HmacParameters) parameters, num);
        }
    };
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private HmacKeyManager() {
    }

    public static HmacKey a(HmacParameters hmacParameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) {
        return HmacKey.e().e(hmacParameters).d(Util.g(inputStream, hmacParameters.e(), secretKeyAccess)).c(num).a();
    }

    public static HmacKey b(HmacParameters hmacParameters, Integer num) {
        return HmacKey.e().e(hmacParameters).d(SecretBytes.b(hmacParameters.e())).c(num).a();
    }

    public static String c() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
    }

    public static Map d() {
        HashMap map = new HashMap();
        map.put("HMAC_SHA256_128BITTAG", PredefinedMacParameters.a);
        HmacParameters.Builder builderD = HmacParameters.b().c(32).d(16);
        HmacParameters.Variant variant = HmacParameters.Variant.e;
        HmacParameters.Builder builderE = builderD.e(variant);
        HmacParameters.HashType hashType = HmacParameters.HashType.d;
        map.put("HMAC_SHA256_128BITTAG_RAW", builderE.b(hashType).a());
        HmacParameters.Builder builderD2 = HmacParameters.b().c(32).d(32);
        HmacParameters.Variant variant2 = HmacParameters.Variant.b;
        map.put("HMAC_SHA256_256BITTAG", builderD2.e(variant2).b(hashType).a());
        map.put("HMAC_SHA256_256BITTAG_RAW", HmacParameters.b().c(32).d(32).e(variant).b(hashType).a());
        HmacParameters.Builder builderE2 = HmacParameters.b().c(64).d(16).e(variant2);
        HmacParameters.HashType hashType2 = HmacParameters.HashType.f;
        map.put("HMAC_SHA512_128BITTAG", builderE2.b(hashType2).a());
        map.put("HMAC_SHA512_128BITTAG_RAW", HmacParameters.b().c(64).d(16).e(variant).b(hashType2).a());
        map.put("HMAC_SHA512_256BITTAG", HmacParameters.b().c(64).d(32).e(variant2).b(hashType2).a());
        map.put("HMAC_SHA512_256BITTAG_RAW", HmacParameters.b().c(64).d(32).e(variant).b(hashType2).a());
        map.put("HMAC_SHA512_512BITTAG", PredefinedMacParameters.d);
        map.put("HMAC_SHA512_512BITTAG_RAW", HmacParameters.b().c(64).d(64).e(variant).b(hashType2).a());
        return Collections.unmodifiableMap(map);
    }

    public static void e(boolean z) throws GeneralSecurityException {
        TinkFipsUtil.AlgorithmFipsCompatibility algorithmFipsCompatibility = f;
        if (!algorithmFipsCompatibility.e()) {
            av3.a("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        HmacProtoSerialization.h();
        MutablePrimitiveRegistry.b().c(a);
        MutablePrimitiveRegistry.b().c(b);
        MutableParametersRegistry.a().c(d());
        MutableKeyCreationRegistry.f().b(e, HmacParameters.class);
        MutableKeyDerivationRegistry.d().a(d, HmacParameters.class);
        KeyManagerRegistry.d().h(c, algorithmFipsCompatibility, z);
    }
}
