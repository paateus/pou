package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.TinkProtoParametersFormat;
import com.google.crypto.tink.hybrid.EciesParameters;
import com.google.crypto.tink.hybrid.EciesPrivateKey;
import com.google.crypto.tink.hybrid.EciesPublicKey;
import com.google.crypto.tink.hybrid.internal.EciesProtoSerialization;
import com.google.crypto.tink.internal.BigIntegerEncoding;
import com.google.crypto.tink.internal.EnumTypeProtoConverter;
import com.google.crypto.tink.internal.KeyParser;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.MutableSerializationRegistry;
import com.google.crypto.tink.internal.ParametersParser;
import com.google.crypto.tink.internal.ParametersSerializer;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.ProtoParametersSerialization;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.proto.EcPointFormat;
import com.google.crypto.tink.proto.EciesAeadDemParams;
import com.google.crypto.tink.proto.EciesAeadHkdfKeyFormat;
import com.google.crypto.tink.proto.EciesAeadHkdfParams;
import com.google.crypto.tink.proto.EciesAeadHkdfPrivateKey;
import com.google.crypto.tink.proto.EciesAeadHkdfPublicKey;
import com.google.crypto.tink.proto.EciesHkdfKemParams;
import com.google.crypto.tink.proto.EllipticCurveType;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBigInteger;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import defpackage.bv3;
import defpackage.i71;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class EciesProtoSerialization {
    public static final Bytes a;
    public static final Bytes b;
    public static final ParametersSerializer c;
    public static final ParametersParser d;
    public static final KeySerializer e;
    public static final KeyParser f;
    public static final KeySerializer g;
    public static final KeyParser h;
    public static final EnumTypeProtoConverter i;
    public static final EnumTypeProtoConverter j;
    public static final EnumTypeProtoConverter k;
    public static final EnumTypeProtoConverter l;

    static {
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey");
        a = bytesI;
        Bytes bytesI2 = Util.i("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey");
        b = bytesI2;
        c = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: da0
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return EciesProtoSerialization.n((EciesParameters) parameters);
            }
        }, EciesParameters.class, ProtoParametersSerialization.class);
        d = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: ea0
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return EciesProtoSerialization.i((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        e = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: fa0
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return EciesProtoSerialization.p((EciesPublicKey) key, secretKeyAccess);
            }
        }, EciesPublicKey.class, ProtoKeySerialization.class);
        f = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: ga0
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return EciesProtoSerialization.k((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI2, ProtoKeySerialization.class);
        g = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: ha0
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return EciesProtoSerialization.o((EciesPrivateKey) key, secretKeyAccess);
            }
        }, EciesPrivateKey.class, ProtoKeySerialization.class);
        h = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: ia0
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return EciesProtoSerialization.j((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
        EnumTypeProtoConverter.Builder builderA = EnumTypeProtoConverter.a().a(OutputPrefixType.RAW, EciesParameters.Variant.d).a(OutputPrefixType.TINK, EciesParameters.Variant.b);
        OutputPrefixType outputPrefixType = OutputPrefixType.LEGACY;
        EciesParameters.Variant variant = EciesParameters.Variant.c;
        i = builderA.a(outputPrefixType, variant).a(OutputPrefixType.CRUNCHY, variant).b();
        j = EnumTypeProtoConverter.a().a(HashType.SHA1, EciesParameters.HashType.b).a(HashType.SHA224, EciesParameters.HashType.c).a(HashType.SHA256, EciesParameters.HashType.d).a(HashType.SHA384, EciesParameters.HashType.e).a(HashType.SHA512, EciesParameters.HashType.f).b();
        k = EnumTypeProtoConverter.a().a(EllipticCurveType.NIST_P256, EciesParameters.CurveType.b).a(EllipticCurveType.NIST_P384, EciesParameters.CurveType.c).a(EllipticCurveType.NIST_P521, EciesParameters.CurveType.d).a(EllipticCurveType.CURVE25519, EciesParameters.CurveType.e).b();
        l = EnumTypeProtoConverter.a().a(EcPointFormat.UNCOMPRESSED, EciesParameters.PointFormat.c).a(EcPointFormat.COMPRESSED, EciesParameters.PointFormat.b).a(EcPointFormat.DO_NOT_USE_CRUNCHY_UNCOMPRESSED, EciesParameters.PointFormat.d).b();
    }

    private EciesProtoSerialization() {
    }

    public static EciesParameters g(OutputPrefixType outputPrefixType, EciesAeadHkdfParams eciesAeadHkdfParams) throws GeneralSecurityException {
        EciesParameters.Builder builderF = EciesParameters.d().g((EciesParameters.Variant) i.b(outputPrefixType)).b((EciesParameters.CurveType) k.b(eciesAeadHkdfParams.a0().X())).d((EciesParameters.HashType) j.b(eciesAeadHkdfParams.a0().Z())).c(TinkProtoParametersFormat.a(((KeyTemplate) KeyTemplate.b0().C(eciesAeadHkdfParams.Y().V().Z()).B(OutputPrefixType.RAW).D(eciesAeadHkdfParams.Y().V().a0()).build()).i())).f(Bytes.a(eciesAeadHkdfParams.a0().a0().L()));
        if (!eciesAeadHkdfParams.a0().X().equals(EllipticCurveType.CURVE25519)) {
            builderF.e((EciesParameters.PointFormat) l.b(eciesAeadHkdfParams.Z()));
        } else if (!eciesAeadHkdfParams.Z().equals(EcPointFormat.COMPRESSED)) {
            av3.a("For CURVE25519 EcPointFormat must be compressed");
            return null;
        }
        return builderF.a();
    }

    public static int h(EciesParameters.CurveType curveType) throws GeneralSecurityException {
        if (EciesParameters.CurveType.b.equals(curveType)) {
            return 33;
        }
        if (EciesParameters.CurveType.c.equals(curveType)) {
            return 49;
        }
        if (EciesParameters.CurveType.d.equals(curveType)) {
            return 67;
        }
        i71.a("Unable to serialize CurveType ", curveType);
        return 0;
    }

    public static EciesParameters i(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey")) {
            on.a("Wrong type URL in call to EciesProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            return g(protoParametersSerialization.d().Y(), EciesAeadHkdfKeyFormat.X(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b()).V());
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing EciesParameters failed: ", e2);
            return null;
        }
    }

    public static EciesPrivateKey j(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey")) {
            on.a("Wrong type URL in call to EciesProtoSerialization.parsePrivateKey: ", protoKeySerialization.f());
            return null;
        }
        try {
            EciesAeadHkdfPrivateKey eciesAeadHkdfPrivateKeyB0 = EciesAeadHkdfPrivateKey.b0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (eciesAeadHkdfPrivateKeyB0.Z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            EciesAeadHkdfPublicKey eciesAeadHkdfPublicKeyY = eciesAeadHkdfPrivateKeyB0.Y();
            if (eciesAeadHkdfPublicKeyY.a0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            EciesParameters eciesParametersG = g(protoKeySerialization.e(), eciesAeadHkdfPublicKeyY.Z());
            return eciesParametersG.e().equals(EciesParameters.CurveType.e) ? EciesPrivateKey.f(EciesPublicKey.e(eciesParametersG, Bytes.a(eciesAeadHkdfPublicKeyY.b0().L()), protoKeySerialization.c()), SecretBytes.a(eciesAeadHkdfPrivateKeyB0.X().L(), SecretKeyAccess.b(secretKeyAccess))) : EciesPrivateKey.g(EciesPublicKey.f(eciesParametersG, new ECPoint(BigIntegerEncoding.a(eciesAeadHkdfPublicKeyY.b0().L()), BigIntegerEncoding.a(eciesAeadHkdfPublicKeyY.c0().L())), protoKeySerialization.c()), SecretBigInteger.a(BigIntegerEncoding.a(eciesAeadHkdfPrivateKeyB0.X().L()), SecretKeyAccess.b(secretKeyAccess)));
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            av3.a("Parsing EcdsaPrivateKey failed");
            return null;
        }
    }

    public static EciesPublicKey k(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey")) {
            on.a("Wrong type URL in call to EciesProtoSerialization.parsePublicKey: ", protoKeySerialization.f());
            return null;
        }
        try {
            EciesAeadHkdfPublicKey eciesAeadHkdfPublicKeyE0 = EciesAeadHkdfPublicKey.e0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (eciesAeadHkdfPublicKeyE0.a0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            EciesParameters eciesParametersG = g(protoKeySerialization.e(), eciesAeadHkdfPublicKeyE0.Z());
            if (!eciesParametersG.e().equals(EciesParameters.CurveType.e)) {
                return EciesPublicKey.f(eciesParametersG, new ECPoint(BigIntegerEncoding.a(eciesAeadHkdfPublicKeyE0.b0().L()), BigIntegerEncoding.a(eciesAeadHkdfPublicKeyE0.c0().L())), protoKeySerialization.c());
            }
            if (eciesAeadHkdfPublicKeyE0.c0().isEmpty()) {
                return EciesPublicKey.e(eciesParametersG, Bytes.a(eciesAeadHkdfPublicKeyE0.b0().L()), protoKeySerialization.c());
            }
            throw new GeneralSecurityException("Y must be empty for X25519 points");
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            av3.a("Parsing EcdsaPublicKey failed");
            return null;
        }
    }

    public static void l() {
        m(MutableSerializationRegistry.c());
    }

    public static void m(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m(c);
        mutableSerializationRegistry.l(d);
        mutableSerializationRegistry.k(e);
        mutableSerializationRegistry.j(f);
        mutableSerializationRegistry.k(g);
        mutableSerializationRegistry.j(h);
    }

    public static ProtoParametersSerialization n(EciesParameters eciesParameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey").D(((EciesAeadHkdfKeyFormat) EciesAeadHkdfKeyFormat.W().B(q(eciesParameters)).build()).toByteString()).B((OutputPrefixType) i.c(eciesParameters.j())).build());
    }

    public static ProtoKeySerialization o(EciesPrivateKey eciesPrivateKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", r(eciesPrivateKey, secretKeyAccess).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE, (OutputPrefixType) i.c(eciesPrivateKey.b().j()), eciesPrivateKey.a());
    }

    public static ProtoKeySerialization p(EciesPublicKey eciesPublicKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", s(eciesPublicKey).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, (OutputPrefixType) i.c(eciesPublicKey.b().j()), eciesPublicKey.a());
    }

    public static EciesAeadHkdfParams q(EciesParameters eciesParameters) throws GeneralSecurityException {
        EciesHkdfKemParams.Builder builderC = EciesHkdfKemParams.b0().B((EllipticCurveType) k.c(eciesParameters.e())).C((HashType) j.c(eciesParameters.g()));
        if (eciesParameters.i() != null && eciesParameters.i().c() > 0) {
            builderC.D(ByteString.q(eciesParameters.i().d()));
        }
        EciesHkdfKemParams eciesHkdfKemParams = (EciesHkdfKemParams) builderC.build();
        try {
            KeyTemplate keyTemplateD0 = KeyTemplate.d0(TinkProtoParametersFormat.b(eciesParameters.f()), ExtensionRegistryLite.b());
            EciesAeadDemParams eciesAeadDemParams = (EciesAeadDemParams) EciesAeadDemParams.X().B((KeyTemplate) KeyTemplate.b0().C(keyTemplateD0.Z()).B(OutputPrefixType.TINK).D(keyTemplateD0.a0()).build()).build();
            EciesParameters.PointFormat pointFormatH = eciesParameters.h();
            if (pointFormatH == null) {
                pointFormatH = EciesParameters.PointFormat.b;
            }
            return (EciesAeadHkdfParams) EciesAeadHkdfParams.b0().D(eciesHkdfKemParams).B(eciesAeadDemParams).C((EcPointFormat) l.c(pointFormatH)).build();
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing EciesParameters failed: ", e2);
            return null;
        }
    }

    public static EciesAeadHkdfPrivateKey r(EciesPrivateKey eciesPrivateKey, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        EciesAeadHkdfPrivateKey.Builder builderC = EciesAeadHkdfPrivateKey.a0().D(0).C(s(eciesPrivateKey.e()));
        if (eciesPrivateKey.b().e().equals(EciesParameters.CurveType.e)) {
            builderC.B(ByteString.q(eciesPrivateKey.k().d(SecretKeyAccess.b(secretKeyAccess))));
        } else {
            builderC.B(ByteString.q(BigIntegerEncoding.c(eciesPrivateKey.h().b(SecretKeyAccess.b(secretKeyAccess)), h(eciesPrivateKey.b().e()))));
        }
        return (EciesAeadHkdfPrivateKey) builderC.build();
    }

    public static EciesAeadHkdfPublicKey s(EciesPublicKey eciesPublicKey) throws GeneralSecurityException {
        if (eciesPublicKey.b().e().equals(EciesParameters.CurveType.e)) {
            return (EciesAeadHkdfPublicKey) EciesAeadHkdfPublicKey.d0().C(0).B(q(eciesPublicKey.b())).D(ByteString.q(eciesPublicKey.k().d())).E(ByteString.b).build();
        }
        int iH = h(eciesPublicKey.b().e());
        ECPoint eCPointH = eciesPublicKey.h();
        if (eCPointH != null) {
            return (EciesAeadHkdfPublicKey) EciesAeadHkdfPublicKey.d0().C(0).B(q(eciesPublicKey.b())).D(ByteString.q(BigIntegerEncoding.c(eCPointH.getAffineX(), iH))).E(ByteString.q(BigIntegerEncoding.c(eCPointH.getAffineY(), iH))).build();
        }
        av3.a("NistCurvePoint was null for NIST curve");
        return null;
    }
}
