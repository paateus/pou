package com.google.crypto.tink.daead;

import com.google.crypto.tink.DeterministicAead;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.internal.InternalConfiguration;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import com.google.crypto.tink.subtle.AesSiv;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
class DeterministicAeadConfigurationV0 {
    public static final InternalConfiguration a = b();

    private DeterministicAeadConfigurationV0() {
    }

    public static InternalConfiguration b() {
        try {
            PrimitiveRegistry.Builder builderD = PrimitiveRegistry.d();
            DeterministicAeadWrapper.f(builderD);
            builderD.f(PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.daead.a
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object a(Key key) {
                    return DeterministicAeadConfigurationV0.c((AesSivKey) key);
                }
            }, AesSivKey.class, DeterministicAead.class));
            return InternalConfiguration.a(builderD.d().e());
        } catch (GeneralSecurityException e) {
            jr3.a(e);
            return null;
        }
    }

    public static DeterministicAead c(AesSivKey aesSivKey) throws InvalidAlgorithmParameterException {
        if (aesSivKey.b().c() == 64) {
            return AesSiv.a(aesSivKey);
        }
        throw new InvalidAlgorithmParameterException("invalid key size: " + aesSivKey.b().c() + ". Valid keys must have 64 bytes.");
    }
}
