package com.google.crypto.tink.signature;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.PrivateKeyManager;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.PublicKeyVerify;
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
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.signature.Ed25519Parameters;
import com.google.crypto.tink.signature.Ed25519PrivateKeyManager;
import com.google.crypto.tink.signature.internal.Ed25519ProtoSerialization;
import com.google.crypto.tink.subtle.Ed25519Sign;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import defpackage.ja0;
import defpackage.ka0;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class Ed25519PrivateKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new ja0(), Ed25519PrivateKey.class, PublicKeySign.class);
    public static final PrimitiveConstructor b = PrimitiveConstructor.b(new ka0(), Ed25519PublicKey.class, PublicKeyVerify.class);
    public static final PrivateKeyManager c = LegacyKeyManagerImpl.f(c(), PublicKeySign.class, com.google.crypto.tink.proto.Ed25519PrivateKey.b0());
    public static final KeyManager d = LegacyKeyManagerImpl.e(Ed25519PublicKeyManager.a(), PublicKeyVerify.class, KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, com.google.crypto.tink.proto.Ed25519PublicKey.a0());
    public static final MutableKeyDerivationRegistry.InsecureKeyCreator e = new MutableKeyDerivationRegistry.InsecureKeyCreator() { // from class: la0
        @Override // com.google.crypto.tink.internal.MutableKeyDerivationRegistry.InsecureKeyCreator
        public final Key a(Parameters parameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) {
            return Ed25519PrivateKeyManager.b((Ed25519Parameters) parameters, inputStream, num, secretKeyAccess);
        }
    };
    public static final KeyCreator f = new KeyCreator() { // from class: ma0
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return Ed25519PrivateKeyManager.a((Ed25519Parameters) parameters, num);
        }
    };

    private Ed25519PrivateKeyManager() {
    }

    public static Ed25519PrivateKey a(Ed25519Parameters ed25519Parameters, Integer num) {
        Ed25519Sign.KeyPair keyPairC = Ed25519Sign.KeyPair.c();
        return Ed25519PrivateKey.f(Ed25519PublicKey.e(ed25519Parameters.c(), Bytes.a(keyPairC.b()), num), SecretBytes.a(keyPairC.a(), InsecureSecretKeyAccess.a()));
    }

    public static Ed25519PrivateKey b(Ed25519Parameters ed25519Parameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) {
        Ed25519Sign.KeyPair keyPairD = Ed25519Sign.KeyPair.d(Util.g(inputStream, 32, secretKeyAccess).d(secretKeyAccess));
        return Ed25519PrivateKey.f(Ed25519PublicKey.e(ed25519Parameters.c(), Bytes.a(keyPairD.b()), num), SecretBytes.a(keyPairD.a(), secretKeyAccess));
    }

    public static String c() {
        return "type.googleapis.com/google.crypto.tink.Ed25519PrivateKey";
    }

    public static Map d() {
        HashMap map = new HashMap();
        map.put("ED25519", Ed25519Parameters.b(Ed25519Parameters.Variant.b));
        Ed25519Parameters.Variant variant = Ed25519Parameters.Variant.e;
        map.put("ED25519_RAW", Ed25519Parameters.b(variant));
        map.put("ED25519WithRawOutput", Ed25519Parameters.b(variant));
        return Collections.unmodifiableMap(map);
    }

    public static void e(boolean z) throws GeneralSecurityException {
        if (!TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS.e()) {
            av3.a("Registering AES GCM SIV is not supported in FIPS mode");
            return;
        }
        Ed25519ProtoSerialization.k();
        MutableParametersRegistry.a().c(d());
        MutableKeyCreationRegistry.f().b(f, Ed25519Parameters.class);
        MutableKeyDerivationRegistry.d().a(e, Ed25519Parameters.class);
        MutablePrimitiveRegistry.b().c(a);
        MutablePrimitiveRegistry.b().c(b);
        KeyManagerRegistry.d().g(c, z);
        KeyManagerRegistry.d().g(d, false);
    }
}
