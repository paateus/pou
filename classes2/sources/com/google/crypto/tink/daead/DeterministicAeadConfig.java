package com.google.crypto.tink.daead;

import com.google.crypto.tink.config.TinkFips;
import com.google.crypto.tink.proto.RegistryConfig;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class DeterministicAeadConfig {
    public static final String a = a("type.googleapis.com/google.crypto.tink.AesSivKey");
    public static final RegistryConfig b = RegistryConfig.U();
    public static final RegistryConfig c = RegistryConfig.U();

    static {
        try {
            b();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private DeterministicAeadConfig() {
    }

    public static void b() throws GeneralSecurityException {
        DeterministicAeadWrapper.e();
        if (TinkFips.a()) {
            return;
        }
        AesSivKeyManager.g(true);
    }

    public static String a(String str) {
        return str;
    }
}
