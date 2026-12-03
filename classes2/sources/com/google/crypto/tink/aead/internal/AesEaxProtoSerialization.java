package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.aead.AesEaxKey;
import com.google.crypto.tink.aead.AesEaxParameters;
import com.google.crypto.tink.aead.internal.AesEaxProtoSerialization;
import com.google.crypto.tink.internal.KeyParser;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.MutableSerializationRegistry;
import com.google.crypto.tink.internal.ParametersParser;
import com.google.crypto.tink.internal.ParametersSerializer;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.ProtoParametersSerialization;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.proto.AesEaxKeyFormat;
import com.google.crypto.tink.proto.AesEaxParams;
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
public final class AesEaxProtoSerialization {
    public static final Bytes a;
    public static final ParametersSerializer b;
    public static final ParametersParser c;
    public static final KeySerializer d;
    public static final KeyParser e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.aead.internal.AesEaxProtoSerialization$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.AesEaxKey");
        a = bytesI;
        b = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: d5
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return AesEaxProtoSerialization.k((AesEaxParameters) parameters);
            }
        }, AesEaxParameters.class, ProtoParametersSerialization.class);
        c = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: e5
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return AesEaxProtoSerialization.g((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        d = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: f5
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return AesEaxProtoSerialization.j((AesEaxKey) key, secretKeyAccess);
            }
        }, AesEaxKey.class, ProtoKeySerialization.class);
        e = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: g5
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return AesEaxProtoSerialization.f((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
    }

    private AesEaxProtoSerialization() {
    }

    public static AesEaxParams e(AesEaxParameters aesEaxParameters) throws GeneralSecurityException {
        if (aesEaxParameters.e() == 16) {
            return (AesEaxParams) AesEaxParams.X().B(aesEaxParameters.c()).build();
        }
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports aes eax keys with tag size equal to 16 bytes.", Integer.valueOf(aesEaxParameters.e())));
    }

    public static AesEaxKey f(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            kn.a("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
            return null;
        }
        try {
            com.google.crypto.tink.proto.AesEaxKey aesEaxKeyA0 = com.google.crypto.tink.proto.AesEaxKey.a0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (aesEaxKeyA0.Y() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return AesEaxKey.e().e(AesEaxParameters.b().c(aesEaxKeyA0.W().size()).b(aesEaxKeyA0.X().W()).d(16).e(m(protoKeySerialization.e())).a()).d(SecretBytes.a(aesEaxKeyA0.W().L(), SecretKeyAccess.b(secretKeyAccess))).c(protoKeySerialization.c()).a();
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing AesEaxcKey failed");
            return null;
        }
    }

    public static AesEaxParameters g(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            on.a("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            AesEaxKeyFormat aesEaxKeyFormatZ = AesEaxKeyFormat.Z(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            return AesEaxParameters.b().c(aesEaxKeyFormatZ.W()).b(aesEaxKeyFormatZ.X().W()).d(16).e(m(protoParametersSerialization.d().Y())).a();
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing AesEaxParameters failed: ", e2);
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

    public static ProtoKeySerialization j(AesEaxKey aesEaxKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.AesEaxKey", ((com.google.crypto.tink.proto.AesEaxKey) com.google.crypto.tink.proto.AesEaxKey.Z().C(e(aesEaxKey.b())).B(ByteString.q(aesEaxKey.f().d(SecretKeyAccess.b(secretKeyAccess)))).build()).toByteString(), KeyData.KeyMaterialType.SYMMETRIC, l(aesEaxKey.b().f()), aesEaxKey.a());
    }

    public static ProtoParametersSerialization k(AesEaxParameters aesEaxParameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.AesEaxKey").D(((AesEaxKeyFormat) AesEaxKeyFormat.Y().C(e(aesEaxParameters)).B(aesEaxParameters.d()).build()).toByteString()).B(l(aesEaxParameters.f())).build());
    }

    public static OutputPrefixType l(AesEaxParameters.Variant variant) throws GeneralSecurityException {
        if (AesEaxParameters.Variant.b.equals(variant)) {
            return OutputPrefixType.TINK;
        }
        if (AesEaxParameters.Variant.c.equals(variant)) {
            return OutputPrefixType.CRUNCHY;
        }
        if (AesEaxParameters.Variant.d.equals(variant)) {
            return OutputPrefixType.RAW;
        }
        i71.a("Unable to serialize variant: ", variant);
        return null;
    }

    public static AesEaxParameters.Variant m(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i = AnonymousClass1.a[outputPrefixType.ordinal()];
        if (i == 1) {
            return AesEaxParameters.Variant.b;
        }
        if (i == 2 || i == 3) {
            return AesEaxParameters.Variant.c;
        }
        if (i == 4) {
            return AesEaxParameters.Variant.d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
