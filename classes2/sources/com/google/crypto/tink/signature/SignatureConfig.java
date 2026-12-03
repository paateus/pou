package com.google.crypto.tink.signature;

import com.google.crypto.tink.config.TinkFips;
import com.google.crypto.tink.proto.RegistryConfig;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class SignatureConfig {
    public static final String a = b("type.googleapis.com/google.crypto.tink.EcdsaPublicKey");
    public static final String b = b("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey");
    public static final String c = b("type.googleapis.com/google.crypto.tink.Ed25519PublicKey");
    public static final String d = b("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey");
    public static final String e = b("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey");
    public static final String f = b("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey");
    public static final String g = b("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey");
    public static final String h = b("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey");
    public static final RegistryConfig i = RegistryConfig.U();
    public static final RegistryConfig j = RegistryConfig.U();
    public static final RegistryConfig k = RegistryConfig.U();

    static {
        try {
            a();
        } catch (GeneralSecurityException e2) {
            throw new ExceptionInInitializerError(e2);
        }
    }

    private SignatureConfig() {
    }

    public static void a() throws GeneralSecurityException {
        c();
    }

    public static void c() throws GeneralSecurityException {
        PublicKeySignWrapper.d();
        PublicKeyVerifyWrapper.e();
        EcdsaSignKeyManager.e(true);
        RsaSsaPkcs1SignKeyManager.e(true);
        RsaSsaPssSignKeyManager.e(true);
        if (TinkFips.a()) {
            return;
        }
        Ed25519PrivateKeyManager.e(true);
    }

    public static String b(String str) {
        return str;
    }
}
