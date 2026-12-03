package com.google.crypto.tink.aead;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.aead.XChaCha20Poly1305Key;
import com.google.crypto.tink.aead.XChaCha20Poly1305KeyManager;
import com.google.crypto.tink.aead.XChaCha20Poly1305Parameters;
import com.google.crypto.tink.aead.internal.XChaCha20Poly1305Jce;
import com.google.crypto.tink.aead.internal.XChaCha20Poly1305ProtoSerialization;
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
import com.google.crypto.tink.subtle.XChaCha20Poly1305;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class XChaCha20Poly1305KeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: ib3
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return XChaCha20Poly1305KeyManager.b((XChaCha20Poly1305Key) key);
        }
    }, XChaCha20Poly1305Key.class, Aead.class);
    public static final KeyManager b = LegacyKeyManagerImpl.e(e(), Aead.class, KeyData.KeyMaterialType.SYMMETRIC, com.google.crypto.tink.proto.XChaCha20Poly1305Key.Z());
    public static final MutableKeyDerivationRegistry.InsecureKeyCreator c = new MutableKeyDerivationRegistry.InsecureKeyCreator() { // from class: jb3
        @Override // com.google.crypto.tink.internal.MutableKeyDerivationRegistry.InsecureKeyCreator
        public final Key a(Parameters parameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) {
            return XChaCha20Poly1305KeyManager.d((XChaCha20Poly1305Parameters) parameters, inputStream, num, secretKeyAccess);
        }
    };
    public static final KeyCreator d = new KeyCreator() { // from class: kb3
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return XChaCha20Poly1305KeyManager.c((XChaCha20Poly1305Parameters) parameters, num);
        }
    };

    private XChaCha20Poly1305KeyManager() {
    }

    public static Aead b(XChaCha20Poly1305Key xChaCha20Poly1305Key) {
        return XChaCha20Poly1305Jce.e() ? XChaCha20Poly1305Jce.c(xChaCha20Poly1305Key) : XChaCha20Poly1305.c(xChaCha20Poly1305Key);
    }

    public static XChaCha20Poly1305Key c(XChaCha20Poly1305Parameters xChaCha20Poly1305Parameters, Integer num) {
        return XChaCha20Poly1305Key.e(xChaCha20Poly1305Parameters.d(), SecretBytes.b(32), num);
    }

    public static XChaCha20Poly1305Key d(XChaCha20Poly1305Parameters xChaCha20Poly1305Parameters, InputStream inputStream, Integer num, SecretKeyAccess secretKeyAccess) {
        return XChaCha20Poly1305Key.e(xChaCha20Poly1305Parameters.d(), Util.g(inputStream, 32, secretKeyAccess), num);
    }

    public static String e() {
        return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
    }

    public static Map f() {
        HashMap map = new HashMap();
        map.put("XCHACHA20_POLY1305", XChaCha20Poly1305Parameters.c(XChaCha20Poly1305Parameters.Variant.b));
        map.put("XCHACHA20_POLY1305_RAW", XChaCha20Poly1305Parameters.c(XChaCha20Poly1305Parameters.Variant.d));
        return Collections.unmodifiableMap(map);
    }

    public static void g(boolean z) {
        if (!TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS.e()) {
            av3.a("Registering XChaCha20Poly1305 is not supported in FIPS mode");
            return;
        }
        XChaCha20Poly1305ProtoSerialization.g();
        MutablePrimitiveRegistry.b().c(a);
        MutableParametersRegistry.a().c(f());
        MutableKeyCreationRegistry.f().b(d, XChaCha20Poly1305Parameters.class);
        MutableKeyDerivationRegistry.d().a(c, XChaCha20Poly1305Parameters.class);
        KeyManagerRegistry.d().g(b, z);
    }
}
