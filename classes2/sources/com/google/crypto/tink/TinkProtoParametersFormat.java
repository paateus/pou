package com.google.crypto.tink;

import com.google.crypto.tink.internal.LegacyProtoParameters;
import com.google.crypto.tink.internal.MutableSerializationRegistry;
import com.google.crypto.tink.internal.ProtoParametersSerialization;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import defpackage.bv3;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class TinkProtoParametersFormat {
    private TinkProtoParametersFormat() {
    }

    public static Parameters a(byte[] bArr) throws GeneralSecurityException {
        try {
            return MutableSerializationRegistry.c().i(ProtoParametersSerialization.b(com.google.crypto.tink.proto.KeyTemplate.d0(bArr, ExtensionRegistryLite.b())));
        } catch (IOException e) {
            bv3.a("Failed to parse proto", e);
            return null;
        }
    }

    public static byte[] b(Parameters parameters) {
        return parameters instanceof LegacyProtoParameters ? ((LegacyProtoParameters) parameters).b().d().i() : ((ProtoParametersSerialization) MutableSerializationRegistry.c().o(parameters, ProtoParametersSerialization.class)).d().i();
    }
}
