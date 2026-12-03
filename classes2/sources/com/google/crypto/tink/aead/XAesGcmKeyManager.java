package com.google.crypto.tink.aead;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.aead.XAesGcmKeyManager;
import com.google.crypto.tink.aead.XAesGcmParameters;
import com.google.crypto.tink.aead.internal.XAesGcmProtoSerialization;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.internal.MutableKeyCreationRegistry;
import com.google.crypto.tink.internal.MutableParametersRegistry;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.b4;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class XAesGcmKeyManager {
    public static final KeyCreator a = new KeyCreator() { // from class: db3
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return XAesGcmKeyManager.b((XAesGcmParameters) parameters, num);
        }
    };
    public static final PrimitiveConstructor b = PrimitiveConstructor.b(new b4(), XAesGcmKey.class, Aead.class);

    private XAesGcmKeyManager() {
    }

    public static XAesGcmKey b(XAesGcmParameters xAesGcmParameters, Integer num) {
        return XAesGcmKey.e(xAesGcmParameters, SecretBytes.b(32), num);
    }

    public static Map c() {
        HashMap map = new HashMap();
        map.put("XAES_256_GCM_192_BIT_NONCE", PredefinedAeadParameters.i);
        map.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", PredefinedAeadParameters.j);
        map.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", PredefinedAeadParameters.k);
        map.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", PredefinedAeadParameters.l);
        return Collections.unmodifiableMap(map);
    }

    public static void d(boolean z) {
        XAesGcmProtoSerialization.g();
        MutableParametersRegistry.a().c(c());
        MutablePrimitiveRegistry.b().c(b);
        MutableKeyCreationRegistry.f().b(a, XAesGcmParameters.class);
    }
}
