package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.InternalConfiguration;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.PrimitiveRegistry;
import com.google.crypto.tink.signature.EcdsaPrivateKey;
import com.google.crypto.tink.signature.EcdsaPublicKey;
import com.google.crypto.tink.signature.RsaSsaPkcs1PrivateKey;
import com.google.crypto.tink.signature.RsaSsaPkcs1PublicKey;
import com.google.crypto.tink.signature.RsaSsaPssPrivateKey;
import com.google.crypto.tink.signature.RsaSsaPssPublicKey;
import com.google.crypto.tink.subtle.EcdsaSignJce;
import com.google.crypto.tink.subtle.EcdsaVerifyJce;
import com.google.crypto.tink.subtle.RsaSsaPkcs1SignJce;
import com.google.crypto.tink.subtle.RsaSsaPkcs1VerifyJce;
import com.google.crypto.tink.subtle.RsaSsaPssSignJce;
import com.google.crypto.tink.subtle.RsaSsaPssVerifyJce;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
class JwtSignatureConfigurationV0 {
    public static final InternalConfiguration a = g();
    public static final TinkFipsUtil.AlgorithmFipsCompatibility b = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    private JwtSignatureConfigurationV0() {
    }

    public static InternalConfiguration g() {
        try {
            PrimitiveRegistry.Builder builderD = PrimitiveRegistry.d();
            JwtPublicKeySignWrapper.d(builderD);
            builderD.f(PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.jwt.h
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object a(Key key) {
                    return JwtSignatureConfigurationV0.h((JwtEcdsaPrivateKey) key);
                }
            }, JwtEcdsaPrivateKey.class, JwtPublicKeySign.class));
            builderD.f(PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.jwt.i
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object a(Key key) {
                    return JwtSignatureConfigurationV0.j((JwtRsaSsaPkcs1PrivateKey) key);
                }
            }, JwtRsaSsaPkcs1PrivateKey.class, JwtPublicKeySign.class));
            builderD.f(PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.jwt.j
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object a(Key key) {
                    return JwtSignatureConfigurationV0.l((JwtRsaSsaPssPrivateKey) key);
                }
            }, JwtRsaSsaPssPrivateKey.class, JwtPublicKeySign.class));
            JwtPublicKeyVerifyWrapper.d(builderD);
            builderD.f(PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.jwt.k
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object a(Key key) {
                    return JwtSignatureConfigurationV0.i((JwtEcdsaPublicKey) key);
                }
            }, JwtEcdsaPublicKey.class, JwtPublicKeyVerify.class));
            builderD.f(PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.jwt.l
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object a(Key key) {
                    return JwtSignatureConfigurationV0.k((JwtRsaSsaPkcs1PublicKey) key);
                }
            }, JwtRsaSsaPkcs1PublicKey.class, JwtPublicKeyVerify.class));
            builderD.f(PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: com.google.crypto.tink.jwt.m
                @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
                public final Object a(Key key) {
                    return JwtSignatureConfigurationV0.m((JwtRsaSsaPssPublicKey) key);
                }
            }, JwtRsaSsaPssPublicKey.class, JwtPublicKeyVerify.class));
            return InternalConfiguration.a(builderD.e());
        } catch (GeneralSecurityException e) {
            jr3.a(e);
            return null;
        }
    }

    public static JwtPublicKeySign h(final JwtEcdsaPrivateKey jwtEcdsaPrivateKey) {
        final PublicKeySign publicKeySignB = EcdsaSignJce.b(n(jwtEcdsaPrivateKey));
        final String strB = jwtEcdsaPrivateKey.b().c().b();
        return new JwtPublicKeySign() { // from class: e61
        };
    }

    public static JwtPublicKeyVerify i(final JwtEcdsaPublicKey jwtEcdsaPublicKey) {
        final PublicKeyVerify publicKeyVerifyB = EcdsaVerifyJce.b(o(jwtEcdsaPublicKey));
        return new JwtPublicKeyVerify() { // from class: d61
        };
    }

    public static JwtPublicKeySign j(final JwtRsaSsaPkcs1PrivateKey jwtRsaSsaPkcs1PrivateKey) {
        final PublicKeySign publicKeySignB = RsaSsaPkcs1SignJce.b(p(jwtRsaSsaPkcs1PrivateKey));
        final String strA = jwtRsaSsaPkcs1PrivateKey.b().c().a();
        return new JwtPublicKeySign() { // from class: b61
        };
    }

    public static JwtPublicKeyVerify k(final JwtRsaSsaPkcs1PublicKey jwtRsaSsaPkcs1PublicKey) {
        final PublicKeyVerify publicKeyVerifyB = RsaSsaPkcs1VerifyJce.b(q(jwtRsaSsaPkcs1PublicKey));
        return new JwtPublicKeyVerify() { // from class: z51
        };
    }

    public static JwtPublicKeySign l(final JwtRsaSsaPssPrivateKey jwtRsaSsaPssPrivateKey) {
        final PublicKeySign publicKeySignB = RsaSsaPssSignJce.b(r(jwtRsaSsaPssPrivateKey));
        final String strA = jwtRsaSsaPssPrivateKey.b().c().a();
        return new JwtPublicKeySign() { // from class: a61
        };
    }

    public static JwtPublicKeyVerify m(final JwtRsaSsaPssPublicKey jwtRsaSsaPssPublicKey) {
        final PublicKeyVerify publicKeyVerifyB = RsaSsaPssVerifyJce.b(s(jwtRsaSsaPssPublicKey));
        return new JwtPublicKeyVerify() { // from class: c61
        };
    }

    public static EcdsaPrivateKey n(JwtEcdsaPrivateKey jwtEcdsaPrivateKey) {
        return jwtEcdsaPrivateKey.f();
    }

    public static EcdsaPublicKey o(JwtEcdsaPublicKey jwtEcdsaPublicKey) {
        return jwtEcdsaPublicKey.e();
    }

    public static RsaSsaPkcs1PrivateKey p(JwtRsaSsaPkcs1PrivateKey jwtRsaSsaPkcs1PrivateKey) {
        return jwtRsaSsaPkcs1PrivateKey.n();
    }

    public static RsaSsaPkcs1PublicKey q(JwtRsaSsaPkcs1PublicKey jwtRsaSsaPkcs1PublicKey) {
        return jwtRsaSsaPkcs1PublicKey.j();
    }

    public static RsaSsaPssPrivateKey r(JwtRsaSsaPssPrivateKey jwtRsaSsaPssPrivateKey) {
        return jwtRsaSsaPssPrivateKey.n();
    }

    public static RsaSsaPssPublicKey s(JwtRsaSsaPssPublicKey jwtRsaSsaPssPublicKey) {
        return jwtRsaSsaPssPublicKey.h();
    }
}
