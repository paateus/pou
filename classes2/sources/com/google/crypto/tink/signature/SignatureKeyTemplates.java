package com.google.crypto.tink.signature;

import com.google.crypto.tink.proto.EcdsaKeyFormat;
import com.google.crypto.tink.proto.EcdsaParams;
import com.google.crypto.tink.proto.EcdsaSignatureEncoding;
import com.google.crypto.tink.proto.EllipticCurveType;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.proto.RsaSsaPkcs1KeyFormat;
import com.google.crypto.tink.proto.RsaSsaPkcs1Params;
import com.google.crypto.tink.proto.RsaSsaPssKeyFormat;
import com.google.crypto.tink.proto.RsaSsaPssParams;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.protobuf.CodedOutputStream;
import java.math.BigInteger;
import java.security.spec.RSAKeyGenParameterSpec;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class SignatureKeyTemplates {
    public static final KeyTemplate a;
    public static final KeyTemplate b;
    public static final KeyTemplate c;
    public static final KeyTemplate d;
    public static final KeyTemplate e;
    public static final KeyTemplate f;
    public static final KeyTemplate g;
    public static final KeyTemplate h;
    public static final KeyTemplate i;
    public static final KeyTemplate j;
    public static final KeyTemplate k;
    public static final KeyTemplate l;
    public static final KeyTemplate m;
    public static final KeyTemplate n;

    static {
        HashType hashType = HashType.SHA256;
        EllipticCurveType ellipticCurveType = EllipticCurveType.NIST_P256;
        EcdsaSignatureEncoding ecdsaSignatureEncoding = EcdsaSignatureEncoding.DER;
        OutputPrefixType outputPrefixType = OutputPrefixType.TINK;
        a = a(hashType, ellipticCurveType, ecdsaSignatureEncoding, outputPrefixType);
        HashType hashType2 = HashType.SHA512;
        EllipticCurveType ellipticCurveType2 = EllipticCurveType.NIST_P384;
        b = a(hashType2, ellipticCurveType2, ecdsaSignatureEncoding, outputPrefixType);
        EllipticCurveType ellipticCurveType3 = EllipticCurveType.NIST_P521;
        c = a(hashType2, ellipticCurveType3, ecdsaSignatureEncoding, outputPrefixType);
        EcdsaSignatureEncoding ecdsaSignatureEncoding2 = EcdsaSignatureEncoding.IEEE_P1363;
        d = a(hashType, ellipticCurveType, ecdsaSignatureEncoding2, outputPrefixType);
        e = a(hashType2, ellipticCurveType2, ecdsaSignatureEncoding2, outputPrefixType);
        OutputPrefixType outputPrefixType2 = OutputPrefixType.RAW;
        f = a(hashType, ellipticCurveType, ecdsaSignatureEncoding2, outputPrefixType2);
        g = a(hashType2, ellipticCurveType3, ecdsaSignatureEncoding2, outputPrefixType);
        h = (KeyTemplate) KeyTemplate.b0().C(Ed25519PrivateKeyManager.c()).B(outputPrefixType).build();
        i = (KeyTemplate) KeyTemplate.b0().C(Ed25519PrivateKeyManager.c()).B(outputPrefixType2).build();
        BigInteger bigInteger = RSAKeyGenParameterSpec.F4;
        j = b(hashType, 3072, bigInteger, outputPrefixType);
        k = b(hashType, 3072, bigInteger, outputPrefixType2);
        l = b(hashType2, CodedOutputStream.DEFAULT_BUFFER_SIZE, bigInteger, outputPrefixType);
        m = c(hashType, hashType, 32, 3072, bigInteger);
        n = c(hashType2, hashType2, 64, CodedOutputStream.DEFAULT_BUFFER_SIZE, bigInteger);
    }

    private SignatureKeyTemplates() {
    }

    public static KeyTemplate a(HashType hashType, EllipticCurveType ellipticCurveType, EcdsaSignatureEncoding ecdsaSignatureEncoding, OutputPrefixType outputPrefixType) {
        return (KeyTemplate) KeyTemplate.b0().D(((EcdsaKeyFormat) EcdsaKeyFormat.W().B((EcdsaParams) EcdsaParams.b0().D(hashType).B(ellipticCurveType).C(ecdsaSignatureEncoding).build()).build()).toByteString()).C(EcdsaSignKeyManager.c()).B(outputPrefixType).build();
    }

    public static KeyTemplate b(HashType hashType, int i2, BigInteger bigInteger, OutputPrefixType outputPrefixType) {
        return (KeyTemplate) KeyTemplate.b0().D(((RsaSsaPkcs1KeyFormat) RsaSsaPkcs1KeyFormat.a0().C((RsaSsaPkcs1Params) RsaSsaPkcs1Params.X().B(hashType).build()).B(i2).D(ByteString.q(bigInteger.toByteArray())).build()).toByteString()).C(RsaSsaPkcs1SignKeyManager.c()).B(outputPrefixType).build();
    }

    public static KeyTemplate c(HashType hashType, HashType hashType2, int i2, int i3, BigInteger bigInteger) {
        return (KeyTemplate) KeyTemplate.b0().D(((RsaSsaPssKeyFormat) RsaSsaPssKeyFormat.a0().C((RsaSsaPssParams) RsaSsaPssParams.b0().D(hashType).B(hashType2).C(i2).build()).B(i3).D(ByteString.q(bigInteger.toByteArray())).build()).toByteString()).C(RsaSsaPssSignKeyManager.c()).B(OutputPrefixType.TINK).build();
    }
}
