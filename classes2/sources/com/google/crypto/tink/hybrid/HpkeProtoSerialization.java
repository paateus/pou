package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.hybrid.HpkeParameters;
import com.google.crypto.tink.hybrid.HpkePrivateKey;
import com.google.crypto.tink.hybrid.HpkeProtoSerialization;
import com.google.crypto.tink.hybrid.HpkePublicKey;
import com.google.crypto.tink.hybrid.internal.HpkeUtil;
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
import com.google.crypto.tink.proto.HpkeAead;
import com.google.crypto.tink.proto.HpkeKdf;
import com.google.crypto.tink.proto.HpkeKem;
import com.google.crypto.tink.proto.HpkeKeyFormat;
import com.google.crypto.tink.proto.HpkeParams;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import defpackage.bv3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class HpkeProtoSerialization {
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
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.HpkePrivateKey");
        a = bytesI;
        Bytes bytesI2 = Util.i("type.googleapis.com/google.crypto.tink.HpkePublicKey");
        b = bytesI2;
        c = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: gw0
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return HpkeProtoSerialization.o((HpkeParameters) parameters);
            }
        }, HpkeParameters.class, ProtoParametersSerialization.class);
        d = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: hw0
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return HpkeProtoSerialization.j((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        e = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: iw0
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return HpkeProtoSerialization.q((HpkePublicKey) key, secretKeyAccess);
            }
        }, HpkePublicKey.class, ProtoKeySerialization.class);
        f = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: jw0
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return HpkeProtoSerialization.l((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI2, ProtoKeySerialization.class);
        g = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: kw0
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return HpkeProtoSerialization.p((HpkePrivateKey) key, secretKeyAccess);
            }
        }, HpkePrivateKey.class, ProtoKeySerialization.class);
        h = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: lw0
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return HpkeProtoSerialization.k((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
        EnumTypeProtoConverter.Builder builderA = EnumTypeProtoConverter.a().a(OutputPrefixType.RAW, HpkeParameters.Variant.d).a(OutputPrefixType.TINK, HpkeParameters.Variant.b);
        OutputPrefixType outputPrefixType = OutputPrefixType.LEGACY;
        HpkeParameters.Variant variant = HpkeParameters.Variant.c;
        i = builderA.a(outputPrefixType, variant).a(OutputPrefixType.CRUNCHY, variant).b();
        j = EnumTypeProtoConverter.a().a(HpkeKem.DHKEM_P256_HKDF_SHA256, HpkeParameters.KemId.c).a(HpkeKem.DHKEM_P384_HKDF_SHA384, HpkeParameters.KemId.d).a(HpkeKem.DHKEM_P521_HKDF_SHA512, HpkeParameters.KemId.e).a(HpkeKem.DHKEM_X25519_HKDF_SHA256, HpkeParameters.KemId.f).b();
        k = EnumTypeProtoConverter.a().a(HpkeKdf.HKDF_SHA256, HpkeParameters.KdfId.c).a(HpkeKdf.HKDF_SHA384, HpkeParameters.KdfId.d).a(HpkeKdf.HKDF_SHA512, HpkeParameters.KdfId.e).b();
        l = EnumTypeProtoConverter.a().a(HpkeAead.AES_128_GCM, HpkeParameters.AeadId.c).a(HpkeAead.AES_256_GCM, HpkeParameters.AeadId.d).a(HpkeAead.CHACHA20_POLY1305, HpkeParameters.AeadId.e).b();
    }

    private HpkeProtoSerialization() {
    }

    public static SecretBytes g(HpkeParameters.KemId kemId, byte[] bArr, SecretKeyAccess secretKeyAccess) {
        return SecretBytes.a(BigIntegerEncoding.c(BigIntegerEncoding.a(bArr), HpkeUtil.a(kemId)), SecretKeyAccess.b(secretKeyAccess));
    }

    public static Bytes h(HpkeParameters.KemId kemId, byte[] bArr) {
        return Bytes.a(BigIntegerEncoding.c(BigIntegerEncoding.a(bArr), HpkeUtil.b(kemId)));
    }

    public static HpkeParameters i(OutputPrefixType outputPrefixType, HpkeParams hpkeParams) {
        return HpkeParameters.b().e((HpkeParameters.Variant) i.b(outputPrefixType)).d((HpkeParameters.KemId) j.b(hpkeParams.a0())).c((HpkeParameters.KdfId) k.b(hpkeParams.Z())).b((HpkeParameters.AeadId) l.b(hpkeParams.X())).a();
    }

    public static HpkeParameters j(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.HpkePrivateKey")) {
            on.a("Wrong type URL in call to HpkeProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            return i(protoParametersSerialization.d().Y(), HpkeKeyFormat.X(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b()).V());
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing HpkeParameters failed: ", e2);
            return null;
        }
    }

    public static HpkePrivateKey k(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.HpkePrivateKey")) {
            on.a("Wrong type URL in call to HpkeProtoSerialization.parsePrivateKey: ", protoKeySerialization.f());
            return null;
        }
        try {
            com.google.crypto.tink.proto.HpkePrivateKey hpkePrivateKeyB0 = com.google.crypto.tink.proto.HpkePrivateKey.b0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (hpkePrivateKeyB0.Z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            com.google.crypto.tink.proto.HpkePublicKey hpkePublicKeyY = hpkePrivateKeyB0.Y();
            if (hpkePublicKeyY.a0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            HpkeParameters hpkeParametersI = i(protoKeySerialization.e(), hpkePublicKeyY.Y());
            return HpkePrivateKey.f(HpkePublicKey.e(hpkeParametersI, h(hpkeParametersI.e(), hpkePublicKeyY.Z().L()), protoKeySerialization.c()), g(hpkeParametersI.e(), hpkePrivateKeyB0.X().L(), secretKeyAccess));
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing HpkePrivateKey failed");
            return null;
        }
    }

    public static HpkePublicKey l(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.HpkePublicKey")) {
            on.a("Wrong type URL in call to HpkeProtoSerialization.parsePublicKey: ", protoKeySerialization.f());
            return null;
        }
        try {
            com.google.crypto.tink.proto.HpkePublicKey hpkePublicKeyC0 = com.google.crypto.tink.proto.HpkePublicKey.c0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (hpkePublicKeyC0.a0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            HpkeParameters hpkeParametersI = i(protoKeySerialization.e(), hpkePublicKeyC0.Y());
            return HpkePublicKey.e(hpkeParametersI, h(hpkeParametersI.e(), hpkePublicKeyC0.Z().L()), protoKeySerialization.c());
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing HpkePublicKey failed");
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

    public static ProtoParametersSerialization o(HpkeParameters hpkeParameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.HpkePrivateKey").D(((HpkeKeyFormat) HpkeKeyFormat.W().B(r(hpkeParameters)).build()).toByteString()).B((OutputPrefixType) i.c(hpkeParameters.f())).build());
    }

    public static ProtoKeySerialization p(HpkePrivateKey hpkePrivateKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.HpkePrivateKey", s(hpkePrivateKey, secretKeyAccess).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE, (OutputPrefixType) i.c(hpkePrivateKey.b().f()), hpkePrivateKey.a());
    }

    public static ProtoKeySerialization q(HpkePublicKey hpkePublicKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.HpkePublicKey", t(hpkePublicKey).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, (OutputPrefixType) i.c(hpkePublicKey.b().f()), hpkePublicKey.a());
    }

    public static HpkeParams r(HpkeParameters hpkeParameters) {
        return (HpkeParams) HpkeParams.b0().D((HpkeKem) j.c(hpkeParameters.e())).C((HpkeKdf) k.c(hpkeParameters.d())).B((HpkeAead) l.c(hpkeParameters.c())).build();
    }

    public static com.google.crypto.tink.proto.HpkePrivateKey s(HpkePrivateKey hpkePrivateKey, SecretKeyAccess secretKeyAccess) {
        return (com.google.crypto.tink.proto.HpkePrivateKey) com.google.crypto.tink.proto.HpkePrivateKey.a0().D(0).C(t(hpkePrivateKey.e())).B(ByteString.q(hpkePrivateKey.i().d(SecretKeyAccess.b(secretKeyAccess)))).build();
    }

    public static com.google.crypto.tink.proto.HpkePublicKey t(HpkePublicKey hpkePublicKey) {
        return (com.google.crypto.tink.proto.HpkePublicKey) com.google.crypto.tink.proto.HpkePublicKey.b0().D(0).B(r(hpkePublicKey.b())).C(ByteString.q(hpkePublicKey.i().d())).build();
    }
}
