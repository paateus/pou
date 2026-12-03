package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.signature.RsaSsaPssPublicKey;
import com.google.crypto.tink.subtle.RsaSsaPssVerifyJce;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
final class JwtRsaSsaPssVerifyKeyManager {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.jwt.g
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return JwtRsaSsaPssVerifyKeyManager.a((JwtRsaSsaPssPublicKey) key);
        }
    }, JwtRsaSsaPssPublicKey.class, JwtPublicKeyVerify.class);

    private JwtRsaSsaPssVerifyKeyManager() {
    }

    public static JwtPublicKeyVerify a(final JwtRsaSsaPssPublicKey jwtRsaSsaPssPublicKey) {
        final PublicKeyVerify publicKeyVerifyB = RsaSsaPssVerifyJce.b(c(jwtRsaSsaPssPublicKey));
        return new JwtPublicKeyVerify() { // from class: com.google.crypto.tink.jwt.JwtRsaSsaPssVerifyKeyManager.1
        };
    }

    public static String b() {
        return "type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPublicKey";
    }

    public static RsaSsaPssPublicKey c(JwtRsaSsaPssPublicKey jwtRsaSsaPssPublicKey) {
        return jwtRsaSsaPssPublicKey.h();
    }
}
