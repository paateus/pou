package com.google.crypto.tink.streamingaead.internal;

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
import com.google.crypto.tink.proto.AesCtrHmacStreamingKeyFormat;
import com.google.crypto.tink.proto.AesCtrHmacStreamingParams;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.HmacParams;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.streamingaead.AesCtrHmacStreamingKey;
import com.google.crypto.tink.streamingaead.AesCtrHmacStreamingParameters;
import com.google.crypto.tink.streamingaead.internal.AesCtrHmacStreamingProtoSerialization;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import defpackage.bv3;
import defpackage.i71;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesCtrHmacStreamingProtoSerialization {
    public static final Bytes a;
    public static final ParametersSerializer b;
    public static final ParametersParser c;
    public static final KeySerializer d;
    public static final KeyParser e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.streamingaead.internal.AesCtrHmacStreamingProtoSerialization$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[HashType.values().length];
            a = iArr;
            try {
                iArr[HashType.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[HashType.SHA256.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[HashType.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey");
        a = bytesI;
        b = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: y4
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return AesCtrHmacStreamingProtoSerialization.j((AesCtrHmacStreamingParameters) parameters);
            }
        }, AesCtrHmacStreamingParameters.class, ProtoParametersSerialization.class);
        c = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: z4
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return AesCtrHmacStreamingProtoSerialization.f((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        d = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: a5
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return AesCtrHmacStreamingProtoSerialization.i((AesCtrHmacStreamingKey) key, secretKeyAccess);
            }
        }, AesCtrHmacStreamingKey.class, ProtoKeySerialization.class);
        e = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: b5
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return AesCtrHmacStreamingProtoSerialization.e((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
    }

    private AesCtrHmacStreamingProtoSerialization() {
    }

    public static AesCtrHmacStreamingKey e(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey")) {
            kn.a("Wrong type URL in call to AesCtrHmacStreamingParameters.parseParameters");
            return null;
        }
        try {
            com.google.crypto.tink.proto.AesCtrHmacStreamingKey aesCtrHmacStreamingKeyA0 = com.google.crypto.tink.proto.AesCtrHmacStreamingKey.a0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (aesCtrHmacStreamingKeyA0.Y() == 0) {
                return AesCtrHmacStreamingKey.d(l(aesCtrHmacStreamingKeyA0.X(), aesCtrHmacStreamingKeyA0.W().size()), SecretBytes.a(aesCtrHmacStreamingKeyA0.W().L(), SecretKeyAccess.b(secretKeyAccess)));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing AesCtrHmacStreamingKey failed");
            return null;
        }
    }

    public static AesCtrHmacStreamingParameters f(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey")) {
            on.a("Wrong type URL in call to AesCtrHmacStreamingParameters.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            AesCtrHmacStreamingKeyFormat aesCtrHmacStreamingKeyFormatZ = AesCtrHmacStreamingKeyFormat.Z(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            return l(aesCtrHmacStreamingKeyFormatZ.X(), aesCtrHmacStreamingKeyFormatZ.W());
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing AesCtrHmacStreamingParameters failed: ", e2);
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

    public static ProtoKeySerialization i(AesCtrHmacStreamingKey aesCtrHmacStreamingKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey", ((com.google.crypto.tink.proto.AesCtrHmacStreamingKey) com.google.crypto.tink.proto.AesCtrHmacStreamingKey.Z().B(ByteString.q(aesCtrHmacStreamingKey.e().d(SecretKeyAccess.b(secretKeyAccess)))).C(n(aesCtrHmacStreamingKey.b())).build()).toByteString(), KeyData.KeyMaterialType.SYMMETRIC, OutputPrefixType.RAW, aesCtrHmacStreamingKey.a());
    }

    public static ProtoParametersSerialization j(AesCtrHmacStreamingParameters aesCtrHmacStreamingParameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey").D(((AesCtrHmacStreamingKeyFormat) AesCtrHmacStreamingKeyFormat.Y().B(aesCtrHmacStreamingParameters.h()).C(n(aesCtrHmacStreamingParameters)).build()).toByteString()).B(OutputPrefixType.RAW).build());
    }

    public static AesCtrHmacStreamingParameters.HashType k(HashType hashType) throws GeneralSecurityException {
        int i = AnonymousClass1.a[hashType.ordinal()];
        if (i == 1) {
            return AesCtrHmacStreamingParameters.HashType.b;
        }
        if (i == 2) {
            return AesCtrHmacStreamingParameters.HashType.c;
        }
        if (i == 3) {
            return AesCtrHmacStreamingParameters.HashType.d;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + hashType.getNumber());
    }

    public static AesCtrHmacStreamingParameters l(AesCtrHmacStreamingParams aesCtrHmacStreamingParams, int i) {
        return AesCtrHmacStreamingParameters.b().g(i).c(aesCtrHmacStreamingParams.a0()).b(aesCtrHmacStreamingParams.Y()).d(k(aesCtrHmacStreamingParams.b0())).e(k(aesCtrHmacStreamingParams.c0().X())).f(Integer.valueOf(aesCtrHmacStreamingParams.c0().Y())).a();
    }

    public static HashType m(AesCtrHmacStreamingParameters.HashType hashType) throws GeneralSecurityException {
        if (AesCtrHmacStreamingParameters.HashType.b.equals(hashType)) {
            return HashType.SHA1;
        }
        if (AesCtrHmacStreamingParameters.HashType.c.equals(hashType)) {
            return HashType.SHA256;
        }
        if (AesCtrHmacStreamingParameters.HashType.d.equals(hashType)) {
            return HashType.SHA512;
        }
        i71.a("Unable to serialize HashType ", hashType);
        return null;
    }

    public static AesCtrHmacStreamingParams n(AesCtrHmacStreamingParameters aesCtrHmacStreamingParameters) {
        return (AesCtrHmacStreamingParams) AesCtrHmacStreamingParams.d0().B(aesCtrHmacStreamingParameters.c()).C(aesCtrHmacStreamingParameters.d()).D(m(aesCtrHmacStreamingParameters.e())).E(HmacParams.Z().B(m(aesCtrHmacStreamingParameters.f())).C(aesCtrHmacStreamingParameters.g())).build();
    }
}
