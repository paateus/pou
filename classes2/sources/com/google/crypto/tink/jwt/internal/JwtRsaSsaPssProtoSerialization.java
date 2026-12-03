package com.google.crypto.tink.jwt.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.internal.BigIntegerEncoding;
import com.google.crypto.tink.internal.EnumTypeProtoConverter;
import com.google.crypto.tink.internal.KeyParser;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.ParametersParser;
import com.google.crypto.tink.internal.ParametersSerializer;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.ProtoParametersSerialization;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.jwt.JwtRsaSsaPssParameters;
import com.google.crypto.tink.jwt.JwtRsaSsaPssPrivateKey;
import com.google.crypto.tink.jwt.JwtRsaSsaPssPublicKey;
import com.google.crypto.tink.jwt.internal.JwtRsaSsaPssProtoSerialization;
import com.google.crypto.tink.proto.JwtRsaSsaPssAlgorithm;
import com.google.crypto.tink.proto.JwtRsaSsaPssKeyFormat;
import com.google.crypto.tink.proto.JwtRsaSsaPssPublicKey;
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
import defpackage.g51;
import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class JwtRsaSsaPssProtoSerialization {
    public static final Bytes a;
    public static final Bytes b;
    public static final ParametersSerializer c;
    public static final ParametersParser d;
    public static final KeySerializer e;
    public static final KeyParser f;
    public static final KeySerializer g;
    public static final KeyParser h;
    public static final EnumTypeProtoConverter i;

    static {
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPrivateKey");
        a = bytesI;
        Bytes bytesI2 = Util.i("type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPublicKey");
        b = bytesI2;
        c = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: r51
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return JwtRsaSsaPssProtoSerialization.q((JwtRsaSsaPssParameters) parameters);
            }
        }, JwtRsaSsaPssParameters.class, ProtoParametersSerialization.class);
        d = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: s51
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return JwtRsaSsaPssProtoSerialization.n((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        e = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: t51
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return JwtRsaSsaPssProtoSerialization.s((JwtRsaSsaPssPublicKey) key, secretKeyAccess);
            }
        }, JwtRsaSsaPssPublicKey.class, ProtoKeySerialization.class);
        f = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: u51
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return JwtRsaSsaPssProtoSerialization.p((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI2, ProtoKeySerialization.class);
        g = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: v51
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return JwtRsaSsaPssProtoSerialization.r((JwtRsaSsaPssPrivateKey) key, secretKeyAccess);
            }
        }, JwtRsaSsaPssPrivateKey.class, ProtoKeySerialization.class);
        h = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: w51
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return JwtRsaSsaPssProtoSerialization.o((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
        i = EnumTypeProtoConverter.a().a(JwtRsaSsaPssAlgorithm.PS256, JwtRsaSsaPssParameters.Algorithm.b).a(JwtRsaSsaPssAlgorithm.PS384, JwtRsaSsaPssParameters.Algorithm.c).a(JwtRsaSsaPssAlgorithm.PS512, JwtRsaSsaPssParameters.Algorithm.d).b();
    }

    private JwtRsaSsaPssProtoSerialization() {
    }

    public static BigInteger g(ByteString byteString) {
        return BigIntegerEncoding.a(byteString.L());
    }

    public static SecretBigInteger h(ByteString byteString, SecretKeyAccess secretKeyAccess) {
        return SecretBigInteger.a(BigIntegerEncoding.a(byteString.L()), secretKeyAccess);
    }

    public static ByteString i(BigInteger bigInteger) {
        return ByteString.q(BigIntegerEncoding.b(bigInteger));
    }

    public static ByteString j(SecretBigInteger secretBigInteger, SecretKeyAccess secretKeyAccess) {
        return i(secretBigInteger.b(secretKeyAccess));
    }

    public static JwtRsaSsaPssKeyFormat k(JwtRsaSsaPssParameters jwtRsaSsaPssParameters) throws GeneralSecurityException {
        if (jwtRsaSsaPssParameters.d().equals(JwtRsaSsaPssParameters.KidStrategy.c) || jwtRsaSsaPssParameters.d().equals(JwtRsaSsaPssParameters.KidStrategy.b)) {
            return (JwtRsaSsaPssKeyFormat) JwtRsaSsaPssKeyFormat.c0().E(0).B((JwtRsaSsaPssAlgorithm) i.c(jwtRsaSsaPssParameters.c())).C(jwtRsaSsaPssParameters.e()).D(i(jwtRsaSsaPssParameters.f())).build();
        }
        throw new GeneralSecurityException("Unable to serialize Parameters object with KidStrategy " + jwtRsaSsaPssParameters.d());
    }

    public static com.google.crypto.tink.proto.JwtRsaSsaPssPublicKey l(JwtRsaSsaPssPublicKey jwtRsaSsaPssPublicKey) {
        JwtRsaSsaPssPublicKey.Builder builderD = com.google.crypto.tink.proto.JwtRsaSsaPssPublicKey.g0().F(0).B((JwtRsaSsaPssAlgorithm) i.c(jwtRsaSsaPssPublicKey.b().c())).E(i(jwtRsaSsaPssPublicKey.f())).D(i(jwtRsaSsaPssPublicKey.b().f()));
        if (jwtRsaSsaPssPublicKey.b().d().equals(JwtRsaSsaPssParameters.KidStrategy.d)) {
            builderD.C((JwtRsaSsaPssPublicKey.CustomKid) JwtRsaSsaPssPublicKey.CustomKid.X().B((String) jwtRsaSsaPssPublicKey.e().get()).build());
        }
        return (com.google.crypto.tink.proto.JwtRsaSsaPssPublicKey) builderD.build();
    }

    public static com.google.crypto.tink.jwt.JwtRsaSsaPssPublicKey m(com.google.crypto.tink.proto.JwtRsaSsaPssPublicKey jwtRsaSsaPssPublicKey, OutputPrefixType outputPrefixType, Integer num) throws GeneralSecurityException {
        u(jwtRsaSsaPssPublicKey.e0());
        JwtRsaSsaPssParameters.Builder builderB = JwtRsaSsaPssParameters.b();
        JwtRsaSsaPssPublicKey.Builder builderD = com.google.crypto.tink.jwt.JwtRsaSsaPssPublicKey.d();
        if (outputPrefixType.equals(OutputPrefixType.TINK)) {
            if (jwtRsaSsaPssPublicKey.f0()) {
                av3.a("Keys serialized with OutputPrefixType TINK should not have a custom kid");
                return null;
            }
            if (num == null) {
                av3.a("Keys serialized with OutputPrefixType TINK need an ID Requirement");
                return null;
            }
            builderB.c(JwtRsaSsaPssParameters.KidStrategy.b);
            builderD.f(num);
        } else if (outputPrefixType.equals(OutputPrefixType.RAW)) {
            if (jwtRsaSsaPssPublicKey.f0()) {
                builderB.c(JwtRsaSsaPssParameters.KidStrategy.d);
                builderD.e(jwtRsaSsaPssPublicKey.a0().W());
            } else {
                builderB.c(JwtRsaSsaPssParameters.KidStrategy.c);
            }
        }
        BigInteger bigIntegerG = g(jwtRsaSsaPssPublicKey.d0());
        builderB.b((JwtRsaSsaPssParameters.Algorithm) i.b(jwtRsaSsaPssPublicKey.Z())).e(g(jwtRsaSsaPssPublicKey.c0())).d(bigIntegerG.bitLength());
        builderD.g(bigIntegerG).h(builderB.a());
        return builderD.a();
    }

    public static JwtRsaSsaPssParameters n(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPrivateKey")) {
            on.a("Wrong type URL in call to JwtRsaSsaPssProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            JwtRsaSsaPssKeyFormat jwtRsaSsaPssKeyFormatD0 = JwtRsaSsaPssKeyFormat.d0(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            u(jwtRsaSsaPssKeyFormatD0.b0());
            JwtRsaSsaPssParameters.KidStrategy kidStrategy = protoParametersSerialization.d().Y().equals(OutputPrefixType.TINK) ? JwtRsaSsaPssParameters.KidStrategy.b : null;
            if (protoParametersSerialization.d().Y().equals(OutputPrefixType.RAW)) {
                kidStrategy = JwtRsaSsaPssParameters.KidStrategy.c;
            }
            if (kidStrategy != null) {
                return JwtRsaSsaPssParameters.b().c(kidStrategy).b((JwtRsaSsaPssParameters.Algorithm) i.b(jwtRsaSsaPssKeyFormatD0.Y())).e(g(jwtRsaSsaPssKeyFormatD0.a0())).d(jwtRsaSsaPssKeyFormatD0.Z()).a();
            }
            av3.a("Invalid OutputPrefixType for JwtHmacKeyFormat");
            return null;
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing JwtRsaSsaPssParameters failed: ", e2);
            return null;
        }
    }

    public static JwtRsaSsaPssPrivateKey o(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPrivateKey")) {
            on.a("Wrong type URL in call to JwtRsaSsaPssProtoSerialization.parsePrivateKey: ", protoKeySerialization.f());
            return null;
        }
        try {
            com.google.crypto.tink.proto.JwtRsaSsaPssPrivateKey jwtRsaSsaPssPrivateKeyL0 = com.google.crypto.tink.proto.JwtRsaSsaPssPrivateKey.l0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            u(jwtRsaSsaPssPrivateKeyL0.j0());
            com.google.crypto.tink.jwt.JwtRsaSsaPssPublicKey jwtRsaSsaPssPublicKeyM = m(jwtRsaSsaPssPrivateKeyL0.h0(), protoKeySerialization.e(), protoKeySerialization.c());
            SecretKeyAccess secretKeyAccessB = SecretKeyAccess.b(secretKeyAccess);
            return JwtRsaSsaPssPrivateKey.e().f(jwtRsaSsaPssPublicKeyM).d(h(jwtRsaSsaPssPrivateKeyL0.g0(), secretKeyAccessB), h(jwtRsaSsaPssPrivateKeyL0.i0(), secretKeyAccessB)).e(h(jwtRsaSsaPssPrivateKeyL0.d0(), secretKeyAccessB)).c(h(jwtRsaSsaPssPrivateKeyL0.e0(), secretKeyAccessB), h(jwtRsaSsaPssPrivateKeyL0.f0(), secretKeyAccessB)).b(h(jwtRsaSsaPssPrivateKeyL0.c0(), secretKeyAccessB)).a();
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing JwtRsaSsaPssPrivateKey failed");
            return null;
        }
    }

    public static com.google.crypto.tink.jwt.JwtRsaSsaPssPublicKey p(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPublicKey")) {
            on.a("Wrong type URL in call to JwtRsaSsaPssProtoSerialization.parsePublicKey: ", protoKeySerialization.f());
            return null;
        }
        try {
            return m(com.google.crypto.tink.proto.JwtRsaSsaPssPublicKey.h0(protoKeySerialization.g(), ExtensionRegistryLite.b()), protoKeySerialization.e(), protoKeySerialization.c());
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing JwtRsaSsaPssPublicKey failed");
            return null;
        }
    }

    public static ProtoParametersSerialization q(JwtRsaSsaPssParameters jwtRsaSsaPssParameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPrivateKey").D(k(jwtRsaSsaPssParameters).toByteString()).B(t(jwtRsaSsaPssParameters)).build());
    }

    public static ProtoKeySerialization r(JwtRsaSsaPssPrivateKey jwtRsaSsaPssPrivateKey, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        SecretKeyAccess secretKeyAccessB = SecretKeyAccess.b(secretKeyAccess);
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPrivateKey", ((com.google.crypto.tink.proto.JwtRsaSsaPssPrivateKey) com.google.crypto.tink.proto.JwtRsaSsaPssPrivateKey.k0().I(0).G(l(jwtRsaSsaPssPrivateKey.d())).C(j(jwtRsaSsaPssPrivateKey.l(), secretKeyAccessB)).F(j(jwtRsaSsaPssPrivateKey.j(), secretKeyAccessB)).H(j(jwtRsaSsaPssPrivateKey.k(), secretKeyAccessB)).D(j(jwtRsaSsaPssPrivateKey.h(), secretKeyAccessB)).E(j(jwtRsaSsaPssPrivateKey.i(), secretKeyAccessB)).B(j(jwtRsaSsaPssPrivateKey.f(), secretKeyAccessB)).build()).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE, t(jwtRsaSsaPssPrivateKey.b()), jwtRsaSsaPssPrivateKey.a());
    }

    public static ProtoKeySerialization s(com.google.crypto.tink.jwt.JwtRsaSsaPssPublicKey jwtRsaSsaPssPublicKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPublicKey", l(jwtRsaSsaPssPublicKey).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, t(jwtRsaSsaPssPublicKey.b()), jwtRsaSsaPssPublicKey.a());
    }

    public static OutputPrefixType t(JwtRsaSsaPssParameters jwtRsaSsaPssParameters) {
        return jwtRsaSsaPssParameters.d().equals(JwtRsaSsaPssParameters.KidStrategy.b) ? OutputPrefixType.TINK : OutputPrefixType.RAW;
    }

    public static void u(int i2) throws GeneralSecurityException {
        if (i2 == 0) {
            return;
        }
        g51.a("Parsing failed: unknown version ", i2);
    }
}
