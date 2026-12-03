package com.google.crypto.tink.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.LegacyProtoParameters;
import com.google.crypto.tink.internal.MutableKeyCreationRegistry;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyTemplate;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class MutableKeyCreationRegistry {
    public static final KeyCreator b = new KeyCreator() { // from class: bg1
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return MutableKeyCreationRegistry.e((LegacyProtoParameters) parameters, num);
        }
    };
    public static final MutableKeyCreationRegistry c = g();
    public final Map a = new HashMap();

    public static LegacyProtoKey e(LegacyProtoParameters legacyProtoParameters, Integer num) throws GeneralSecurityException {
        KeyTemplate keyTemplateD = legacyProtoParameters.b().d();
        KeyManager keyManagerC = KeyManagerRegistry.d().c(keyTemplateD.Z());
        if (KeyManagerRegistry.d().f(keyTemplateD.Z())) {
            KeyData keyDataB = keyManagerC.b(keyTemplateD.a0());
            return new LegacyProtoKey(ProtoKeySerialization.b(keyDataB.Z(), keyDataB.a0(), keyDataB.Y(), keyTemplateD.Y(), num), InsecureSecretKeyAccess.a());
        }
        av3.a("Creating new keys is not allowed.");
        return null;
    }

    public static MutableKeyCreationRegistry f() {
        return c;
    }

    public static MutableKeyCreationRegistry g() {
        MutableKeyCreationRegistry mutableKeyCreationRegistry = new MutableKeyCreationRegistry();
        try {
            mutableKeyCreationRegistry.b(b, LegacyProtoParameters.class);
            return mutableKeyCreationRegistry;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("unexpected error.", e);
        }
    }

    public synchronized void b(KeyCreator keyCreator, Class cls) {
        try {
            KeyCreator keyCreator2 = (KeyCreator) this.a.get(cls);
            if (keyCreator2 != null && !keyCreator2.equals(keyCreator)) {
                throw new GeneralSecurityException("Different key creator for parameters class " + cls + " already inserted");
            }
            this.a.put(cls, keyCreator);
        } catch (Throwable th) {
            throw th;
        }
    }

    public Key c(Parameters parameters, Integer num) {
        return d(parameters, num);
    }

    public final synchronized Key d(Parameters parameters, Integer num) {
        KeyCreator keyCreator;
        keyCreator = (KeyCreator) this.a.get(parameters.getClass());
        if (keyCreator == null) {
            throw new GeneralSecurityException("Cannot create a new key for parameters " + parameters + ": no key creator for this class was registered.");
        }
        return keyCreator.a(parameters, num);
    }
}
