package com.google.crypto.tink.prf.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.internal.KeyParser;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.MutableSerializationRegistry;
import com.google.crypto.tink.internal.ParametersParser;
import com.google.crypto.tink.internal.ParametersSerializer;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.ProtoParametersSerialization;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.AesCmacPrfParameters;
import com.google.crypto.tink.prf.internal.AesCmacPrfProtoSerialization;
import com.google.crypto.tink.proto.AesCmacPrfKeyFormat;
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
public final class AesCmacPrfProtoSerialization {
    public static final Bytes a;
    public static final ParametersSerializer b;
    public static final ParametersParser c;
    public static final KeySerializer d;
    public static final KeyParser e;

    static {
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.AesCmacPrfKey");
        a = bytesI;
        b = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: i4
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return AesCmacPrfProtoSerialization.j((AesCmacPrfParameters) parameters);
            }
        }, AesCmacPrfParameters.class, ProtoParametersSerialization.class);
        c = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: j4
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return AesCmacPrfProtoSerialization.f((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        d = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: k4
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return AesCmacPrfProtoSerialization.i((AesCmacPrfKey) key, secretKeyAccess);
            }
        }, AesCmacPrfKey.class, ProtoKeySerialization.class);
        e = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: l4
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return AesCmacPrfProtoSerialization.e((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
    }

    private AesCmacPrfProtoSerialization() {
    }

    public static AesCmacPrfKey e(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.AesCmacPrfKey")) {
            kn.a("Wrong type URL in call to AesCmacPrfProtoSerialization.parseKey");
            return null;
        }
        try {
            com.google.crypto.tink.proto.AesCmacPrfKey aesCmacPrfKeyY = com.google.crypto.tink.proto.AesCmacPrfKey.Y(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (aesCmacPrfKeyY.W() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (protoKeySerialization.c() == null) {
                return AesCmacPrfKey.d(AesCmacPrfParameters.b(aesCmacPrfKeyY.V().size()), SecretBytes.a(aesCmacPrfKeyY.V().L(), SecretKeyAccess.b(secretKeyAccess)));
            }
            throw new GeneralSecurityException("ID requirement must be null.");
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing AesCmacPrfKey failed");
            return null;
        }
    }

    public static AesCmacPrfParameters f(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.AesCmacPrfKey")) {
            on.a("Wrong type URL in call to AesCmacPrfProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            AesCmacPrfKeyFormat aesCmacPrfKeyFormatY = AesCmacPrfKeyFormat.Y(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            if (aesCmacPrfKeyFormatY.W() == 0) {
                if (protoParametersSerialization.d().Y() == OutputPrefixType.RAW) {
                    return AesCmacPrfParameters.b(aesCmacPrfKeyFormatY.V());
                }
                av3.a("Parsing AesCmacPrfParameters failed: only RAW output prefix type is accepted");
                return null;
            }
            throw new GeneralSecurityException("Parsing AesCmacPrfParameters failed: unknown Version " + aesCmacPrfKeyFormatY.W());
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing AesCmacPrfParameters failed: ", e2);
            return null;
        }
    }

    public static void g() {
        h(MutableSerializationRegistry.c());
    }

    public static void h(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m(b);
        mutableSerializationRegistry.l(c);
        mutableSerializationRegistry.k(d);
        mutableSerializationRegistry.j(e);
    }

    public static ProtoKeySerialization i(AesCmacPrfKey aesCmacPrfKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.AesCmacPrfKey", ((com.google.crypto.tink.proto.AesCmacPrfKey) com.google.crypto.tink.proto.AesCmacPrfKey.X().B(ByteString.q(aesCmacPrfKey.e().d(SecretKeyAccess.b(secretKeyAccess)))).build()).toByteString(), KeyData.KeyMaterialType.SYMMETRIC, OutputPrefixType.RAW, aesCmacPrfKey.a());
    }

    public static ProtoParametersSerialization j(AesCmacPrfParameters aesCmacPrfParameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.AesCmacPrfKey").D(((AesCmacPrfKeyFormat) AesCmacPrfKeyFormat.X().B(aesCmacPrfParameters.c()).build()).toByteString()).B(OutputPrefixType.RAW).build());
    }
}
