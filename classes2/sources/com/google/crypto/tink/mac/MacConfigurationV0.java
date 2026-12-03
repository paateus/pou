package com.google.crypto.tink.mac;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Mac;
import com.google.crypto.tink.internal.InternalConfiguration;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import com.google.crypto.tink.mac.internal.ChunkedAesCmacImpl;
import com.google.crypto.tink.subtle.PrfMac;
import defpackage.av3;
import defpackage.jv0;
import defpackage.kv0;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
class MacConfigurationV0 {
    public static final InternalConfiguration a = c();

    private MacConfigurationV0() {
    }

    public static InternalConfiguration c() {
        try {
            PrimitiveRegistry.Builder builderD = PrimitiveRegistry.d();
            MacWrapper.f(builderD);
            ChunkedMacWrapper.f(builderD);
            builderD.f(PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.mac.a
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object a(Key key) {
                    return MacConfigurationV0.d((AesCmacKey) key);
                }
            }, AesCmacKey.class, Mac.class));
            builderD.f(PrimitiveConstructor.b(new kv0(), HmacKey.class, Mac.class));
            builderD.f(PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.mac.b
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object a(Key key) {
                    return MacConfigurationV0.e((AesCmacKey) key);
                }
            }, AesCmacKey.class, ChunkedMac.class));
            builderD.f(PrimitiveConstructor.b(new jv0(), HmacKey.class, ChunkedMac.class));
            return InternalConfiguration.a(builderD.d().e());
        } catch (GeneralSecurityException e) {
            jr3.a(e);
            return null;
        }
    }

    public static Mac d(AesCmacKey aesCmacKey) throws GeneralSecurityException {
        if (aesCmacKey.b().d() == 32) {
            return PrfMac.c(aesCmacKey);
        }
        av3.a("AesCmac key size is not 32 bytes");
        return null;
    }

    public static ChunkedMac e(AesCmacKey aesCmacKey) throws GeneralSecurityException {
        if (aesCmacKey.b().d() == 32) {
            return ChunkedAesCmacImpl.a(aesCmacKey);
        }
        av3.a("AesCmac key size is not 32 bytes");
        return null;
    }
}
