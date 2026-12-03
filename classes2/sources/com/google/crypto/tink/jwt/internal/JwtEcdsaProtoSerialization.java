package com.google.crypto.tink.jwt.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.internal.BigIntegerEncoding;
import com.google.crypto.tink.internal.KeyParser;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.ParametersParser;
import com.google.crypto.tink.internal.ParametersSerializer;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.ProtoParametersSerialization;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.jwt.JwtEcdsaParameters;
import com.google.crypto.tink.jwt.JwtEcdsaPrivateKey;
import com.google.crypto.tink.jwt.JwtEcdsaPublicKey;
import com.google.crypto.tink.jwt.internal.JwtEcdsaProtoSerialization;
import com.google.crypto.tink.proto.JwtEcdsaAlgorithm;
import com.google.crypto.tink.proto.JwtEcdsaKeyFormat;
import com.google.crypto.tink.proto.JwtEcdsaPublicKey;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBigInteger;
import defpackage.av3;
import defpackage.bv3;
import defpackage.i71;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class JwtEcdsaProtoSerialization {
    public static final Bytes a;
    public static final Bytes b;
    public static final ParametersSerializer c;
    public static final ParametersParser d;
    public static final KeySerializer e;
    public static final KeyParser f;
    public static final KeySerializer g;
    public static final KeyParser h;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.jwt.internal.JwtEcdsaProtoSerialization$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JwtEcdsaAlgorithm.values().length];
            a = iArr;
            try {
                iArr[JwtEcdsaAlgorithm.ES256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[JwtEcdsaAlgorithm.ES384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[JwtEcdsaAlgorithm.ES512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.JwtEcdsaPrivateKey");
        a = bytesI;
        Bytes bytesI2 = Util.i("type.googleapis.com/google.crypto.tink.JwtEcdsaPublicKey");
        b = bytesI2;
        c = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: y41
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return JwtEcdsaProtoSerialization.l((JwtEcdsaParameters) parameters);
            }
        }, JwtEcdsaParameters.class, ProtoParametersSerialization.class);
        d = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: z41
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return JwtEcdsaProtoSerialization.h((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        e = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: a51
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return JwtEcdsaProtoSerialization.o((JwtEcdsaPublicKey) key, secretKeyAccess);
            }
        }, JwtEcdsaPublicKey.class, ProtoKeySerialization.class);
        f = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: b51
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return JwtEcdsaProtoSerialization.j((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI2, ProtoKeySerialization.class);
        g = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: c51
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return JwtEcdsaProtoSerialization.m((JwtEcdsaPrivateKey) key, secretKeyAccess);
            }
        }, JwtEcdsaPrivateKey.class, ProtoKeySerialization.class);
        h = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: d51
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return JwtEcdsaProtoSerialization.i((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
    }

    private JwtEcdsaProtoSerialization() {
    }

    public static int g(JwtEcdsaParameters.Algorithm algorithm) throws GeneralSecurityException {
        if (algorithm.equals(JwtEcdsaParameters.Algorithm.c)) {
            return 33;
        }
        if (algorithm == JwtEcdsaParameters.Algorithm.d) {
            return 49;
        }
        if (algorithm == JwtEcdsaParameters.Algorithm.e) {
            return 67;
        }
        i71.a("Unknown algorithm: ", algorithm);
        return 0;
    }

    public static JwtEcdsaParameters h(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.JwtEcdsaPrivateKey")) {
            on.a("Wrong type URL in call to JwtEcdsaParameters.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            JwtEcdsaKeyFormat jwtEcdsaKeyFormatZ = JwtEcdsaKeyFormat.Z(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            if (jwtEcdsaKeyFormatZ.X() != 0) {
                throw new GeneralSecurityException("Parsing HmacParameters failed: unknown Version " + jwtEcdsaKeyFormatZ.X());
            }
            JwtEcdsaParameters.KidStrategy kidStrategy = protoParametersSerialization.d().Y().equals(OutputPrefixType.TINK) ? JwtEcdsaParameters.KidStrategy.b : null;
            if (protoParametersSerialization.d().Y().equals(OutputPrefixType.RAW)) {
                kidStrategy = JwtEcdsaParameters.KidStrategy.c;
            }
            if (kidStrategy != null) {
                return JwtEcdsaParameters.b().b(r(jwtEcdsaKeyFormatZ.W())).c(kidStrategy).a();
            }
            av3.a("Invalid OutputPrefixType for JwtHmacKeyFormat");
            return null;
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing JwtEcdsaKeyFormat failed: ", e2);
            return null;
        }
    }

    public static JwtEcdsaPrivateKey i(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.JwtEcdsaPrivateKey")) {
            on.a("Wrong type URL in call to EcdsaProtoSerialization.parsePublicKey: ", protoKeySerialization.f());
            return null;
        }
        try {
            com.google.crypto.tink.proto.JwtEcdsaPrivateKey jwtEcdsaPrivateKeyA0 = com.google.crypto.tink.proto.JwtEcdsaPrivateKey.a0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (jwtEcdsaPrivateKeyA0.Y() == 0) {
                return JwtEcdsaPrivateKey.e(k(jwtEcdsaPrivateKeyA0.X(), protoKeySerialization.e(), protoKeySerialization.c()), SecretBigInteger.a(BigIntegerEncoding.a(jwtEcdsaPrivateKeyA0.W().L()), SecretKeyAccess.b(secretKeyAccess)));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing EcdsaPrivateKey failed");
            return null;
        }
    }

    public static JwtEcdsaPublicKey j(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.JwtEcdsaPublicKey")) {
            on.a("Wrong type URL in call to EcdsaProtoSerialization.parsePublicKey: ", protoKeySerialization.f());
            return null;
        }
        try {
            return k(com.google.crypto.tink.proto.JwtEcdsaPublicKey.h0(protoKeySerialization.g(), ExtensionRegistryLite.b()), protoKeySerialization.e(), protoKeySerialization.c());
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing EcdsaPublicKey failed");
            return null;
        }
    }

    public static JwtEcdsaPublicKey k(com.google.crypto.tink.proto.JwtEcdsaPublicKey jwtEcdsaPublicKey, OutputPrefixType outputPrefixType, Integer num) throws GeneralSecurityException {
        if (jwtEcdsaPublicKey.c0() != 0) {
            av3.a("Only version 0 keys are accepted");
            return null;
        }
        JwtEcdsaParameters.Builder builderB = JwtEcdsaParameters.b();
        JwtEcdsaPublicKey.Builder builderD = JwtEcdsaPublicKey.d();
        if (outputPrefixType.equals(OutputPrefixType.TINK)) {
            if (jwtEcdsaPublicKey.f0()) {
                av3.a("Keys serialized with OutputPrefixType TINK should not have a custom kid");
                return null;
            }
            if (num == null) {
                av3.a("Keys serialized with OutputPrefixType TINK need an ID Requirement");
                return null;
            }
            builderB.c(JwtEcdsaParameters.KidStrategy.b);
            builderD.f(num);
        } else if (outputPrefixType.equals(OutputPrefixType.RAW)) {
            if (jwtEcdsaPublicKey.f0()) {
                builderB.c(JwtEcdsaParameters.KidStrategy.d);
                builderD.e(jwtEcdsaPublicKey.a0().W());
            } else {
                builderB.c(JwtEcdsaParameters.KidStrategy.c);
            }
        }
        builderB.b(r(jwtEcdsaPublicKey.Z()));
        builderD.h(new ECPoint(BigIntegerEncoding.a(jwtEcdsaPublicKey.d0().L()), BigIntegerEncoding.a(jwtEcdsaPublicKey.e0().L())));
        return builderD.g(builderB.a()).a();
    }

    public static ProtoParametersSerialization l(JwtEcdsaParameters jwtEcdsaParameters) {
        OutputPrefixType outputPrefixType = OutputPrefixType.TINK;
        if (jwtEcdsaParameters.d().equals(JwtEcdsaParameters.KidStrategy.c)) {
            outputPrefixType = OutputPrefixType.RAW;
        }
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.JwtEcdsaPrivateKey").D(q(jwtEcdsaParameters).toByteString()).B(outputPrefixType).build());
    }

    public static ProtoKeySerialization m(JwtEcdsaPrivateKey jwtEcdsaPrivateKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.JwtEcdsaPrivateKey", n(jwtEcdsaPrivateKey, SecretKeyAccess.b(secretKeyAccess)).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE, t(jwtEcdsaPrivateKey.b()), jwtEcdsaPrivateKey.a());
    }

    public static com.google.crypto.tink.proto.JwtEcdsaPrivateKey n(JwtEcdsaPrivateKey jwtEcdsaPrivateKey, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        return (com.google.crypto.tink.proto.JwtEcdsaPrivateKey) com.google.crypto.tink.proto.JwtEcdsaPrivateKey.Z().C(p(jwtEcdsaPrivateKey.d())).B(ByteString.q(BigIntegerEncoding.c(jwtEcdsaPrivateKey.h().b(secretKeyAccess), g(jwtEcdsaPrivateKey.b().c())))).build();
    }

    public static ProtoKeySerialization o(JwtEcdsaPublicKey jwtEcdsaPublicKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.JwtEcdsaPublicKey", p(jwtEcdsaPublicKey).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, t(jwtEcdsaPublicKey.b()), jwtEcdsaPublicKey.a());
    }

    public static com.google.crypto.tink.proto.JwtEcdsaPublicKey p(JwtEcdsaPublicKey jwtEcdsaPublicKey) throws GeneralSecurityException {
        int iG = g(jwtEcdsaPublicKey.b().c());
        ECPoint eCPointH = jwtEcdsaPublicKey.h();
        JwtEcdsaPublicKey.Builder builderF = com.google.crypto.tink.proto.JwtEcdsaPublicKey.g0().D(0).B(s(jwtEcdsaPublicKey.b().c())).E(ByteString.q(BigIntegerEncoding.c(eCPointH.getAffineX(), iG))).F(ByteString.q(BigIntegerEncoding.c(eCPointH.getAffineY(), iG)));
        if (jwtEcdsaPublicKey.b().d().equals(JwtEcdsaParameters.KidStrategy.d)) {
            builderF.C((JwtEcdsaPublicKey.CustomKid) JwtEcdsaPublicKey.CustomKid.X().B((String) jwtEcdsaPublicKey.f().get()).build());
        }
        return (com.google.crypto.tink.proto.JwtEcdsaPublicKey) builderF.build();
    }

    public static JwtEcdsaKeyFormat q(JwtEcdsaParameters jwtEcdsaParameters) throws GeneralSecurityException {
        if (jwtEcdsaParameters.d().equals(JwtEcdsaParameters.KidStrategy.c) || jwtEcdsaParameters.d().equals(JwtEcdsaParameters.KidStrategy.b)) {
            return (JwtEcdsaKeyFormat) JwtEcdsaKeyFormat.Y().C(0).B(s(jwtEcdsaParameters.c())).build();
        }
        throw new GeneralSecurityException("Unable to serialize Parameters object with KidStrategy " + jwtEcdsaParameters.d());
    }

    public static JwtEcdsaParameters.Algorithm r(JwtEcdsaAlgorithm jwtEcdsaAlgorithm) throws GeneralSecurityException {
        int i = AnonymousClass1.a[jwtEcdsaAlgorithm.ordinal()];
        if (i == 1) {
            return JwtEcdsaParameters.Algorithm.c;
        }
        if (i == 2) {
            return JwtEcdsaParameters.Algorithm.d;
        }
        if (i == 3) {
            return JwtEcdsaParameters.Algorithm.e;
        }
        throw new GeneralSecurityException("Unable to parse algorithm: " + jwtEcdsaAlgorithm.getNumber());
    }

    public static JwtEcdsaAlgorithm s(JwtEcdsaParameters.Algorithm algorithm) throws GeneralSecurityException {
        if (JwtEcdsaParameters.Algorithm.c.equals(algorithm)) {
            return JwtEcdsaAlgorithm.ES256;
        }
        if (JwtEcdsaParameters.Algorithm.d.equals(algorithm)) {
            return JwtEcdsaAlgorithm.ES384;
        }
        if (JwtEcdsaParameters.Algorithm.e.equals(algorithm)) {
            return JwtEcdsaAlgorithm.ES512;
        }
        i71.a("Unable to serialize algorithm: ", algorithm);
        return null;
    }

    public static OutputPrefixType t(JwtEcdsaParameters jwtEcdsaParameters) {
        return jwtEcdsaParameters.d().equals(JwtEcdsaParameters.KidStrategy.b) ? OutputPrefixType.TINK : OutputPrefixType.RAW;
    }
}
