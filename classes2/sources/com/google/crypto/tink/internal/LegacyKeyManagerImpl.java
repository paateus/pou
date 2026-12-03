package com.google.crypto.tink.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.PrivateKeyManager;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyTemplate;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.Parser;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class LegacyKeyManagerImpl<P> implements KeyManager<P> {
    public final String a;
    public final Class b;
    public final KeyData.KeyMaterialType c;
    public final Parser d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class LegacyPrivateKeyManagerImpl<P> extends LegacyKeyManagerImpl<P> implements PrivateKeyManager<P> {
        public LegacyPrivateKeyManagerImpl(String str, Class cls, Parser parser) {
            super(str, cls, KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE, parser);
        }
    }

    public LegacyKeyManagerImpl(String str, Class cls, KeyData.KeyMaterialType keyMaterialType, Parser parser) {
        this.d = parser;
        this.a = str;
        this.b = cls;
        this.c = keyMaterialType;
    }

    public static KeyManager e(String str, Class cls, KeyData.KeyMaterialType keyMaterialType, Parser parser) {
        return new LegacyKeyManagerImpl(str, cls, keyMaterialType, parser);
    }

    public static PrivateKeyManager f(String str, Class cls, Parser parser) {
        return new LegacyPrivateKeyManagerImpl(str, cls, parser);
    }

    @Override // com.google.crypto.tink.KeyManager
    public final Class a() {
        return this.b;
    }

    @Override // com.google.crypto.tink.KeyManager
    public final KeyData b(ByteString byteString) {
        ProtoKeySerialization protoKeySerialization = (ProtoKeySerialization) MutableSerializationRegistry.c().n(MutableKeyCreationRegistry.f().c(MutableSerializationRegistry.c().h(ProtoParametersSerialization.b((KeyTemplate) KeyTemplate.b0().C(this.a).D(byteString).B(OutputPrefixType.RAW).build())), null), ProtoKeySerialization.class, InsecureSecretKeyAccess.a());
        return (KeyData) KeyData.b0().C(protoKeySerialization.f()).D(protoKeySerialization.g()).B(protoKeySerialization.d()).build();
    }

    @Override // com.google.crypto.tink.KeyManager
    public final String c() {
        return this.a;
    }

    @Override // com.google.crypto.tink.KeyManager
    public Object d(ByteString byteString) throws GeneralSecurityException {
        return MutablePrimitiveRegistry.b().a(MutableSerializationRegistry.c().f(ProtoKeySerialization.b(this.a, byteString, this.c, OutputPrefixType.RAW, null), InsecureSecretKeyAccess.a()), this.b);
    }
}
