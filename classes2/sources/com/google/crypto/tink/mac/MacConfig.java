package com.google.crypto.tink.mac;

import com.google.crypto.tink.config.TinkFips;
import com.google.crypto.tink.proto.RegistryConfig;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class MacConfig {
    public static final String a = b("type.googleapis.com/google.crypto.tink.HmacKey");
    public static final RegistryConfig b;
    public static final RegistryConfig c;
    public static final RegistryConfig d;

    static {
        RegistryConfig registryConfigU = RegistryConfig.U();
        b = registryConfigU;
        c = registryConfigU;
        d = registryConfigU;
        try {
            a();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private MacConfig() {
    }

    public static void a() {
        c();
    }

    public static void c() {
        MacWrapper.e();
        ChunkedMacWrapper.e();
        HmacKeyManager.e(true);
        if (TinkFips.a()) {
            return;
        }
        AesCmacKeyManager.h(true);
    }

    public static String b(String str) {
        return str;
    }
}
