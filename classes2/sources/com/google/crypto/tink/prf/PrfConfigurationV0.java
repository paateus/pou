package com.google.crypto.tink.prf;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.internal.InternalConfiguration;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import com.google.crypto.tink.prf.HkdfPrfParameters;
import com.google.crypto.tink.subtle.PrfAesCmac;
import com.google.crypto.tink.subtle.prf.HkdfStreamingPrf;
import com.google.crypto.tink.subtle.prf.PrfImpl;
import defpackage.av3;
import defpackage.nv0;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
class PrfConfigurationV0 {
    public static final InternalConfiguration a = c();

    private PrfConfigurationV0() {
    }

    public static InternalConfiguration c() {
        try {
            PrimitiveRegistry.Builder builderD = PrimitiveRegistry.d();
            PrfSetWrapper.e(builderD);
            builderD.f(PrimitiveConstructor.b(new nv0(), HmacPrfKey.class, Prf.class));
            builderD.f(PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.prf.a
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object a(Key key) {
                    return PrfConfigurationV0.e((HkdfPrfKey) key);
                }
            }, HkdfPrfKey.class, Prf.class));
            builderD.f(PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.prf.b
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object a(Key key) {
                    return PrfConfigurationV0.d((AesCmacPrfKey) key);
                }
            }, AesCmacPrfKey.class, Prf.class));
            return InternalConfiguration.a(builderD.d().e());
        } catch (GeneralSecurityException e) {
            jr3.a(e);
            return null;
        }
    }

    public static Prf d(AesCmacPrfKey aesCmacPrfKey) throws GeneralSecurityException {
        if (aesCmacPrfKey.b().c() == 32) {
            return PrfAesCmac.b(aesCmacPrfKey);
        }
        av3.a("AesCmacPrf key size must be 32 bytes");
        return null;
    }

    public static Prf e(HkdfPrfKey hkdfPrfKey) throws GeneralSecurityException {
        if (hkdfPrfKey.b().d() < 32) {
            av3.a("HkdfPrf key size must be at least 32");
            return null;
        }
        if (hkdfPrfKey.b().c() == HkdfPrfParameters.HashType.d || hkdfPrfKey.b().c() == HkdfPrfParameters.HashType.f) {
            return PrfImpl.c(HkdfStreamingPrf.g(hkdfPrfKey));
        }
        av3.a("HkdfPrf hash type must be SHA256 or SHA512");
        return null;
    }
}
