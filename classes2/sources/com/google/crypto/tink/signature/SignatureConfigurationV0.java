package com.google.crypto.tink.signature;

import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.internal.InternalConfiguration;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import defpackage.a52;
import defpackage.b52;
import defpackage.j52;
import defpackage.ja0;
import defpackage.k52;
import defpackage.ka0;
import defpackage.w90;
import defpackage.x90;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
class SignatureConfigurationV0 {
    public static final InternalConfiguration a = a();

    private SignatureConfigurationV0() {
    }

    public static InternalConfiguration a() {
        try {
            PrimitiveRegistry.Builder builderD = PrimitiveRegistry.d();
            PublicKeySignWrapper.e(builderD);
            PublicKeyVerifyWrapper.f(builderD);
            builderD.f(PrimitiveConstructor.b(new w90(), EcdsaPrivateKey.class, PublicKeySign.class));
            builderD.f(PrimitiveConstructor.b(new x90(), EcdsaPublicKey.class, PublicKeyVerify.class));
            builderD.f(PrimitiveConstructor.b(new j52(), RsaSsaPssPrivateKey.class, PublicKeySign.class));
            builderD.f(PrimitiveConstructor.b(new k52(), RsaSsaPssPublicKey.class, PublicKeyVerify.class));
            builderD.f(PrimitiveConstructor.b(new a52(), RsaSsaPkcs1PrivateKey.class, PublicKeySign.class));
            builderD.f(PrimitiveConstructor.b(new b52(), RsaSsaPkcs1PublicKey.class, PublicKeyVerify.class));
            builderD.f(PrimitiveConstructor.b(new ja0(), Ed25519PrivateKey.class, PublicKeySign.class));
            builderD.f(PrimitiveConstructor.b(new ka0(), Ed25519PublicKey.class, PublicKeyVerify.class));
            return InternalConfiguration.a(builderD.d().e());
        } catch (GeneralSecurityException e) {
            jr3.a(e);
            return null;
        }
    }
}
