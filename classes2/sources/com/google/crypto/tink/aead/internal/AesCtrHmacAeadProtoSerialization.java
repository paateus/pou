package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.aead.AesCtrHmacAeadKey;
import com.google.crypto.tink.aead.AesCtrHmacAeadParameters;
import com.google.crypto.tink.aead.internal.AesCtrHmacAeadProtoSerialization;
import com.google.crypto.tink.internal.KeyParser;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.MutableSerializationRegistry;
import com.google.crypto.tink.internal.ParametersParser;
import com.google.crypto.tink.internal.ParametersSerializer;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.ProtoParametersSerialization;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat;
import com.google.crypto.tink.proto.AesCtrKey;
import com.google.crypto.tink.proto.AesCtrKeyFormat;
import com.google.crypto.tink.proto.AesCtrParams;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.HmacKey;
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
import defpackage.i71;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesCtrHmacAeadProtoSerialization {
    public static final Bytes a;
    public static final ParametersSerializer b;
    public static final ParametersParser c;
    public static final KeySerializer d;
    public static final KeyParser e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.aead.internal.AesCtrHmacAeadProtoSerialization$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[HashType.values().length];
            b = iArr;
            try {
                iArr[HashType.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[HashType.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[HashType.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[HashType.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[HashType.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[OutputPrefixType.values().length];
            a = iArr2;
            try {
                iArr2[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static {
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        a = bytesI;
        b = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: s4
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return AesCtrHmacAeadProtoSerialization.k((AesCtrHmacAeadParameters) parameters);
            }
        }, AesCtrHmacAeadParameters.class, ProtoParametersSerialization.class);
        c = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: t4
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return AesCtrHmacAeadProtoSerialization.g((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        d = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: u4
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return AesCtrHmacAeadProtoSerialization.j((AesCtrHmacAeadKey) key, secretKeyAccess);
            }
        }, AesCtrHmacAeadKey.class, ProtoKeySerialization.class);
        e = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: v4
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return AesCtrHmacAeadProtoSerialization.f((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
    }

    private AesCtrHmacAeadProtoSerialization() {
    }

    public static HmacParams e(AesCtrHmacAeadParameters aesCtrHmacAeadParameters) {
        return (HmacParams) HmacParams.Z().C(aesCtrHmacAeadParameters.g()).B(m(aesCtrHmacAeadParameters.d())).build();
    }

    public static AesCtrHmacAeadKey f(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            kn.a("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
            return null;
        }
        try {
            com.google.crypto.tink.proto.AesCtrHmacAeadKey aesCtrHmacAeadKeyA0 = com.google.crypto.tink.proto.AesCtrHmacAeadKey.a0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (aesCtrHmacAeadKeyA0.Y() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (aesCtrHmacAeadKeyA0.W().Z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
            }
            if (aesCtrHmacAeadKeyA0.X().Z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
            }
            return AesCtrHmacAeadKey.e().f(AesCtrHmacAeadParameters.b().b(aesCtrHmacAeadKeyA0.W().X().size()).d(aesCtrHmacAeadKeyA0.X().X().size()).e(aesCtrHmacAeadKeyA0.W().Y().W()).f(aesCtrHmacAeadKeyA0.X().Y().Y()).c(l(aesCtrHmacAeadKeyA0.X().Y().X())).g(o(protoKeySerialization.e())).a()).c(SecretBytes.a(aesCtrHmacAeadKeyA0.W().X().L(), SecretKeyAccess.b(secretKeyAccess))).d(SecretBytes.a(aesCtrHmacAeadKeyA0.X().X().L(), SecretKeyAccess.b(secretKeyAccess))).e(protoKeySerialization.c()).a();
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing AesCtrHmacAeadKey failed");
            return null;
        }
    }

    public static AesCtrHmacAeadParameters g(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            on.a("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            AesCtrHmacAeadKeyFormat aesCtrHmacAeadKeyFormatZ = AesCtrHmacAeadKeyFormat.Z(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            if (aesCtrHmacAeadKeyFormatZ.X().Z() == 0) {
                return AesCtrHmacAeadParameters.b().b(aesCtrHmacAeadKeyFormatZ.W().X()).d(aesCtrHmacAeadKeyFormatZ.X().X()).e(aesCtrHmacAeadKeyFormatZ.W().Y().W()).f(aesCtrHmacAeadKeyFormatZ.X().Y().Y()).c(l(aesCtrHmacAeadKeyFormatZ.X().Y().X())).g(o(protoParametersSerialization.d().Y())).a();
            }
            av3.a("Only version 0 keys are accepted");
            return null;
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing AesCtrHmacAeadParameters failed: ", e2);
            return null;
        }
    }

    public static void h() {
        i(MutableSerializationRegistry.c());
    }

    public static void i(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m(b);
        mutableSerializationRegistry.l(c);
        mutableSerializationRegistry.k(d);
        mutableSerializationRegistry.j(e);
    }

    public static ProtoKeySerialization j(AesCtrHmacAeadKey aesCtrHmacAeadKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((com.google.crypto.tink.proto.AesCtrHmacAeadKey) com.google.crypto.tink.proto.AesCtrHmacAeadKey.Z().B((AesCtrKey) AesCtrKey.a0().C((AesCtrParams) AesCtrParams.X().B(aesCtrHmacAeadKey.b().f()).build()).B(ByteString.q(aesCtrHmacAeadKey.f().d(SecretKeyAccess.b(secretKeyAccess)))).build()).C((HmacKey) HmacKey.a0().C(e(aesCtrHmacAeadKey.b())).B(ByteString.q(aesCtrHmacAeadKey.g().d(SecretKeyAccess.b(secretKeyAccess)))).build()).build()).toByteString(), KeyData.KeyMaterialType.SYMMETRIC, n(aesCtrHmacAeadKey.b().h()), aesCtrHmacAeadKey.a());
    }

    public static ProtoParametersSerialization k(AesCtrHmacAeadParameters aesCtrHmacAeadParameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey").D(((AesCtrHmacAeadKeyFormat) AesCtrHmacAeadKeyFormat.Y().B((AesCtrKeyFormat) AesCtrKeyFormat.Z().C((AesCtrParams) AesCtrParams.X().B(aesCtrHmacAeadParameters.f()).build()).B(aesCtrHmacAeadParameters.c()).build()).C((HmacKeyFormat) HmacKeyFormat.a0().C(e(aesCtrHmacAeadParameters)).B(aesCtrHmacAeadParameters.e()).build()).build()).toByteString()).B(n(aesCtrHmacAeadParameters.h())).build());
    }

    public static AesCtrHmacAeadParameters.HashType l(HashType hashType) throws GeneralSecurityException {
        int i = AnonymousClass1.b[hashType.ordinal()];
        if (i == 1) {
            return AesCtrHmacAeadParameters.HashType.b;
        }
        if (i == 2) {
            return AesCtrHmacAeadParameters.HashType.c;
        }
        if (i == 3) {
            return AesCtrHmacAeadParameters.HashType.d;
        }
        if (i == 4) {
            return AesCtrHmacAeadParameters.HashType.e;
        }
        if (i == 5) {
            return AesCtrHmacAeadParameters.HashType.f;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + hashType.getNumber());
    }

    public static HashType m(AesCtrHmacAeadParameters.HashType hashType) throws GeneralSecurityException {
        if (AesCtrHmacAeadParameters.HashType.b.equals(hashType)) {
            return HashType.SHA1;
        }
        if (AesCtrHmacAeadParameters.HashType.c.equals(hashType)) {
            return HashType.SHA224;
        }
        if (AesCtrHmacAeadParameters.HashType.d.equals(hashType)) {
            return HashType.SHA256;
        }
        if (AesCtrHmacAeadParameters.HashType.e.equals(hashType)) {
            return HashType.SHA384;
        }
        if (AesCtrHmacAeadParameters.HashType.f.equals(hashType)) {
            return HashType.SHA512;
        }
        i71.a("Unable to serialize HashType ", hashType);
        return null;
    }

    public static OutputPrefixType n(AesCtrHmacAeadParameters.Variant variant) throws GeneralSecurityException {
        if (AesCtrHmacAeadParameters.Variant.b.equals(variant)) {
            return OutputPrefixType.TINK;
        }
        if (AesCtrHmacAeadParameters.Variant.c.equals(variant)) {
            return OutputPrefixType.CRUNCHY;
        }
        if (AesCtrHmacAeadParameters.Variant.d.equals(variant)) {
            return OutputPrefixType.RAW;
        }
        i71.a("Unable to serialize variant: ", variant);
        return null;
    }

    public static AesCtrHmacAeadParameters.Variant o(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i = AnonymousClass1.a[outputPrefixType.ordinal()];
        if (i == 1) {
            return AesCtrHmacAeadParameters.Variant.b;
        }
        if (i == 2 || i == 3) {
            return AesCtrHmacAeadParameters.Variant.c;
        }
        if (i == 4) {
            return AesCtrHmacAeadParameters.Variant.d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
