package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.internal.KeyParser;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.ParametersParser;
import com.google.crypto.tink.internal.ParametersSerializer;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.ProtoParametersSerialization;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.jwt.JwtHmacKey;
import com.google.crypto.tink.jwt.JwtHmacParameters;
import com.google.crypto.tink.proto.JwtHmacAlgorithm;
import com.google.crypto.tink.proto.JwtHmacKey;
import com.google.crypto.tink.proto.JwtHmacKeyFormat;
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
final class JwtHmacProtoSerialization {
    public static final Bytes a;
    public static final ParametersSerializer b;
    public static final ParametersParser c;
    public static final KeySerializer d;
    public static final KeyParser e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.jwt.JwtHmacProtoSerialization$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JwtHmacAlgorithm.values().length];
            a = iArr;
            try {
                iArr[JwtHmacAlgorithm.HS256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[JwtHmacAlgorithm.HS384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[JwtHmacAlgorithm.HS512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.JwtHmacKey");
        a = bytesI;
        b = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: com.google.crypto.tink.jwt.b
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return JwtHmacProtoSerialization.h((JwtHmacParameters) parameters);
            }
        }, JwtHmacParameters.class, ProtoParametersSerialization.class);
        c = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: com.google.crypto.tink.jwt.c
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return JwtHmacProtoSerialization.f((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        d = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: com.google.crypto.tink.jwt.d
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return JwtHmacProtoSerialization.g((JwtHmacKey) key, secretKeyAccess);
            }
        }, JwtHmacKey.class, ProtoKeySerialization.class);
        e = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: com.google.crypto.tink.jwt.e
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return JwtHmacProtoSerialization.e((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
    }

    private JwtHmacProtoSerialization() {
    }

    public static JwtHmacKey e(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.JwtHmacKey")) {
            kn.a("Wrong type URL in call to HmacProtoSerialization.parseKey");
            return null;
        }
        try {
            com.google.crypto.tink.proto.JwtHmacKey jwtHmacKeyE0 = com.google.crypto.tink.proto.JwtHmacKey.e0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (jwtHmacKeyE0.b0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            JwtHmacParameters.Builder builderB = JwtHmacParameters.b();
            JwtHmacKey.Builder builderD = JwtHmacKey.d();
            if (protoKeySerialization.e().equals(OutputPrefixType.TINK)) {
                if (jwtHmacKeyE0.c0()) {
                    throw new GeneralSecurityException("Keys serialized with OutputPrefixType TINK should not have a custom kid");
                }
                Integer numC = protoKeySerialization.c();
                if (numC == null) {
                    throw new GeneralSecurityException("Keys serialized with OutputPrefixType TINK need an ID Requirement");
                }
                builderB.d(JwtHmacParameters.KidStrategy.b);
                builderD.d(numC.intValue());
            } else if (protoKeySerialization.e().equals(OutputPrefixType.RAW)) {
                if (jwtHmacKeyE0.c0()) {
                    builderB.d(JwtHmacParameters.KidStrategy.d);
                    builderD.c(jwtHmacKeyE0.Z().W());
                } else {
                    builderB.d(JwtHmacParameters.KidStrategy.c);
                }
            }
            builderB.b(j(jwtHmacKeyE0.Y()));
            builderB.c(jwtHmacKeyE0.a0().size());
            return builderD.e(SecretBytes.a(jwtHmacKeyE0.a0().L(), SecretKeyAccess.b(secretKeyAccess))).f(builderB.a()).a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            av3.a("Parsing HmacKey failed");
            return null;
        }
    }

    public static JwtHmacParameters f(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.JwtHmacKey")) {
            on.a("Wrong type URL in call to JwtHmacProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            JwtHmacKeyFormat jwtHmacKeyFormatB0 = JwtHmacKeyFormat.b0(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            if (jwtHmacKeyFormatB0.Z() != 0) {
                throw new GeneralSecurityException("Parsing HmacParameters failed: unknown Version " + jwtHmacKeyFormatB0.Z());
            }
            JwtHmacParameters.KidStrategy kidStrategy = protoParametersSerialization.d().Y().equals(OutputPrefixType.TINK) ? JwtHmacParameters.KidStrategy.b : null;
            if (protoParametersSerialization.d().Y().equals(OutputPrefixType.RAW)) {
                kidStrategy = JwtHmacParameters.KidStrategy.c;
            }
            if (kidStrategy != null) {
                return JwtHmacParameters.b().b(j(jwtHmacKeyFormatB0.X())).c(jwtHmacKeyFormatB0.Y()).d(kidStrategy).a();
            }
            av3.a("Invalid OutputPrefixType for JwtHmacKeyFormat");
            return null;
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing HmacParameters failed: ", e2);
            return null;
        }
    }

    public static ProtoKeySerialization g(JwtHmacKey jwtHmacKey, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        OutputPrefixType outputPrefixType;
        JwtHmacKey.Builder builderD0 = com.google.crypto.tink.proto.JwtHmacKey.d0();
        builderD0.E(0).B(k(jwtHmacKey.b().c())).D(ByteString.q(jwtHmacKey.e().d(SecretKeyAccess.b(secretKeyAccess))));
        if (jwtHmacKey.b().e().equals(JwtHmacParameters.KidStrategy.d)) {
            builderD0.C(JwtHmacKey.CustomKid.X().B((String) jwtHmacKey.f().get()));
            outputPrefixType = OutputPrefixType.RAW;
        } else {
            outputPrefixType = null;
        }
        if (jwtHmacKey.b().e().equals(JwtHmacParameters.KidStrategy.c)) {
            outputPrefixType = OutputPrefixType.RAW;
        }
        if (jwtHmacKey.b().e().equals(JwtHmacParameters.KidStrategy.b)) {
            outputPrefixType = OutputPrefixType.TINK;
        }
        if (outputPrefixType != null) {
            return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.JwtHmacKey", ((com.google.crypto.tink.proto.JwtHmacKey) builderD0.build()).toByteString(), KeyData.KeyMaterialType.SYMMETRIC, outputPrefixType, jwtHmacKey.a());
        }
        throw new GeneralSecurityException("Unknown KID Strategy in " + jwtHmacKey.b().e());
    }

    public static ProtoParametersSerialization h(JwtHmacParameters jwtHmacParameters) {
        OutputPrefixType outputPrefixType = OutputPrefixType.TINK;
        if (jwtHmacParameters.e().equals(JwtHmacParameters.KidStrategy.c)) {
            outputPrefixType = OutputPrefixType.RAW;
        }
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.JwtHmacKey").D(i(jwtHmacParameters).toByteString()).B(outputPrefixType).build());
    }

    public static JwtHmacKeyFormat i(JwtHmacParameters jwtHmacParameters) throws GeneralSecurityException {
        if (!jwtHmacParameters.e().equals(JwtHmacParameters.KidStrategy.d)) {
            return (JwtHmacKeyFormat) JwtHmacKeyFormat.a0().D(0).B(k(jwtHmacParameters.c())).C(jwtHmacParameters.d()).build();
        }
        av3.a("Unable to serialize Parameters object with KidStrategy CUSTOM");
        return null;
    }

    public static JwtHmacParameters.Algorithm j(JwtHmacAlgorithm jwtHmacAlgorithm) throws GeneralSecurityException {
        int i = AnonymousClass1.a[jwtHmacAlgorithm.ordinal()];
        if (i == 1) {
            return JwtHmacParameters.Algorithm.b;
        }
        if (i == 2) {
            return JwtHmacParameters.Algorithm.c;
        }
        if (i == 3) {
            return JwtHmacParameters.Algorithm.d;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + jwtHmacAlgorithm.getNumber());
    }

    public static JwtHmacAlgorithm k(JwtHmacParameters.Algorithm algorithm) throws GeneralSecurityException {
        if (JwtHmacParameters.Algorithm.b.equals(algorithm)) {
            return JwtHmacAlgorithm.HS256;
        }
        if (JwtHmacParameters.Algorithm.c.equals(algorithm)) {
            return JwtHmacAlgorithm.HS384;
        }
        if (JwtHmacParameters.Algorithm.d.equals(algorithm)) {
            return JwtHmacAlgorithm.HS512;
        }
        i71.a("Unable to serialize HashType ", algorithm);
        return null;
    }
}
