package com.google.crypto.tink.mac.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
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
import com.google.crypto.tink.mac.HmacKey;
import com.google.crypto.tink.mac.HmacParameters;
import com.google.crypto.tink.mac.internal.HmacProtoSerialization;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.HmacKeyFormat;
import com.google.crypto.tink.proto.HmacParams;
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
public final class HmacProtoSerialization {
    public static final Bytes a;
    public static final EnumTypeProtoConverter b;
    public static final EnumTypeProtoConverter c;
    public static final ParametersSerializer d;
    public static final ParametersParser e;
    public static final KeySerializer f;
    public static final KeyParser g;

    static {
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.HmacKey");
        a = bytesI;
        b = EnumTypeProtoConverter.a().a(OutputPrefixType.RAW, HmacParameters.Variant.e).a(OutputPrefixType.TINK, HmacParameters.Variant.b).a(OutputPrefixType.LEGACY, HmacParameters.Variant.d).a(OutputPrefixType.CRUNCHY, HmacParameters.Variant.c).b();
        c = EnumTypeProtoConverter.a().a(HashType.SHA1, HmacParameters.HashType.b).a(HashType.SHA224, HmacParameters.HashType.c).a(HashType.SHA256, HmacParameters.HashType.d).a(HashType.SHA384, HmacParameters.HashType.e).a(HashType.SHA512, HmacParameters.HashType.f).b();
        d = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: uv0
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return HmacProtoSerialization.k((HmacParameters) parameters);
            }
        }, HmacParameters.class, ProtoParametersSerialization.class);
        e = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: vv0
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return HmacProtoSerialization.g((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        f = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: wv0
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return HmacProtoSerialization.j((HmacKey) key, secretKeyAccess);
            }
        }, HmacKey.class, ProtoKeySerialization.class);
        g = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: xv0
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return HmacProtoSerialization.f((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
    }

    private HmacProtoSerialization() {
    }

    public static HmacParams e(HmacParameters hmacParameters) {
        return (HmacParams) HmacParams.Z().C(hmacParameters.c()).B((HashType) c.c(hmacParameters.d())).build();
    }

    public static HmacKey f(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            kn.a("Wrong type URL in call to HmacProtoSerialization.parseKey");
            return null;
        }
        try {
            com.google.crypto.tink.proto.HmacKey hmacKeyB0 = com.google.crypto.tink.proto.HmacKey.b0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (hmacKeyB0.Z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return HmacKey.e().e(HmacParameters.b().c(hmacKeyB0.X().size()).d(hmacKeyB0.Y().Y()).b((HmacParameters.HashType) c.b(hmacKeyB0.Y().X())).e((HmacParameters.Variant) b.b(protoKeySerialization.e())).a()).d(SecretBytes.a(hmacKeyB0.X().L(), SecretKeyAccess.b(secretKeyAccess))).c(protoKeySerialization.c()).a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            av3.a("Parsing HmacKey failed");
            return null;
        }
    }

    public static HmacParameters g(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            on.a("Wrong type URL in call to HmacProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            HmacKeyFormat hmacKeyFormatB0 = HmacKeyFormat.b0(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            if (hmacKeyFormatB0.Z() == 0) {
                return HmacParameters.b().c(hmacKeyFormatB0.X()).d(hmacKeyFormatB0.Y().Y()).b((HmacParameters.HashType) c.b(hmacKeyFormatB0.Y().X())).e((HmacParameters.Variant) b.b(protoParametersSerialization.d().Y())).a();
            }
            throw new GeneralSecurityException("Parsing HmacParameters failed: unknown Version " + hmacKeyFormatB0.Z());
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing HmacParameters failed: ", e2);
            return null;
        }
    }

    public static void h() {
        i(MutableSerializationRegistry.c());
    }

    public static void i(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m(d);
        mutableSerializationRegistry.l(e);
        mutableSerializationRegistry.k(f);
        mutableSerializationRegistry.j(g);
    }

    public static ProtoKeySerialization j(HmacKey hmacKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.HmacKey", ((com.google.crypto.tink.proto.HmacKey) com.google.crypto.tink.proto.HmacKey.a0().C(e(hmacKey.b())).B(ByteString.q(hmacKey.f().d(SecretKeyAccess.b(secretKeyAccess)))).build()).toByteString(), KeyData.KeyMaterialType.SYMMETRIC, (OutputPrefixType) b.c(hmacKey.b().g()), hmacKey.a());
    }

    public static ProtoParametersSerialization k(HmacParameters hmacParameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.HmacKey").D(((HmacKeyFormat) HmacKeyFormat.a0().C(e(hmacParameters)).B(hmacParameters.e()).build()).toByteString()).B((OutputPrefixType) b.c(hmacParameters.g())).build());
    }
}
