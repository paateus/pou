package com.google.crypto.tink.jwt;

import com.google.crypto.tink.proto.RegistryConfig;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class JwtSignatureConfig {
    public static final String a = JwtEcdsaVerifyKeyManager.b();
    public static final String b = JwtEcdsaSignKeyManager.d();
    public static final String c = JwtRsaSsaPkcs1SignKeyManager.d();
    public static final String d = JwtRsaSsaPkcs1VerifyKeyManager.b();
    public static final String e = JwtRsaSsaPssSignKeyManager.d();
    public static final String f = JwtRsaSsaPssVerifyKeyManager.b();
    public static final RegistryConfig g = RegistryConfig.U();

    private JwtSignatureConfig() {
    }
}
