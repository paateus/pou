package com.google.crypto.tink.keyderivation.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.TinkProtoParametersFormat;
import com.google.crypto.tink.internal.KeyParser;
import com.google.crypto.tink.internal.KeySerializer;
import com.google.crypto.tink.internal.MutableSerializationRegistry;
import com.google.crypto.tink.internal.ParametersParser;
import com.google.crypto.tink.internal.ParametersSerializer;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.ProtoParametersSerialization;
import com.google.crypto.tink.internal.Serialization;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.keyderivation.PrfBasedKeyDerivationKey;
import com.google.crypto.tink.keyderivation.PrfBasedKeyDerivationParameters;
import com.google.crypto.tink.keyderivation.internal.PrfBasedKeyDerivationKeyProtoSerialization;
import com.google.crypto.tink.prf.PrfKey;
import com.google.crypto.tink.prf.PrfParameters;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.proto.PrfBasedDeriverKey;
import com.google.crypto.tink.proto.PrfBasedDeriverKeyFormat;
import com.google.crypto.tink.proto.PrfBasedDeriverParams;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.util.Bytes;
import defpackage.av3;
import defpackage.bv3;
import defpackage.i71;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class PrfBasedKeyDerivationKeyProtoSerialization {
    public static final Bytes a;
    public static final ParametersSerializer b;
    public static final ParametersParser c;
    public static final KeySerializer d;
    public static final KeyParser e;

    static {
        Bytes bytesI = Util.i("type.googleapis.com/google.crypto.tink.PrfBasedDeriverKey");
        a = bytesI;
        b = ParametersSerializer.a(new ParametersSerializer.ParametersSerializationFunction() { // from class: ww1
            @Override // com.google.crypto.tink.internal.ParametersSerializer.ParametersSerializationFunction
            public final Serialization a(Parameters parameters) {
                return PrfBasedKeyDerivationKeyProtoSerialization.h((PrfBasedKeyDerivationParameters) parameters);
            }
        }, PrfBasedKeyDerivationParameters.class, ProtoParametersSerialization.class);
        c = ParametersParser.a(new ParametersParser.ParametersParsingFunction() { // from class: xw1
            @Override // com.google.crypto.tink.internal.ParametersParser.ParametersParsingFunction
            public final Parameters a(Serialization serialization) {
                return PrfBasedKeyDerivationKeyProtoSerialization.f((ProtoParametersSerialization) serialization);
            }
        }, bytesI, ProtoParametersSerialization.class);
        d = KeySerializer.a(new KeySerializer.KeySerializationFunction() { // from class: yw1
            @Override // com.google.crypto.tink.internal.KeySerializer.KeySerializationFunction
            public final Serialization a(Key key, SecretKeyAccess secretKeyAccess) {
                return PrfBasedKeyDerivationKeyProtoSerialization.g((PrfBasedKeyDerivationKey) key, secretKeyAccess);
            }
        }, PrfBasedKeyDerivationKey.class, ProtoKeySerialization.class);
        e = KeyParser.a(new KeyParser.KeyParsingFunction() { // from class: zw1
            @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
            public final Key a(Serialization serialization, SecretKeyAccess secretKeyAccess) {
                return PrfBasedKeyDerivationKeyProtoSerialization.e((ProtoKeySerialization) serialization, secretKeyAccess);
            }
        }, bytesI, ProtoKeySerialization.class);
    }

    private PrfBasedKeyDerivationKeyProtoSerialization() {
    }

    public static PrfBasedKeyDerivationKey e(ProtoKeySerialization protoKeySerialization, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (!protoKeySerialization.f().equals("type.googleapis.com/google.crypto.tink.PrfBasedDeriverKey")) {
            kn.a("Wrong type URL in call to PrfBasedKeyDerivationKey.parseKey");
            return null;
        }
        try {
            PrfBasedDeriverKey prfBasedDeriverKeyZ = PrfBasedDeriverKey.Z(protoKeySerialization.g(), ExtensionRegistryLite.b());
            Key keyF = MutableSerializationRegistry.c().f(ProtoKeySerialization.b(prfBasedDeriverKeyZ.X().Z(), prfBasedDeriverKeyZ.X().a0(), prfBasedDeriverKeyZ.X().Y(), OutputPrefixType.RAW, null), secretKeyAccess);
            if (!(keyF instanceof PrfKey)) {
                throw new GeneralSecurityException("Non-PRF key stored in the field prf_key");
            }
            PrfKey prfKey = (PrfKey) keyF;
            ProtoParametersSerialization protoParametersSerializationB = ProtoParametersSerialization.b(prfBasedDeriverKeyZ.W().W());
            PrfBasedKeyDerivationParameters prfBasedKeyDerivationParametersA = PrfBasedKeyDerivationParameters.c().b(MutableSerializationRegistry.c().h(protoParametersSerializationB)).c(prfKey.b()).a();
            if (protoKeySerialization.e() == protoParametersSerializationB.d().Y()) {
                return PrfBasedKeyDerivationKey.d(prfBasedKeyDerivationParametersA, prfKey, protoKeySerialization.c());
            }
            throw new GeneralSecurityException("Output-Prefix mismatch in parameters while parsing PrfBasedKeyDerivationKey with parameters " + prfBasedKeyDerivationParametersA);
        } catch (InvalidProtocolBufferException unused) {
            av3.a("Parsing HmacKey failed");
            return null;
        }
    }

    public static PrfBasedKeyDerivationParameters f(ProtoParametersSerialization protoParametersSerialization) throws GeneralSecurityException {
        if (!protoParametersSerialization.d().Z().equals("type.googleapis.com/google.crypto.tink.PrfBasedDeriverKey")) {
            on.a("Wrong type URL in call to PrfBasedKeyDerivationKeyProtoSerialization.parseParameters: ", protoParametersSerialization.d().Z());
            return null;
        }
        try {
            PrfBasedDeriverKeyFormat prfBasedDeriverKeyFormatZ = PrfBasedDeriverKeyFormat.Z(protoParametersSerialization.d().a0(), ExtensionRegistryLite.b());
            Parameters parametersA = TinkProtoParametersFormat.a(prfBasedDeriverKeyFormatZ.W().W().i());
            Parameters parametersA2 = TinkProtoParametersFormat.a(prfBasedDeriverKeyFormatZ.X().i());
            if (!(parametersA2 instanceof PrfParameters)) {
                av3.a("Non-PRF parameters stored in the field prf_key_template");
                return null;
            }
            if (protoParametersSerialization.d().Y() == prfBasedDeriverKeyFormatZ.W().W().Y()) {
                return PrfBasedKeyDerivationParameters.c().c((PrfParameters) parametersA2).b(parametersA).a();
            }
            i71.a("Output-Prefix mismatch in parameters while parsing ", prfBasedDeriverKeyFormatZ);
            return null;
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Parsing PrfBasedDeriverKeyFormat failed: ", e2);
            return null;
        }
    }

    public static ProtoKeySerialization g(PrfBasedKeyDerivationKey prfBasedKeyDerivationKey, SecretKeyAccess secretKeyAccess) {
        ProtoKeySerialization protoKeySerialization = (ProtoKeySerialization) MutableSerializationRegistry.c().n(prfBasedKeyDerivationKey.f(), ProtoKeySerialization.class, secretKeyAccess);
        ProtoParametersSerialization protoParametersSerialization = (ProtoParametersSerialization) MutableSerializationRegistry.c().o(prfBasedKeyDerivationKey.b().b(), ProtoParametersSerialization.class);
        return ProtoKeySerialization.b("type.googleapis.com/google.crypto.tink.PrfBasedDeriverKey", ((PrfBasedDeriverKey) PrfBasedDeriverKey.Y().C(KeyData.b0().D(protoKeySerialization.g()).C(protoKeySerialization.f()).B(protoKeySerialization.d())).B(PrfBasedDeriverParams.X().B(protoParametersSerialization.d())).build()).toByteString(), KeyData.KeyMaterialType.SYMMETRIC, protoParametersSerialization.d().Y(), prfBasedKeyDerivationKey.a());
    }

    public static ProtoParametersSerialization h(PrfBasedKeyDerivationParameters prfBasedKeyDerivationParameters) throws GeneralSecurityException {
        try {
            KeyTemplate keyTemplateD0 = KeyTemplate.d0(TinkProtoParametersFormat.b(prfBasedKeyDerivationParameters.d()), ExtensionRegistryLite.b());
            KeyTemplate keyTemplateD02 = KeyTemplate.d0(TinkProtoParametersFormat.b(prfBasedKeyDerivationParameters.b()), ExtensionRegistryLite.b());
            return ProtoParametersSerialization.c((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.PrfBasedDeriverKey").D(((PrfBasedDeriverKeyFormat) PrfBasedDeriverKeyFormat.Y().C(keyTemplateD0).B(PrfBasedDeriverParams.X().B(keyTemplateD02)).build()).toByteString()).B(keyTemplateD02.Y()).build());
        } catch (InvalidProtocolBufferException e2) {
            bv3.a("Serializing PrfBasedKeyDerivationParameters failed: ", e2);
            return null;
        }
    }
}
