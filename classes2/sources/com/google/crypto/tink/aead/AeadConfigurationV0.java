package com.google.crypto.tink.aead;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.aead.internal.ChaCha20Poly1305Jce;
import com.google.crypto.tink.aead.internal.XChaCha20Poly1305Jce;
import com.google.crypto.tink.internal.InternalConfiguration;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import com.google.crypto.tink.subtle.ChaCha20Poly1305;
import com.google.crypto.tink.subtle.XChaCha20Poly1305;
import defpackage.a4;
import defpackage.b4;
import defpackage.x3;
import defpackage.y3;
import defpackage.z3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
class AeadConfigurationV0 {
    public static final InternalConfiguration a = c();

    private AeadConfigurationV0() {
    }

    public static InternalConfiguration c() {
        try {
            PrimitiveRegistry.Builder builderD = PrimitiveRegistry.d();
            AeadWrapper.f(builderD);
            builderD.f(PrimitiveConstructor.b(new x3(), AesCtrHmacAeadKey.class, Aead.class));
            builderD.f(PrimitiveConstructor.b(new y3(), AesGcmKey.class, Aead.class));
            builderD.f(PrimitiveConstructor.b(new z3(), AesGcmSivKey.class, Aead.class));
            builderD.f(PrimitiveConstructor.b(new a4(), AesEaxKey.class, Aead.class));
            builderD.f(PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.aead.a
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object a(Key key) {
                    return AeadConfigurationV0.d((ChaCha20Poly1305Key) key);
                }
            }, ChaCha20Poly1305Key.class, Aead.class));
            builderD.f(PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.aead.b
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object a(Key key) {
                    return AeadConfigurationV0.e((XChaCha20Poly1305Key) key);
                }
            }, XChaCha20Poly1305Key.class, Aead.class));
            builderD.f(PrimitiveConstructor.b(new b4(), XAesGcmKey.class, Aead.class));
            return InternalConfiguration.a(builderD.d().e());
        } catch (GeneralSecurityException e) {
            jr3.a(e);
            return null;
        }
    }

    public static Aead d(ChaCha20Poly1305Key chaCha20Poly1305Key) {
        return ChaCha20Poly1305Jce.f() ? ChaCha20Poly1305Jce.c(chaCha20Poly1305Key) : ChaCha20Poly1305.c(chaCha20Poly1305Key);
    }

    public static Aead e(XChaCha20Poly1305Key xChaCha20Poly1305Key) {
        return XChaCha20Poly1305Jce.e() ? XChaCha20Poly1305Jce.c(xChaCha20Poly1305Key) : XChaCha20Poly1305.c(xChaCha20Poly1305Key);
    }
}
