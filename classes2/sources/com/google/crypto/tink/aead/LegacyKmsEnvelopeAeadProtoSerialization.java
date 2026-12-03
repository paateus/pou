package com.google.crypto.tink.aead;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.TinkProtoParametersFormat;
import com.google.crypto.tink.aead.LegacyKmsEnvelopeAeadKey;
import com.google.crypto.tink.aead.LegacyKmsEnvelopeAeadParameters;
import com.google.crypto.tink.aead.LegacyKmsEnvelopeAeadProtoSerialization;
import com.google.crypto.tink.internal.KeyParser;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.MutableSerializationRegistry;
import com.google.crypto.tink.internal.ParametersParser;
import com.google.crypto.tink.internal.ParametersSerializer;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.ProtoParametersSerialization;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.KmsEnvelopeAeadKey;
import com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.util.Bytes;
import defpackage.bv3;
import defpackage.i71;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class LegacyKmsEnvelopeAeadProtoSerialization {
    public static final Bytes a;
    public static final ParametersSerializer b;
    public static final ParametersParser c;
    public static final KeySerializer d;
    public static final KeyParser e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.aead.LegacyKmsEnvelopeAeadProtoSerialization$1, reason: invalid class name */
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
                a[OutputPrefixType.RAW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
        a = bytesI;
        b = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: l81
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return LegacyKmsEnvelopeAeadProtoSerialization.k((LegacyKmsEnvelopeAeadParameters) parameters);
            }
        }, LegacyKmsEnvelopeAeadParameters.class, ProtoParametersSerialization.class);
        c = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: m81
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return LegacyKmsEnvelopeAeadProtoSerialization.f((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        d = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: n81
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return LegacyKmsEnvelopeAeadProtoSerialization.j((LegacyKmsEnvelopeAeadKey) key, secretKeyAccess);
            }
        }, LegacyKmsEnvelopeAeadKey.class, ProtoKeySerialization.class);
        e = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: o81
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return LegacyKmsEnvelopeAeadProtoSerialization.e((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
    }

    private LegacyKmsEnvelopeAeadProtoSerialization() {
    }

    public static LegacyKmsEnvelopeAeadKey e(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            kn.a("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
            return null;
        }
        try {
            KmsEnvelopeAeadKey kmsEnvelopeAeadKeyY = KmsEnvelopeAeadKey.Y(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (kmsEnvelopeAeadKeyY.W() == 0) {
                return LegacyKmsEnvelopeAeadKey.e(g(kmsEnvelopeAeadKeyY.V(), protoKeySerialization.e()), protoKeySerialization.c());
            }
            throw new GeneralSecurityException("KmsEnvelopeAeadKeys are only accepted with version 0, got " + kmsEnvelopeAeadKeyY);
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing KmsEnvelopeAeadKey failed: ", e2);
            return null;
        }
    }

    public static LegacyKmsEnvelopeAeadParameters f(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            on.a("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            return g(KmsEnvelopeAeadKeyFormat.a0(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b()), protoParametersSerialization.d().Y());
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing KmsEnvelopeAeadKeyFormat failed: ", e2);
            return null;
        }
    }

    public static LegacyKmsEnvelopeAeadParameters g(KmsEnvelopeAeadKeyFormat kmsEnvelopeAeadKeyFormat, OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        LegacyKmsEnvelopeAeadParameters.DekParsingStrategy dekParsingStrategy;
        Parameters parametersA = TinkProtoParametersFormat.a(((KeyTemplate) KeyTemplate.b0().C(kmsEnvelopeAeadKeyFormat.X().Z()).D(kmsEnvelopeAeadKeyFormat.X().a0()).B(OutputPrefixType.RAW).build()).i());
        if (parametersA instanceof AesGcmParameters) {
            dekParsingStrategy = LegacyKmsEnvelopeAeadParameters.DekParsingStrategy.b;
        } else if (parametersA instanceof ChaCha20Poly1305Parameters) {
            dekParsingStrategy = LegacyKmsEnvelopeAeadParameters.DekParsingStrategy.d;
        } else if (parametersA instanceof XChaCha20Poly1305Parameters) {
            dekParsingStrategy = LegacyKmsEnvelopeAeadParameters.DekParsingStrategy.c;
        } else if (parametersA instanceof AesCtrHmacAeadParameters) {
            dekParsingStrategy = LegacyKmsEnvelopeAeadParameters.DekParsingStrategy.e;
        } else if (parametersA instanceof AesEaxParameters) {
            dekParsingStrategy = LegacyKmsEnvelopeAeadParameters.DekParsingStrategy.f;
        } else {
            if (!(parametersA instanceof AesGcmSivParameters)) {
                i71.a("Unsupported DEK parameters when parsing ", parametersA);
                return null;
            }
            dekParsingStrategy = LegacyKmsEnvelopeAeadParameters.DekParsingStrategy.g;
        }
        return LegacyKmsEnvelopeAeadParameters.b().f(n(outputPrefixType)).e(kmsEnvelopeAeadKeyFormat.Y()).c((AeadParameters) parametersA).d(dekParsingStrategy).a();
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

    public static ProtoKeySerialization j(LegacyKmsEnvelopeAeadKey legacyKmsEnvelopeAeadKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", ((KmsEnvelopeAeadKey) KmsEnvelopeAeadKey.X().B(l(legacyKmsEnvelopeAeadKey.b())).build()).toByteString(), KeyData.KeyMaterialType.REMOTE, m(legacyKmsEnvelopeAeadKey.b().e()), legacyKmsEnvelopeAeadKey.a());
    }

    public static ProtoParametersSerialization k(LegacyKmsEnvelopeAeadParameters legacyKmsEnvelopeAeadParameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey").D(l(legacyKmsEnvelopeAeadParameters).toByteString()).B(m(legacyKmsEnvelopeAeadParameters.e())).build());
    }

    public static KmsEnvelopeAeadKeyFormat l(LegacyKmsEnvelopeAeadParameters legacyKmsEnvelopeAeadParameters) throws GeneralSecurityException {
        try {
            return (KmsEnvelopeAeadKeyFormat) KmsEnvelopeAeadKeyFormat.Z().C(legacyKmsEnvelopeAeadParameters.d()).B(KeyTemplate.d0(TinkProtoParametersFormat.b(legacyKmsEnvelopeAeadParameters.c()), ExtensionRegistryLite.b())).build();
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing KmsEnvelopeAeadKeyFormat failed: ", e2);
            return null;
        }
    }

    public static OutputPrefixType m(LegacyKmsEnvelopeAeadParameters.Variant variant) throws GeneralSecurityException {
        if (LegacyKmsEnvelopeAeadParameters.Variant.b.equals(variant)) {
            return OutputPrefixType.TINK;
        }
        if (LegacyKmsEnvelopeAeadParameters.Variant.c.equals(variant)) {
            return OutputPrefixType.RAW;
        }
        i71.a("Unable to serialize variant: ", variant);
        return null;
    }

    public static LegacyKmsEnvelopeAeadParameters.Variant n(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i = AnonymousClass1.a[outputPrefixType.ordinal()];
        if (i == 1) {
            return LegacyKmsEnvelopeAeadParameters.Variant.b;
        }
        if (i == 2) {
            return LegacyKmsEnvelopeAeadParameters.Variant.c;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
