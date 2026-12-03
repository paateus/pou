package com.google.crypto.tink.signature;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.internal.InternalConfiguration;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import com.google.crypto.tink.signature.MlDsaPrivateKey;
import com.google.crypto.tink.signature.MlDsaPublicKey;
import com.google.crypto.tink.signature.SlhDsaPrivateKey;
import com.google.crypto.tink.signature.SlhDsaPublicKey;
import com.google.crypto.tink.signature.internal.MlDsaSignConscrypt;
import com.google.crypto.tink.signature.internal.MlDsaVerifyConscrypt;
import com.google.crypto.tink.signature.internal.SlhDsaSignConscrypt;
import com.google.crypto.tink.signature.internal.SlhDsaVerifyConscrypt;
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
class SignatureConfigurationV1 {
    public static final InternalConfiguration a = a();

    private SignatureConfigurationV1() {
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
            builderD.f(PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: dm2
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object a(Key key) {
                    return MlDsaSignConscrypt.b((MlDsaPrivateKey) key);
                }
            }, MlDsaPrivateKey.class, PublicKeySign.class));
            builderD.f(PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: em2
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object a(Key key) {
                    return MlDsaVerifyConscrypt.b((MlDsaPublicKey) key);
                }
            }, MlDsaPublicKey.class, PublicKeyVerify.class));
            builderD.f(PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: bm2
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object a(Key key) {
                    return SlhDsaSignConscrypt.b((SlhDsaPrivateKey) key);
                }
            }, SlhDsaPrivateKey.class, PublicKeySign.class));
            builderD.f(PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: cm2
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object a(Key key) {
                    return SlhDsaVerifyConscrypt.b((SlhDsaPublicKey) key);
                }
            }, SlhDsaPublicKey.class, PublicKeyVerify.class));
            return InternalConfiguration.a(builderD.e());
        } catch (GeneralSecurityException e) {
            jr3.a(e);
            return null;
        }
    }
}
