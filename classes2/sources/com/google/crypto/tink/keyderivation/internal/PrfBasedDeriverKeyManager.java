package com.google.crypto.tink.keyderivation.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.internal.MutableKeyCreationRegistry;
import com.google.crypto.tink.internal.MutableSerializationRegistry;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.ProtoParametersSerialization;
import com.google.crypto.tink.keyderivation.PrfBasedKeyDerivationKey;
import com.google.crypto.tink.keyderivation.PrfBasedKeyDerivationParameters;
import com.google.crypto.tink.keyderivation.internal.PrfBasedDeriverKeyManager;
import com.google.crypto.tink.keyderivation.internal.PrfBasedKeyDeriver;
import com.google.crypto.tink.prf.PrfKey;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.proto.PrfBasedDeriverKeyFormat;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bv3;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class PrfBasedDeriverKeyManager implements KeyManager<Void> {
    public static final PrimitiveConstructor a = PrimitiveConstructor.b(new PrimitiveConstructor.PrimitiveConstructionFunction() { // from class: uw1
        @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
        public final Object a(Key key) {
            return PrfBasedKeyDeriver.b((PrfBasedKeyDerivationKey) key);
        }
    }, PrfBasedKeyDerivationKey.class, KeyDeriver.class);
    public static final KeyCreator b = new KeyCreator() { // from class: vw1
        @Override // com.google.crypto.tink.internal.KeyCreator
        public final Key a(Parameters parameters, Integer num) {
            return PrfBasedDeriverKeyManager.f((PrfBasedKeyDerivationParameters) parameters, num);
        }
    };

    public static final PrfBasedKeyDerivationKey f(PrfBasedKeyDerivationParameters prfBasedKeyDerivationParameters, Integer num) throws GeneralSecurityException {
        Key keyC = MutableKeyCreationRegistry.f().c(prfBasedKeyDerivationParameters.d(), null);
        if (keyC instanceof PrfKey) {
            return PrfBasedKeyDerivationKey.d(prfBasedKeyDerivationParameters, (PrfKey) keyC, num);
        }
        StringBuilder sb = new StringBuilder("Failed to create PrfKey from parameters");
        sb.append(prfBasedKeyDerivationParameters.d());
        Class<?> cls = keyC.getClass();
        sb.append(", instead got ");
        sb.append(cls);
        throw new GeneralSecurityException(sb.toString());
    }

    public static OutputPrefixType g(ByteString byteString) throws GeneralSecurityException {
        try {
            return PrfBasedDeriverKeyFormat.Z(byteString, ExtensionRegistryLite.b()).W().W().Y();
        } catch (InvalidProtocolBufferException e) {
            bv3.a("Unexpectedly failed to parse key format", e);
            return null;
        }
    }

    @Override // com.google.crypto.tink.KeyManager
    public final Class a() {
        return Void.class;
    }

    @Override // com.google.crypto.tink.KeyManager
    public final KeyData b(ByteString byteString) throws GeneralSecurityException {
        OutputPrefixType outputPrefixTypeG = g(byteString);
        ProtoKeySerialization protoKeySerialization = (ProtoKeySerialization) MutableSerializationRegistry.c().n(MutableKeyCreationRegistry.f().c(MutableSerializationRegistry.c().h(ProtoParametersSerialization.b((KeyTemplate) KeyTemplate.b0().C("type.googleapis.com/google.crypto.tink.PrfBasedDeriverKey").D(byteString).B(outputPrefixTypeG).build())), !outputPrefixTypeG.equals(OutputPrefixType.RAW) ? Integer.valueOf(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) : null), ProtoKeySerialization.class, InsecureSecretKeyAccess.a());
        return (KeyData) KeyData.b0().C(protoKeySerialization.f()).D(protoKeySerialization.g()).B(protoKeySerialization.d()).build();
    }

    @Override // com.google.crypto.tink.KeyManager
    public final String c() {
        return "type.googleapis.com/google.crypto.tink.PrfBasedDeriverKey";
    }

    @Override // com.google.crypto.tink.KeyManager
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Void d(ByteString byteString) throws GeneralSecurityException {
        throw new GeneralSecurityException("Cannot use the KeyManager to get a primitive for KeyDerivation");
    }
}
