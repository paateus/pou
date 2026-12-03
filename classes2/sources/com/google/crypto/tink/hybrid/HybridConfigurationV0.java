package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.HybridDecrypt;
import com.google.crypto.tink.HybridEncrypt;
import com.google.crypto.tink.internal.InternalConfiguration;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import defpackage.aa0;
import defpackage.hx0;
import defpackage.ix0;
import defpackage.z90;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
class HybridConfigurationV0 {
    public static final InternalConfiguration a = a();

    private HybridConfigurationV0() {
    }

    public static InternalConfiguration a() {
        try {
            PrimitiveRegistry.Builder builderD = PrimitiveRegistry.d();
            HybridEncryptWrapper.e(builderD);
            builderD.f(PrimitiveConstructor.b(new aa0(), EciesPublicKey.class, HybridEncrypt.class));
            builderD.f(PrimitiveConstructor.b(new hx0(), HpkePublicKey.class, HybridEncrypt.class));
            HybridDecryptWrapper.f(builderD);
            builderD.f(PrimitiveConstructor.b(new z90(), EciesPrivateKey.class, HybridDecrypt.class));
            builderD.f(PrimitiveConstructor.b(new ix0(), HpkePrivateKey.class, HybridDecrypt.class));
            return InternalConfiguration.a(builderD.d().e());
        } catch (GeneralSecurityException e) {
            jr3.a(e);
            return null;
        }
    }
}
