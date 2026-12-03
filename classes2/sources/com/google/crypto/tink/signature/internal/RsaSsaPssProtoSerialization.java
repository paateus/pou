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
import com.google.crypto.tink.proto.RsaSsaPssKeyFormat;
import com.google.crypto.tink.proto.RsaSsaPssParams;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.signature.RsaSsaPssParameters;
import com.google.crypto.tink.signature.RsaSsaPssPrivateKey;
import com.google.crypto.tink.signature.RsaSsaPssPublicKey;
import com.google.crypto.tink.signature.internal.RsaSsaPssProtoSerialization;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBigInteger;
import defpackage.av3;
import defpackage.bv3;
import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class RsaSsaPssProtoSerialization {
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
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey");
        a = bytesI;
        Bytes bytesI2 = Util.i("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey");
        b = bytesI2;
        c = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: d52
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return RsaSsaPssProtoSerialization.r((RsaSsaPssParameters) parameters);
            }
        }, RsaSsaPssParameters.class, ProtoParametersSerialization.class);
        d = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: e52
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return RsaSsaPssProtoSerialization.m((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        e = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: f52
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return RsaSsaPssProtoSerialization.t((RsaSsaPssPublicKey) key, secretKeyAccess);
            }
        }, RsaSsaPssPublicKey.class, ProtoKeySerialization.class);
        f = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: g52
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return RsaSsaPssProtoSerialization.o((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI2, ProtoKeySerialization.class);
        g = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: h52
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return RsaSsaPssProtoSerialization.s((RsaSsaPssPrivateKey) key, secretKeyAccess);
            }
        }, RsaSsaPssPrivateKey.class, ProtoKeySerialization.class);
        h = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: i52
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return RsaSsaPssProtoSerialization.n((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
        i = EnumTypeProtoConverter.a().a(OutputPrefixType.RAW, RsaSsaPssParameters.Variant.e).a(OutputPrefixType.TINK, RsaSsaPssParameters.Variant.b).a(OutputPrefixType.CRUNCHY, RsaSsaPssParameters.Variant.c).a(OutputPrefixType.LEGACY, RsaSsaPssParameters.Variant.d).b();
        j = EnumTypeProtoConverter.a().a(HashType.SHA256, RsaSsaPssParameters.HashType.b).a(HashType.SHA384, RsaSsaPssParameters.HashType.c).a(HashType.SHA512, RsaSsaPssParameters.HashType.d).b();
    }

    private RsaSsaPssProtoSerialization() {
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

    public static RsaSsaPssParams k(RsaSsaPssParameters rsaSsaPssParameters) {
        RsaSsaPssParams.Builder builderB0 = RsaSsaPssParams.b0();
        EnumTypeProtoConverter enumTypeProtoConverter = j;
        return (RsaSsaPssParams) builderB0.D((HashType) enumTypeProtoConverter.c(rsaSsaPssParameters.g())).B((HashType) enumTypeProtoConverter.c(rsaSsaPssParameters.c())).C(rsaSsaPssParameters.f()).build();
    }

    public static com.google.crypto.tink.proto.RsaSsaPssPublicKey l(RsaSsaPssPublicKey rsaSsaPssPublicKey) {
        return (com.google.crypto.tink.proto.RsaSsaPssPublicKey) com.google.crypto.tink.proto.RsaSsaPssPublicKey.d0().D(k(rsaSsaPssPublicKey.b())).C(i(rsaSsaPssPublicKey.f())).B(i(rsaSsaPssPublicKey.b().e())).E(0).build();
    }

    public static RsaSsaPssParameters m(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
            on.a("Wrong type URL in call to RsaSsaPssProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            RsaSsaPssKeyFormat rsaSsaPssKeyFormatB0 = RsaSsaPssKeyFormat.b0(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            RsaSsaPssParameters.Builder builderB = RsaSsaPssParameters.b();
            EnumTypeProtoConverter enumTypeProtoConverter = j;
            return builderB.f((RsaSsaPssParameters.HashType) enumTypeProtoConverter.b(rsaSsaPssKeyFormatB0.Y().a0())).b((RsaSsaPssParameters.HashType) enumTypeProtoConverter.b(rsaSsaPssKeyFormatB0.Y().Y())).d(g(rsaSsaPssKeyFormatB0.Z())).c(rsaSsaPssKeyFormatB0.X()).e(rsaSsaPssKeyFormatB0.Y().Z()).g((RsaSsaPssParameters.Variant) i.b(protoParametersSerialization.d().Y())).a();
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing RsaSsaPssParameters failed: ", e2);
            return null;
        }
    }

    public static RsaSsaPssPrivateKey n(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
            on.a("Wrong type URL in call to RsaSsaPssProtoSerialization.parsePrivateKey: ", protoKeySerialization.f());
            return null;
        }
        try {
            com.google.crypto.tink.proto.RsaSsaPssPrivateKey rsaSsaPssPrivateKeyL0 = com.google.crypto.tink.proto.RsaSsaPssPrivateKey.l0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (rsaSsaPssPrivateKeyL0.j0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            com.google.crypto.tink.proto.RsaSsaPssPublicKey rsaSsaPssPublicKeyH0 = rsaSsaPssPrivateKeyL0.h0();
            if (rsaSsaPssPublicKeyH0.c0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigIntegerG = g(rsaSsaPssPublicKeyH0.a0());
            int iBitLength = bigIntegerG.bitLength();
            BigInteger bigIntegerG2 = g(rsaSsaPssPublicKeyH0.Z());
            RsaSsaPssParameters.Builder builderB = RsaSsaPssParameters.b();
            EnumTypeProtoConverter enumTypeProtoConverter = j;
            RsaSsaPssPublicKey rsaSsaPssPublicKeyA = RsaSsaPssPublicKey.e().e(builderB.f((RsaSsaPssParameters.HashType) enumTypeProtoConverter.b(rsaSsaPssPublicKeyH0.b0().a0())).b((RsaSsaPssParameters.HashType) enumTypeProtoConverter.b(rsaSsaPssPublicKeyH0.b0().Y())).d(bigIntegerG2).c(iBitLength).e(rsaSsaPssPublicKeyH0.b0().Z()).g((RsaSsaPssParameters.Variant) i.b(protoKeySerialization.e())).a()).d(bigIntegerG).c(protoKeySerialization.c()).a();
            SecretKeyAccess secretKeyAccessB = SecretKeyAccess.b(secretKeyAccess);
            return RsaSsaPssPrivateKey.f().f(rsaSsaPssPublicKeyA).d(h(rsaSsaPssPrivateKeyL0.g0(), secretKeyAccessB), h(rsaSsaPssPrivateKeyL0.i0(), secretKeyAccessB)).e(h(rsaSsaPssPrivateKeyL0.d0(), secretKeyAccessB)).c(h(rsaSsaPssPrivateKeyL0.e0(), secretKeyAccessB), h(rsaSsaPssPrivateKeyL0.f0(), secretKeyAccessB)).b(h(rsaSsaPssPrivateKeyL0.c0(), secretKeyAccessB)).a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            av3.a("Parsing RsaSsaPssPrivateKey failed");
            return null;
        }
    }

    public static RsaSsaPssPublicKey o(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey")) {
            on.a("Wrong type URL in call to RsaSsaPssProtoSerialization.parsePublicKey: ", protoKeySerialization.f());
            return null;
        }
        try {
            com.google.crypto.tink.proto.RsaSsaPssPublicKey rsaSsaPssPublicKeyE0 = com.google.crypto.tink.proto.RsaSsaPssPublicKey.e0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (rsaSsaPssPublicKeyE0.c0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigIntegerG = g(rsaSsaPssPublicKeyE0.a0());
            int iBitLength = bigIntegerG.bitLength();
            RsaSsaPssParameters.Builder builderB = RsaSsaPssParameters.b();
            EnumTypeProtoConverter enumTypeProtoConverter = j;
            return RsaSsaPssPublicKey.e().e(builderB.f((RsaSsaPssParameters.HashType) enumTypeProtoConverter.b(rsaSsaPssPublicKeyE0.b0().a0())).b((RsaSsaPssParameters.HashType) enumTypeProtoConverter.b(rsaSsaPssPublicKeyE0.b0().Y())).d(g(rsaSsaPssPublicKeyE0.Z())).c(iBitLength).e(rsaSsaPssPublicKeyE0.b0().Z()).g((RsaSsaPssParameters.Variant) i.b(protoKeySerialization.e())).a()).d(bigIntegerG).c(protoKeySerialization.c()).a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            av3.a("Parsing RsaSsaPssPublicKey failed");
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

    public static ProtoParametersSerialization r(RsaSsaPssParameters rsaSsaPssParameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey").D(((RsaSsaPssKeyFormat) RsaSsaPssKeyFormat.a0().C(k(rsaSsaPssParameters)).B(rsaSsaPssParameters.d()).D(i(rsaSsaPssParameters.e())).build()).toByteString()).B((OutputPrefixType) i.c(rsaSsaPssParameters.h())).build());
    }

    public static ProtoKeySerialization s(RsaSsaPssPrivateKey rsaSsaPssPrivateKey, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        SecretKeyAccess secretKeyAccessB = SecretKeyAccess.b(secretKeyAccess);
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", ((com.google.crypto.tink.proto.RsaSsaPssPrivateKey) com.google.crypto.tink.proto.RsaSsaPssPrivateKey.k0().I(0).G(l(rsaSsaPssPrivateKey.e())).C(j(rsaSsaPssPrivateKey.m(), secretKeyAccessB)).F(j(rsaSsaPssPrivateKey.k(), secretKeyAccessB)).H(j(rsaSsaPssPrivateKey.l(), secretKeyAccessB)).D(j(rsaSsaPssPrivateKey.i(), secretKeyAccessB)).E(j(rsaSsaPssPrivateKey.j(), secretKeyAccessB)).B(j(rsaSsaPssPrivateKey.g(), secretKeyAccessB)).build()).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE, (OutputPrefixType) i.c(rsaSsaPssPrivateKey.b().h()), rsaSsaPssPrivateKey.a());
    }

    public static ProtoKeySerialization t(RsaSsaPssPublicKey rsaSsaPssPublicKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey", l(rsaSsaPssPublicKey).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, (OutputPrefixType) i.c(rsaSsaPssPublicKey.b().h()), rsaSsaPssPublicKey.a());
    }
}
