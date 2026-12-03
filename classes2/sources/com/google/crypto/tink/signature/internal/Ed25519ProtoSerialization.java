package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.internal.EnumTypeProtoConverter;
import com.google.crypto.tink.internal.KeyParser;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.MutableSerializationRegistry;
import com.google.crypto.tink.internal.ParametersParser;
import com.google.crypto.tink.internal.ParametersSerializer;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.ProtoParametersSerialization;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.proto.Ed25519KeyFormat;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.signature.Ed25519Parameters;
import com.google.crypto.tink.signature.Ed25519PrivateKey;
import com.google.crypto.tink.signature.Ed25519PublicKey;
import com.google.crypto.tink.signature.internal.Ed25519ProtoSerialization;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import defpackage.av3;
import defpackage.bv3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class Ed25519ProtoSerialization {
    public static final Bytes a;
    public static final Bytes b;
    public static final ParametersSerializer c;
    public static final ParametersParser d;
    public static final KeySerializer e;
    public static final KeyParser f;
    public static final KeySerializer g;
    public static final KeyParser h;
    public static final EnumTypeProtoConverter i;

    static {
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey");
        a = bytesI;
        Bytes bytesI2 = Util.i("type.googleapis.com/google.crypto.tink.Ed25519PublicKey");
        b = bytesI2;
        c = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: na0
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return Ed25519ProtoSerialization.m((Ed25519Parameters) parameters);
            }
        }, Ed25519Parameters.class, ProtoParametersSerialization.class);
        d = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: oa0
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return Ed25519ProtoSerialization.h((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        e = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: pa0
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return Ed25519ProtoSerialization.o((Ed25519PublicKey) key, secretKeyAccess);
            }
        }, Ed25519PublicKey.class, ProtoKeySerialization.class);
        f = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: qa0
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return Ed25519ProtoSerialization.j((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI2, ProtoKeySerialization.class);
        g = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: ra0
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return Ed25519ProtoSerialization.n((Ed25519PrivateKey) key, secretKeyAccess);
            }
        }, Ed25519PrivateKey.class, ProtoKeySerialization.class);
        h = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: sa0
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return Ed25519ProtoSerialization.i((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
        i = EnumTypeProtoConverter.a().a(OutputPrefixType.RAW, Ed25519Parameters.Variant.e).a(OutputPrefixType.TINK, Ed25519Parameters.Variant.b).a(OutputPrefixType.CRUNCHY, Ed25519Parameters.Variant.c).a(OutputPrefixType.LEGACY, Ed25519Parameters.Variant.d).b();
    }

    private Ed25519ProtoSerialization() {
    }

    public static com.google.crypto.tink.proto.Ed25519PublicKey g(Ed25519PublicKey ed25519PublicKey) {
        return (com.google.crypto.tink.proto.Ed25519PublicKey) com.google.crypto.tink.proto.Ed25519PublicKey.Y().B(ByteString.q(ed25519PublicKey.h().d())).build();
    }

    public static Ed25519Parameters h(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
            on.a("Wrong type URL in call to Ed25519ProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            if (Ed25519KeyFormat.W(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b()).V() == 0) {
                return Ed25519Parameters.b((Ed25519Parameters.Variant) i.b(protoParametersSerialization.d().Y()));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing Ed25519Parameters failed: ", e2);
            return null;
        }
    }

    public static Ed25519PrivateKey i(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
            on.a("Wrong type URL in call to Ed25519ProtoSerialization.parsePrivateKey: ", protoKeySerialization.f());
            return null;
        }
        try {
            com.google.crypto.tink.proto.Ed25519PrivateKey ed25519PrivateKeyA0 = com.google.crypto.tink.proto.Ed25519PrivateKey.a0(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (ed25519PrivateKeyA0.Y() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            com.google.crypto.tink.proto.Ed25519PublicKey ed25519PublicKeyX = ed25519PrivateKeyA0.X();
            if (ed25519PublicKeyX.X() == 0) {
                return Ed25519PrivateKey.f(Ed25519PublicKey.e((Ed25519Parameters.Variant) i.b(protoKeySerialization.e()), Bytes.a(ed25519PublicKeyX.W().L()), protoKeySerialization.c()), SecretBytes.a(ed25519PrivateKeyA0.W().L(), SecretKeyAccess.b(secretKeyAccess)));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing Ed25519PrivateKey failed");
            return null;
        }
    }

    public static Ed25519PublicKey j(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.Ed25519PublicKey")) {
            on.a("Wrong type URL in call to Ed25519ProtoSerialization.parsePublicKey: ", protoKeySerialization.f());
            return null;
        }
        try {
            com.google.crypto.tink.proto.Ed25519PublicKey ed25519PublicKeyZ = com.google.crypto.tink.proto.Ed25519PublicKey.Z(protoKeySerialization.g(), ExtensionRegistryLite.b());
            if (ed25519PublicKeyZ.X() == 0) {
                return Ed25519PublicKey.e((Ed25519Parameters.Variant) i.b(protoKeySerialization.e()), Bytes.a(ed25519PublicKeyZ.W().L()), protoKeySerialization.c());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing Ed25519PublicKey failed");
            return null;
        }
    }

    public static void k() {
        l(MutableSerializationRegistry.c());
    }

    public static void l(MutableSerializationRegistry mutableSerializationRegistry) {
        mutableSerializationRegistry.m(c);
        mutableSerializationRegistry.l(d);
        mutableSerializationRegistry.k(e);
        mutableSerializationRegistry.j(f);
        mutableSerializationRegistry.k(g);
        mutableSerializationRegistry.j(h);
    }

    public static ProtoParametersSerialization m(Ed25519Parameters ed25519Parameters) {
        return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey").D(Ed25519KeyFormat.U().toByteString()).B((OutputPrefixType) i.c(ed25519Parameters.c())).build());
    }

    public static ProtoKeySerialization n(Ed25519PrivateKey ed25519PrivateKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", ((com.google.crypto.tink.proto.Ed25519PrivateKey) com.google.crypto.tink.proto.Ed25519PrivateKey.Z().C(g(ed25519PrivateKey.e())).B(ByteString.q(ed25519PrivateKey.h().d(SecretKeyAccess.b(secretKeyAccess)))).build()).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE, (OutputPrefixType) i.c(ed25519PrivateKey.b().c()), ed25519PrivateKey.a());
    }

    public static ProtoKeySerialization o(Ed25519PublicKey ed25519PublicKey, SecretKeyAccess secretKeyAccess) {
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.Ed25519PublicKey", g(ed25519PublicKey).toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, (OutputPrefixType) i.c(ed25519PublicKey.b().c()), ed25519PublicKey.a());
    }
}
