package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.aead.XAesGcmKey;
import com.google.crypto.tink.aead.XAesGcmParameters;
import com.google.crypto.tink.aead.internal.XAesGcmProtoSerialization;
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
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.proto.XAesGcmKeyFormat;
import com.google.crypto.tink.proto.XAesGcmParams;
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
public final class XAesGcmProtoSerialization {
    public static final Bytes a;
    public static final ParametersSerializer b;
    public static final ParametersParser c;
    public static final KeySerializer d;
    public static final KeyParser e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.aead.internal.XAesGcmProtoSerialization$1, reason: invalid class name */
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
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.XAesGcmKey");
        a = bytesI;
        b = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: eb3
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return XAesGcmProtoSerialization.j((XAesGcmParameters) parameters);
            }
        }, XAesGcmParameters.class, ProtoParametersSerialization.class);
        c = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: fb3
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return XAesGcmProtoSerialization.f((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        d = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: gb3
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return XAesGcmProtoSerialization.i((XAesGcmKey) key, secretKeyAccess);
            }
        }, XAesGcmKey.class, ProtoKeySerialization.class);
        e = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: hb3
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return XAesGcmProtoSerialization.e((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
    }

    private XAesGcmProtoSerialization() {
    }

    public static XAesGcmKey e(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
            kn.a("Wrong type URL in call to XAesGcmProtoSerialization.parseKey");
            return null;
        }
        try {
            com.google.crypto.tink.proto.XAesGcmKey xAesGcmKeyA0 = com.google.crypto.tink.proto.XAesGcmKey.a0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (xAesGcmKeyA0.Y() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (xAesGcmKeyA0.W().size() == 32) {
                return XAesGcmKey.e(XAesGcmParameters.b(l(protoKeySerialization.e()), xAesGcmKeyA0.X().W()), SecretBytes.a(xAesGcmKeyA0.W().L(), SecretKeyAccess.b(secretKeyAccess)), protoKeySerialization.c());
            }
            throw new GeneralSecurityException("Only 32 byte key size is accepted");
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing XAesGcmKey failed");
            return null;
        }
    }

    public static XAesGcmParameters f(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
            on.a("Wrong type URL in call to XAesGcmProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            XAesGcmKeyFormat xAesGcmKeyFormatY = XAesGcmKeyFormat.Y(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            if (xAesGcmKeyFormatY.W() == 0) {
                return XAesGcmParameters.b(l(protoParametersSerialization.d().Y()), xAesGcmKeyFormatY.V().W());
            }
            av3.a("Only version 0 parameters are accepted");
            return null;
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing XAesGcmParameters failed: ", e2);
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

    public static ProtoKeySerialization i(XAesGcmKey xAesGcmKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.XAesGcmKey", ((com.google.crypto.tink.proto.XAesGcmKey) com.google.crypto.tink.proto.XAesGcmKey.Z().B(ByteString.q(xAesGcmKey.f().d(SecretKeyAccess.b(secretKeyAccess)))).C((XAesGcmParams) XAesGcmParams.X().B(xAesGcmKey.b().c()).build()).build()).toByteString(), KeyData.KeyMaterialType.SYMMETRIC, k(xAesGcmKey.b().d()), xAesGcmKey.a());
    }

    public static ProtoParametersSerialization j(XAesGcmParameters xAesGcmParameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.XAesGcmKey").D(((XAesGcmKeyFormat) XAesGcmKeyFormat.X().B((XAesGcmParams) XAesGcmParams.X().B(xAesGcmParameters.c()).build()).build()).toByteString()).B(k(xAesGcmParameters.d())).build());
    }

    public static OutputPrefixType k(XAesGcmParameters.Variant variant) throws GeneralSecurityException {
        if (variant == XAesGcmParameters.Variant.b) {
            return OutputPrefixType.TINK;
        }
        if (variant == XAesGcmParameters.Variant.c) {
            return OutputPrefixType.RAW;
        }
        i71.a("Unable to serialize variant: ", variant);
        return null;
    }

    public static XAesGcmParameters.Variant l(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i = AnonymousClass1.a[outputPrefixType.ordinal()];
        if (i == 1) {
            return XAesGcmParameters.Variant.b;
        }
        if (i == 2) {
            return XAesGcmParameters.Variant.c;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
