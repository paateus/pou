package com.google.crypto.tink.keyderivation;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.internal.InternalConfiguration;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import com.google.crypto.tink.keyderivation.internal.KeyDeriver;
import com.google.crypto.tink.keyderivation.internal.PrfBasedKeyDeriver;
import com.google.crypto.tink.prf.HkdfPrfKey;
import com.google.crypto.tink.subtle.prf.StreamingPrf;
import defpackage.f71;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
class KeysetDeriverConfigurationV0 {
    public static final InternalConfiguration a = b();
    public static final PrimitiveRegistry b = d();

    private KeysetDeriverConfigurationV0() {
    }

    public static InternalConfiguration b() {
        try {
            PrimitiveRegistry.Builder builderD = PrimitiveRegistry.d();
            com.google.crypto.tink.keyderivation.internal.KeysetDeriverWrapper.d(builderD);
            builderD.f(PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.keyderivation.a
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object a(Key key) {
                    return KeysetDeriverConfigurationV0.c((PrfBasedKeyDerivationKey) key);
                }
            }, PrfBasedKeyDerivationKey.class, KeyDeriver.class));
            return InternalConfiguration.a(builderD.d().e());
        } catch (GeneralSecurityException e) {
            jr3.a(e);
            return null;
        }
    }

    public static KeyDeriver c(PrfBasedKeyDerivationKey prfBasedKeyDerivationKey) {
        KeyDeriver keyDeriverC = PrfBasedKeyDeriver.c(b, prfBasedKeyDerivationKey);
        keyDeriverC.a(new byte[]{1});
        return keyDeriverC;
    }

    public static PrimitiveRegistry d() {
        try {
            return PrimitiveRegistry.d().f(PrimitiveConstructor.b(new f71(), HkdfPrfKey.class, StreamingPrf.class)).e();
        } catch (GeneralSecurityException e) {
            jr3.a(e);
            return null;
        }
    }
}
