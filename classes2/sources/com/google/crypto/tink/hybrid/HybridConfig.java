package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.aead.AeadConfig;
import com.google.crypto.tink.config.TinkFips;
import com.google.crypto.tink.daead.DeterministicAeadConfig;
import com.google.crypto.tink.hybrid.internal.HpkePrivateKeyManager;
import com.google.crypto.tink.proto.RegistryConfig;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class HybridConfig {
    public static final String a = b("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey");
    public static final String b = b("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey");
    public static final RegistryConfig c = RegistryConfig.U();
    public static final RegistryConfig d = RegistryConfig.U();
    public static final RegistryConfig e = RegistryConfig.U();

    static {
        try {
            a();
        } catch (GeneralSecurityException e2) {
            throw new ExceptionInInitializerError(e2);
        }
    }

    private HybridConfig() {
    }

    public static void a() throws GeneralSecurityException {
        c();
    }

    public static void c() throws GeneralSecurityException {
        HybridDecryptWrapper.e();
        HybridEncryptWrapper.d();
        AeadConfig.c();
        DeterministicAeadConfig.b();
        if (TinkFips.a()) {
            return;
        }
        EciesAeadHkdfPrivateKeyManager.e(true);
        HpkePrivateKeyManager.e(true);
    }

    public static String b(String str) {
        return str;
    }
}
