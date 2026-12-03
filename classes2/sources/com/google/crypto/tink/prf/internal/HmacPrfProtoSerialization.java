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
import com.google.crypto.tink.prf.HmacPrfKey;
import com.google.crypto.tink.prf.HmacPrfParameters;
import com.google.crypto.tink.prf.internal.HmacPrfProtoSerialization;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.HmacPrfKeyFormat;
import com.google.crypto.tink.proto.HmacPrfParams;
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
public final class HmacPrfProtoSerialization {
    public static final Bytes a;
    public static final ParametersSerializer b;
    public static final ParametersParser c;
    public static final KeySerializer d;
    public static final KeyParser e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.prf.internal.HmacPrfProtoSerialization$1, reason: invalid class name */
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
                a[HashType.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[HashType.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[HashType.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[HashType.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.HmacPrfKey");
        a = bytesI;
        b = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: qv0
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return HmacPrfProtoSerialization.k((HmacPrfParameters) parameters);
            }
        }, HmacPrfParameters.class, ProtoParametersSerialization.class);
        c = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: rv0
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return HmacPrfProtoSerialization.g((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        d = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: sv0
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return HmacPrfProtoSerialization.j((HmacPrfKey) key, secretKeyAccess);
            }
        }, HmacPrfKey.class, ProtoKeySerialization.class);
        e = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: tv0
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return HmacPrfProtoSerialization.f((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
    }

    private HmacPrfProtoSerialization() {
    }

    public static HmacPrfParams e(HmacPrfParameters hmacPrfParameters) {
        return (HmacPrfParams) HmacPrfParams.X().B(m(hmacPrfParameters.c())).build();
    }

    public static HmacPrfKey f(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.HmacPrfKey")) {
            kn.a("Wrong type URL in call to HmacPrfProtoSerialization.parseKey");
            return null;
        }
        try {
            com.google.crypto.tink.proto.HmacPrfKey hmacPrfKeyA0 = com.google.crypto.tink.proto.HmacPrfKey.a0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (hmacPrfKeyA0.Y() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (protoKeySerialization.c() != null) {
                throw new GeneralSecurityException("ID requirement must be null.");
            }
            return HmacPrfKey.d().c(HmacPrfParameters.b().c(hmacPrfKeyA0.W().size()).b(l(hmacPrfKeyA0.X().W())).a()).b(SecretBytes.a(hmacPrfKeyA0.W().L(), SecretKeyAccess.b(secretKeyAccess))).a();
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing HmacPrfKey failed");
            return null;
        }
    }

    public static HmacPrfParameters g(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.HmacPrfKey")) {
            on.a("Wrong type URL in call to HmacPrfProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            HmacPrfKeyFormat hmacPrfKeyFormatA0 = HmacPrfKeyFormat.a0(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            if (hmacPrfKeyFormatA0.Y() == 0) {
                if (protoParametersSerialization.d().Y() == OutputPrefixType.RAW) {
                    return HmacPrfParameters.b().c(hmacPrfKeyFormatA0.W()).b(l(hmacPrfKeyFormatA0.X().W())).a();
                }
                av3.a("Parsing HmacPrfParameters failed: only RAW output prefix type is accepted");
                return null;
            }
            throw new GeneralSecurityException("Parsing HmacPrfParameters failed: unknown Version " + hmacPrfKeyFormatA0.Y());
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing HmacPrfParameters failed: ", e2);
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

    public static ProtoKeySerialization j(HmacPrfKey hmacPrfKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.HmacPrfKey", ((com.google.crypto.tink.proto.HmacPrfKey) com.google.crypto.tink.proto.HmacPrfKey.Z().C(e(hmacPrfKey.b())).B(ByteString.q(hmacPrfKey.e().d(SecretKeyAccess.b(secretKeyAccess)))).build()).toByteString(), KeyData.KeyMaterialType.SYMMETRIC, OutputPrefixType.RAW, hmacPrfKey.a());
    }

    public static ProtoParametersSerialization k(HmacPrfParameters hmacPrfParameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.HmacPrfKey").D(((HmacPrfKeyFormat) HmacPrfKeyFormat.Z().C(e(hmacPrfParameters)).B(hmacPrfParameters.d()).build()).toByteString()).B(OutputPrefixType.RAW).build());
    }

    public static HmacPrfParameters.HashType l(HashType hashType) throws GeneralSecurityException {
        int i = AnonymousClass1.a[hashType.ordinal()];
        if (i == 1) {
            return HmacPrfParameters.HashType.b;
        }
        if (i == 2) {
            return HmacPrfParameters.HashType.c;
        }
        if (i == 3) {
            return HmacPrfParameters.HashType.d;
        }
        if (i == 4) {
            return HmacPrfParameters.HashType.e;
        }
        if (i == 5) {
            return HmacPrfParameters.HashType.f;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + hashType.getNumber());
    }

    public static HashType m(HmacPrfParameters.HashType hashType) throws GeneralSecurityException {
        if (HmacPrfParameters.HashType.b.equals(hashType)) {
            return HashType.SHA1;
        }
        if (HmacPrfParameters.HashType.c.equals(hashType)) {
            return HashType.SHA224;
        }
        if (HmacPrfParameters.HashType.d.equals(hashType)) {
            return HashType.SHA256;
        }
        if (HmacPrfParameters.HashType.e.equals(hashType)) {
            return HashType.SHA384;
        }
        if (HmacPrfParameters.HashType.f.equals(hashType)) {
            return HashType.SHA512;
        }
        i71.a("Unable to serialize HashType ", hashType);
        return null;
    }
}
