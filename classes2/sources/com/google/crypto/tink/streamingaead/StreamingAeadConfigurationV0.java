package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.StreamingAead;
import com.google.crypto.tink.internal.InternalConfiguration;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import defpackage.h5;
import defpackage.w4;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
class StreamingAeadConfigurationV0 {
    public static final InternalConfiguration a = a();

    private StreamingAeadConfigurationV0() {
    }

    public static InternalConfiguration a() {
        try {
            PrimitiveRegistry.Builder builderD = PrimitiveRegistry.d();
            StreamingAeadWrapper.e(builderD);
            builderD.f(PrimitiveConstructor.b(new h5(), AesGcmHkdfStreamingKey.class, StreamingAead.class));
            builderD.f(PrimitiveConstructor.b(new w4(), AesCtrHmacStreamingKey.class, StreamingAead.class));
            return InternalConfiguration.a(builderD.d().e());
        } catch (GeneralSecurityException e) {
            jr3.a(e);
            return null;
        }
    }
}
