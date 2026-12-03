package com.google.crypto.tink.daead.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.daead.AesSivKey;
import com.google.crypto.tink.daead.AesSivParameters;
import com.google.crypto.tink.daead.internal.AesSivProtoSerialization;
import com.google.crypto.tink.internal.KeyParser;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.MutableSerializationRegistry;
import com.google.crypto.tink.internal.ParametersParser;
import com.google.crypto.tink.internal.ParametersSerializer;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.ProtoParametersSerialization;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.proto.AesSivKeyFormat;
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
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AesSivProtoSerialization {
    public static final Bytes a;
    public static final ParametersSerializer b;
    public static final ParametersParser c;
    public static final KeySerializer d;
    public static final KeyParser e;
    public static final Map f;
    public static final Map g;

    static {
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.AesSivKey");
        a = bytesI;
        b = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: e6
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return AesSivProtoSerialization.l((AesSivParameters) parameters);
            }
        }, AesSivParameters.class, ProtoParametersSerialization.class);
        c = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: f6
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return AesSivProtoSerialization.h((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        d = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: g6
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return AesSivProtoSerialization.k((AesSivKey) key, secretKeyAccess);
            }
        }, AesSivKey.class, ProtoKeySerialization.class);
        e = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: h6
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return AesSivProtoSerialization.g((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
        f = f();
        g = e();
    }

    private AesSivProtoSerialization() {
    }

    public static Map e() {
        EnumMap enumMap = new EnumMap(OutputPrefixType.class);
        enumMap.put((EnumMap) OutputPrefixType.RAW, (OutputPrefixType) AesSivParameters.Variant.d);
        enumMap.put((EnumMap) OutputPrefixType.TINK, (OutputPrefixType) AesSivParameters.Variant.b);
        OutputPrefixType outputPrefixType = OutputPrefixType.CRUNCHY;
        AesSivParameters.Variant variant = AesSivParameters.Variant.c;
        enumMap.put((EnumMap) outputPrefixType, (OutputPrefixType) variant);
        enumMap.put((EnumMap) OutputPrefixType.LEGACY, (OutputPrefixType) variant);
        return Collections.unmodifiableMap(enumMap);
    }

    public static Map f() {
        HashMap map = new HashMap();
        map.put(AesSivParameters.Variant.d, OutputPrefixType.RAW);
        map.put(AesSivParameters.Variant.b, OutputPrefixType.TINK);
        map.put(AesSivParameters.Variant.c, OutputPrefixType.CRUNCHY);
        return Collections.unmodifiableMap(map);
    }

    public static AesSivKey g(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
            kn.a("Wrong type URL in call to AesSivParameters.parseParameters");
            return null;
        }
        try {
            com.google.crypto.tink.proto.AesSivKey aesSivKeyY = com.google.crypto.tink.proto.AesSivKey.Y(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (aesSivKeyY.W() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return AesSivKey.e().e(AesSivParameters.b().b(aesSivKeyY.V().size()).c(n(protoKeySerialization.e())).a()).d(SecretBytes.a(aesSivKeyY.V().L(), SecretKeyAccess.b(secretKeyAccess))).c(protoKeySerialization.c()).a();
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing AesSivKey failed");
            return null;
        }
    }

    public static AesSivParameters h(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
            on.a("Wrong type URL in call to AesSivParameters.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            AesSivKeyFormat aesSivKeyFormatY = AesSivKeyFormat.Y(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            if (aesSivKeyFormatY.W() == 0) {
                return AesSivParameters.b().b(aesSivKeyFormatY.V()).c(n(protoParametersSerialization.d().Y())).a();
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing AesSivParameters failed: ", e2);
            return null;
        }
    }

    public static void i() {
        j(MutableSerializationRegistry.c());
    }

    public static void j(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m(b);
        mutableSerializationRegistry.l(c);
        mutableSerializationRegistry.k(d);
        mutableSerializationRegistry.j(e);
    }

    public static ProtoKeySerialization k(AesSivKey aesSivKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.AesSivKey", ((com.google.crypto.tink.proto.AesSivKey) com.google.crypto.tink.proto.AesSivKey.X().B(ByteString.q(aesSivKey.f().d(SecretKeyAccess.b(secretKeyAccess)))).build()).toByteString(), KeyData.KeyMaterialType.SYMMETRIC, m(aesSivKey.b().d()), aesSivKey.a());
    }

    public static ProtoParametersSerialization l(AesSivParameters aesSivParameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.AesSivKey").D(((AesSivKeyFormat) AesSivKeyFormat.X().B(aesSivParameters.c()).build()).toByteString()).B(m(aesSivParameters.d())).build());
    }

    public static OutputPrefixType m(AesSivParameters.Variant variant) throws GeneralSecurityException {
        Map map = f;
        if (map.containsKey(variant)) {
            return (OutputPrefixType) map.get(variant);
        }
        i71.a("Unable to serialize variant: ", variant);
        return null;
    }

    public static AesSivParameters.Variant n(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        Map map = g;
        if (map.containsKey(outputPrefixType)) {
            return (AesSivParameters.Variant) map.get(outputPrefixType);
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
