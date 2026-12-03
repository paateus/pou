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
import com.google.crypto.tink.proto.AesGcmHkdfStreamingKeyFormat;
import com.google.crypto.tink.proto.AesGcmHkdfStreamingParams;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKey;
import com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingParameters;
import com.google.crypto.tink.streamingaead.internal.AesGcmHkdfStreamingProtoSerialization;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import defpackage.bv3;
import defpackage.i71;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesGcmHkdfStreamingProtoSerialization {
    public static final Bytes a;
    public static final ParametersSerializer b;
    public static final ParametersParser c;
    public static final KeySerializer d;
    public static final KeyParser e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.streamingaead.internal.AesGcmHkdfStreamingProtoSerialization$1, reason: invalid class name */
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
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey");
        a = bytesI;
        b = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: k5
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return AesGcmHkdfStreamingProtoSerialization.j((AesGcmHkdfStreamingParameters) parameters);
            }
        }, AesGcmHkdfStreamingParameters.class, ProtoParametersSerialization.class);
        c = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: l5
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return AesGcmHkdfStreamingProtoSerialization.f((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        d = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: m5
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return AesGcmHkdfStreamingProtoSerialization.i((AesGcmHkdfStreamingKey) key, secretKeyAccess);
            }
        }, AesGcmHkdfStreamingKey.class, ProtoKeySerialization.class);
        e = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: n5
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return AesGcmHkdfStreamingProtoSerialization.e((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
    }

    private AesGcmHkdfStreamingProtoSerialization() {
    }

    public static AesGcmHkdfStreamingKey e(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey")) {
            kn.a("Wrong type URL in call to AesGcmHkdfStreamingParameters.parseParameters");
            return null;
        }
        try {
            com.google.crypto.tink.proto.AesGcmHkdfStreamingKey aesGcmHkdfStreamingKeyA0 = com.google.crypto.tink.proto.AesGcmHkdfStreamingKey.a0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (aesGcmHkdfStreamingKeyA0.Y() == 0) {
                return AesGcmHkdfStreamingKey.d(l(aesGcmHkdfStreamingKeyA0.X(), aesGcmHkdfStreamingKeyA0.W().size()), SecretBytes.a(aesGcmHkdfStreamingKeyA0.W().L(), SecretKeyAccess.b(secretKeyAccess)));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing AesGcmHkdfStreamingKey failed");
            return null;
        }
    }

    public static AesGcmHkdfStreamingParameters f(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey")) {
            on.a("Wrong type URL in call to AesGcmHkdfStreamingParameters.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            AesGcmHkdfStreamingKeyFormat aesGcmHkdfStreamingKeyFormatA0 = AesGcmHkdfStreamingKeyFormat.a0(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            if (aesGcmHkdfStreamingKeyFormatA0.Y() == 0) {
                return l(aesGcmHkdfStreamingKeyFormatA0.X(), aesGcmHkdfStreamingKeyFormatA0.W());
            }
            av3.a("Only version 0 parameters are accepted");
            return null;
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing AesGcmHkdfStreamingParameters failed: ", e2);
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

    public static ProtoKeySerialization i(AesGcmHkdfStreamingKey aesGcmHkdfStreamingKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey", ((com.google.crypto.tink.proto.AesGcmHkdfStreamingKey) com.google.crypto.tink.proto.AesGcmHkdfStreamingKey.Z().B(ByteString.q(aesGcmHkdfStreamingKey.e().d(SecretKeyAccess.b(secretKeyAccess)))).C(n(aesGcmHkdfStreamingKey.b())).build()).toByteString(), KeyData.KeyMaterialType.SYMMETRIC, OutputPrefixType.RAW, aesGcmHkdfStreamingKey.a());
    }

    public static ProtoParametersSerialization j(AesGcmHkdfStreamingParameters aesGcmHkdfStreamingParameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey").D(((AesGcmHkdfStreamingKeyFormat) AesGcmHkdfStreamingKeyFormat.Z().B(aesGcmHkdfStreamingParameters.f()).C(n(aesGcmHkdfStreamingParameters)).build()).toByteString()).B(OutputPrefixType.RAW).build());
    }

    public static AesGcmHkdfStreamingParameters.HashType k(HashType hashType) throws GeneralSecurityException {
        int i = AnonymousClass1.a[hashType.ordinal()];
        if (i == 1) {
            return AesGcmHkdfStreamingParameters.HashType.b;
        }
        if (i == 2) {
            return AesGcmHkdfStreamingParameters.HashType.c;
        }
        if (i == 3) {
            return AesGcmHkdfStreamingParameters.HashType.d;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + hashType.getNumber());
    }

    public static AesGcmHkdfStreamingParameters l(AesGcmHkdfStreamingParams aesGcmHkdfStreamingParams, int i) {
        return AesGcmHkdfStreamingParameters.b().e(i).c(aesGcmHkdfStreamingParams.Z()).b(aesGcmHkdfStreamingParams.X()).d(k(aesGcmHkdfStreamingParams.a0())).a();
    }

    public static HashType m(AesGcmHkdfStreamingParameters.HashType hashType) throws GeneralSecurityException {
        if (AesGcmHkdfStreamingParameters.HashType.b.equals(hashType)) {
            return HashType.SHA1;
        }
        if (AesGcmHkdfStreamingParameters.HashType.c.equals(hashType)) {
            return HashType.SHA256;
        }
        if (AesGcmHkdfStreamingParameters.HashType.d.equals(hashType)) {
            return HashType.SHA512;
        }
        i71.a("Unable to serialize HashType ", hashType);
        return null;
    }

    public static AesGcmHkdfStreamingParams n(AesGcmHkdfStreamingParameters aesGcmHkdfStreamingParameters) {
        return (AesGcmHkdfStreamingParams) AesGcmHkdfStreamingParams.b0().B(aesGcmHkdfStreamingParameters.c()).C(aesGcmHkdfStreamingParameters.d()).D(m(aesGcmHkdfStreamingParameters.e())).build();
    }
}
