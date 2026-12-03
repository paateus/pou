package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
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
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.proto.RsaSsaPkcs1KeyFormat;
import com.google.crypto.tink.proto.RsaSsaPkcs1Params;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.signature.RsaSsaPkcs1Parameters;
import com.google.crypto.tink.signature.RsaSsaPkcs1PrivateKey;
import com.google.crypto.tink.signature.RsaSsaPkcs1PublicKey;
import com.google.crypto.tink.signature.internal.RsaSsaPkcs1ProtoSerialization;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBigInteger;
import defpackage.av3;
import defpackage.bv3;
import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class RsaSsaPkcs1ProtoSerialization {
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
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey");
        a = bytesI;
        Bytes bytesI2 = Util.i("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey");
        b = bytesI2;
        c = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: u42
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return RsaSsaPkcs1ProtoSerialization.r((RsaSsaPkcs1Parameters) parameters);
            }
        }, RsaSsaPkcs1Parameters.class, ProtoParametersSerialization.class);
        d = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: v42
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return RsaSsaPkcs1ProtoSerialization.m((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        e = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: w42
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return RsaSsaPkcs1ProtoSerialization.t((RsaSsaPkcs1PublicKey) key, secretKeyAccess);
            }
        }, RsaSsaPkcs1PublicKey.class, ProtoKeySerialization.class);
        f = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: x42
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return RsaSsaPkcs1ProtoSerialization.o((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI2, ProtoKeySerialization.class);
        g = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: y42
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return RsaSsaPkcs1ProtoSerialization.s((RsaSsaPkcs1PrivateKey) key, secretKeyAccess);
            }
        }, RsaSsaPkcs1PrivateKey.class, ProtoKeySerialization.class);
        h = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: z42
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return RsaSsaPkcs1ProtoSerialization.n((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
        i = EnumTypeProtoConverter.a().a(OutputPrefixType.RAW, RsaSsaPkcs1Parameters.Variant.e).a(OutputPrefixType.TINK, RsaSsaPkcs1Parameters.Variant.b).a(OutputPrefixType.CRUNCHY, RsaSsaPkcs1Parameters.Variant.c).a(OutputPrefixType.LEGACY, RsaSsaPkcs1Parameters.Variant.d).b();
        j = EnumTypeProtoConverter.a().a(HashType.SHA256, RsaSsaPkcs1Parameters.HashType.b).a(HashType.SHA384, RsaSsaPkcs1Parameters.HashType.c).a(HashType.SHA512, RsaSsaPkcs1Parameters.HashType.d).b();
    }

    private RsaSsaPkcs1ProtoSerialization() {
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

    public static RsaSsaPkcs1Params k(RsaSsaPkcs1Parameters rsaSsaPkcs1Parameters) {
        return (RsaSsaPkcs1Params) RsaSsaPkcs1Params.X().B((HashType) j.c(rsaSsaPkcs1Parameters.c())).build();
    }

    public static com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey l(RsaSsaPkcs1PublicKey rsaSsaPkcs1PublicKey) {
        return (com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey) com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey.d0().D(k(rsaSsaPkcs1PublicKey.b())).C(i(rsaSsaPkcs1PublicKey.f())).B(i(rsaSsaPkcs1PublicKey.b().e())).build();
    }

    public static RsaSsaPkcs1Parameters m(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
            on.a("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            RsaSsaPkcs1KeyFormat rsaSsaPkcs1KeyFormatB0 = RsaSsaPkcs1KeyFormat.b0(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            return RsaSsaPkcs1Parameters.b().b((RsaSsaPkcs1Parameters.HashType) j.b(rsaSsaPkcs1KeyFormatB0.Y().W())).d(g(rsaSsaPkcs1KeyFormatB0.Z())).c(rsaSsaPkcs1KeyFormatB0.X()).e((RsaSsaPkcs1Parameters.Variant) i.b(protoParametersSerialization.d().Y())).a();
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing RsaSsaPkcs1Parameters failed: ", e2);
            return null;
        }
    }

    public static RsaSsaPkcs1PrivateKey n(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
            on.a("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePrivateKey: ", protoKeySerialization.f());
            return null;
        }
        try {
            com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey rsaSsaPkcs1PrivateKeyL0 = com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.l0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (rsaSsaPkcs1PrivateKeyL0.j0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey rsaSsaPkcs1PublicKeyH0 = rsaSsaPkcs1PrivateKeyL0.h0();
            if (rsaSsaPkcs1PublicKeyH0.c0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigIntegerG = g(rsaSsaPkcs1PublicKeyH0.a0());
            RsaSsaPkcs1PublicKey rsaSsaPkcs1PublicKeyA = RsaSsaPkcs1PublicKey.e().e(RsaSsaPkcs1Parameters.b().b((RsaSsaPkcs1Parameters.HashType) j.b(rsaSsaPkcs1PublicKeyH0.b0().W())).d(g(rsaSsaPkcs1PublicKeyH0.Z())).c(bigIntegerG.bitLength()).e((RsaSsaPkcs1Parameters.Variant) i.b(protoKeySerialization.e())).a()).d(bigIntegerG).c(protoKeySerialization.c()).a();
            SecretKeyAccess secretKeyAccessB = SecretKeyAccess.b(secretKeyAccess);
            return RsaSsaPkcs1PrivateKey.f().f(rsaSsaPkcs1PublicKeyA).d(h(rsaSsaPkcs1PrivateKeyL0.g0(), secretKeyAccessB), h(rsaSsaPkcs1PrivateKeyL0.i0(), secretKeyAccessB)).e(h(rsaSsaPkcs1PrivateKeyL0.d0(), secretKeyAccessB)).c(h(rsaSsaPkcs1PrivateKeyL0.e0(), secretKeyAccessB), h(rsaSsaPkcs1PrivateKeyL0.f0(), secretKeyAccessB)).b(h(rsaSsaPkcs1PrivateKeyL0.c0(), secretKeyAccessB)).a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            av3.a("Parsing RsaSsaPkcs1PrivateKey failed");
            return null;
        }
    }

    public static RsaSsaPkcs1PublicKey o(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey")) {
            on.a("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePublicKey: ", protoKeySerialization.f());
            return null;
        }
        try {
            com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey rsaSsaPkcs1PublicKeyE0 = com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey.e0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (rsaSsaPkcs1PublicKeyE0.c0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigIntegerG = g(rsaSsaPkcs1PublicKeyE0.a0());
            return RsaSsaPkcs1PublicKey.e().e(RsaSsaPkcs1Parameters.b().b((RsaSsaPkcs1Parameters.HashType) j.b(rsaSsaPkcs1PublicKeyE0.b0().W())).d(g(rsaSsaPkcs1PublicKeyE0.Z())).c(bigIntegerG.bitLength()).e((RsaSsaPkcs1Parameters.Variant) i.b(protoKeySerialization.e())).a()).d(bigIntegerG).c(protoKeySerialization.c()).a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            av3.a("Parsing RsaSsaPkcs1PublicKey failed");
            return null;
        }
    }

    public static void p() {
        q(MutableSerializationRegistry.c());
    }

    public static void q(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m(c);
        mutableSerializationRegistry.l(d);
        mutableSerializationRegistry.k(e);
        mutableSerializationRegistry.j(f);
        mutableSerializationRegistry.k(g);
        mutableSerializationRegistry.j(h);
    }

    public static ProtoParametersSerialization r(RsaSsaPkcs1Parameters rsaSsaPkcs1Parameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey").D(((RsaSsaPkcs1KeyFormat) RsaSsaPkcs1KeyFormat.a0().C(k(rsaSsaPkcs1Parameters)).B(rsaSsaPkcs1Parameters.d()).D(i(rsaSsaPkcs1Parameters.e())).build()).toByteString()).B((OutputPrefixType) i.c(rsaSsaPkcs1Parameters.f())).build());
    }

    public static ProtoKeySerialization s(RsaSsaPkcs1PrivateKey rsaSsaPkcs1PrivateKey, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        SecretKeyAccess secretKeyAccessB = SecretKeyAccess.b(secretKeyAccess);
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.k0().I(0).G(l(rsaSsaPkcs1PrivateKey.e())).C(j(rsaSsaPkcs1PrivateKey.m(), secretKeyAccessB)).F(j(rsaSsaPkcs1PrivateKey.k(), secretKeyAccessB)).H(j(rsaSsaPkcs1PrivateKey.l(), secretKeyAccessB)).D(j(rsaSsaPkcs1PrivateKey.i(), secretKeyAccessB)).E(j(rsaSsaPkcs1PrivateKey.j(), secretKeyAccessB)).B(j(rsaSsaPkcs1PrivateKey.g(), secretKeyAccessB)).build()).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE, (OutputPrefixType) i.c(rsaSsaPkcs1PrivateKey.b().f()), rsaSsaPkcs1PrivateKey.a());
    }

    public static ProtoKeySerialization t(RsaSsaPkcs1PublicKey rsaSsaPkcs1PublicKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey", l(rsaSsaPkcs1PublicKey).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, (OutputPrefixType) i.c(rsaSsaPkcs1PublicKey.b().f()), rsaSsaPkcs1PublicKey.a());
    }
}
