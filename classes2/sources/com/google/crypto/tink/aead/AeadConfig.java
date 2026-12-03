package com.google.crypto.tink.aead;

import com.google.crypto.tink.config.TinkFips;
import com.google.crypto.tink.mac.MacConfig;
import com.google.crypto.tink.proto.RegistryConfig;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AeadConfig {
    public static final String a = b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
    public static final String b = b("type.googleapis.com/google.crypto.tink.AesGcmKey");
    public static final String c = b("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
    public static final String d = b("type.googleapis.com/google.crypto.tink.AesEaxKey");
    public static final String e = b("type.googleapis.com/google.crypto.tink.KmsAeadKey");
    public static final String f = b("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
    public static final String g = b("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
    public static final String h = b("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
    public static final RegistryConfig i;
    public static final RegistryConfig j;
    public static final RegistryConfig k;

    static {
        RegistryConfig registryConfigU = RegistryConfig.U();
        i = registryConfigU;
        j = registryConfigU;
        k = registryConfigU;
        try {
            a();
        } catch (GeneralSecurityException e2) {
            throw new ExceptionInInitializerError(e2);
        }
    }

    private AeadConfig() {
    }

    public static void a() {
        c();
    }

    public static void c() {
        AeadWrapper.e();
        MacConfig.c();
        AesCtrHmacAeadKeyManager.e(true);
        AesGcmKeyManager.f(true);
        if (TinkFips.a()) {
            return;
        }
        AesEaxKeyManager.e(true);
        AesGcmSivKeyManager.e(true);
        ChaCha20Poly1305KeyManager.f(true);
        KmsAeadKeyManager.f(true);
        KmsEnvelopeAeadKeyManager.f(true);
        XChaCha20Poly1305KeyManager.g(true);
        XAesGcmKeyManager.d(true);
    }

    public static String b(String str) {
        return str;
    }
}
