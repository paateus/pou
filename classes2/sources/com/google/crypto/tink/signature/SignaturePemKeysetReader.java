package com.google.crypto.tink.signature;

import com.google.crypto.tink.KeysetReader;
import com.google.crypto.tink.PemKeyType;
import com.google.crypto.tink.proto.EcdsaParams;
import com.google.crypto.tink.proto.EcdsaSignatureEncoding;
import com.google.crypto.tink.proto.EllipticCurveType;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.proto.RsaSsaPkcs1Params;
import com.google.crypto.tink.proto.RsaSsaPssParams;
import com.google.crypto.tink.signature.internal.SigUtil;
import com.google.crypto.tink.subtle.Enums;
import com.google.crypto.tink.subtle.Random;
import java.io.BufferedReader;
import java.io.IOException;
import java.security.Key;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPublicKey;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class SignaturePemKeysetReader implements KeysetReader {
    public List a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.signature.SignaturePemKeysetReader$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Enums.HashType.values().length];
            a = iArr;
            try {
                iArr[Enums.HashType.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Enums.HashType.SHA384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Enums.HashType.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public List a = new ArrayList();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class PemKey {
        public BufferedReader a;
        public PemKeyType b;

        private PemKey() {
        }
    }

    public static KeyData a(PemKeyType pemKeyType, ECPublicKey eCPublicKey) {
        if (!pemKeyType.b.equals("ECDSA")) {
            o52.a("unsupported EC signature algorithm: ", pemKeyType.b);
            return null;
        }
        return (KeyData) KeyData.b0().C(EcdsaVerifyKeyManager.a()).D(((com.google.crypto.tink.proto.EcdsaPublicKey) com.google.crypto.tink.proto.EcdsaPublicKey.d0().C(0).B((EcdsaParams) EcdsaParams.b0().D(e(pemKeyType)).B(c(pemKeyType)).C(EcdsaSignatureEncoding.DER).build()).D(SigUtil.a(eCPublicKey.getW().getAffineX())).E(SigUtil.a(eCPublicKey.getW().getAffineY())).build()).toByteString()).B(KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC).build();
    }

    public static KeyData b(PemKeyType pemKeyType, RSAPublicKey rSAPublicKey) {
        if (pemKeyType.b.equals("RSASSA-PKCS1-v1_5")) {
            return (KeyData) KeyData.b0().C(RsaSsaPkcs1VerifyKeyManager.a()).D(((com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey) com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey.d0().E(0).D((RsaSsaPkcs1Params) RsaSsaPkcs1Params.X().B(e(pemKeyType)).build()).B(SigUtil.a(rSAPublicKey.getPublicExponent())).C(SigUtil.a(rSAPublicKey.getModulus())).build()).toByteString()).B(KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC).build();
        }
        if (!pemKeyType.b.equals("RSASSA-PSS")) {
            o52.a("unsupported RSA signature algorithm: ", pemKeyType.b);
            return null;
        }
        return (KeyData) KeyData.b0().C(RsaSsaPssVerifyKeyManager.a()).D(((com.google.crypto.tink.proto.RsaSsaPssPublicKey) com.google.crypto.tink.proto.RsaSsaPssPublicKey.d0().E(0).D((RsaSsaPssParams) RsaSsaPssParams.b0().D(e(pemKeyType)).B(e(pemKeyType)).C(d(pemKeyType)).build()).B(SigUtil.a(rSAPublicKey.getPublicExponent())).C(SigUtil.a(rSAPublicKey.getModulus())).build()).toByteString()).B(KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC).build();
    }

    public static EllipticCurveType c(PemKeyType pemKeyType) {
        int i = pemKeyType.c;
        if (i == 256) {
            return EllipticCurveType.NIST_P256;
        }
        if (i == 384) {
            return EllipticCurveType.NIST_P384;
        }
        if (i == 521) {
            return EllipticCurveType.NIST_P521;
        }
        ak.a("unsupported curve for key size: ", pemKeyType.c);
        return null;
    }

    public static int d(PemKeyType pemKeyType) {
        int i = AnonymousClass1.a[pemKeyType.d.ordinal()];
        if (i == 1) {
            return 32;
        }
        if (i == 2) {
            return 48;
        }
        if (i == 3) {
            return 64;
        }
        on.a("unsupported hash type: ", pemKeyType.d.name());
        return 0;
    }

    public static HashType e(PemKeyType pemKeyType) {
        int i = AnonymousClass1.a[pemKeyType.d.ordinal()];
        if (i == 1) {
            return HashType.SHA256;
        }
        if (i == 2) {
            return HashType.SHA384;
        }
        if (i == 3) {
            return HashType.SHA512;
        }
        on.a("unsupported hash type: ", pemKeyType.d.name());
        return null;
    }

    public static Keyset.Key f(BufferedReader bufferedReader, PemKeyType pemKeyType) throws IOException {
        KeyData keyDataA;
        Key keyI = pemKeyType.i(bufferedReader);
        if (keyI == null) {
            return null;
        }
        if (keyI instanceof RSAPublicKey) {
            keyDataA = b(pemKeyType, (RSAPublicKey) keyI);
        } else {
            if (!(keyI instanceof ECPublicKey)) {
                return null;
            }
            keyDataA = a(pemKeyType, (ECPublicKey) keyI);
        }
        return (Keyset.Key) Keyset.Key.d0().C(keyDataA).F(KeyStatusType.ENABLED).E(OutputPrefixType.RAW).D(Random.b()).build();
    }

    @Override // com.google.crypto.tink.KeysetReader
    public Keyset read() throws IOException {
        Keyset.Builder builderC0 = Keyset.c0();
        for (PemKey pemKey : this.a) {
            for (Keyset.Key keyF = f(pemKey.a, pemKey.b); keyF != null; keyF = f(pemKey.a, pemKey.b)) {
                builderC0.B(keyF);
            }
        }
        if (builderC0.D() != 0) {
            builderC0.E(builderC0.C(0).Z());
            return (Keyset) builderC0.build();
        }
        uq0.a("cannot find any key");
        return null;
    }
}
