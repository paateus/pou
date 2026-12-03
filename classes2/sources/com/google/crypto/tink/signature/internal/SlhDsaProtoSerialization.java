package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.internal.EnumTypeProtoConverter;
import com.google.crypto.tink.internal.KeyParser;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.ParametersParser;
import com.google.crypto.tink.internal.ParametersSerializer;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.ProtoParametersSerialization;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.proto.SlhDsaHashType;
import com.google.crypto.tink.proto.SlhDsaKeyFormat;
import com.google.crypto.tink.proto.SlhDsaParams;
import com.google.crypto.tink.proto.SlhDsaSignatureType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.signature.SlhDsaParameters;
import com.google.crypto.tink.signature.SlhDsaPrivateKey;
import com.google.crypto.tink.signature.SlhDsaPublicKey;
import com.google.crypto.tink.signature.internal.SlhDsaProtoSerialization;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import defpackage.bv3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class SlhDsaProtoSerialization {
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

    static {
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.SlhDsaPrivateKey");
        a = bytesI;
        Bytes bytesI2 = Util.i("type.googleapis.com/google.crypto.tink.SlhDsaPublicKey");
        b = bytesI2;
        c = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: xn2
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return SlhDsaProtoSerialization.m((SlhDsaParameters) parameters);
            }
        }, SlhDsaParameters.class, ProtoParametersSerialization.class);
        d = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: yn2
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return SlhDsaProtoSerialization.j((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        e = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: zn2
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return SlhDsaProtoSerialization.o((SlhDsaPublicKey) key, secretKeyAccess);
            }
        }, SlhDsaPublicKey.class, ProtoKeySerialization.class);
        f = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: ao2
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return SlhDsaProtoSerialization.l((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI2, ProtoKeySerialization.class);
        g = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: bo2
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return SlhDsaProtoSerialization.n((SlhDsaPrivateKey) key, secretKeyAccess);
            }
        }, SlhDsaPrivateKey.class, ProtoKeySerialization.class);
        h = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: co2
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return SlhDsaProtoSerialization.k((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
        i = EnumTypeProtoConverter.a().a(OutputPrefixType.RAW, SlhDsaParameters.Variant.c).a(OutputPrefixType.TINK, SlhDsaParameters.Variant.b).b();
        j = EnumTypeProtoConverter.a().a(SlhDsaHashType.SHA2, SlhDsaParameters.HashType.b).a(SlhDsaHashType.SHAKE, SlhDsaParameters.HashType.c).b();
        k = EnumTypeProtoConverter.a().a(SlhDsaSignatureType.FAST_SIGNING, SlhDsaParameters.SignatureType.b).a(SlhDsaSignatureType.SMALL_SIGNATURE, SlhDsaParameters.SignatureType.c).b();
    }

    private SlhDsaProtoSerialization() {
    }

    public static SlhDsaPublicKey g(ProtoKeySerialization protoKeySerialization, com.google.crypto.tink.proto.SlhDsaPublicKey slhDsaPublicKey) throws GeneralSecurityException {
        if (slhDsaPublicKey.a0() != 0) {
            av3.a("Only version 0 keys are accepted");
            return null;
        }
        SlhDsaPublicKey.Builder builderE = SlhDsaPublicKey.e().d(p(slhDsaPublicKey.Z(), (SlhDsaParameters.Variant) i.b(protoKeySerialization.e()))).e(Bytes.a(slhDsaPublicKey.Y().L()));
        if (protoKeySerialization.c() != null) {
            builderE.c(protoKeySerialization.c());
        }
        return builderE.a();
    }

    public static SlhDsaParams h(SlhDsaParameters slhDsaParameters) {
        return (SlhDsaParams) SlhDsaParams.b0().C(slhDsaParameters.d()).B((SlhDsaHashType) j.c(slhDsaParameters.c())).D((SlhDsaSignatureType) k.c(slhDsaParameters.e())).build();
    }

    public static com.google.crypto.tink.proto.SlhDsaPublicKey i(SlhDsaPublicKey slhDsaPublicKey) {
        return (com.google.crypto.tink.proto.SlhDsaPublicKey) com.google.crypto.tink.proto.SlhDsaPublicKey.b0().D(0).C(h(slhDsaPublicKey.b())).B(ByteString.q(slhDsaPublicKey.g().d())).build();
    }

    public static SlhDsaParameters j(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.SlhDsaPrivateKey")) {
            on.a("Wrong type URL in call to SlhDsaProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            SlhDsaKeyFormat slhDsaKeyFormatZ = SlhDsaKeyFormat.Z(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            if (slhDsaKeyFormatZ.X() == 0) {
                return p(slhDsaKeyFormatZ.W(), (SlhDsaParameters.Variant) i.b(protoParametersSerialization.d().Y()));
            }
            av3.a("Only version 0 keys are accepted for SLH-DSA.");
            return null;
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing SlhDsaParameters failed: ", e2);
            return null;
        }
    }

    public static SlhDsaPrivateKey k(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.SlhDsaPrivateKey")) {
            on.a("Wrong type URL in call to SlhDsaProtoSerialization.parsePrivateKey: ", protoKeySerialization.f());
            return null;
        }
        if (protoKeySerialization.d() != KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE) {
            throw new GeneralSecurityException("Wrong KeyMaterialType for SlhDsaPrivateKey: " + protoKeySerialization.d().name());
        }
        try {
            com.google.crypto.tink.proto.SlhDsaPrivateKey slhDsaPrivateKeyB0 = com.google.crypto.tink.proto.SlhDsaPrivateKey.b0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (slhDsaPrivateKeyB0.Z() == 0) {
                return SlhDsaPrivateKey.f(g(protoKeySerialization, slhDsaPrivateKeyB0.Y()), SecretBytes.a(slhDsaPrivateKeyB0.X().L(), SecretKeyAccess.b(secretKeyAccess)));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing SlhDsaPrivateKey failed");
            return null;
        }
    }

    public static SlhDsaPublicKey l(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.SlhDsaPublicKey")) {
            on.a("Wrong type URL in call to SlhDsaProtoSerialization.parsePublicKey: ", protoKeySerialization.f());
            return null;
        }
        if (protoKeySerialization.d() == KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC) {
            try {
                return g(protoKeySerialization, com.google.crypto.tink.proto.SlhDsaPublicKey.c0(protoKeySerialization.g(), ExtensionRegistryLite.b()));
            } catch (InvalidProtocolBufferException unused) {
                av3.a("Parsing SlhDsaPublicKey failed");
                return null;
            }
        }
        throw new GeneralSecurityException("Wrong KeyMaterialType for SlhDsaPublicKey: " + protoKeySerialization.d().name());
    }

    public static ProtoParametersSerialization m(SlhDsaParameters slhDsaParameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.SlhDsaPrivateKey").D(((SlhDsaKeyFormat) SlhDsaKeyFormat.Y().B(h(slhDsaParameters)).C(0).build()).toByteString()).B((OutputPrefixType) i.c(slhDsaParameters.f())).build());
    }

    public static ProtoKeySerialization n(SlhDsaPrivateKey slhDsaPrivateKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.SlhDsaPrivateKey", ((com.google.crypto.tink.proto.SlhDsaPrivateKey) com.google.crypto.tink.proto.SlhDsaPrivateKey.a0().D(0).C(i(slhDsaPrivateKey.e())).B(ByteString.q(slhDsaPrivateKey.h().d(SecretKeyAccess.b(secretKeyAccess)))).build()).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE, (OutputPrefixType) i.c(slhDsaPrivateKey.b().f()), slhDsaPrivateKey.a());
    }

    public static ProtoKeySerialization o(SlhDsaPublicKey slhDsaPublicKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.SlhDsaPublicKey", i(slhDsaPublicKey).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, (OutputPrefixType) i.c(slhDsaPublicKey.b().f()), slhDsaPublicKey.a());
    }

    public static SlhDsaParameters p(SlhDsaParams slhDsaParams, SlhDsaParameters.Variant variant) throws GeneralSecurityException {
        if (slhDsaParams.Z() == 64 && slhDsaParams.Y() == SlhDsaHashType.SHA2 && slhDsaParams.a0() == SlhDsaSignatureType.SMALL_SIGNATURE) {
            return SlhDsaParameters.b(variant);
        }
        av3.a("Unsupported SLH-DSA parameters");
        return null;
    }
}
