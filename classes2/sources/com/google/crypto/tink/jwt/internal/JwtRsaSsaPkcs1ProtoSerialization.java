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
import com.google.crypto.tink.jwt.JwtRsaSsaPkcs1Parameters;
import com.google.crypto.tink.jwt.JwtRsaSsaPkcs1PrivateKey;
import com.google.crypto.tink.jwt.JwtRsaSsaPkcs1PublicKey;
import com.google.crypto.tink.jwt.internal.JwtRsaSsaPkcs1ProtoSerialization;
import com.google.crypto.tink.proto.JwtRsaSsaPkcs1Algorithm;
import com.google.crypto.tink.proto.JwtRsaSsaPkcs1KeyFormat;
import com.google.crypto.tink.proto.JwtRsaSsaPkcs1PublicKey;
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
public final class JwtRsaSsaPkcs1ProtoSerialization {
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
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PrivateKey");
        a = bytesI;
        Bytes bytesI2 = Util.i("type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PublicKey");
        b = bytesI2;
        c = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: j51
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return JwtRsaSsaPkcs1ProtoSerialization.q((JwtRsaSsaPkcs1Parameters) parameters);
            }
        }, JwtRsaSsaPkcs1Parameters.class, ProtoParametersSerialization.class);
        d = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: k51
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return JwtRsaSsaPkcs1ProtoSerialization.n((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        e = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: l51
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return JwtRsaSsaPkcs1ProtoSerialization.s((JwtRsaSsaPkcs1PublicKey) key, secretKeyAccess);
            }
        }, JwtRsaSsaPkcs1PublicKey.class, ProtoKeySerialization.class);
        f = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: m51
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return JwtRsaSsaPkcs1ProtoSerialization.p((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI2, ProtoKeySerialization.class);
        g = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: n51
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return JwtRsaSsaPkcs1ProtoSerialization.r((JwtRsaSsaPkcs1PrivateKey) key, secretKeyAccess);
            }
        }, JwtRsaSsaPkcs1PrivateKey.class, ProtoKeySerialization.class);
        h = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: o51
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return JwtRsaSsaPkcs1ProtoSerialization.o((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
        i = EnumTypeProtoConverter.a().a(JwtRsaSsaPkcs1Algorithm.RS256, JwtRsaSsaPkcs1Parameters.Algorithm.b).a(JwtRsaSsaPkcs1Algorithm.RS384, JwtRsaSsaPkcs1Parameters.Algorithm.c).a(JwtRsaSsaPkcs1Algorithm.RS512, JwtRsaSsaPkcs1Parameters.Algorithm.d).b();
    }

    private JwtRsaSsaPkcs1ProtoSerialization() {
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

    public static JwtRsaSsaPkcs1KeyFormat k(JwtRsaSsaPkcs1Parameters jwtRsaSsaPkcs1Parameters) throws GeneralSecurityException {
        if (jwtRsaSsaPkcs1Parameters.d().equals(JwtRsaSsaPkcs1Parameters.KidStrategy.c) || jwtRsaSsaPkcs1Parameters.d().equals(JwtRsaSsaPkcs1Parameters.KidStrategy.b)) {
            return (JwtRsaSsaPkcs1KeyFormat) JwtRsaSsaPkcs1KeyFormat.c0().E(0).B((JwtRsaSsaPkcs1Algorithm) i.c(jwtRsaSsaPkcs1Parameters.c())).C(jwtRsaSsaPkcs1Parameters.e()).D(i(jwtRsaSsaPkcs1Parameters.f())).build();
        }
        throw new GeneralSecurityException("Unable to serialize Parameters object with KidStrategy " + jwtRsaSsaPkcs1Parameters.d());
    }

    public static com.google.crypto.tink.proto.JwtRsaSsaPkcs1PublicKey l(JwtRsaSsaPkcs1PublicKey jwtRsaSsaPkcs1PublicKey) {
        JwtRsaSsaPkcs1PublicKey.Builder builderD = com.google.crypto.tink.proto.JwtRsaSsaPkcs1PublicKey.g0().F(0).B((JwtRsaSsaPkcs1Algorithm) i.c(jwtRsaSsaPkcs1PublicKey.b().c())).E(i(jwtRsaSsaPkcs1PublicKey.h())).D(i(jwtRsaSsaPkcs1PublicKey.b().f()));
        if (jwtRsaSsaPkcs1PublicKey.b().d().equals(JwtRsaSsaPkcs1Parameters.KidStrategy.d)) {
            builderD.C((JwtRsaSsaPkcs1PublicKey.CustomKid) JwtRsaSsaPkcs1PublicKey.CustomKid.X().B((String) jwtRsaSsaPkcs1PublicKey.g().get()).build());
        }
        return (com.google.crypto.tink.proto.JwtRsaSsaPkcs1PublicKey) builderD.build();
    }

    public static com.google.crypto.tink.jwt.JwtRsaSsaPkcs1PublicKey m(com.google.crypto.tink.proto.JwtRsaSsaPkcs1PublicKey jwtRsaSsaPkcs1PublicKey, OutputPrefixType outputPrefixType, Integer num) throws GeneralSecurityException {
        u(jwtRsaSsaPkcs1PublicKey.e0());
        JwtRsaSsaPkcs1Parameters.Builder builderB = JwtRsaSsaPkcs1Parameters.b();
        JwtRsaSsaPkcs1PublicKey.Builder builderE = com.google.crypto.tink.jwt.JwtRsaSsaPkcs1PublicKey.e();
        if (outputPrefixType.equals(OutputPrefixType.TINK)) {
            if (jwtRsaSsaPkcs1PublicKey.f0()) {
                av3.a("Keys serialized with OutputPrefixType TINK should not have a custom kid");
                return null;
            }
            if (num == null) {
                av3.a("Keys serialized with OutputPrefixType TINK need an ID Requirement");
                return null;
            }
            builderB.c(JwtRsaSsaPkcs1Parameters.KidStrategy.b);
            builderE.d(num);
        } else if (outputPrefixType.equals(OutputPrefixType.RAW)) {
            if (jwtRsaSsaPkcs1PublicKey.f0()) {
                builderB.c(JwtRsaSsaPkcs1Parameters.KidStrategy.d);
                builderE.c(jwtRsaSsaPkcs1PublicKey.a0().W());
            } else {
                builderB.c(JwtRsaSsaPkcs1Parameters.KidStrategy.c);
            }
        }
        BigInteger bigIntegerG = g(jwtRsaSsaPkcs1PublicKey.d0());
        builderB.b((JwtRsaSsaPkcs1Parameters.Algorithm) i.b(jwtRsaSsaPkcs1PublicKey.Z())).e(g(jwtRsaSsaPkcs1PublicKey.c0())).d(bigIntegerG.bitLength());
        builderE.e(bigIntegerG).f(builderB.a());
        return builderE.a();
    }

    public static JwtRsaSsaPkcs1Parameters n(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PrivateKey")) {
            on.a("Wrong type URL in call to JwtRsaSsaPkcs1ProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            JwtRsaSsaPkcs1KeyFormat jwtRsaSsaPkcs1KeyFormatD0 = JwtRsaSsaPkcs1KeyFormat.d0(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            u(jwtRsaSsaPkcs1KeyFormatD0.b0());
            JwtRsaSsaPkcs1Parameters.KidStrategy kidStrategy = protoParametersSerialization.d().Y().equals(OutputPrefixType.TINK) ? JwtRsaSsaPkcs1Parameters.KidStrategy.b : null;
            if (protoParametersSerialization.d().Y().equals(OutputPrefixType.RAW)) {
                kidStrategy = JwtRsaSsaPkcs1Parameters.KidStrategy.c;
            }
            if (kidStrategy != null) {
                return JwtRsaSsaPkcs1Parameters.b().c(kidStrategy).b((JwtRsaSsaPkcs1Parameters.Algorithm) i.b(jwtRsaSsaPkcs1KeyFormatD0.Y())).e(g(jwtRsaSsaPkcs1KeyFormatD0.a0())).d(jwtRsaSsaPkcs1KeyFormatD0.Z()).a();
            }
            av3.a("Invalid OutputPrefixType for JwtHmacKeyFormat");
            return null;
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing JwtRsaSsaPkcs1Parameters failed: ", e2);
            return null;
        }
    }

    public static JwtRsaSsaPkcs1PrivateKey o(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PrivateKey")) {
            on.a("Wrong type URL in call to JwtRsaSsaPkcs1ProtoSerialization.parsePrivateKey: ", protoKeySerialization.f());
            return null;
        }
        try {
            com.google.crypto.tink.proto.JwtRsaSsaPkcs1PrivateKey jwtRsaSsaPkcs1PrivateKeyL0 = com.google.crypto.tink.proto.JwtRsaSsaPkcs1PrivateKey.l0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            u(jwtRsaSsaPkcs1PrivateKeyL0.j0());
            com.google.crypto.tink.jwt.JwtRsaSsaPkcs1PublicKey jwtRsaSsaPkcs1PublicKeyM = m(jwtRsaSsaPkcs1PrivateKeyL0.h0(), protoKeySerialization.e(), protoKeySerialization.c());
            SecretKeyAccess secretKeyAccessB = SecretKeyAccess.b(secretKeyAccess);
            return JwtRsaSsaPkcs1PrivateKey.e().f(jwtRsaSsaPkcs1PublicKeyM).d(h(jwtRsaSsaPkcs1PrivateKeyL0.g0(), secretKeyAccessB), h(jwtRsaSsaPkcs1PrivateKeyL0.i0(), secretKeyAccessB)).e(h(jwtRsaSsaPkcs1PrivateKeyL0.d0(), secretKeyAccessB)).c(h(jwtRsaSsaPkcs1PrivateKeyL0.e0(), secretKeyAccessB), h(jwtRsaSsaPkcs1PrivateKeyL0.f0(), secretKeyAccessB)).b(h(jwtRsaSsaPkcs1PrivateKeyL0.c0(), secretKeyAccessB)).a();
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing JwtRsaSsaPkcs1PrivateKey failed");
            return null;
        }
    }

    public static com.google.crypto.tink.jwt.JwtRsaSsaPkcs1PublicKey p(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PublicKey")) {
            on.a("Wrong type URL in call to JwtRsaSsaPkcs1ProtoSerialization.parsePublicKey: ", protoKeySerialization.f());
            return null;
        }
        try {
            return m(com.google.crypto.tink.proto.JwtRsaSsaPkcs1PublicKey.h0(protoKeySerialization.g(), ExtensionRegistryLite.b()), protoKeySerialization.e(), protoKeySerialization.c());
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing JwtRsaSsaPkcs1PublicKey failed");
            return null;
        }
    }

    public static ProtoParametersSerialization q(JwtRsaSsaPkcs1Parameters jwtRsaSsaPkcs1Parameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PrivateKey").D(k(jwtRsaSsaPkcs1Parameters).toByteString()).B(t(jwtRsaSsaPkcs1Parameters)).build());
    }

    public static ProtoKeySerialization r(JwtRsaSsaPkcs1PrivateKey jwtRsaSsaPkcs1PrivateKey, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        SecretKeyAccess secretKeyAccessB = SecretKeyAccess.b(secretKeyAccess);
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PrivateKey", ((com.google.crypto.tink.proto.JwtRsaSsaPkcs1PrivateKey) com.google.crypto.tink.proto.JwtRsaSsaPkcs1PrivateKey.k0().I(0).G(l(jwtRsaSsaPkcs1PrivateKey.d())).C(j(jwtRsaSsaPkcs1PrivateKey.l(), secretKeyAccessB)).F(j(jwtRsaSsaPkcs1PrivateKey.j(), secretKeyAccessB)).H(j(jwtRsaSsaPkcs1PrivateKey.k(), secretKeyAccessB)).D(j(jwtRsaSsaPkcs1PrivateKey.h(), secretKeyAccessB)).E(j(jwtRsaSsaPkcs1PrivateKey.i(), secretKeyAccessB)).B(j(jwtRsaSsaPkcs1PrivateKey.f(), secretKeyAccessB)).build()).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE, t(jwtRsaSsaPkcs1PrivateKey.b()), jwtRsaSsaPkcs1PrivateKey.a());
    }

    public static ProtoKeySerialization s(com.google.crypto.tink.jwt.JwtRsaSsaPkcs1PublicKey jwtRsaSsaPkcs1PublicKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PublicKey", l(jwtRsaSsaPkcs1PublicKey).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, t(jwtRsaSsaPkcs1PublicKey.b()), jwtRsaSsaPkcs1PublicKey.a());
    }

    public static OutputPrefixType t(JwtRsaSsaPkcs1Parameters jwtRsaSsaPkcs1Parameters) {
        return jwtRsaSsaPkcs1Parameters.d().equals(JwtRsaSsaPkcs1Parameters.KidStrategy.b) ? OutputPrefixType.TINK : OutputPrefixType.RAW;
    }

    public static void u(int i2) throws GeneralSecurityException {
        if (i2 == 0) {
            return;
        }
        g51.a("Parsing failed: unknown version ", i2);
    }
}
