package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.config.TinkFips;
import com.google.crypto.tink.proto.RegistryConfig;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class StreamingAeadConfig {
    public static final String a = b("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey");
    public static final String b = b("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey");
    public static final RegistryConfig c = RegistryConfig.U();
    public static final RegistryConfig d = RegistryConfig.U();

    static {
        try {
            a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private StreamingAeadConfig() {
    }

    public static void a() throws GeneralSecurityException {
        c();
    }

    public static void c() throws GeneralSecurityException {
        StreamingAeadWrapper.d();
        if (TinkFips.a()) {
            return;
        }
        AesCtrHmacStreamingKeyManager.e(true);
        AesGcmHkdfStreamingKeyManager.f(true);
    }

    public static String b(String str) {
        return str;
    }
}
