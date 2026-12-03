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
import com.google.crypto.tink.prf.HkdfPrfKey;
import com.google.crypto.tink.prf.HkdfPrfParameters;
import com.google.crypto.tink.prf.internal.HkdfPrfProtoSerialization;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.HkdfPrfKeyFormat;
import com.google.crypto.tink.proto.HkdfPrfParams;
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
public final class HkdfPrfProtoSerialization {
    public static final Bytes a;
    public static final ParametersSerializer b;
    public static final ParametersParser c;
    public static final KeySerializer d;
    public static final KeyParser e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.prf.internal.HkdfPrfProtoSerialization$1, reason: invalid class name */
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
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.HkdfPrfKey");
        a = bytesI;
        b = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: fv0
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return HkdfPrfProtoSerialization.k((HkdfPrfParameters) parameters);
            }
        }, HkdfPrfParameters.class, ProtoParametersSerialization.class);
        c = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: gv0
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return HkdfPrfProtoSerialization.g((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        d = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: hv0
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return HkdfPrfProtoSerialization.j((HkdfPrfKey) key, secretKeyAccess);
            }
        }, HkdfPrfKey.class, ProtoKeySerialization.class);
        e = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: iv0
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return HkdfPrfProtoSerialization.f((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
    }

    private HkdfPrfProtoSerialization() {
    }

    public static HkdfPrfParams e(HkdfPrfParameters hkdfPrfParameters) {
        HkdfPrfParams.Builder builderB = HkdfPrfParams.Z().B(m(hkdfPrfParameters.c()));
        if (hkdfPrfParameters.e() != null && hkdfPrfParameters.e().c() > 0) {
            builderB.C(ByteString.q(hkdfPrfParameters.e().d()));
        }
        return (HkdfPrfParams) builderB.build();
    }

    public static HkdfPrfKey f(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.HkdfPrfKey")) {
            kn.a("Wrong type URL in call to HkdfPrfProtoSerialization.parseKey");
            return null;
        }
        try {
            com.google.crypto.tink.proto.HkdfPrfKey hkdfPrfKeyA0 = com.google.crypto.tink.proto.HkdfPrfKey.a0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (hkdfPrfKeyA0.Y() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (protoKeySerialization.c() != null) {
                throw new GeneralSecurityException("ID requirement must be null.");
            }
            return HkdfPrfKey.d().c(HkdfPrfParameters.b().c(hkdfPrfKeyA0.W().size()).b(l(hkdfPrfKeyA0.X().X())).d(Bytes.a(hkdfPrfKeyA0.X().Y().L())).a()).b(SecretBytes.a(hkdfPrfKeyA0.W().L(), SecretKeyAccess.b(secretKeyAccess))).a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            av3.a("Parsing HkdfPrfKey failed");
            return null;
        }
    }

    public static HkdfPrfParameters g(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.HkdfPrfKey")) {
            on.a("Wrong type URL in call to HkdfPrfProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            HkdfPrfKeyFormat hkdfPrfKeyFormatA0 = HkdfPrfKeyFormat.a0(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            if (hkdfPrfKeyFormatA0.Y() == 0) {
                if (protoParametersSerialization.d().Y() == OutputPrefixType.RAW) {
                    return HkdfPrfParameters.b().c(hkdfPrfKeyFormatA0.W()).b(l(hkdfPrfKeyFormatA0.X().X())).d(Bytes.a(hkdfPrfKeyFormatA0.X().Y().L())).a();
                }
                av3.a("Parsing HkdfPrfParameters failed: only RAW output prefix type is accepted");
                return null;
            }
            throw new GeneralSecurityException("Parsing HkdfPrfParameters failed: unknown Version " + hkdfPrfKeyFormatA0.Y());
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing HkdfPrfParameters failed: ", e2);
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

    public static ProtoKeySerialization j(HkdfPrfKey hkdfPrfKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.HkdfPrfKey", ((com.google.crypto.tink.proto.HkdfPrfKey) com.google.crypto.tink.proto.HkdfPrfKey.Z().C(e(hkdfPrfKey.b())).B(ByteString.q(hkdfPrfKey.e().d(SecretKeyAccess.b(secretKeyAccess)))).build()).toByteString(), KeyData.KeyMaterialType.SYMMETRIC, OutputPrefixType.RAW, hkdfPrfKey.a());
    }

    public static ProtoParametersSerialization k(HkdfPrfParameters hkdfPrfParameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.HkdfPrfKey").D(((HkdfPrfKeyFormat) HkdfPrfKeyFormat.Z().D(e(hkdfPrfParameters)).B(hkdfPrfParameters.d()).build()).toByteString()).B(OutputPrefixType.RAW).build());
    }

    public static HkdfPrfParameters.HashType l(HashType hashType) throws GeneralSecurityException {
        int i = AnonymousClass1.a[hashType.ordinal()];
        if (i == 1) {
            return HkdfPrfParameters.HashType.b;
        }
        if (i == 2) {
            return HkdfPrfParameters.HashType.c;
        }
        if (i == 3) {
            return HkdfPrfParameters.HashType.d;
        }
        if (i == 4) {
            return HkdfPrfParameters.HashType.e;
        }
        if (i == 5) {
            return HkdfPrfParameters.HashType.f;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + hashType.getNumber());
    }

    public static HashType m(HkdfPrfParameters.HashType hashType) throws GeneralSecurityException {
        if (HkdfPrfParameters.HashType.b.equals(hashType)) {
            return HashType.SHA1;
        }
        if (HkdfPrfParameters.HashType.c.equals(hashType)) {
            return HashType.SHA224;
        }
        if (HkdfPrfParameters.HashType.d.equals(hashType)) {
            return HashType.SHA256;
        }
        if (HkdfPrfParameters.HashType.e.equals(hashType)) {
            return HashType.SHA384;
        }
        if (HkdfPrfParameters.HashType.f.equals(hashType)) {
            return HashType.SHA512;
        }
        i71.a("Unable to serialize HashType ", hashType);
        return null;
    }
}
