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
import com.google.crypto.tink.proto.MlDsaInstance;
import com.google.crypto.tink.proto.MlDsaKeyFormat;
import com.google.crypto.tink.proto.MlDsaParams;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.signature.MlDsaParameters;
import com.google.crypto.tink.signature.MlDsaPrivateKey;
import com.google.crypto.tink.signature.MlDsaPublicKey;
import com.google.crypto.tink.signature.internal.MlDsaProtoSerialization;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import defpackage.bv3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class MlDsaProtoSerialization {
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

    static {
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.MlDsaPrivateKey");
        a = bytesI;
        Bytes bytesI2 = Util.i("type.googleapis.com/google.crypto.tink.MlDsaPublicKey");
        b = bytesI2;
        c = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: me1
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return MlDsaProtoSerialization.l((MlDsaParameters) parameters);
            }
        }, MlDsaParameters.class, ProtoParametersSerialization.class);
        d = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: ne1
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return MlDsaProtoSerialization.i((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        e = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: oe1
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return MlDsaProtoSerialization.n((MlDsaPublicKey) key, secretKeyAccess);
            }
        }, MlDsaPublicKey.class, ProtoKeySerialization.class);
        f = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: pe1
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return MlDsaProtoSerialization.k((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI2, ProtoKeySerialization.class);
        g = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: qe1
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return MlDsaProtoSerialization.m((MlDsaPrivateKey) key, secretKeyAccess);
            }
        }, MlDsaPrivateKey.class, ProtoKeySerialization.class);
        h = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: re1
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return MlDsaProtoSerialization.j((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
        i = EnumTypeProtoConverter.a().a(OutputPrefixType.RAW, MlDsaParameters.Variant.c).a(OutputPrefixType.TINK, MlDsaParameters.Variant.b).b();
        j = EnumTypeProtoConverter.a().a(MlDsaInstance.ML_DSA_65, MlDsaParameters.MlDsaInstance.b).b();
    }

    private MlDsaProtoSerialization() {
    }

    public static MlDsaParams g(MlDsaParameters mlDsaParameters) {
        return (MlDsaParams) MlDsaParams.X().B((MlDsaInstance) j.c(mlDsaParameters.c())).build();
    }

    public static com.google.crypto.tink.proto.MlDsaPublicKey h(MlDsaPublicKey mlDsaPublicKey) {
        return (com.google.crypto.tink.proto.MlDsaPublicKey) com.google.crypto.tink.proto.MlDsaPublicKey.b0().D(0).C(g(mlDsaPublicKey.b())).B(ByteString.q(mlDsaPublicKey.g().d())).build();
    }

    public static MlDsaParameters i(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.MlDsaPrivateKey")) {
            on.a("Wrong type URL in call to MlDsaProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            MlDsaKeyFormat mlDsaKeyFormatZ = MlDsaKeyFormat.Z(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            if (mlDsaKeyFormatZ.X() == 0) {
                return MlDsaParameters.b((MlDsaParameters.MlDsaInstance) j.b(mlDsaKeyFormatZ.W().W()), (MlDsaParameters.Variant) i.b(protoParametersSerialization.d().Y()));
            }
            av3.a("Only version 0 keys are accepted for ML-DSA.");
            return null;
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing MlDsaParameters failed: ", e2);
            return null;
        }
    }

    public static MlDsaPrivateKey j(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.MlDsaPrivateKey")) {
            on.a("Wrong type URL in call to MlDsaProtoSerialization.parsePrivateKey: ", protoKeySerialization.f());
            return null;
        }
        if (protoKeySerialization.d() != KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE) {
            throw new GeneralSecurityException("Wrong KeyMaterialType for MlDsaPrivateKey: " + protoKeySerialization.d());
        }
        try {
            com.google.crypto.tink.proto.MlDsaPrivateKey mlDsaPrivateKeyB0 = com.google.crypto.tink.proto.MlDsaPrivateKey.b0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (mlDsaPrivateKeyB0.Z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            com.google.crypto.tink.proto.MlDsaPublicKey mlDsaPublicKeyY = mlDsaPrivateKeyB0.Y();
            if (mlDsaPublicKeyY.a0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            MlDsaPublicKey.Builder builderE = MlDsaPublicKey.e().d(MlDsaParameters.b((MlDsaParameters.MlDsaInstance) j.b(mlDsaPublicKeyY.Z().W()), (MlDsaParameters.Variant) i.b(protoKeySerialization.e()))).e(Bytes.a(mlDsaPublicKeyY.Y().L()));
            if (protoKeySerialization.c() != null) {
                builderE.c(protoKeySerialization.c());
            }
            return MlDsaPrivateKey.f(builderE.a(), SecretBytes.a(mlDsaPrivateKeyB0.X().L(), SecretKeyAccess.b(secretKeyAccess)));
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing MlDsaPrivateKey failed");
            return null;
        }
    }

    public static MlDsaPublicKey k(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.MlDsaPublicKey")) {
            on.a("Wrong type URL in call to MlDsaProtoSerialization.parsePublicKey: ", protoKeySerialization.f());
            return null;
        }
        if (protoKeySerialization.d() != KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC) {
            throw new GeneralSecurityException("Wrong KeyMaterialType for MlDsaPublicKey: " + protoKeySerialization.d());
        }
        try {
            com.google.crypto.tink.proto.MlDsaPublicKey mlDsaPublicKeyC0 = com.google.crypto.tink.proto.MlDsaPublicKey.c0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (mlDsaPublicKeyC0.a0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            MlDsaPublicKey.Builder builderE = MlDsaPublicKey.e().d(MlDsaParameters.b((MlDsaParameters.MlDsaInstance) j.b(mlDsaPublicKeyC0.Z().W()), (MlDsaParameters.Variant) i.b(protoKeySerialization.e()))).e(Bytes.a(mlDsaPublicKeyC0.Y().L()));
            if (protoKeySerialization.c() != null) {
                builderE.c(protoKeySerialization.c());
            }
            return builderE.a();
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing MlDsaPublicKey failed");
            return null;
        }
    }

    public static ProtoParametersSerialization l(MlDsaParameters mlDsaParameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.MlDsaPrivateKey").D(((MlDsaKeyFormat) MlDsaKeyFormat.Y().B(g(mlDsaParameters)).C(0).build()).toByteString()).B((OutputPrefixType) i.c(mlDsaParameters.d())).build());
    }

    public static ProtoKeySerialization m(MlDsaPrivateKey mlDsaPrivateKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.MlDsaPrivateKey", ((com.google.crypto.tink.proto.MlDsaPrivateKey) com.google.crypto.tink.proto.MlDsaPrivateKey.a0().D(0).C(h(mlDsaPrivateKey.e())).B(ByteString.q(mlDsaPrivateKey.h().d(SecretKeyAccess.b(secretKeyAccess)))).build()).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE, (OutputPrefixType) i.c(mlDsaPrivateKey.b().d()), mlDsaPrivateKey.a());
    }

    public static ProtoKeySerialization n(MlDsaPublicKey mlDsaPublicKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.MlDsaPublicKey", h(mlDsaPublicKey).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, (OutputPrefixType) i.c(mlDsaPublicKey.b().d()), mlDsaPublicKey.a());
    }
}
