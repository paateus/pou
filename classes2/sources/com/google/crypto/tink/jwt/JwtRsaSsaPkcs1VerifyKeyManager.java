package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.signature.RsaSsaPkcs1PublicKey;
import com.google.crypto.tink.subtle.RsaSsaPkcs1VerifyJce;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class JwtRsaSsaPkcs1VerifyKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.jwt.f
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return JwtRsaSsaPkcs1VerifyKeyManager.a((JwtRsaSsaPkcs1PublicKey) key);
        }
    }, JwtRsaSsaPkcs1PublicKey.class, JwtPublicKeyVerify.class);

    private JwtRsaSsaPkcs1VerifyKeyManager() {
    }

    public static JwtPublicKeyVerify a(final JwtRsaSsaPkcs1PublicKey jwtRsaSsaPkcs1PublicKey) {
        final PublicKeyVerify publicKeyVerifyB = RsaSsaPkcs1VerifyJce.b(c(jwtRsaSsaPkcs1PublicKey));
        return new JwtPublicKeyVerify() { // from class: com.google.crypto.tink.jwt.JwtRsaSsaPkcs1VerifyKeyManager.1
        };
    }

    public static String b() {
        return "type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PublicKey";
    }

    public static RsaSsaPkcs1PublicKey c(JwtRsaSsaPkcs1PublicKey jwtRsaSsaPkcs1PublicKey) {
        return jwtRsaSsaPkcs1PublicKey.j();
    }
}
