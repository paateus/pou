package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.internal.BigIntegerEncoding;
import com.google.crypto.tink.internal.KeyParser;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.MutableSerializationRegistry;
import com.google.crypto.tink.internal.ParametersParser;
import com.google.crypto.tink.internal.ParametersSerializer;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.ProtoParametersSerialization;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.proto.EcdsaKeyFormat;
import com.google.crypto.tink.proto.EcdsaParams;
import com.google.crypto.tink.proto.EcdsaSignatureEncoding;
import com.google.crypto.tink.proto.EllipticCurveType;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.signature.EcdsaParameters;
import com.google.crypto.tink.signature.EcdsaPrivateKey;
import com.google.crypto.tink.signature.EcdsaPublicKey;
import com.google.crypto.tink.signature.internal.EcdsaProtoSerialization;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBigInteger;
import defpackage.av3;
import defpackage.bv3;
import defpackage.i71;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class EcdsaProtoSerialization {
    public static final Bytes a;
    public static final Bytes b;
    public static final ParametersSerializer c;
    public static final ParametersParser d;
    public static final KeySerializer e;
    public static final KeyParser f;
    public static final KeySerializer g;
    public static final KeyParser h;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.signature.internal.EcdsaProtoSerialization$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[EcdsaSignatureEncoding.values().length];
            d = iArr;
            try {
                iArr[EcdsaSignatureEncoding.IEEE_P1363.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[EcdsaSignatureEncoding.DER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EllipticCurveType.values().length];
            c = iArr2;
            try {
                iArr2[EllipticCurveType.NIST_P256.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                c[EllipticCurveType.NIST_P384.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                c[EllipticCurveType.NIST_P521.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr3 = new int[OutputPrefixType.values().length];
            b = iArr3;
            try {
                iArr3[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr4 = new int[HashType.values().length];
            a = iArr4;
            try {
                iArr4[HashType.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[HashType.SHA384.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[HashType.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey");
        a = bytesI;
        Bytes bytesI2 = Util.i("type.googleapis.com/google.crypto.tink.EcdsaPublicKey");
        b = bytesI2;
        c = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: q90
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return EcdsaProtoSerialization.o((EcdsaParameters) parameters);
            }
        }, EcdsaParameters.class, ProtoParametersSerialization.class);
        d = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: r90
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return EcdsaProtoSerialization.j((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        e = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: s90
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return EcdsaProtoSerialization.q((EcdsaPublicKey) key, secretKeyAccess);
            }
        }, EcdsaPublicKey.class, ProtoKeySerialization.class);
        f = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: t90
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return EcdsaProtoSerialization.l((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI2, ProtoKeySerialization.class);
        g = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: u90
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return EcdsaProtoSerialization.p((EcdsaPrivateKey) key, secretKeyAccess);
            }
        }, EcdsaPrivateKey.class, ProtoKeySerialization.class);
        h = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: v90
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return EcdsaProtoSerialization.k((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
    }

    private EcdsaProtoSerialization() {
    }

    public static int g(EcdsaParameters.CurveType curveType) throws GeneralSecurityException {
        if (EcdsaParameters.CurveType.c.equals(curveType)) {
            return 33;
        }
        if (EcdsaParameters.CurveType.d.equals(curveType)) {
            return 49;
        }
        if (EcdsaParameters.CurveType.e.equals(curveType)) {
            return 67;
        }
        i71.a("Unable to serialize CurveType ", curveType);
        return 0;
    }

    public static EcdsaParams h(EcdsaParameters ecdsaParameters) {
        return (EcdsaParams) EcdsaParams.b0().D(u(ecdsaParameters.d())).B(t(ecdsaParameters.c())).C(w(ecdsaParameters.e())).build();
    }

    public static com.google.crypto.tink.proto.EcdsaPublicKey i(EcdsaPublicKey ecdsaPublicKey) throws GeneralSecurityException {
        int iG = g(ecdsaPublicKey.b().c());
        ECPoint eCPointG = ecdsaPublicKey.g();
        return (com.google.crypto.tink.proto.EcdsaPublicKey) com.google.crypto.tink.proto.EcdsaPublicKey.d0().B(h(ecdsaPublicKey.b())).D(ByteString.q(BigIntegerEncoding.c(eCPointG.getAffineX(), iG))).E(ByteString.q(BigIntegerEncoding.c(eCPointG.getAffineY(), iG))).build();
    }

    public static EcdsaParameters j(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
            on.a("Wrong type URL in call to EcdsaProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            EcdsaKeyFormat ecdsaKeyFormatX = EcdsaKeyFormat.X(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            return EcdsaParameters.b().c(s(ecdsaKeyFormatX.V().a0())).d(x(ecdsaKeyFormatX.V().Z())).b(r(ecdsaKeyFormatX.V().X())).e(y(protoParametersSerialization.d().Y())).a();
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing EcdsaParameters failed: ", e2);
            return null;
        }
    }

    public static EcdsaPrivateKey k(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
            on.a("Wrong type URL in call to EcdsaProtoSerialization.parsePrivateKey: ", protoKeySerialization.f());
            return null;
        }
        try {
            com.google.crypto.tink.proto.EcdsaPrivateKey ecdsaPrivateKeyA0 = com.google.crypto.tink.proto.EcdsaPrivateKey.a0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (ecdsaPrivateKeyA0.Y() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            com.google.crypto.tink.proto.EcdsaPublicKey ecdsaPublicKeyX = ecdsaPrivateKeyA0.X();
            if (ecdsaPublicKeyX.a0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return EcdsaPrivateKey.f().c(EcdsaPublicKey.e().d(EcdsaParameters.b().c(s(ecdsaPublicKeyX.Z().a0())).d(x(ecdsaPublicKeyX.Z().Z())).b(r(ecdsaPublicKeyX.Z().X())).e(y(protoKeySerialization.e())).a()).e(new ECPoint(BigIntegerEncoding.a(ecdsaPublicKeyX.b0().L()), BigIntegerEncoding.a(ecdsaPublicKeyX.c0().L()))).c(protoKeySerialization.c()).a()).b(SecretBigInteger.a(BigIntegerEncoding.a(ecdsaPrivateKeyA0.W().L()), SecretKeyAccess.b(secretKeyAccess))).a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            av3.a("Parsing EcdsaPrivateKey failed");
            return null;
        }
    }

    public static EcdsaPublicKey l(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.EcdsaPublicKey")) {
            on.a("Wrong type URL in call to EcdsaProtoSerialization.parsePublicKey: ", protoKeySerialization.f());
            return null;
        }
        try {
            com.google.crypto.tink.proto.EcdsaPublicKey ecdsaPublicKeyE0 = com.google.crypto.tink.proto.EcdsaPublicKey.e0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (ecdsaPublicKeyE0.a0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return EcdsaPublicKey.e().d(EcdsaParameters.b().c(s(ecdsaPublicKeyE0.Z().a0())).d(x(ecdsaPublicKeyE0.Z().Z())).b(r(ecdsaPublicKeyE0.Z().X())).e(y(protoKeySerialization.e())).a()).e(new ECPoint(BigIntegerEncoding.a(ecdsaPublicKeyE0.b0().L()), BigIntegerEncoding.a(ecdsaPublicKeyE0.c0().L()))).c(protoKeySerialization.c()).a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            av3.a("Parsing EcdsaPublicKey failed");
            return null;
        }
    }

    public static void m() {
        n(MutableSerializationRegistry.c());
    }

    public static void n(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m(c);
        mutableSerializationRegistry.l(d);
        mutableSerializationRegistry.k(e);
        mutableSerializationRegistry.j(f);
        mutableSerializationRegistry.k(g);
        mutableSerializationRegistry.j(h);
    }

    public static ProtoParametersSerialization o(EcdsaParameters ecdsaParameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey").D(((EcdsaKeyFormat) EcdsaKeyFormat.W().B(h(ecdsaParameters)).build()).toByteString()).B(v(ecdsaParameters.f())).build());
    }

    public static ProtoKeySerialization p(EcdsaPrivateKey ecdsaPrivateKey, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", ((com.google.crypto.tink.proto.EcdsaPrivateKey) com.google.crypto.tink.proto.EcdsaPrivateKey.Z().C(i(ecdsaPrivateKey.e())).B(ByteString.q(BigIntegerEncoding.c(ecdsaPrivateKey.h().b(SecretKeyAccess.b(secretKeyAccess)), g(ecdsaPrivateKey.b().c())))).build()).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE, v(ecdsaPrivateKey.b().f()), ecdsaPrivateKey.a());
    }

    public static ProtoKeySerialization q(EcdsaPublicKey ecdsaPublicKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", i(ecdsaPublicKey).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, v(ecdsaPublicKey.b().f()), ecdsaPublicKey.a());
    }

    public static EcdsaParameters.CurveType r(EllipticCurveType ellipticCurveType) throws GeneralSecurityException {
        int i = AnonymousClass1.c[ellipticCurveType.ordinal()];
        if (i == 1) {
            return EcdsaParameters.CurveType.c;
        }
        if (i == 2) {
            return EcdsaParameters.CurveType.d;
        }
        if (i == 3) {
            return EcdsaParameters.CurveType.e;
        }
        throw new GeneralSecurityException("Unable to parse EllipticCurveType: " + ellipticCurveType.getNumber());
    }

    public static EcdsaParameters.HashType s(HashType hashType) throws GeneralSecurityException {
        int i = AnonymousClass1.a[hashType.ordinal()];
        if (i == 1) {
            return EcdsaParameters.HashType.b;
        }
        if (i == 2) {
            return EcdsaParameters.HashType.c;
        }
        if (i == 3) {
            return EcdsaParameters.HashType.d;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + hashType.getNumber());
    }

    public static EllipticCurveType t(EcdsaParameters.CurveType curveType) throws GeneralSecurityException {
        if (EcdsaParameters.CurveType.c.equals(curveType)) {
            return EllipticCurveType.NIST_P256;
        }
        if (EcdsaParameters.CurveType.d.equals(curveType)) {
            return EllipticCurveType.NIST_P384;
        }
        if (EcdsaParameters.CurveType.e.equals(curveType)) {
            return EllipticCurveType.NIST_P521;
        }
        i71.a("Unable to serialize CurveType ", curveType);
        return null;
    }

    public static HashType u(EcdsaParameters.HashType hashType) throws GeneralSecurityException {
        if (EcdsaParameters.HashType.b.equals(hashType)) {
            return HashType.SHA256;
        }
        if (EcdsaParameters.HashType.c.equals(hashType)) {
            return HashType.SHA384;
        }
        if (EcdsaParameters.HashType.d.equals(hashType)) {
            return HashType.SHA512;
        }
        i71.a("Unable to serialize HashType ", hashType);
        return null;
    }

    public static OutputPrefixType v(EcdsaParameters.Variant variant) throws GeneralSecurityException {
        if (EcdsaParameters.Variant.b.equals(variant)) {
            return OutputPrefixType.TINK;
        }
        if (EcdsaParameters.Variant.c.equals(variant)) {
            return OutputPrefixType.CRUNCHY;
        }
        if (EcdsaParameters.Variant.e.equals(variant)) {
            return OutputPrefixType.RAW;
        }
        if (EcdsaParameters.Variant.d.equals(variant)) {
            return OutputPrefixType.LEGACY;
        }
        i71.a("Unable to serialize variant: ", variant);
        return null;
    }

    public static EcdsaSignatureEncoding w(EcdsaParameters.SignatureEncoding signatureEncoding) throws GeneralSecurityException {
        if (EcdsaParameters.SignatureEncoding.b.equals(signatureEncoding)) {
            return EcdsaSignatureEncoding.IEEE_P1363;
        }
        if (EcdsaParameters.SignatureEncoding.c.equals(signatureEncoding)) {
            return EcdsaSignatureEncoding.DER;
        }
        i71.a("Unable to serialize SignatureEncoding ", signatureEncoding);
        return null;
    }

    public static EcdsaParameters.SignatureEncoding x(EcdsaSignatureEncoding ecdsaSignatureEncoding) throws GeneralSecurityException {
        int i = AnonymousClass1.d[ecdsaSignatureEncoding.ordinal()];
        if (i == 1) {
            return EcdsaParameters.SignatureEncoding.b;
        }
        if (i == 2) {
            return EcdsaParameters.SignatureEncoding.c;
        }
        throw new GeneralSecurityException("Unable to parse EcdsaSignatureEncoding: " + ecdsaSignatureEncoding.getNumber());
    }

    public static EcdsaParameters.Variant y(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i = AnonymousClass1.b[outputPrefixType.ordinal()];
        if (i == 1) {
            return EcdsaParameters.Variant.b;
        }
        if (i == 2) {
            return EcdsaParameters.Variant.c;
        }
        if (i == 3) {
            return EcdsaParameters.Variant.d;
        }
        if (i == 4) {
            return EcdsaParameters.Variant.e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
