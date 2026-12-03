package com.google.crypto.tink.aead;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.aead.ChaCha20Poly1305Key;
import com.google.crypto.tink.aead.ChaCha20Poly1305KeyManager;
import com.google.crypto.tink.aead.ChaCha20Poly1305Parameters;
import com.google.crypto.tink.aead.internal.ChaCha20Poly1305Jce;
import com.google.crypto.tink.aead.internal.ChaCha20Poly1305ProtoSerialization;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.internal.KeyManagerRegistry;
import com.google.crypto.tink.internal.LegacyKeyManagerImpl;
import com.google.crypto.tink.internal.MutableKeyCreationRegistry;
import com.google.crypto.tink.internal.MutableParametersRegistry;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.subtle.ChaCha20Poly1305;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ChaCha20Poly1305KeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: qr
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return ChaCha20Poly1305KeyManager.b((ChaCha20Poly1305Key) key);
        }
    }, ChaCha20Poly1305Key.class, Aead.class);
    public static final KeyCreator b = new KeyCreator() { // from class: rr
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return ChaCha20Poly1305KeyManager.c((ChaCha20Poly1305Parameters) parameters, num);
        }
    };
    public static final KeyManager c = LegacyKeyManagerImpl.e(d(), Aead.class, KeyData.KeyMaterialType.SYMMETRIC, com.google.crypto.tink.proto.ChaCha20Poly1305Key.Z());

    private ChaCha20Poly1305KeyManager() {
    }

    public static Aead b(ChaCha20Poly1305Key chaCha20Poly1305Key) {
        return ChaCha20Poly1305Jce.f() ? ChaCha20Poly1305Jce.c(chaCha20Poly1305Key) : ChaCha20Poly1305.c(chaCha20Poly1305Key);
    }

    public static ChaCha20Poly1305Key c(ChaCha20Poly1305Parameters chaCha20Poly1305Parameters, Integer num) {
        return ChaCha20Poly1305Key.e(chaCha20Poly1305Parameters.c(), SecretBytes.b(32), num);
    }

    public static String d() {
        return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
    }

    public static Map e() {
        HashMap map = new HashMap();
        map.put("CHACHA20_POLY1305", ChaCha20Poly1305Parameters.b(ChaCha20Poly1305Parameters.Variant.b));
        map.put("CHACHA20_POLY1305_RAW", ChaCha20Poly1305Parameters.b(ChaCha20Poly1305Parameters.Variant.d));
        return Collections.unmodifiableMap(map);
    }

    public static void f(boolean z) {
        if (!TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS.e()) {
            av3.a("Registering ChaCha20Poly1305 is not supported in FIPS mode");
            return;
        }
        ChaCha20Poly1305ProtoSerialization.g();
        MutablePrimitiveRegistry.b().c(a);
        MutableKeyCreationRegistry.f().b(b, ChaCha20Poly1305Parameters.class);
        MutableParametersRegistry.a().c(e());
        KeyManagerRegistry.d().g(c, z);
    }
}
