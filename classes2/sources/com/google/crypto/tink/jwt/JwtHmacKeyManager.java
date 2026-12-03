package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Mac;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.internal.LegacyKeyManagerImpl;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.jwt.JwtHmacKey;
import com.google.crypto.tink.jwt.JwtHmacKeyManager;
import com.google.crypto.tink.jwt.JwtHmacParameters;
import com.google.crypto.tink.mac.HmacKey;
import com.google.crypto.tink.mac.HmacParameters;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.subtle.PrfMac;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import defpackage.g51;
import defpackage.i71;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class JwtHmacKeyManager {
    public static final KeyManager a = LegacyKeyManagerImpl.e("type.googleapis.com/google.crypto.tink.JwtHmacKey", Void.class, KeyData.KeyMaterialType.SYMMETRIC, com.google.crypto.tink.proto.JwtHmacKey.f0());
    public static final PrimitiveConstructor b = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: h51
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return JwtHmacKeyManager.c((JwtHmacKey) key);
        }
    }, JwtHmacKey.class, JwtMac.class);
    public static final KeyCreator c = new KeyCreator() { // from class: i51
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return JwtHmacKeyManager.d((JwtHmacParameters) parameters, num);
        }
    };
    public static final TinkFipsUtil.AlgorithmFipsCompatibility d = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class JwtHmac implements JwtMac {
        public final Mac a;
        public final String b;
        public final JwtHmacKey c;

        public JwtHmac(Mac mac, JwtHmacKey jwtHmacKey) {
            this.b = jwtHmacKey.b().c().a();
            this.a = mac;
            this.c = jwtHmacKey;
        }
    }

    private JwtHmacKeyManager() {
    }

    public static JwtMac c(JwtHmacKey jwtHmacKey) throws GeneralSecurityException {
        h(jwtHmacKey.b());
        return new JwtHmac(PrfMac.d(HmacKey.e().e(HmacParameters.b().c(jwtHmacKey.b().d()).b(e(jwtHmacKey.b().c())).d(g(jwtHmacKey.b().c())).a()).d(jwtHmacKey.e()).a()), jwtHmacKey);
    }

    public static JwtHmacKey d(JwtHmacParameters jwtHmacParameters, Integer num) throws GeneralSecurityException {
        h(jwtHmacParameters);
        JwtHmacKey.Builder builderE = JwtHmacKey.d().f(jwtHmacParameters).e(SecretBytes.b(jwtHmacParameters.d()));
        if (jwtHmacParameters.a()) {
            if (num == null) {
                av3.a("Cannot create key without ID requirement with parameters with ID requirement");
                return null;
            }
            builderE.d(num.intValue());
        }
        return builderE.a();
    }

    public static HmacParameters.HashType e(JwtHmacParameters.Algorithm algorithm) throws GeneralSecurityException {
        if (algorithm.equals(JwtHmacParameters.Algorithm.b)) {
            return HmacParameters.HashType.d;
        }
        if (algorithm == JwtHmacParameters.Algorithm.c) {
            return HmacParameters.HashType.e;
        }
        if (algorithm == JwtHmacParameters.Algorithm.d) {
            return HmacParameters.HashType.f;
        }
        i71.a("Unsupported algorithm: ", algorithm);
        return null;
    }

    public static String f() {
        return "type.googleapis.com/google.crypto.tink.JwtHmacKey";
    }

    public static int g(JwtHmacParameters.Algorithm algorithm) throws GeneralSecurityException {
        if (algorithm.equals(JwtHmacParameters.Algorithm.b)) {
            return 32;
        }
        if (algorithm == JwtHmacParameters.Algorithm.c) {
            return 48;
        }
        if (algorithm == JwtHmacParameters.Algorithm.d) {
            return 64;
        }
        i71.a("Unsupported algorithm: ", algorithm);
        return 0;
    }

    public static void h(JwtHmacParameters jwtHmacParameters) throws GeneralSecurityException {
        int i = jwtHmacParameters.c().equals(JwtHmacParameters.Algorithm.b) ? 32 : Integer.MAX_VALUE;
        if (jwtHmacParameters.c().equals(JwtHmacParameters.Algorithm.c)) {
            i = 48;
        }
        if (jwtHmacParameters.c().equals(JwtHmacParameters.Algorithm.d)) {
            i = 64;
        }
        if (jwtHmacParameters.d() >= i) {
            return;
        }
        g51.a("Key size must be at least ", i);
    }
}
